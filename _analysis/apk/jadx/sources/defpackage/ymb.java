package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ymb {
    public final zmb a = new zmb();

    public final void a(String str, AutoCloseable autoCloseable) {
        AutoCloseable autoCloseable2;
        zmb zmbVar = this.a;
        if (zmbVar.d) {
            zmb.a(autoCloseable);
            return;
        }
        synchronized (zmbVar.a) {
            autoCloseable2 = (AutoCloseable) zmbVar.b.put(str, autoCloseable);
        }
        zmb.a(autoCloseable2);
    }

    public final void b() {
        zmb zmbVar = this.a;
        if (!zmbVar.d) {
            zmbVar.d = true;
            synchronized (zmbVar.a) {
                Iterator it = zmbVar.b.values().iterator();
                while (it.hasNext()) {
                    zmb.a((AutoCloseable) it.next());
                }
                Iterator it2 = zmbVar.c.iterator();
                while (it2.hasNext()) {
                    zmb.a((AutoCloseable) it2.next());
                }
                zmbVar.c.clear();
            }
        }
        d();
    }

    public final AutoCloseable c(String str) {
        AutoCloseable autoCloseable;
        zmb zmbVar = this.a;
        synchronized (zmbVar.a) {
            autoCloseable = (AutoCloseable) zmbVar.b.get(str);
        }
        return autoCloseable;
    }

    public void d() {
    }
}
