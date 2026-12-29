# kawaiiAnimesDescompilated

Ingeniería inversa y análisis de **Kawaii Animes** (APK Android 2.1.4 y app de escritorio Windows 1.0.4), con el objetivo de documentar sus servidores y sentar las bases de un port a **LG webOS**.

## Empieza por aquí

- **[INFORME.md](INFORME.md)** — informe completo: servidores y endpoints encontrados, protocolo real de `/api/sync`, criptografía del catálogo (`kce1` / `kp2:`), estado verificado en vivo y plan de port a webOS.
- **[GUIA_WEBOS.md](GUIA_WEBOS.md)** — guía rápida de desarrollo para LG webOS: estructura de apps, CLI (`ares-*`), recursos y guías de video/DRM, y flujo para probar en la TV.

## Resumen rápido

| Qué | Valor |
|---|---|
| API | `https://apiv2.kawaiianimes.app/api` |
| Sync real | `POST /api/sync` + cabeceras `X-Kawaii-Catalog-Format: 2` y `X-Kawaii-Catalog-Platform: windows` (sin ellas devuelve un catálogo señuelo `decoy-*`) |
| KeyId del catálogo | `c2_bd0ac0000a0fdb33f6d738a1` |
| Clave (hex) | `96e1f549291ecd02a716ddfc370266c25bde000c86862e3cc7f588d2c8aae133` |
| Embeds `kce1` | AES-256-GCM, AAD `<kind>:<id>:<field>:v1` |
| Enlaces `kp2:` | permutación con HMAC-SHA256 de la clave → ID de 12 caracteres → `<prefijo>/e/<id>` |
| Servidores activos (29-dic-2026) | Gamma → `https://brittanytotalunder.com/` · Epsilon → `https://luplaylu.com/` |
| DoH | Cloudflare `https://1.1.1.1/dns-query` y Google `https://8.8.8.8/resolve` |
| Imágenes | `https://image.tmdb.org/t/p/w{154,300,342,500,780}` |

## Estructura del repositorio

```
INFORME.md                     Informe completo (empezar aquí)
_analysis/
  kawaii_crypto.js             AES-256-GCM (kce1) + decodificador kp2
  decodificar_sync.js          Descifra una respuesta de /api/sync y valida sus enlaces
  descifrar_catalogo.js        Descifra ServerEntity.embed y PlayerEntity.link de un SQLite
  sync_req.json                Cuerpo de ejemplo para /api/sync (primera página)
  sync_req_page2.json          Cuerpo con cursor para la página siguiente
  sync_body.txt                Respuesta señuelo (sin cabeceras de catálogo)
  sync_body2.txt / sync_body3.txt  Respuestas reales (página 1 y 2, 29-dic-2026)
  sync_servers_decoded.json    Servidores frescos descifrados
  sync_players_sample.json     Players frescos con ID decodificado y URL
  apk/                         APK: base de datos empaquetada, decompilado jadx y recursos
  msi/jadx_composeApp_full/    App de escritorio 1.0.4 decompilada completa (código sin ofuscar)
  msi/cfr/                     Descompilación CFR de apoyo
app-release.apk                APK original 2.1.4
```

No se versionan (ver `.gitignore`): el MSI original (151 MB, publicado como asset en **Releases**), la app instalada (`app/`, `runtime/`), las herramientas descargables (`_analysis/tools/`: jadx, CFR, JRE) ni la extracción duplicada del MSI (`_analysis/msi_extract/`).

## Reproducir el descifrado

```powershell
# 1) Petición real de sincronización
curl.exe -sS -X POST "https://apiv2.kawaiianimes.app/api/sync" `
  -H "Content-Type: application/json" -H "Accept: application/json" `
  -H "X-Kawaii-Catalog-Format: 2" -H "X-Kawaii-Catalog-Platform: windows" `
  -A "KawaiiAnimes/1.0.4" --data-binary "@_analysis/sync_req.json" `
  -D _analysis/sync_headers2.txt -o _analysis/sync_body2.txt

# 2) Descifrar servidores y enlaces del sync
node .\_analysis\decodificar_sync.js _analysis/sync_body2.txt

# 3) Descifrar el catálogo SQLite empaquetado en la app de escritorio
node .\_analysis\descifrar_catalogo.js "_analysis\msi\jadx_composeApp_full\resources\databases\kawaii.db"
```

## Aviso

Proyecto con fines de **interoperabilidad, análisis y educación** sobre copias propias de la aplicación. Todo el contenido, marcas y código original pertenecen a sus respectivos autores; no se redistribuye el catálogo ni el servicio. El uso del port deberá respetar los términos del servicio y la legislación de derechos de autor aplicable.
