package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class yd9 {
    public final yw6 a;
    public final boolean b;
    public final hz5 c;
    public final td9 d;
    public yd9 e;
    public final int f;

    public yd9(yw6 yw6Var, boolean z, hz5 hz5Var, td9 td9Var) {
        this.a = yw6Var;
        this.b = z;
        this.c = hz5Var;
        this.d = td9Var;
        this.f = hz5Var.E;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [yw6] */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12, types: [yw6] */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [m37] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [m37] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v7 */
    public final qo8 a(hc7 hc7Var) {
        ?? F;
        yd9 yd9VarL = l();
        if (yd9VarL == null) {
            return qo8.e;
        }
        yw6 yw6Var = (yw6) yd9VarL.c.k0.g;
        if ((yw6Var.G & 8) == 0) {
            F = 0;
            break;
        }
        loop0: while (true) {
            if (yw6Var != null) {
                if ((yw6Var.F & 8) != 0) {
                    F = yw6Var;
                    ?? m37Var = 0;
                    while (F != 0) {
                        if (F instanceof wd9) {
                            if (((wd9) F).l()) {
                                break loop0;
                            }
                        } else if ((F.F & 8) != 0 && (F instanceof oz2)) {
                            yw6 yw6Var2 = ((oz2) F).S;
                            int i = 0;
                            F = F;
                            m37Var = m37Var;
                            while (yw6Var2 != null) {
                                if ((yw6Var2.F & 8) != 0) {
                                    i++;
                                    m37Var = m37Var;
                                    if (i == 1) {
                                        F = yw6Var2;
                                    } else {
                                        if (m37Var == 0) {
                                            m37Var = new m37(0, new yw6[16]);
                                        }
                                        if (F != 0) {
                                            m37Var.b(F);
                                            F = 0;
                                        }
                                        m37Var.b(yw6Var2);
                                    }
                                }
                                yw6Var2 = yw6Var2.I;
                                F = F;
                                m37Var = m37Var;
                            }
                            if (i != 1) {
                            }
                        }
                        F = sm2.F(m37Var);
                    }
                }
                if ((yw6Var.G & 8) != 0) {
                    yw6Var = yw6Var.I;
                }
            }
            F = 0;
            break;
        }
        wd9 wd9Var = (wd9) F;
        hc7 hc7VarM = wd9Var != null ? sm2.M(wd9Var, 8) : null;
        return hc7VarM == null ? yd9VarL.a(hc7Var) : hc7VarM.S(hc7Var, true);
    }

    public final yd9 b(ez8 ez8Var, vd4 vd4Var) {
        td9 td9Var = new td9();
        td9Var.F = false;
        td9Var.G = false;
        vd4Var.invoke(td9Var);
        yd9 yd9Var = new yd9(new xd9(vd4Var), false, new hz5(this.f + (ez8Var != null ? 1000000000 : 2000000000), true), td9Var);
        yd9Var.e = this;
        return yd9Var;
    }

    public final void c(hz5 hz5Var, ArrayList arrayList) {
        m37 m37VarA = hz5Var.A();
        Object[] objArr = m37VarA.D;
        int i = m37VarA.F;
        for (int i2 = 0; i2 < i; i2++) {
            hz5 hz5Var2 = (hz5) objArr[i2];
            if (hz5Var2.J() && !hz5Var2.v0) {
                if (hz5Var2.k0.g(8)) {
                    arrayList.add(pe0.c(hz5Var2, this.b));
                } else {
                    c(hz5Var2, arrayList);
                }
            }
        }
    }

    public final hc7 d() {
        if (!n()) {
            wd9 wd9VarF = f();
            return wd9VarF != null ? sm2.M(wd9VarF, 8) : (u75) this.c.k0.d;
        }
        yd9 yd9VarL = l();
        if (yd9VarL != null) {
            return yd9VarL.d();
        }
        return null;
    }

    public final void e(ArrayList arrayList, ArrayList arrayList2) {
        q(arrayList, false);
        int size = arrayList.size();
        for (int size2 = arrayList.size(); size2 < size; size2++) {
            yd9 yd9Var = (yd9) arrayList.get(size2);
            if (yd9Var.o()) {
                arrayList2.add(yd9Var);
            } else if (!yd9Var.d.G) {
                yd9Var.e(arrayList, arrayList2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11, types: [yw6] */
    /* JADX WARN: Type inference failed for: r0v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v29 */
    /* JADX WARN: Type inference failed for: r0v30 */
    /* JADX WARN: Type inference failed for: r0v31 */
    /* JADX WARN: Type inference failed for: r0v32 */
    /* JADX WARN: Type inference failed for: r0v33 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9, types: [yw6] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v3, types: [m37] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [m37] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v7 */
    public final wd9 f() {
        ?? F;
        boolean z;
        boolean z2 = this.d.F;
        ?? r4 = 0;
        r4 = 0;
        r4 = 0;
        r4 = 0;
        hz5 hz5Var = this.c;
        if (!z2) {
            yw6 yw6Var = (yw6) hz5Var.k0.g;
            if ((yw6Var.G & 8) != 0) {
                loop3: while (yw6Var != null) {
                    if ((yw6Var.F & 8) != 0) {
                        F = yw6Var;
                        ?? m37Var = 0;
                        while (true) {
                            if (F != 0) {
                                if (F instanceof wd9) {
                                    if (((wd9) F).l()) {
                                        r4 = F;
                                    }
                                } else if ((F.F & 8) != 0 && (F instanceof oz2)) {
                                    yw6 yw6Var2 = ((oz2) F).S;
                                    int i = 0;
                                    F = F;
                                    m37Var = m37Var;
                                    while (yw6Var2 != null) {
                                        if ((yw6Var2.F & 8) != 0) {
                                            i++;
                                            m37Var = m37Var;
                                            if (i == 1) {
                                                F = yw6Var2;
                                            } else {
                                                if (m37Var == 0) {
                                                    m37Var = new m37(0, new yw6[16]);
                                                }
                                                if (F != 0) {
                                                    m37Var.b(F);
                                                    F = 0;
                                                }
                                                m37Var.b(yw6Var2);
                                            }
                                        }
                                        yw6Var2 = yw6Var2.I;
                                        F = F;
                                        m37Var = m37Var;
                                    }
                                    if (i != 1) {
                                    }
                                }
                                F = sm2.F(m37Var);
                            }
                        }
                    }
                    if ((yw6Var.G & 8) == 0) {
                        break;
                    }
                    yw6Var = yw6Var.I;
                }
            }
        } else {
            yw6 yw6Var3 = (yw6) hz5Var.k0.g;
            if ((yw6Var3.G & 8) != 0) {
                F = 0;
                while (yw6Var3 != null) {
                    if ((yw6Var3.F & 8) != 0) {
                        yw6 yw6VarF = yw6Var3;
                        m37 m37Var2 = null;
                        while (yw6VarF != null) {
                            if (yw6VarF instanceof wd9) {
                                wd9 wd9Var = (wd9) yw6VarF;
                                ?? r0 = F;
                                if (wd9Var.l()) {
                                    r0 = F;
                                    if (wd9Var.U0()) {
                                        return wd9Var;
                                    }
                                    if (F == 0) {
                                        r0 = wd9Var;
                                    }
                                }
                                z = false;
                                F = r0;
                            } else {
                                z = true;
                                F = F;
                            }
                            if (z && (yw6VarF.F & 8) != 0 && (yw6VarF instanceof oz2)) {
                                int i2 = 0;
                                for (yw6 yw6Var4 = ((oz2) yw6VarF).S; yw6Var4 != null; yw6Var4 = yw6Var4.I) {
                                    if ((yw6Var4.F & 8) != 0) {
                                        i2++;
                                        if (i2 == 1) {
                                            yw6VarF = yw6Var4;
                                        } else {
                                            if (m37Var2 == null) {
                                                m37Var2 = new m37(0, new yw6[16]);
                                            }
                                            if (yw6VarF != null) {
                                                m37Var2.b(yw6VarF);
                                                yw6VarF = null;
                                            }
                                            m37Var2.b(yw6Var4);
                                        }
                                    }
                                }
                                if (i2 != 1) {
                                }
                            }
                            yw6VarF = sm2.F(m37Var2);
                        }
                    }
                    if ((yw6Var3.G & 8) == 0) {
                        break;
                    }
                    yw6Var3 = yw6Var3.I;
                    F = F;
                }
                r4 = F;
            }
        }
        return (wd9) r4;
    }

    public final qo8 g() {
        hc7 hc7VarD = d();
        if (hc7VarD != null) {
            if (!hc7VarD.l1().Q) {
                hc7VarD = null;
            }
            if (hc7VarD != null) {
                return kp7.n(hc7VarD).S(hc7VarD, true);
            }
        }
        return qo8.e;
    }

    public final qo8 h() {
        hc7 hc7VarD = d();
        if (hc7VarD != null) {
            if (!hc7VarD.l1().Q) {
                hc7VarD = null;
            }
            if (hc7VarD != null) {
                return kp7.d(hc7VarD, true);
            }
        }
        return qo8.e;
    }

    public final List i(boolean z, boolean z2) {
        if (!z && this.d.G) {
            return im3.D;
        }
        ArrayList arrayList = new ArrayList();
        if (!o()) {
            return q(arrayList, z2);
        }
        ArrayList arrayList2 = new ArrayList();
        e(arrayList, arrayList2);
        return arrayList2;
    }

    public final td9 k() {
        boolean zO = o();
        td9 td9Var = this.d;
        if (!zO) {
            return td9Var;
        }
        td9 td9Var2 = new td9();
        td9Var2.F = td9Var.F;
        td9Var2.G = td9Var.G;
        td9Var2.D.j(td9Var.D);
        p(new ArrayList(), td9Var2);
        return td9Var2;
    }

    public final yd9 l() {
        hz5 hz5VarV;
        yd9 yd9Var = this.e;
        if (yd9Var != null) {
            return yd9Var;
        }
        hz5 hz5Var = this.c;
        boolean z = this.b;
        if (!z) {
            hz5VarV = null;
            break;
        }
        hz5VarV = hz5Var.v();
        while (true) {
            if (hz5VarV == null) {
                hz5VarV = null;
                break;
            }
            td9 td9VarX = hz5VarV.x();
            if (td9VarX != null && td9VarX.F) {
                break;
            }
            hz5VarV = hz5VarV.v();
        }
        if (hz5VarV == null) {
            for (hz5 hz5VarV2 = hz5Var.v(); hz5VarV2 != null; hz5VarV2 = hz5VarV2.v()) {
                if (hz5VarV2.k0.g(8)) {
                    hz5VarV = hz5VarV2;
                }
            }
            hz5VarV = null;
        }
        if (hz5VarV == null) {
            return null;
        }
        return pe0.c(hz5VarV, z);
    }

    public final qo8 m() {
        jz2 jz2VarF = f();
        if (jz2VarF == null) {
            return ((u75) this.c.k0.d).I1();
        }
        yw6 yw6Var = ((yw6) jz2VarF).D;
        Object objG = this.d.D.g(sd9.b);
        if (objG == null) {
            objG = null;
        }
        return po2.t(yw6Var, objG != null, true);
    }

    public final boolean n() {
        return this.e != null;
    }

    public final boolean o() {
        return this.b && this.d.F;
    }

    public final void p(ArrayList arrayList, td9 td9Var) {
        if (this.d.G) {
            return;
        }
        q(arrayList, false);
        int size = arrayList.size();
        for (int size2 = arrayList.size(); size2 < size; size2++) {
            yd9 yd9Var = (yd9) arrayList.get(size2);
            if (!yd9Var.o()) {
                td9Var.h(yd9Var.d);
                yd9Var.p(arrayList, td9Var);
            }
        }
    }

    public final List q(ArrayList arrayList, boolean z) {
        if (n()) {
            return im3.D;
        }
        c(this.c, arrayList);
        if (z) {
            td9 td9Var = this.d;
            z27 z27Var = td9Var.D;
            Object objG = z27Var.g(ce9.A);
            if (objG == null) {
                objG = null;
            }
            ez8 ez8Var = (ez8) objG;
            byte b = 25;
            if (ez8Var != null && td9Var.F && !arrayList.isEmpty()) {
                arrayList.add(b(ez8Var, new dc7(ez8Var, b)));
            }
            ee9 ee9Var = ce9.a;
            if (z27Var.c(ee9Var) && !arrayList.isEmpty() && td9Var.F) {
                Object objG2 = z27Var.g(ee9Var);
                if (objG2 == null) {
                    objG2 = null;
                }
                List list = (List) objG2;
                String str = list != null ? (String) e02.u0(list) : null;
                if (str != null) {
                    arrayList.add(0, b(null, new af(str, b)));
                }
            }
        }
        return arrayList;
    }
}
