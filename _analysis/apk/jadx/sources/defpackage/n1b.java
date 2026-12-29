package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n1b implements ge4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ String E;
    public final /* synthetic */ List F;
    public final /* synthetic */ vd4 G;
    public final /* synthetic */ sd4 H;
    public final /* synthetic */ int I;

    public /* synthetic */ n1b(String str, List list, vd4 vd4Var, sd4 sd4Var, int i, byte b) {
        this.D = b;
        this.E = str;
        this.F = list;
        this.G = vd4Var;
        this.H = sd4Var;
        this.I = i;
    }

    @Override // defpackage.ge4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.D;
        oab oabVar = oab.a;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                x1b.q(this.E, this.F, this.G, this.H, (ae2) obj, this.I);
                break;
            case 1:
                ((Integer) obj2).getClass();
                x1b.r(this.E, this.F, this.G, this.H, (ae2) obj, this.I);
                break;
            case 2:
                ((Integer) obj2).getClass();
                x1b.o(this.E, this.F, this.G, this.H, (ae2) obj, this.I);
                break;
            default:
                ((Integer) obj2).getClass();
                x1b.p(this.E, this.F, this.G, this.H, (ae2) obj, this.I);
                break;
        }
        return oabVar;
    }
}
