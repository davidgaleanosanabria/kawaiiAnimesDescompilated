package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class kt4 extends yw6 implements vwa, o38, df2 {
    public qe3 R;
    public fy S;
    public boolean T;

    public kt4(fy fyVar, qe3 qe3Var) {
        this.R = qe3Var;
        this.S = fyVar;
    }

    @Override // defpackage.o38
    public final void E(d38 d38Var, e38 e38Var, long j) {
        if (e38Var == e38.E) {
            List list = d38Var.a;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                if (q1(((l38) list.get(i)).i)) {
                    byte b = d38Var.f;
                    if (b == 4) {
                        this.T = true;
                        p1();
                        return;
                    } else {
                        if (b == 5) {
                            r1();
                            return;
                        }
                        return;
                    }
                }
            }
        }
    }

    @Override // defpackage.o38
    public final void O() {
        r1();
    }

    @Override // defpackage.yw6
    public final void g1() {
        r1();
    }

    public final void n1() {
        fy fyVar;
        yo8 yo8Var = new yo8();
        gyb.y(this, new i94(yo8Var, (byte) 24));
        kt4 kt4Var = (kt4) yo8Var.D;
        if (kt4Var == null || (fyVar = kt4Var.S) == null) {
            fyVar = this.S;
        }
        o1(fyVar);
    }

    public void o1(fy fyVar) {
        j38 j38Var = (j38) kg2.j(this, lf2.s);
        if (j38Var != null) {
            ((cl) j38Var).a = fyVar;
        }
    }

    public final void p1() {
        to8 to8Var = new to8();
        to8Var.D = true;
        gyb.A(this, new ff2((Object) to8Var, (byte) 28));
        if (to8Var.D) {
            n1();
        }
    }

    public boolean q1(int i) {
        return (i == 3 || i == 4) ? false : true;
    }

    public final void r1() {
        if (this.T) {
            this.T = false;
            if (this.Q) {
                yo8 yo8Var = new yo8();
                gyb.y(this, new bg(yo8Var, (byte) 3));
                kt4 kt4Var = (kt4) yo8Var.D;
                if (kt4Var != null) {
                    kt4Var.n1();
                } else {
                    o1(null);
                }
            }
        }
    }

    @Override // defpackage.o38
    public final long t() {
        if (this.R == null) {
            return ka9.C(0, 0, 0, 0);
        }
        q03 q03Var = sm2.P(this).d0;
        return ka9.C(q03Var.G0(10.0f), q03Var.G0(40.0f), q03Var.G0(10.0f), q03Var.G0(40.0f));
    }
}
