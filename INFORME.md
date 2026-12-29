# Informe de análisis — Kawaii Animes (APK 2.1.4 + escritorio 1.0.4) y plan de port a LG webOS

**Fecha:** 29 de diciembre de 2026
**Carpeta de trabajo:** `C:\Users\Thiari\Downloads\lgtvKawaiiAnimes`
**Objetivo:** descifrar los servidores de la aplicación y sentar las bases para portarla a televisores LG (webOS).

---

## 1. Resumen ejecutivo

Sí, se logró el objetivo principal de descifrado. Lo más importante:

1. **El backend está vivo y es accesible:** `https://apiv2.kawaiianimes.app/api` (Cloudflare).
2. **Se obtuvo la clave de contenido del catálogo** (empaquetada en el cliente de escritorio) y se descifran tanto los servidores/embeds (`kce1...`, AES-256-GCM) como los enlaces de reproductor (`kp2:...`).
3. **Se reconstruyó el protocolo real de sincronización** (`POST /api/sync`): el servidor devuelve un **catálogo señuelo ("decoy")** salvo que se envíen las cabeceras `X-Kawaii-Catalog-Format: 2` y `X-Kawaii-Catalog-Platform: <plataforma>`. Con ellas devuelve el catálogo auténtico, el `keyId` vigente y un MAC del cuerpo.
4. **Los servidores de streaming rotan de dominio.** El catálogo empaquetado en el APK/MSI está desactualizado; el sync en vivo de hoy devuelve:
   - **Gamma (id 1):** `https://brittanytotalunder.com/` (front VOE, protegido por DDoS-Guard)
   - **Epsilon (id 3):** `https://luplaylu.com/` (front tipo Lulustream, JWPlayer, Cloudflare)
   - Los antiguos `caseyseemavoid.com`, `byseraguci.com`, `lplaygo.com` y `masukestin.com` ya no responden con enlaces vigentes.
5. **La API permite CORS abierto (`access-control-allow-origin: *`), incluyendo preflight para las cabeceras personalizadas del catálogo**, así que una app web de webOS puede hablar directamente con la API.
6. **El punto difícil del port no es el catálogo, es la extracción del video:** las páginas de embed (VOE / Lulustream, y potencialmente Filemoon / StreamWish) usan JavaScript ofuscado, antitokens y protección anti-bots. La app de escritorio trae extractores Kotlin para esos 4 hosts; para webOS lo limpio es un **proxy/extractor compañero** (Node en la LAN o VPS) que resuelva el embed a `.m3u8`/`.mp4` y lo sirva con CORS.

> Nota: el usuario instaló el instalador x64 en la raíz (`Kawaii Animes.exe`, `app/`, `runtime/`). Es la misma versión 1.0.4 cuyo MSI ya se había extraído y decompilado, así que no aportó código nuevo, pero sirve para ejecutar la app real y capturar tráfico si se requiere.

---

## 2. Qué se analizó

| Artefacto | Origen | Notas |
|---|---|---|
| `app-release.apk` | Android, `com.darkdeveloper.kawaiianimes` v2.1.4 | R8/ofuscado; incluye `TvActivity` con launcher LEANBACK (Android TV) y `libprotection.so` (JNI `NativeProtectionBridgeV30`) |
| `Kawaii.Animes-1.0.4.msi` | Escritorio Windows, Kotlin + Compose Multiplatform (jpackage) | Código **sin ofuscar**; es la mejor fuente de la lógica |
| `app/composeApp-desktop.jar` | Instalado / MSI | 1868 clases decompiladas |
| `app-release.apk` → `assets/kawaii_animes.db` | Catálogo SQLite empaquetado en el APK | 2.397 animes, 37.326 episodios, 163.032 enlaces, 4 servidores |
| `resources/databases/kawaii.db` (del jar) | Catálogo SQLite empaquetado en escritorio | Mismos conteos; `ServerEntity.embed` con `keyId` vigente |

Herramientas usadas: jadx 1.5.7 (con JRE 25), CFR 0.152, Node 26 (`node:sqlite`, `node:crypto`), Python 3.13, curl.

---

## 3. Servidores encontrados

### 3.1 Backend / API

- **Base:** `https://apiv2.kawaiianimes.app/api` (HTTPS, Cloudflare; activo).
- **Web:** `https://kawaiianimes.app`.
- **Cabeceras relevantes:** `X-Kawaii-Remote-Frames`, `X-Kawaii-Point-Reward`, `Authorization: Bearer <token>`, y las del catálogo (`X-Kawaii-Catalog-Format`, `X-Kawaii-Catalog-Platform`).
- **Respuestas del catálogo:** cabeceras `x-kawaii-catalog-key` (keyId) y `x-kawaii-catalog-mac`.
- **Formato de errores:** JSON:API (`application/vnd.api+json`, p. ej. errores 422 con `code`, `title`, `detail`, `source.parameter`).

Endpoints identificados en `KawaiiApiService` (cliente de escritorio; el APK 2.1.4 conserva la misma base y lista):

| Método (según código/pruebas) | Ruta | Uso |
|---|---|---|
| `POST` | `/api/sync` | Sincronización incremental del catálogo |
| `GET` | `/api/events/christmas-gift` | Evento activo (hoy devuelve `new-year-gift-2027`) |
| `POST` | `/api/episodes/{id}/views` | Registrar vista |
| `POST` | `/api/auth/login` | Iniciar sesión (`email`, `password`, `device_id`, `device_name`, `platform`; opcional `replace_devices`) |
| `POST` | `/api/auth/register` | Registro |
| `POST` / `PUT` | `/api/auth/password-resets` | Solicitar código / restablecer contraseña |
| `DELETE` | `/api/me/session` | Logout |
| `GET` | `/api/me` | Datos de usuario |
| `PATCH` | `/api/me/appearance` | Apariencia |
| `PATCH` | `/api/me/profile`, `/api/me/avatar` | Perfil / avatar |
| `GET` / `PUT` | `/api/me/library` | Biblioteca (descargar / restaurar) |
| `GET` | `/api/me/changes` | Delta de listas/biblioteca |
| `GET` | `/api/me/lists/...` | Listas del usuario |
| `PUT` / `DELETE` | `/api/me/progress`, `/api/me/progress/animes/{id}` | Progreso de visionado |
| `GET` | `/api/me/points` | Estado de puntos |
| `POST` | `/api/me/points/spends`, `/api/me/points/rewards` | Canjear / reclamar puntos |
| `GET`/`POST` | `/api/me/premium/session` | Sesión premium |
| `POST` | `/api/me/premium/license` | Renovar licencia premium |
| `DELETE` | `/api/me/premium/devices/{id}` | Revocar dispositivo premium |

Endpoints extra vistos en el APK 2.1.4:

- `https://apiv2.kawaiianimes.app/profile-frames/v1/catalog.json` (200, ~5,7 KB) y `.../profile-frames/v1/` — marcos de perfil.
- Actualizaciones: `https://raw.githubusercontent.com/animelhd/kawaii-animes/refs/heads/main/version.json` (Android) y `.../version_pc.json` (PC, hoy `versionCode: 5`, `versionName: 1.0.4`); descargas vía `https://kawaiianimes.app` y GitHub `animelhd/kawaii-animes`.

Pruebas en vivo de hoy (29-dic-2026):

| Petición | Resultado |
|---|---|
| `GET /api` | 404 (raíz sin ruta) |
| `GET /api/events/christmas-gift` | **200** `{"data":{"server_time_ms":...,"event":{"id":"new-year-gift-2027",...}}}` |
| `GET /api/me` sin token | 401 |
| `POST /api/sync` con JSON inválido | 422 con detalle de validación |
| `POST /api/sync` válido **sin** cabeceras de catálogo | 200, catálogo **decoy**, `x-kawaii-catalog-key: decoy-9b4e8c2e` |
| `POST /api/sync` válido **con** `X-Kawaii-Catalog-Format: 2` + `X-Kawaii-Catalog-Platform: windows` | 200, catálogo **real**, `x-kawaii-catalog-key: c2_bd0ac0000a0fdb33f6d738a1` |
| `OPTIONS /api/sync` (preflight con cabeceras personalizadas, `Origin: http://192.168.1.50:3000`) | **204**, `access-control-allow-origin: *`, permite `content-type, x-kawaii-catalog-format, x-kawaii-catalog-platform` |

### 3.2 Protocolo de `/api/sync` (reconstruido y verificado)

Petición (ejemplo con marcadores “desde cero”):

```json
{"lei":0,"leua":"1970-01-01 00:00:00","laua":"1970-01-01 00:00:00","lai":0,"lpua":"1970-01-01 00:00:00","lpi":0}
```

- `lei`/`lai`/`lpi`: últimos IDs de episodio/anime/player; `leua`/`laua`/`lpua`: fechas de actualización asociadas (la API exige fechas válidas).
- Cabeceras obligatorias para el catálogo real: `X-Kawaii-Catalog-Format: 2` y `X-Kawaii-Catalog-Platform: windows` (valores vistos en el código: `windows`, `macos`, `linux`).
- Respuesta (claves cortas):

| Clave | Contenido | Tamaño en la 1.ª página |
|---|---|---|
| `a` | Animes (id, título `n`, títulos alternativos `na`, poster `b`, fondo `p`, sinopsis `o`, fechas, tipo, score…) | 100 |
| `e` | Episodios (id, número `n`, anime `aid`, fechas) | 200 |
| `p` | Players (id, enlace `lk`, idioma `lg`, servidor `sid`, episodio `eid`) | 200 |
| `s` | Servidores (id, nombre `n`, posición `po`, embed `em`, estado `st`) | 2 |
| `hm` | `hasMore` (booleano) | `true` |
| `c` | Cursor para la siguiente página (`lei`, `leua`, `laua`, `lai`, `lpua`, `lpi`) | — |

Probado también con el cursor de la 1.ª página como cuerpo de la 2.ª: devolvió 100 animes nuevos (desde id 43), 2 episodios, 200 players nuevos (desde id 214634), `hm: true` y cursor avanzado (`lai=200`, `lpi=214918`, …). Es decir, **el catálogo completo se pagina con `hm`/`c`**.

Comportamiento “señuelo”: sin las cabeceras de catálogo, los `em` y `lk` vienen con `keyId` `decoy-...` (p. ej. `kce1.decoy-9b4e8c2e.player.214331.link....`) y la cabecera `x-kawaii-catalog-key: decoy-9b4e8c2e`. La app de escritorio considera no confiable cualquier `keyId` que empiece por `decoy-` (`CatalogKeyTrustKt`).

### 3.3 Servidores de embed / streaming (catálogo en vivo, 29-dic-2026)

| id | Nombre | Prefijo descifrado | Tecnología observada |
|---|---|---|---|
| 1 | Gamma | `https://brittanytotalunder.com/` | Redirige `/e/<id>` → `/access/<blob>?o=1`; servido por **DDoS-Guard**; página tipo **VOE** (título “Watch ….mp4 - VOE”, JWPlayer 8.49.5, JS ofuscado, `loader.a40897e.js`) |
| 3 | Epsilon | `https://luplaylu.com/` | **Cloudflare**; página tipo **Lulustream** (título “Lulustream.mp4”, JWPlayer, `devtools-detector.js`, `jdadbl.js`, `new100.js`) |

Ejemplos frescos obtenidos del sync real y comprobados con curl:

- `https://brittanytotalunder.com/e/cklac6hyuypp` → `302` a `/access/...?o=1` → `200` (127 KB, HTML de VOE).
- `https://luplaylu.com/e/vfxeew9eosit` → `200` (82 KB, HTML de Lulustream).

Los hosts que aparecían en el catálogo empaquetado ya están rotados o sin enlaces válidos:

| Servidor | Host en el catálogo local (MSI) | Estado hoy |
|---|---|---|
| Gamma | `caseyseemavoid.com` | Redirigía (cadena de dominios) hasta `voe.sx`; enlace de ejemplo daba 404 |
| Delta | `byseraguci.com` | Antiguo front tipo SPA; enlace de ejemplo 404 |
| Epsilon | `lplaygo.com` | `301` → `luplaylu.com`; enlace antiguo 404 |
| Alpha | `masukestin.com` | Página “Loading...” con reto JS; solo 1 player en el catálogo local |

**Conclusión operativa:** los hosts de embed son efímeros. Cualquier cliente (incluido el port) **debe** obtener el catálogo por `/api/sync` con las cabeceras de catálogo y descifrarlo, no confiar en el catálogo empaquetado.

### 3.4 Reproductores/extracción de video

La app de escritorio incluye extractores Kotlin específicos (`ui/player/extract/`):

- `VoeSXExtractor` (VOE)
- `LuluStreamExtractor` (Lulustream)
- `FilemoonExtractor`
- `StreamWishExtractor`
- Apoyo: `JsUnpacker`, `AesCrypto`, `LinkDecoder`, `StreamExtractorService`, `ExtractorConstants`.

Constantes observadas: User-Agent móvil de Safari/iPhone, `Accept-Language: es-419`, cabeceras `Referer`/`Origin`/`Accept` por host, cliente HTTP que confía en todos los certificados para streaming.

### 3.5 Imágenes y otros recursos

- Pósters/fondos: **TMDB** — `https://image.tmdb.org/t/p/w154`, `w300`, `w342`, `w500`, `w780` + ruta (p. ej. `/4Mt7WHox67uJ1yErwTBFcV8KWgG.jpg`).
- Marcos de perfil: `https://apiv2.kawaiianimes.app/profile-frames/v1/...`.

### 3.6 DNS-over-HTTPS (DoH)

- Resolvers por defecto en el cliente: **Cloudflare** `https://1.1.1.1/dns-query` y, como respaldo, **Google** `https://8.8.8.8/resolve` (GET `?name=<host>&type=A`, `Accept: application/dns-json`).
- Otros DoH presentes en el APK: `cloudflare-dns.com/dns-query`, `dns.adguard-dns.com/dns-query`, `dns.google/dns-query`, `dns.quad9.net/dns-query`.
- Caché de DNS en la app: 300 s. El cliente de escritorio usa DoH opcional (`RuntimeDohDns`); el APK está más centrado en DoH (paquete `data.remote.dns`).

---

## 4. Criptografía del catálogo (descifrada)

### 4.1 Clave de contenido

Empaquetada en el cliente de escritorio (`PackagedDesktopCatalogMaterial.secret()`): es el XOR de tres arrays de 32 bytes. Clave resultante:

```
KEY (hex) = 96e1f549291ecd02a716ddfc370266c25bde000c86862e3cc7f588d2c8aae133
KEY_ID    = c2_bd0ac0000a0fdb33f6d738a1
```

- `KEY_ID` coincide con `x-kawaii-catalog-key` que devuelve el sync real.
- En el APK la clave está protegida en `libprotection.so` (JNI); no fue necesario extraerla del APK porque el cliente de escritorio la lleva en claro en el código y el backend usa la misma.

### 4.2 Formato `kce1` (servidores y, en modo señuelo, también players)

```
kce1.<keyId>.<kind>.<id>.<field>.<nonce_b64url>.<ciphertext+tag_b64url>
```

- Cifrado: **AES-256-GCM**, nonce de 12 bytes, tag de 16 bytes al final.
- **AAD:** `"<kind>:<id>:<field>:v1"`; p. ej. para el embed del servidor 1: `server:1:embed:v1`.
- Resultado del descifrado de `server.N.embed`: una **URL prefijo** (p. ej. `https://brittanytotalunder.com/`).

### 4.3 Formato `kp2:` (enlaces de reproductor)

```
kp2:<payload>   (payload = 15 caracteres; 12 caracteres de cuerpo + 3 de sal intercalados)
```

Algoritmo (reconstruido de `CompactCatalogCodec.decodeId`):

1. `size = len(payload) - 3`; `middle = size / 2`.
2. `salt = payload[0] + payload[middle+1] + payload[last]`; se valida que sea alfanumérico ASCII.
3. `body = payload[1..middle] + payload[middle+2..last-1]`.
4. `seed = primeros 4 bytes big-endian de HMAC-SHA256(KEY, "kawaii-link-v2:" + salt)`.
5. Se generan `swaps[i]` con xorshift32 (`state = seed or 2654435769`; `state ^= state<<13; state ^= state>>>17; state ^= state<<5`, todo a 32 bits sin signo; `swaps[i] = state % (i+1)`), y se aplican sobre `body`.
6. Rotación a la izquierda/derecha: `woven = mixed[size-rotation:] + mixed[:size-rotation]` con `rotation = seed % size`.
7. Se reparte `woven` en un array `reversed`: índices pares `(idx + seed) % 2 == 0` desde la izquierda, impares desde la derecha; se invierte el array y se une.

Resultado: un **ID de 12 caracteres** (todos los 163.032 enlaces del catálogo local y los 200 del sync de hoy decodifican sin error).

**URL de reproducción:** `<prefijo_del_servidor> + "e/" + id_decodificado`.

> Cuidado al portar a JavaScript: el xorshift debe hacerse con enteros sin signo (`>>> 0`). Una versión con enteros con signo corrompe algunos enlaces (fue detectado y corregido; el módulo `_analysis/kawaii_crypto.js` ya lo hace bien).

### 4.4 Catálogo local (empaquetado)

| Tabla | Filas | Observación |
|---|---|---|
| `AnimeEntity` | 2.397 | |
| `EpisodeEntity` | 37.326 | |
| `PlayerEntity` | 163.032 | `kp2:`; idiomas `0`: 103.639, `1`: 48.588, `2`: 10.805; servidores 1: 54.253, 2: 54.389, 3: 54.389, 4: 1 |
| `ServerEntity` | 4 | Gamma, Delta, Epsilon, Alpha |

- **MSI (`kawaii.db`):** embeds con `keyId = c2_bd0ac0000a0fdb33f6d738a1` → descifran con la clave anterior (hosts antiguos).
- **APK (`kawaii_animes.db`):** embeds con `keyId = catalog-staging-2026-09` → **no** descifran con la clave empaquetada actual (clave antigua no disponible en el escritorio). Sus enlaces `kp2:` sí decodifican (163.032/163.032) porque el algoritmo de enlaces no depende del `keyId`.
- Ejemplos descifrados del MSI: `kp2:V565pmudn6qdcgT` → `cp6gdunm6q55` → `https://byseraguci.com/e/cp6gdunm6q55` (host ya obsoleto).

### 4.5 Otros mecanismos de protección observados

- **APK:** librería nativa `libprotection.so` con JNI `NativeProtectionBridgeV30`: `resolveTokenV30`, `approveSourceV30`, `confirmRuntimeV30`, `installCatalogKeyV30`, `preparePlaybackV30`, `verifyCatalogMacV30`, `catalogSyncProofV30`, `pointRewardProofV30`, además de `decodeDocument`/`decode`.
- **Cabeceras de seguridad:** `x-kawaii-catalog-mac` (MAC del cuerpo del sync), `X-Kawaii-Remote-Frames`, `X-Kawaii-Point-Reward` (pruebas de puntos).
- **Premium:** cifrado/verificación de entitlements (`PremiumEntitlementCrypto_desktopKt`, `PremiumEntitlementClaims`, `PremiumEntitlementVerifier`, `PointRewardProof_desktopKt`).
- **Escritorio:** cliente HTTP de streaming que acepta cualquier certificado TLS (para hosts de video); cliente Ktor para la API; DoH opcional.
- No se encontró DRM de video tipo Widevine; la protección está en el catálogo y en las páginas de embed.

---

## 5. Herramientas y artefactos generados (reproducibles)

En `_analysis\`:

| Archivo | Qué hace |
|---|---|
| `kawaii_crypto.js` | Módulo Node con `KEY`, `decryptEnvelope()` (`kce1`) y `decodeLink()` (`kp2`), ya corregido |
| `decodificar_sync.js` | Descifra una respuesta de `/api/sync` y valida todos sus `kp2:`; genera `sync_servers_decoded.json` y `sync_players_sample.json` |
| `descifrar_catalogo.js` | Descifra `ServerEntity.embed` y `PlayerEntity.link` de un SQLite local |
| `sync_req.json` / `sync_req_page2.json` | Cuerpos de sync (primera página y página siguiente con cursor) |
| `sync_body.txt` | Respuesta **señuelo** (sin cabeceras de catálogo) |
| `sync_body2.txt` | Respuesta **real** página 1 (con cabeceras, 29-dic-2026) |
| `sync_body3.txt` | Respuesta **real** página 2 (cursor de la página 1) |
| `sync_servers_decoded.json` | Servidores frescos descifrados (`brittanytotalunder.com`, `luplaylu.com`) |
| `sync_players_sample.json` | 8 players frescos con ID decodificado y URL final |
| `msi/jadx_composeApp_full`, `msi/cfr`, `apk/jadx*` | Código decompilado (escritorio y APK) |
| `tools/` | jadx 1.5.7, CFR 0.152 |

Reproducir el sync real y descifrarlo:

```powershell
curl.exe -sS -X POST "https://apiv2.kawaiianimes.app/api/sync" `
  -H "Content-Type: application/json" -H "Accept: application/json" `
  -H "X-Kawaii-Catalog-Format: 2" -H "X-Kawaii-Catalog-Platform: windows" `
  -A "KawaiiAnimes/1.0.4" --data-binary "@_analysis/sync_req.json" `
  -D _analysis/sync_headers2.txt -o _analysis/sync_body2.txt

node .\_analysis\decodificar_sync.js _analysis/sync_body2.txt
node .\_analysis\descifrar_catalogo.js "_analysis\msi\jadx_composeApp_full\resources\databases\kawaii.db"
```

---

## 6. Plan de port a LG webOS

### 6.1 Por qué una app web propia

- Los televisores LG (webOS) **no ejecutan APK de Android** (aunque el APK tenga `TvActivity` para Android TV/LEANBACK) ni binarios Windows.
- Una app webOS es una **aplicación web empaquetada** (HTML/CSS/JS + `appinfo.json`) que corre en el navegador Chromium de la TV; el reproductor `<video>` soporta HLS de forma nativa en la mayoría de versiones.
- La API admite CORS `*` (incluido preflight), así que el catálogo y la cuenta se pueden consumir directamente desde la TV.

### 6.2 Arquitectura recomendada

```
LG TV (app webOS: HTML/JS)
   ├─ UI tipo TV (D-pad, foco espacial, catálogo virtualizado)
   ├─ Cliente API: /api/sync (cabeceras catálogo) + /api/auth/login + /api/me/*
   ├─ Descifrado del catálogo en JS (AES-256-GCM + HMAC-SHA256; Web Crypto o fallback JS puro)
   ├─ Caché local (IndexedDB/localStorage) del catálogo normalizado
   └─ Reproductor HLS (<video> nativo o hls.js)
          │ pide URL de stream
          ▼
Servidor compañero (Node en la LAN o VPS)  ← necesario para extraer embeds
   ├─ Recibe "servidor + url embed"
   ├─ Porta los extractores Kotlin (VoeSX, LuluStream, Filemoon, StreamWish; JsUnpacker, AesCrypto, LinkDecoder)
   ├─ Devuelve .m3u8/.mp4 con Referer/UA correctos y proxea el HLS con CORS
   └─ (Opcional) caché de URLs resueltas
```

### 6.3 Fases

1. **Esqueleto webOS**
   - `appinfo.json` (id `com.kawaiianimes.webos`, `type: web`, `main: index.html`, `resolution: 1920x1080`, `disableBackHistoryAPI: true`).
   - Navegación con mando (foco espacial, teclas de colores/atrás), pantallas: Inicio, Buscar, Catálogo, Episodios/Servidores/Idioma, Reproductor, Ajustes, Login.
2. **Cliente de catálogo**
   - `POST /api/sync` con `fetch` y las dos cabeceras; recorrer páginas con `hm`/`c`.
   - Descifrar `s[].em` (`kce1`) y `p[].lk` (`kp2:`) en JS. Para máxima compatibilidad con webOS antiguos (Chromium < 60), incluir AES-GCM/SHA-256 en JS puro; en webOS modernos basta `crypto.subtle`.
   - Normalizar a `{animes, episodios, servidores, players}` y cachear en IndexedDB; refresco incremental con el último cursor.
   - Pósters desde TMDB (`https://image.tmdb.org/t/p/w342|w500` + ruta).
3. **Reproducción (la parte crítica)**
   - Las páginas de embed tienen CORS restrictivo y JS ofuscado/anti-bot: no se pueden resolver desde el navegador de la TV.
   - **Opción A (recomendada):** proxy extractor en Node. Portar `VoeSXExtractor`, `LuluStreamExtractor`, `FilemoonExtractor`, `StreamWishExtractor` y helpers. El proxy devuelve `{streamUrl, type: hls|mp4, headers}` y, si hace falta, reenvía el HLS/segmentos con `Referer`/UA y CORS para que `<video>` de la TV no tenga problemas.
   - **Opción B (rápida pero frágil):** cargar el embed en un `<iframe>`/navegador embebido, con anuncios/overlays y sin control de calidad; no lo recomiendo como solución final.
   - En la TV: `<video>` con HLS nativo; probar `hls.js` como respaldo para versiones viejas; controles D-pad, saltar OP/ED (se puede replicar del desktop si se desea), siguiente episodio y “continuar viendo” con `/api/me/progress`.
4. **Cuenta y sincronización de usuario (opcional para fase 2)**
   - Login: `POST /api/auth/login` con `{email, password, device_id, device_name, platform}` → respuesta con `tk` (token), `u` (usuario) y `previousSessionsClosed`. Usar `Authorization: Bearer <tk>`.
   - Progreso (`PUT /api/me/progress`), biblioteca (`/api/me/library`, `/api/me/changes`), apariencia, etc. El formulario en TV puede apoyarse en teclado en pantalla/QR con el móvil.
5. **Empaquetado e instalación**
   - Requiere cuenta LG y **Modo Desarrollador** en la TV (app “Developer Mode” + `ares` CLI: `npm i -g @webos-tools/cli`).
   - `ares-package .\webos` → `.ipk`; `ares-setup-device` (IP + clave SSH que muestra la app Developer Mode); `ares-install --device tv .\com.kawaiianimes.webos_1.0.0_all.ipk`; `ares-launch --device tv com.kawaiianimes.webos`.
   - Alternativa para probar sin TV: servir la misma web en el PC y abrirla en Chrome/Edge.

### 6.4 Riesgos y consideraciones

- **Rotación de hosts y cambios de API:** el backend ya demostró que cambia hosts y puede cambiar el `keyId`/cebo; la app debe obtener siempre el catálogo del sync y tolerar `keyId` desconocidos (mostrar error/actualizar).
- **Extracción:** VOE y Lulustream cambian su ofuscación; los extractores del escritorio son la referencia, pero habrá que mantenerlos. El proxy añade un punto de fallo/actualización único, más fácil de corregir que una app instalada en la TV.
- **Límites de webOS:** sin Node/binarios; CORS solo para la API (no para embeds); cabeceras personalizadas no configurables en el HLS nativo de `<video>` (por eso el proxy también puede reenviar el stream); códecs dependen del modelo (H.264/AAC seguro; H.265/4K según TV; sin Widevine).
- **Legal/ToS:** este análisis es de interoperabilidad sobre copias propias; la clave y el catálogo no deben redistribuirse, y el acceso al contenido debe respetar los términos del servicio y derechos de autor.

---

## 7. Próximos pasos sugeridos

1. Portar los extractores Kotlin a un proxy Node (empezando por VoeSX y LuluStream, que son los dos servidores activos hoy) y validar la resolución de un `.m3u8` real de principio a fin.
2. Crear la app webOS mínima: sync + descifrado + catálogo + reproductor conectado al proxy.
3. Probar en una TV LG con Modo Desarrollador (o en Chrome simulando 1920×1080 con mando).
4. Añadir cuenta/progreso y, si interesa, descargas/premium.
