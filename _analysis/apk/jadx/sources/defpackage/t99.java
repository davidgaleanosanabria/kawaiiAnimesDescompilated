package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class t99 implements ge4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ List E;
    public final /* synthetic */ vd4 F;
    public final /* synthetic */ boolean G;
    public final /* synthetic */ int H;

    public /* synthetic */ t99(List list, vd4 vd4Var, boolean z, int i, byte b) {
        this.D = b;
        this.E = list;
        this.F = vd4Var;
        this.G = z;
        this.H = i;
    }

    @Override // defpackage.ge4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.D;
        oab oabVar = oab.a;
        int i = this.H;
        boolean z = this.G;
        vd4 vd4Var = this.F;
        List list = this.E;
        ae2 ae2Var = (ae2) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                y99.g(list, vd4Var, z, ae2Var, i);
                break;
            default:
                y99.i(list, vd4Var, z, ae2Var, i);
                break;
        }
        return oabVar;
    }
}
