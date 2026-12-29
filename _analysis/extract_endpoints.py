import re, io

p = r'_analysis\msi\jadx_composeApp_full\sources\com\darkdeveloper\kawaiianimes\data\remote\api\KawaiiApiService.java'
s = open(p, encoding='utf-8', errors='replace').read()
lits = re.findall(r'"([^"\n]{1,160})"', s)
paths = sorted({x for x in lits if x.startswith('/') or 'kawaiianimes' in x or x.startswith('X-Kawaii') or x == 'Bearer'})
print('=== RUTAS Y CABECERAS ===')
for x in paths:
    print(x)

print('\n=== METODOS PUBLICOS ===')
for m in re.finditer(r'public final Object (\w+)\(', s):
    # find nearby path literal after method start
    chunk = s[m.start():m.start()+6000]
    found = re.findall(r'"((?:/|https?://)[^"\n]*)"', chunk)
    # also look for get/post/put/patch/delete builder calls
    verbs = re.findall(r'\.(get|post|put|patch|delete)\(', chunk[:3000])
    print(m.group(1), '->', found[:4], verbs[:3])
