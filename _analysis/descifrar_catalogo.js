// Descifra el catálogo local SQLite (ServerEntity.embed y PlayerEntity.link) de Kawaii Animes
// Uso: node _analysis/descifrar_catalogo.js <ruta.db> [nº de enlaces de ejemplo]
const { DatabaseSync } = require('node:sqlite');
const { KEY, decryptEnvelope, decodeLink } = require('./kawaii_crypto');

const dbPath = process.argv[2] || '_analysis/apk/assets/kawaii_animes.db';
const sampleN = Number(process.argv[3] || 6);

const db = new DatabaseSync(dbPath, { readOnly: true });
console.log('KEY (hex):', KEY.toString('hex'));
console.log('\n=== SERVER ENTITIES (descifradas) ===');
const servers = new Map();
for (const s of db.prepare('SELECT * FROM ServerEntity ORDER BY id').all()) {
  let r;
  try { r = decryptEnvelope(s.embed); } catch (e) { r = { plain: 'ERROR ' + e.message }; }
  servers.set(s.id, r.plain);
  console.log(`id=${s.id} name=${s.name} pos=${s.position} st=${s.status} -> ${JSON.stringify(r.plain)}`);
}

console.log('\n=== EJEMPLOS DE PLAYER LINKS ===');
const rows = db.prepare('SELECT p.id, p.link, p.language, p.server_id, p.episode_id, e.anime_id, e.number FROM PlayerEntity p JOIN EpisodeEntity e ON e.id = p.episode_id ORDER BY p.id LIMIT ?').all(sampleN * 4);
for (const r of rows) {
  let decoded;
  try { decoded = decodeLink(r.link); } catch (e) { decoded = 'ERROR ' + e.message; }
  console.log(`player=${r.id} anime=${r.anime_id} ep=${r.number} lang=${r.language} server=${r.server_id} link=${r.link} -> id=${decoded} -> ${servers.get(r.server_id)}e/${decoded}`);
}

console.log('\n=== VALIDACIÓN MASIVA ===');
let ok = 0, bad = 0, empty = 0; const sizes = new Map();
for (const r of db.prepare('SELECT link FROM PlayerEntity').iterate()) {
  try { const d = decodeLink(r.link); ok++; if (!d) empty++; sizes.set(d.length, (sizes.get(d.length) || 0) + 1); } catch { bad++; }
}
console.log('ok=', ok, 'bad=', bad, 'vacíos=', empty, 'longitudes=', [...sizes.entries()].sort((a, b) => a[0] - b[0]));
db.close();
