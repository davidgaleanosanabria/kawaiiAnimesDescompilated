package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class q94 {
    public static final q94 b = new q94();
    public static final q94 c = new q94();
    public static final q94 d = new q94();
    public final m37 a = new m37(0, new s94[16]);

    public static boolean a(q94 q94Var) {
        q94Var.getClass();
        if (q94Var == b) {
            fi3.n("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n");
            return false;
        }
        if (q94Var == c) {
            fi3.n("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n");
            return false;
        }
        m37 m37Var = q94Var.a;
        int i = m37Var.F;
        if (i == 0) {
            System.out.getClass();
            return false;
        }
        Object[] objArr = m37Var.D;
        boolean z = false;
        for (int i2 = 0; i2 < i; i2++) {
            jz2 jz2Var = (s94) objArr[i2];
            if (!((yw6) jz2Var).D.Q) {
                m75.c("visitChildren called on an unattached node");
            }
            m37 m37Var2 = new m37(0, new yw6[16]);
            yw6 yw6Var = ((yw6) jz2Var).D;
            yw6 yw6Var2 = yw6Var.I;
            if (yw6Var2 == null) {
                sm2.e(m37Var2, yw6Var);
            } else {
                m37Var2.b(yw6Var2);
            }
            while (true) {
                int i3 = m37Var2.F;
                if (i3 == 0) {
                    break;
                }
                yw6 yw6VarF = (yw6) m37Var2.m(i3 - 1);
                if ((yw6VarF.G & 1024) == 0) {
                    sm2.e(m37Var2, yw6VarF);
                } else {
                    while (yw6VarF != null) {
                        if ((yw6VarF.F & 1024) != 0) {
                            m37 m37Var3 = null;
                            while (yw6VarF != null) {
                                if (yw6VarF instanceof ea4) {
                                    if (((ea4) yw6VarF).u1(7)) {
                                        z = true;
                                        break;
                                    }
                                } else if ((yw6VarF.F & 1024) != 0 && (yw6VarF instanceof oz2)) {
                                    int i4 = 0;
                                    for (yw6 yw6Var3 = ((oz2) yw6VarF).S; yw6Var3 != null; yw6Var3 = yw6Var3.I) {
                                        if ((yw6Var3.F & 1024) != 0) {
                                            i4++;
                                            if (i4 == 1) {
                                                yw6VarF = yw6Var3;
                                            } else {
                                                if (m37Var3 == null) {
                                                    m37Var3 = new m37(0, new yw6[16]);
                                                }
                                                if (yw6VarF != null) {
                                                    m37Var3.b(yw6VarF);
                                                    yw6VarF = null;
                                                }
                                                m37Var3.b(yw6Var3);
                                            }
                                        }
                                    }
                                    if (i4 != 1) {
                                    }
                                }
                                yw6VarF = sm2.F(m37Var3);
                            }
                            break;
                        }
                        yw6VarF = yw6VarF.I;
                    }
                }
            }
        }
        return z;
    }
}
