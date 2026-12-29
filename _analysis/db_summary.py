import sqlite3, os, json
for label, path in [
    ('APK assets', r'_analysis\apk\assets\kawaii_animes.db'),
    ('MSI resources', r'_analysis\msi\jadx_composeApp\resources\databases\kawaii.db'),
    ('Instalado', r'app\resources\databases\kawaii.db'),
]:
    if not os.path.exists(path):
        print(label, '(no existe)', path)
        continue
    con = sqlite3.connect(path)
    cur = con.cursor()
    counts = {}
    for t in ['AnimeEntity', 'EpisodeEntity', 'PlayerEntity', 'ServerEntity']:
        try:
            counts[t] = cur.execute(f'select count(*) from {t}').fetchone()[0]
        except Exception as e:
            counts[t] = 'ERR ' + str(e)
    print(f'--- {label}: {path}')
    print('  conteos:', counts)
    try:
        for r in cur.execute('select id, name, substr(embed,1,70) from ServerEntity'):
            print('  server:', r)
    except Exception as e:
        print('  server ERR', e)
    try:
        print('  link prefixes:', cur.execute("select substr(link,1,4), count(*) from PlayerEntity group by 1").fetchall())
    except Exception as e:
        print('  link ERR', e)
    con.close()
