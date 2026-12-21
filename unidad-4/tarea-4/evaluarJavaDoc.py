"""Comprobación orientativa de JavaDoc en las plantillas Java; no sustituye al docente."""
import re
from pathlib import Path

def revisar(base, bloque):
    resultados = dict.fromkeys(('clases','metodos','parametros','contratos'), True)
    for nombre in bloque['modelos']:
        ruta = base / 'src/main/java/ies/puerto/es' / bloque['paquete'] / (nombre+'.java')
        if not ruta.exists():
            return dict.fromkeys(resultados, False)
        fuente = ruta.read_text(encoding='utf-8')
        # Captura declaraciones públicas, no instrucciones dentro de métodos.
        patron = r'(?m)^\s*(?:(/\*\*(?:(?!\*/)[\s\S])*\*/)\s*)?(?:@Override\s*)?public\s+([^\n{;]+)\s*\{'
        encontrados = list(re.finditer(patron, fuente))
        clase = [m for m in encontrados if re.search(r'\bclass\s+',m[2])]
        def descripcion(d):
            return bool(d and re.search(r'\w', re.sub(r'(?m)^\s*\*?\s*@.*$', '', d.replace('/**','').replace('*/',''))))
        resultados['clases'] &= bool(clase and descripcion(clase[0][1]) and all(re.search(r'@'+tag+r'\s+\S+',clase[0][1] or '') for tag in ('author','version')))
        metodos = [m for m in encontrados if '(' in m[2] and not re.search(r'\bclass\s+',m[2])]
        resultados['metodos'] &= bool(metodos) and all(descripcion(m[1]) for m in metodos)
        for m in metodos:
            d,s=m[1] or '',m[2]
            params=s.split('(',1)[1].split(')',1)[0].strip()
            for p in params.split(',') if params else []:
                resultados['parametros'] &= bool(re.search(r'@param\s+'+re.escape(p.strip().split()[-1])+r'\s+\S+',d))
            encabezado=s.split('(')[0].split()
            if len(encabezado)>1 and encabezado[-2]!='void':
                resultados['parametros'] &= bool(re.search(r'@return\s+\S+',d))
        # La presencia de @throws no demuestra exactitud; se revisa manualmente.
        resultados['contratos'] &= bool(metodos) and all(descripcion(m[1]) for m in metodos) and ('@throws' in fuente or nombre==bloque['modelos'][-1])
    return resultados
