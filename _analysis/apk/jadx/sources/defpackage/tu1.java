package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class tu1 implements vd4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ long E;
    public final /* synthetic */ uu1 F;

    public /* synthetic */ tu1(long j, uu1 uu1Var, byte b) {
        this.D = b;
        this.E = j;
        this.F = uu1Var;
    }

    @Override // defpackage.vd4
    public final Object invoke(Object obj) {
        byte b = this.D;
        oab oabVar = oab.a;
        uu1 uu1Var = this.F;
        long j = this.E;
        switch (b) {
            case 0:
                int iIntValue = ((Integer) obj).intValue();
                if (j == uu1Var.c && !uu1Var.f) {
                    if (iIntValue != 0) {
                        uu1Var.a(iIntValue);
                    } else {
                        uu1Var.e = true;
                        Integer num = uu1Var.g.f;
                        if (num == null) {
                            uu1Var.b();
                        } else {
                            uu1Var.a(num.intValue());
                        }
                    }
                }
                break;
            default:
                vu1 vu1Var = (vu1) obj;
                vu1Var.getClass();
                if (j == uu1Var.c && !uu1Var.f) {
                    uu1Var.g = vu1Var;
                    Integer num2 = vu1Var.f;
                    if (num2 == null) {
                        uu1Var.b();
                    } else {
                        uu1Var.a(num2.intValue());
                    }
                }
                break;
        }
        return oabVar;
    }
}
