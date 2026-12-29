package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class h36 extends yw6 implements xy5 {
    public static final f36 V = new f36();
    public i36 R;
    public lz8 S;
    public boolean T;
    public sl7 U;

    @Override // defpackage.xy5
    public final hn6 d(kn6 kn6Var, cn6 cn6Var, long j) {
        fu7 fu7VarC = cn6Var.C(j);
        return kn6Var.r0(fu7VarC.D, fu7VarC.E, km3.D, new l0(fu7VarC, (byte) 14));
    }

    public final boolean n1(d36 d36Var, int i) {
        if (i != 5 && i != 6) {
            if (i == 3 || i == 4) {
                if (this.U != sl7.D) {
                }
            } else if (i != 1 && i != 2) {
                fi3.n("Lazy list does not support beyond bounds layout for the specified direction");
                return false;
            }
            if (o1(i)) {
            }
        } else if (this.U != sl7.E) {
            if (o1(i) ? d36Var.a > 0 : d36Var.b < this.R.b() - 1) {
                return true;
            }
        }
        return false;
    }

    public final boolean o1(int i) {
        if (i == 1) {
            return false;
        }
        if (i != 2) {
            if (i == 5) {
                return this.T;
            }
            if (i == 6) {
                if (this.T) {
                    return false;
                }
            } else if (i == 3) {
                int iOrdinal = sm2.P(this).e0.ordinal();
                if (iOrdinal == 0) {
                    return this.T;
                }
                if (iOrdinal != 1) {
                    z02.a();
                    return false;
                }
                if (this.T) {
                    return false;
                }
            } else {
                if (i != 4) {
                    fi3.n("Lazy list does not support beyond bounds layout for the specified direction");
                    return false;
                }
                int iOrdinal2 = sm2.P(this).e0.ordinal();
                if (iOrdinal2 != 0) {
                    if (iOrdinal2 == 1) {
                        return this.T;
                    }
                    z02.a();
                    return false;
                }
                if (this.T) {
                    return false;
                }
            }
        }
        return true;
    }
}
