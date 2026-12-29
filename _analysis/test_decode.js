const crypto = require('node:crypto');
const a = [-73,-45,-120,115,-8,62,-100,120,-60,109,-92,-11,-41,103,-81,53,-50,49,85,126,92,-46,38,-45,-120,40,-90,79,-91,118,6,-102];
const b = [-37,80,41,-81,-121,-53,72,-94,90,-108,-31,-68,51,-99,-71,-92,-120,109,13,-38,70,-13,-83,96,97,107,3,-6,-65,62,-64,77];
const c = [-6,98,84,-107,86,-21,25,-40,57,-17,-104,-75,-45,-8,112,83,29,-126,88,-88,-100,-89,-91,-113,46,-74,45,103,-46,-30,39,-28];
const KEY = Buffer.from(a.map((v, i) => (v ^ b[i] ^ c[i]) & 0xff));
console.log('KEY', KEY.toString('hex'));
function decodeLink(value, debug) {
  const payload = value.slice(4);
  const size = payload.length - 3;
  const middle = Math.floor(size / 2);
  const salt = payload[0] + payload[middle + 1] + payload[payload.length - 1];
  const body = payload.substring(1, middle + 1) + payload.substring(middle + 2, payload.length - 1);
  const mixed = [...body];
  const mac = crypto.createHmac('sha256', KEY).update('kawaii-link-v2:' + salt, 'utf8').digest();
  const seed = mac.readUInt32BE(0);
  const swaps = new Array(size).fill(0);
  let state = seed === 0 ? 2654435769 : seed;
  for (let i = size - 1; i > 0; --i) {
    state = (state ^ (state << 13)) & 0xffffffff;
    state = (state ^ (state >>> 17)) & 0xffffffff;
    state = (state ^ (state << 5)) & 0xffffffff;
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
  if (debug) console.log({ payload, size, middle, salt, body, seed, rotation, woven: woven.join(''), reversed: reversed.slice(), left, right });
  return reversed.reverse().join('');
}
for (const l of ['kp2:9uoraffQjuvaotH', 'kp2:MumrmbqLsq8mkuj', 'kp2:Pc6lyhuopcaykpu', 'kp2:Reesvoxne9tiwfC']) {
  console.log(l, JSON.stringify(decodeLink(l, true)));
}
