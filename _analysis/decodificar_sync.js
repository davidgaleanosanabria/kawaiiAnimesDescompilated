// Descifra la respuesta fresca de POST /api/sync (con cabeceras X-Kawaii-Catalog-Format/Platform)
const fs = require('node:fs');
const { decryptEnvelope, decodeLink } = require('./kawaii_crypto');

const src = process.argv[2] || '_analysis/sync_body2.txt';
const data = JSON.parse(fs.readFileSync(src, 'utf8'));

console.log('hm=', data.hm, 'cursor=', data.c);
console.log('servidores (descifrados):');
const servers = {};
for (const s of data.s) {
  let r;
  try { r = decryptEnvelope(s.em); } catch (e) { r = { error: e.message }; }
  servers[s.id] = { name: s.n, prefix: r.plain, keyId: r.keyId, raw: s.em };
  console.log(`  id=${s.id} name=${s.n} pos=${s.po} st=${s.st} -> ${JSON.stringify(r.plain || r.error)} (keyId=${r.keyId})`);
}
console.log('\nprimeros players:');
for (const p of data.p.slice(0, 12)) {
  const srv = servers[p.sid];
  let out;
  try { out = p.lk.startsWith('kp2:') ? decodeLink(p.lk) : decryptEnvelope(p.lk).plain; } catch (e) { out = 'ERR ' + e.message; }
  console.log(`  id=${p.id} sid=${p.sid}(${srv ? srv.name : '?'}) eid=${p.eid} lg=${p.lg} lk=${p.lk} -> "${out}" -> ${srv ? srv.prefix + 'e/' + out : '?'}`);
}
console.log('\nresumen:', Object.fromEntries(Object.entries(data).map(([k, v]) => [k, Array.isArray(v) ? v.length : typeof v])));
fs.writeFileSync('_analysis/sync_servers_decoded.json', JSON.stringify(servers, null, 2));
const primeros = data.p.slice(0, 8).map((p) => ({ ...p, idDecodificado: p.lk.startsWith('kp2:') ? decodeLink(p.lk) : null }));
for (const x of primeros) x.url = servers[x.sid] ? servers[x.sid].prefix + 'e/' + x.idDecodificado : null;
fs.writeFileSync('_analysis/sync_players_sample.json', JSON.stringify(primeros, null, 2));

// Validación masiva de todos los enlaces del sync
let ok = 0, bad = 0; const lens = {};
for (const p of data.p) {
  try { const d = decodeLink(p.lk); ok++; lens[d.length] = (lens[d.length] || 0) + 1; } catch { bad++; }
}
console.log('validación links sync: ok=', ok, 'bad=', bad, 'longitudes=', lens);
