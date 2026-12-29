# Guía rápida: desarrollo y port a LG webOS

Notas de referencia para desarrollar y portar Kawaii Animes a televisores LG (webOS).
Portal oficial: [webOS TV Developer](https://webostv.developer.lge.com/).

---

## 1. Primeros pasos y estructura de la app

Las apps de webOS son **aplicaciones web (HTML/CSS/JS)** empaquetadas en un archivo **`.ipk`**, o **Hosted Web Apps** que cargan la plataforma desde un servidor externo.

- **Inicio rápido y flujo oficial — [Getting Started](https://webostv.developer.lge.com/develop/getting-started):** explica el ciclo de desarrollo, los tipos de apps web (empaquetada vs. hosted), los recursos obligatorios y el uso del modo desarrollador.
- **Tu primera aplicación — [Build Your First App for webOS TV](https://webostv.developer.lge.com/develop/getting-started/build-your-first-web-app):** paso a paso para crear la estructura base con `ares-generate`, configurar `appinfo.json` y probarla.

## 2. Herramientas de desarrollo (CLI y VS Code)

Para empaquetar e instalar la app sin depender de entornos pesados, lo más directo es usar la CLI oficial (`@webos-tools/cli`):

- **Instalación de la CLI — [webOS CLI Installation](https://webostv.developer.lge.com/develop/tools/cli-installation):** se instala globalmente con `npm install -g @webos-tools/cli` (reemplazando versiones antiguas).
- **Guía completa de la CLI — [CLI Developer Guide](https://webostv.developer.lge.com/develop/tools/webos-tv-cli-dev-guide):** referencia de todos los comandos: `ares-generate`, `ares-package`, `ares-setup-device`, `ares-novacom`, `ares-install`, `ares-launch` y `ares-inspect` (para depurar con Chrome DevTools).
- **Extensión para VS Code:** si prefieres interfaz gráfica, en el [portal de webOS TV Developer](https://webostv.developer.lge.com/) está **webOS Studio**, junto con el **webOS TV Simulator** para probar el control remoto sin tener la tele delante.

> **Nota para webOS recientes:** asegúrate de incluir el campo `requiredACG` en tu `appinfo.json` si tu app va a empaquetarse con las versiones actuales de la CLI, ya que LG empezó a mostrar advertencias en septiembre de 2026 y bloqueará el empaquetado sin ese campo en marzo de 2027.

## 3. Guías específicas para portear una plataforma de video

Al adaptar una web de streaming a una Smart TV, el **reproductor** y el **control remoto** son los dos puntos críticos:

- **Guías generales y DRM — [Guides · webOS TV Developer](https://webostv.developer.lge.com/develop/guides):** incluye documentación sobre **Magic Remote** (puntero, flechas direccionales y tecla Back), **[DRM Content Playback](https://webostv.developer.lge.com/develop/guides/drm-content-playback)**, **mediaOption** (para reanudar la reproducción rápido), **JS Services** (servicios en segundo plano en Node.js) y compatibilidad con versiones anteriores.
- **Referencia de webOSTV.js — [webOS API Reference](https://webostv.developer.lge.com/develop/references/webostvjs-webos):** reemplaza a la antigua `webOS.js`. Permite consultar la resolución real de video (`screenWidth`/`screenHeight`), soporte de UHD/8K, HDR10, Dolby Vision y Dolby Atmos, además de emular el botón de retroceso (`platformBack`) y llamar servicios Luna (`luna://com.webos.service.drm`, etc.).
- **Elegir reproductor (nativo vs. BYO) — [How to Build a webOS TV Streaming App for LG](https://webostv.developer.lge.com/develop/guides):** compara usar el reproductor nativo (simple, pero sin soporte real para MPEG-DASH) frente a integrar tu propio reproductor usando **MSE/EME** con librerías como `hls.js`, `dash.js` o `Shaka Player`.

## 4. Flujo rápido para probar en la TV

Una vez tengas la app **Developer Mode** instalada y activa en el LG TV:

1. Configura la TV con `ares-setup-device` (puerto **9922**, usuario **prisoner**) y obtén la clave con `ares-novacom -d tv --getkey`.
2. Empaqueta tu carpeta (debe contener `appinfo.json` e `index.html`) con `ares-package ./tu-app`.
3. Instala y abre con `ares-install -d tv archivo.ipk` y `ares-launch -d tv com.tu.appid`.
4. Depura la consola y el video con `ares-inspect -d tv com.tu.appid --open`.

```powershell
# Resumen de comandos
npm install -g @webos-tools/cli

ares-setup-device                                  # alta de la TV (IP, puerto 9922, usuario prisoner)
ares-novacom -d tv --getkey                        # obtiene la clave SSH que muestra Developer Mode

ares-package ./tu-app                              # genera el .ipk (appinfo.json + index.html)
ares-install -d tv archivo.ipk
ares-launch  -d tv com.tu.appid
ares-inspect -d tv com.tu.appid --open             # Chrome DevTools para consola y <video>
```

---

## Enlaces rápidos

| Tema | Enlace |
|---|---|
| Portal webOS TV Developer | https://webostv.developer.lge.com/ |
| Getting Started | https://webostv.developer.lge.com/develop/getting-started |
| Build Your First App | https://webostv.developer.lge.com/develop/getting-started/build-your-first-web-app |
| Instalación de la CLI | https://webostv.developer.lge.com/develop/tools/cli-installation |
| CLI Developer Guide | https://webostv.developer.lge.com/develop/tools/webos-tv-cli-dev-guide |
| Guías de desarrollo | https://webostv.developer.lge.com/develop/guides |
| DRM Content Playback | https://webostv.developer.lge.com/develop/guides/drm-content-playback |
| Referencia webOSTV.js | https://webostv.developer.lge.com/develop/references/webostvjs-webos |

> Para la arquitectura concreta del port de Kawaii Animes (sync, descifrado del catálogo, proxy extractor de embeds y reproductor HLS), consulta [INFORME.md](INFORME.md), sección 6.
