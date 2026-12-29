package defpackage;

import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class f10 implements mz9 {
    public final b9a D;
    public final ThreadLocal E;
    public final rba F;
    public final e10 G;
    public final LinkedHashMap H;

    public f10(b9a b9aVar, wc4 wc4Var, int i) {
        this.D = b9aVar;
        if (!((b9aVar != null) ^ (wc4Var != null))) {
            fi3.j("Failed requirement.");
            throw null;
        }
        this.E = new ThreadLocal();
        this.F = new rba(new t5(this, wc4Var, (byte) 5));
        this.G = new e10(i);
        this.H = new LinkedHashMap();
    }

    public final void b(String[] strArr, yj8 yj8Var) {
        yj8Var.getClass();
        synchronized (this.H) {
            for (String str : strArr) {
                LinkedHashMap linkedHashMap = this.H;
                Object linkedHashSet = linkedHashMap.get(str);
                if (linkedHashSet == null) {
                    linkedHashSet = new LinkedHashSet();
                    linkedHashMap.put(str, linkedHashSet);
                }
                ((Set) linkedHashSet).add(yj8Var);
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.G.evictAll();
        b9a b9aVar = this.D;
        if (b9aVar != null) {
            b9aVar.close();
        } else {
            k().close();
        }
    }

    public final ek8 d(Integer num, String str, vd4 vd4Var) {
        return new ek8(e(num, new t5(this, str, (byte) 6), vd4Var, new o3((byte) 28)));
    }

    public final Object e(Integer num, sd4 sd4Var, vd4 vd4Var, vd4 vd4Var2) {
        e10 e10Var = this.G;
        g10 g10Var = num != null ? (g10) e10Var.remove(num) : null;
        if (g10Var == null) {
            g10Var = (g10) sd4Var.invoke();
        }
        if (vd4Var != null) {
            try {
                vd4Var.invoke(g10Var);
            } catch (Throwable th) {
                if (num != null) {
                    g10 g10Var2 = (g10) e10Var.put(num, g10Var);
                    if (g10Var2 != null) {
                        g10Var2.close();
                    }
                } else {
                    g10Var.close();
                }
                throw th;
            }
        }
        Object objInvoke = vd4Var2.invoke(g10Var);
        if (num == null) {
            g10Var.close();
            return objInvoke;
        }
        g10 g10Var3 = (g10) e10Var.put(num, g10Var);
        if (g10Var3 != null) {
            g10Var3.close();
        }
        return objInvoke;
    }

    public final ek8 i(Integer num, String str, vd4 vd4Var, int i, vd4 vd4Var2) {
        vd4Var.getClass();
        return new ek8(e(num, new b10(str, this, i), vd4Var2, new c10(vd4Var, (byte) 0)));
    }

    public final w8a k() {
        return (w8a) this.F.getValue();
    }

    public final void l(String... strArr) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        synchronized (this.H) {
            for (String str : strArr) {
                Set set = (Set) this.H.get(str);
                if (set != null) {
                    linkedHashSet.addAll(set);
                }
            }
        }
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            ((a84) ((yj8) it.next())).a.u(oab.a);
        }
    }

    public final void m(String[] strArr, yj8 yj8Var) {
        yj8Var.getClass();
        synchronized (this.H) {
            for (String str : strArr) {
                Set set = (Set) this.H.get(str);
                if (set != null) {
                    set.remove(yj8Var);
                }
            }
        }
    }
}
