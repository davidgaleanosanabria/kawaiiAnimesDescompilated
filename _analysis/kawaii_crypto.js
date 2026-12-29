// Módulo de criptografía de catálogo de Kawaii Animes (reconstruido de CompactCatalogCodec.kt / NativeProtection.desktop.kt)
// Clave empaquetada en el cliente de escritorio: XOR de tres arrays (PackagedDesktopCatalogMaterial.secret()).
const crypto = require('node:crypto');

const a = [-73, -45, -120, 115, -8, 62, -100, 120, -60, 109, -92, -11, -41, 103, -81, 53, -50, 49, 85, 126, 92, -46, 38, -45, -120, 40, -90, 79, -91, 118, 6, -102];
const b = [-37, 80, 41, -81, -121, -53, 72, -94, 90, -108, -31, -68, 51, -99, -71, -92, -120, 109, 13, -38, 70, -13, -83, 96, 97, 107, 3, -6, -65, 62, -64, 77];
const c = [-6, 98, 84, -107, 86, -21, 25, -40, 57, -17, -104, -75, -45, -8, 112, 83, 29, -126, 88, -88, -100, -89, -91, -113, 46, -74, 45, 103, -46, -30, 39, -28];
const KEY = Buffer.from(a.map((v, i) => (v ^ b[i] ^ c[i]) & 0xff));
const KEY_ID = 'c2_bd0ac0000a0fdb33f6d738a1';

const b64urlDecode = (s) => Buffer.from(s.replace(/-/g, '+').replace(/_/g, '/'), 'base64');
const hmacRaw = (data) => crypto.createHmac('sha256', KEY).update(data).digest();

// kce1.<keyId>.<kind>.<id>.<field>.<nonce>.<ciphertext+tag>  (AES-256-GCM, AAD = "<kind>:<id>:<field>:v1")
function decryptEnvelope(value) {
  const p = value.split('.');
  if (p.length !== 7 || p[0] !== 'kce1') throw new Error('formato kce1 inesperado');
  const nonce = b64urlDecode(p[5]);
  const ct = b64urlDecode(p[6]);
  const d = crypto.createDecipheriv('aes-256-gcm', KEY, nonce);
  d.setAAD(Buffer.from(`${p[2]}:${p[3]}:${p[4]}:v1`, 'utf8'));
  d.setAuthTag(ct.subarray(ct.length - 16));
  const pt = Buffer.concat([d.update(ct.subarray(0, ct.length - 16)), d.final()]).toString('utf8');
  return { keyId: p[1], kind: p[2], id: Number(p[3]), field: p[4], plain: pt };
}

// kp2:<payload>  (payload = salt[0] + cuerpo mezclado + sal[1] + sal[2] + sal[3]? -> 3 caracteres de sal insertados)
function decodeLink(value) {
  if (!value.startsWith('kp2:')) throw new Error('no es kp2');
  const payload = value.slice(4);
  const size = payload.length - 3;
  const middle = Math.floor(size / 2);
  const salt = payload[0] + payload[middle + 1] + payload[payload.length - 1];
  if (![...salt].every((ch) => /[A-Za-z0-9]/.test(ch) && ch.charCodeAt(0) < 128)) throw new Error('salt inválido');
  const body = payload.substring(1, middle + 1) + payload.substring(middle + 2, payload.length - 1);
  const mixed = [...body];
  const seed = hmacRaw(Buffer.from('kawaii-link-v2:' + salt, 'utf8')).readUInt32BE(0);
  const swaps = new Array(size).fill(0);
  let state = seed === 0 ? 2654435769 : seed;
  for (let i = size - 1; i > 0; --i) {
    state = (state ^ (state << 13)) >>> 0;
    state = (state ^ (state >>> 17)) >>> 0;
    state = (state ^ (state << 5)) >>> 0;
    swaps[i] = state % (i + 1);
  }
  for (let i = 1; i < size; ++i) {
    const t = mixed[i]; mixed[i] = mixed[swaps[i]]; mixed[swaps[i]] = t;
  }
  if (size === 0) return '';
  const rotation = seed % size;
  const woven = [...mixed.slice(size - rotation), ...mixed.slice(0, size - rotation)];
  const reversed = new Array(size);
  let left = 0, right = size - 1;
  woven.forEach((ch, idx) => {
    if ((idx + seed) % 2 === 0) reversed[left++] = ch; else reversed[right--] = ch;
  });
  return reversed.reverse().join('');
}

module.exports = { KEY, KEY_ID, decryptEnvelope, decodeLink, hmacRaw, b64urlDecode };
