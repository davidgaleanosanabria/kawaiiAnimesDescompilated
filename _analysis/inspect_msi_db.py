import sqlite3, hashlib
print('sha256(catalog-staging-2026-09:portable-v2)=', hashlib.sha256(b'catalog-staging-2026-09:portable-v2').hexdigest())
path = r'_analysis\msi\jadx_composeApp\resources\databases\kawaii.db'
con = sqlite3.connect(path)
cur = con.cursor()
print('--- ServerEntity')
for r in cur.execute('select * from ServerEntity'):
    print(r)
print('--- PlayerEntity sample')
for r in cur.execute('select * from PlayerEntity limit 5'):
    print(r)
print('--- link prefixes', cur.execute("select substr(link,1,10), count(*) from PlayerEntity group by 1").fetchall()[:10])
print('--- link length dist', cur.execute("select length(link), count(*) from PlayerEntity group by 1").fetchall()[:10])
