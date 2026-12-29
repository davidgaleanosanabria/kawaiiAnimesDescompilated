package defpackage;

import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class g3c {
    public static final d3c d = new d3c();
    public static final f3c e = new f3c(0);
    public final HashMap a;
    public final HashMap b;
    public f3c c;

    public g3c(g3c g3cVar) {
        HashMap map = new HashMap();
        this.a = map;
        HashMap map2 = new HashMap();
        this.b = map2;
        map.putAll(g3cVar.a);
        map2.putAll(g3cVar.b);
        this.c = g3cVar.c;
    }

    public final void a(c2c c2cVar, Object obj, x2c x2cVar) {
        d3c d3cVar = (d3c) this.a.get(c2cVar);
        if (d3cVar == null) {
            if (!c2cVar.d || ((y4c) y4c.E.get()).D <= 20) {
                c2cVar.b(obj, x2cVar);
                return;
            } else {
                x2cVar.a(obj, c2cVar.a);
                return;
            }
        }
        switch (d3cVar.a) {
            case 0:
                break;
            default:
                if (c2cVar.d && ((y4c) y4c.E.get()).D > 20) {
                    x2cVar.a(obj, c2cVar.a);
                } else {
                    c2cVar.b(obj, x2cVar);
                }
                break;
        }
    }

    public final void b(c2c c2cVar, Iterator it, x2c x2cVar) {
        f3c f3cVar = (f3c) this.b.get(c2cVar);
        if (f3cVar != null) {
            f3cVar.a(c2cVar, it, x2cVar);
            return;
        }
        f3c f3cVar2 = this.c;
        if (f3cVar2 != null && !this.a.containsKey(c2cVar)) {
            f3cVar2.a(c2cVar, it, x2cVar);
        } else {
            while (it.hasNext()) {
                a(c2cVar, it.next(), x2cVar);
            }
        }
    }

    public /* synthetic */ g3c() {
        this.a = new HashMap();
        this.b = new HashMap();
        this.c = null;
    }
}
