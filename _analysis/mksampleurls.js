// Genera URLs reproducibles para un anime/episodio concreto desde kawaii.db (MSI)
const path = require('node:path');
const { DatabaseSync } = require('node:sqlite');
const { execFileSync } = require('node:child_process');

const dbPath = process.argv[2] || '_analysis/msi/jadx_composeApp/resources/databases/kawaii.db';
const db = new DatabaseSync(dbPath, { readOnly: true });

// Reutilizamos las funciones exportándolas desde un módulo aparte sería ideal; aquí duplicamos lo mínimo.
const crypto = require('node:crypto');
const a = [-73, -45, -120, 115, -8, 62, -100, 120, -60, 109, -92, -11, -41, 103, -81, 53, -50, 49, 85, 126, 92, -46, 38, -45, -120, 40, -90, 79, -91, 118, 6, -102];
const b = [-37, 80, 41, -81, -121, -53, 72, -94, 90, -108, -31, -68, 51, -99, -71, -92, -120, 109, 13, -38, 70, -13, -83, 96, 97, 107, 3, -6, -65, 62, -64, 77];
const c = [-6, 98, 84, -107, 86, -21, 25, -40, 57, -17, -104, -75, -45, -8, 112, 83, 29, -126, 88, -88, -100, -89, -91, -113, 46, -74, 45, 103, -46, -30, 39, -28];
const KEY = Buffer.from(a.map((v, i) => (v ^ b[i] ^ c[i]) & 0xff));
const b64url = (s) => Buffer.from(s.replace(/-/g, '+').replace(/_/g, '/'), 'base64');

function decryptEmbed(value) {
  const p = value.split('.');
  const nonce = b64url(p[5]);
  const ct = b64url(p[6]);
  const d = crypto.createDecipheriv('aes-256-gcm', KEY, nonce);
  d.setAAD(Buffer.from(`server:${p[3]}:embed:v1`, 'utf8'));
  d.setAuthTag(ct.subarray(ct.length - 16));
  return Buffer.concat([d.update(ct.subarray(0, ct.length - 16)), d.final()]).toString('utf8');
}
const hmac = (data) => crypto.createHmac('sha256', KEY).update(data).digest();
function decodeLink(value) {
  const payload = value.slice(4);
  const size = payload.length - 3;
  const middle = Math.floor(size / 2);
  const salt = payload[0] + payload[middle + 1] + payload[payload.length - 1];
  const body = payload.substring(1, middle + 1) + payload.substring(middle + 2, payload.length - 1);
  const mixed = [...body];
  const mac = hmac(Buffer.from('kawaii-link-v2:' + salt, 'utf8'));
  const seed = mac.readUInt32BE(0);
  const swaps = new Array(size).fill(0);
  let state = seed === 0 ? 2654435769 : seed;
  for (let i = size - 1; i > 0; --i) {
    state = (state ^ (state << 13)) & 0xffffffff;
    state = (state ^ (state >>> 17)) & 0xffffffff;
    state = (state ^ (state << 5)) & 0xffffffff;
    swaps[i] = state % (i + 1);
  }
  for (let i = 1; i < size; ++i) { const t = mixed[i]; mixed[i] = mixed[swaps[i]]; mixed[swaps[i]] = t; }
  if (size === 0) return '';
  const rotation = seed % size;
  const woven = [...mixed.slice(size - rotation), ...mixed.slice(0, size - rotation)];
  const reversed = new Array(size);
  let left = 0, right = size - 1;
  woven.forEach((ch, idx) => { if ((idx + seed) % 2 === 0) reversed[left++] = ch; else reversed[right--] = ch; });
  return reversed.reverse().join('');
}

const servers = new Map();
for (const s of db.prepare('SELECT * FROM ServerEntity').all()) {
  servers.set(s.id, { name: s.name, prefix: decryptEmbed(s.embed) });
}
console.log('Servers:', [...servers.entries()].map(([id, s]) => `${id}=${s.name} ${s.prefix}`).join(' | '));

const targetAnime = Number(process.argv[3] || 2179);
const targetEp = Number(process.argv[4] || 47);
const rows = db.prepare(`
  SELECT p.id, p.link, p.language, p.server_id, p.episode_id, e.anime_id, e.number, a.name
  FROM PlayerEntity p JOIN EpisodeEntity e ON e.id = p.episode_id JOIN AnimeEntity a ON a.id = e.anime_id
  WHERE e.anime_id = ? AND e.number = ? ORDER BY p.server_id, p.language
`).all(targetAnime, targetEp);
for (const r of rows) {
  const id = decodeLink(r.link);
  const s = servers.get(r.server_id);
  console.log(`server=${s.name}(${r.server_id}) lang=${r.language} anime=${r.name} ep=${r.number} id=${id} -> ${s.prefix}e/${id}`);
}

// Distribución de servidores por anime (cuántos players por servidor)
console.log('\nPlayers por servidor:', db.prepare('SELECT server_id, COUNT(*) c FROM PlayerEntity GROUP BY server_id').all().map(x => `${x.server_id}:${x.c}`).join(', '));
// Ver un anime que use server 1 y 4
console.log('Servidor 4:', db.prepare('SELECT p.id, p.link, p.server_id, p.language, e.anime_id, e.number FROM PlayerEntity p JOIN EpisodeEntity e ON e.id=p.episode_id WHERE p.server_id=4').all());
console.log('Servidor 1 ejemplo:', db.prepare('SELECT p.id, p.link, p.server_id, p.language, e.anime_id, e.number FROM PlayerEntity p JOIN EpisodeEntity e ON e.id=p.episode_id WHERE p.server_id=1 LIMIT 3').all().map(r => ({ ...r, id: decodeLink(r.link), url: servers.get(r.server_id).prefix + 'e/' + decodeLink(r.link) })));
db.close();
