package defpackage;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NavigableMap;
import java.util.Set;
import java.util.SortedMap;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class w07 extends v2 implements Serializable {
    public final transient Map G;
    public transient int H;
    public transient v07 I;

    public w07(Map map) {
        i6c.p(map.isEmpty());
        this.G = map;
    }

    @Override // defpackage.v2
    public final Map b() {
        Map map = this.G;
        if (map instanceof NavigableMap) {
            return new h2(this, (NavigableMap) map);
        }
        return map instanceof SortedMap ? new k2(this, (SortedMap) map) : new f2(this, map);
    }

    @Override // defpackage.v2
    public final Set c() {
        Map map = this.G;
        if (map instanceof NavigableMap) {
            return new i2(this, (NavigableMap) map);
        }
        return map instanceof SortedMap ? new l2(this, (SortedMap) map) : new g2(this, map);
    }

    public final void d() {
        Map map = this.G;
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            ((Collection) it.next()).clear();
        }
        map.clear();
        this.H = 0;
    }

    public final Collection e() {
        return (List) this.I.get();
    }
}
