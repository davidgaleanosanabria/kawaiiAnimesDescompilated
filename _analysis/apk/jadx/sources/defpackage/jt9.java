package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class jt9 implements ue2, Iterable, mm5 {
    public int E;
    public int G;
    public int H;
    public boolean J;
    public int K;
    public HashMap M;
    public x17 N;
    public int[] D = new int[0];
    public Object[] F = new Object[0];
    public final Object I = new Object();
    public ArrayList L = new ArrayList();

    public static final void j(mt9 mt9Var, int i) {
        while (mt9Var.v >= 0 && mt9Var.u <= i) {
            mt9Var.O();
            mt9Var.k();
        }
    }

    public final int e(sf4 sf4Var) {
        if (this.J) {
            ee2.a("Use active SlotWriter to determine anchor location instead");
        }
        if (!sf4Var.a()) {
            w48.a("Anchor refers to a group that was removed");
        }
        return sf4Var.a;
    }

    public final void f() {
        this.M = new HashMap();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final z27 h(ei0 ei0Var, o27 o27Var) {
        Object[] objArr = o27Var.a;
        int i = o27Var.b;
        Object[] objArr2 = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        boolean z = false;
        for (int i6 = 0; i6 < i; i6++) {
            if (!q(i6c.f(((fz6) objArr[i6]).e))) {
                o27 o27Var2 = new o27();
                Object[] objArr3 = o27Var.a;
                int i7 = o27Var.b;
                for (int i8 = i2; i8 < i7; i8++) {
                    Object obj = objArr3[i8];
                    if (q(i6c.f(((fz6) obj).e))) {
                        o27Var2.b(obj);
                    }
                }
                o27Var = o27Var2;
                break;
            }
        }
        jm9 jm9Var = new jm9((Object) this, (byte) 4);
        int i9 = 1;
        int i10 = 1;
        boolean z2 = true;
        if (o27Var.b > 1) {
            Comparable comparable = (Comparable) jm9Var.invoke(o27Var.h(i4));
            int i11 = o27Var.b;
            int i12 = i10;
            while (i12 < i11) {
                Comparable comparable2 = (Comparable) jm9Var.invoke(o27Var.h(i12));
                if (comparable.compareTo(comparable2) > 0) {
                    o27 o27Var3 = new o27(o27Var.b);
                    Object[] objArr4 = o27Var.a;
                    int i13 = o27Var.b;
                    for (int i14 = i3; i14 < i13; i14++) {
                        o27Var3.b(objArr4[i14]);
                    }
                    m27 m27Var = o27Var3.c;
                    if (m27Var == null) {
                        m27Var = new m27(o27Var3, objArr2 == true ? 1 : 0);
                        o27Var3.c = m27Var;
                    }
                    if (((o27) m27Var.E).b > i9) {
                        i02.c0(new d90(jm9Var, (byte) 10), m27Var);
                    }
                    o27Var = o27Var3;
                    break;
                }
                i12++;
                comparable = comparable2;
            }
        }
        if (o27Var.j()) {
            z27 z27Var = x59.b;
            z27Var.getClass();
            return z27Var;
        }
        long[] jArr = x59.a;
        z27 z27Var2 = new z27();
        mt9 mt9VarN = n();
        try {
            Object[] objArr5 = o27Var.a;
            int i15 = o27Var.b;
            for (int i16 = i5; i16 < i15; i16++) {
                fz6 fz6Var = (fz6) objArr5[i16];
                int iC = mt9VarN.c(i6c.f(fz6Var.e));
                int iG = mt9VarN.G(mt9VarN.b, iC);
                j(mt9VarN, iG);
                j(mt9VarN, iG);
                while (true) {
                    int i17 = mt9VarN.t;
                    if (i17 == iG) {
                        break;
                    }
                    if (i17 == mt9VarN.u) {
                        ee2.a("Unexpected slot table structure");
                        break;
                    }
                    if (iG < mt9VarN.u(i17) + i17) {
                        mt9VarN.R();
                    } else {
                        mt9VarN.N();
                    }
                }
                mt9VarN.R();
                mt9VarN.a(iC - mt9VarN.t);
                z27Var2.m(fz6Var, ee2.c(fz6Var.c, fz6Var, mt9VarN, ei0Var));
            }
            j(mt9VarN, Integer.MAX_VALUE);
            return z27Var2;
        } finally {
            mt9VarN.f(z);
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new bm4(this, 0, this.E);
    }

    public final it9 l() {
        if (this.J) {
            fi3.n("Cannot read while a writer is pending");
            return null;
        }
        this.H++;
        return new it9(this);
    }

    public final mt9 n() {
        if (this.J) {
            ee2.a("Cannot start a writer when another writer is pending");
        }
        if (this.H > 0) {
            ee2.a("Cannot start a writer when a reader is pending");
        }
        this.J = true;
        this.K++;
        return new mt9(this);
    }

    public final boolean q(sf4 sf4Var) {
        int iC;
        return sf4Var.a() && (iC = lt9.c(this.L, sf4Var.a, this.E)) >= 0 && vc5.c(this.L.get(iC), sf4Var);
    }

    public final ag4 s(int i) {
        int i2;
        ArrayList arrayList;
        int iC;
        HashMap map = this.M;
        if (map != null) {
            if (this.J) {
                ee2.a("use active SlotWriter to crate an anchor for location instead");
            }
            sf4 sf4Var = (i < 0 || i >= (i2 = this.E) || (iC = lt9.c((arrayList = this.L), i, i2)) < 0) ? null : (sf4) arrayList.get(iC);
            if (sf4Var != null) {
                return (ag4) map.get(sf4Var);
            }
        }
        return null;
    }
}
