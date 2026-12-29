package defpackage;

import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class fx6 implements fw1, sw1 {
    public at6 I(j7b j7bVar) {
        if (!j7bVar.e()) {
            return new b8a(g0(), m7b.e(j7bVar));
        }
        at6 at6VarG0 = g0();
        if (at6VarG0 != null) {
            return at6VarG0;
        }
        t.o0(12);
        throw null;
    }

    public abstract iq9 P();

    public at6 W() {
        return zs6.b;
    }

    public a06 Z() {
        throw new UnsupportedOperationException();
    }

    public Collection e() {
        List list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        zo3.o0(16);
        throw null;
    }

    public abstract at6 e0();

    public List f0() {
        List list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        tv1.o0(18);
        throw null;
    }

    public at6 g0() {
        return zs6.b;
    }

    public l33 getVisibility() {
        l33 l33Var = m33.e;
        if (l33Var != null) {
            return l33Var;
        }
        tv1.o0(17);
        throw null;
    }

    public at6 h0() {
        k33.h(i33.c(this));
        at6 at6VarG0 = g0();
        if (at6VarG0 != null) {
            return at6VarG0;
        }
        t.o0(17);
        throw null;
    }

    public nv1 i0() {
        return null;
    }

    public boolean isInline() {
        return false;
    }

    public List j() {
        List list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        t.o0(6);
        throw null;
    }

    public jjb j0() {
        return null;
    }

    public boolean k0() {
        return false;
    }

    public boolean l0() {
        return false;
    }

    public boolean m0() {
        return false;
    }

    public zv1 n() {
        return zv1.G;
    }

    public boolean n0() {
        return false;
    }

    public vw6 o() {
        return vw6.E;
    }

    public abstract at6 t(j7b j7bVar);

    public fx6 R() {
        return this;
    }
}
