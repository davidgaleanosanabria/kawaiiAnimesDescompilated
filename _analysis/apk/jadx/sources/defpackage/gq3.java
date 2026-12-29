package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class gq3 implements ge4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ wq3 E;
    public final /* synthetic */ sd4 F;
    public final /* synthetic */ vd4 G;
    public final /* synthetic */ vd4 H;
    public final /* synthetic */ vd4 I;
    public final /* synthetic */ sd4 J;
    public final /* synthetic */ sd4 K;
    public final /* synthetic */ boolean L;
    public final /* synthetic */ List M;

    public /* synthetic */ gq3(wq3 wq3Var, sd4 sd4Var, vd4 vd4Var, List list, vd4 vd4Var2, vd4 vd4Var3, sd4 sd4Var2, sd4 sd4Var3, boolean z, byte b) {
        this.D = b;
        this.E = wq3Var;
        this.F = sd4Var;
        this.G = vd4Var;
        this.M = list;
        this.H = vd4Var2;
        this.I = vd4Var3;
        this.J = sd4Var2;
        this.K = sd4Var3;
        this.L = z;
    }

    @Override // defpackage.ge4
    public final Object invoke(Object obj, Object obj2) {
        switch (this.D) {
            case 0:
                int iIntValue = ((Integer) obj2).intValue();
                return uq3.BulkDownloadDialog$lambda$1$0(this.E, this.F, this.G, this.M, this.H, this.I, this.J, this.K, this.L, (ae2) obj, iIntValue);
            default:
                int iIntValue2 = ((Integer) obj2).intValue();
                return uq3.BulkDownloadDialog$lambda$1(this.E, this.F, this.G, (ArrayList) this.M, this.H, this.I, this.J, this.K, this.L, (ae2) obj, iIntValue2);
        }
    }
}
