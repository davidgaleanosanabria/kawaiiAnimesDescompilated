package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class oq7 {
    public final lo4 a;
    public final vd4 b;
    public final yz5 c;

    public oq7(lo4 lo4Var, vd4 vd4Var) {
        this.a = lo4Var;
        this.b = vd4Var;
        final byte b = 0;
        sd4 sd4Var = new sd4(this) { // from class: jq7
            public final /* synthetic */ oq7 E;

            {
                this.E = this;
            }

            @Override // defpackage.sd4
            public final Object invoke() {
                byte b2 = b;
                oq7 oq7Var = this.E;
                switch (b2) {
                    case 0:
                        String strI = oq7Var.a.i("Content-Disposition");
                        if (strI == null) {
                            return null;
                        }
                        int i = rh2.d;
                        bo4 bo4Var = (bo4) e02.B0(od7.x(strI));
                        return new rh2(bo4Var.a, bo4Var.b);
                    default:
                        String strI2 = oq7Var.a.i("Content-Type");
                        if (strI2 == null) {
                            return null;
                        }
                        ti2 ti2Var = ti2.f;
                        return g95.Q(strI2);
                }
            }
        };
        e66 e66Var = e66.F;
        this.c = hib.D(e66Var, sd4Var);
        final byte b2 = 1;
        hib.D(e66Var, new sd4(this) { // from class: jq7
            public final /* synthetic */ oq7 E;

            {
                this.E = this;
            }

            @Override // defpackage.sd4
            public final Object invoke() {
                byte b3 = b2;
                oq7 oq7Var = this.E;
                switch (b3) {
                    case 0:
                        String strI = oq7Var.a.i("Content-Disposition");
                        if (strI == null) {
                            return null;
                        }
                        int i = rh2.d;
                        bo4 bo4Var = (bo4) e02.B0(od7.x(strI));
                        return new rh2(bo4Var.a, bo4Var.b);
                    default:
                        String strI2 = oq7Var.a.i("Content-Type");
                        if (strI2 == null) {
                            return null;
                        }
                        ti2 ti2Var = ti2.f;
                        return g95.Q(strI2);
                }
            }
        });
    }
}
