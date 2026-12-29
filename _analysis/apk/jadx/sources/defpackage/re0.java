package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class re0 implements ge4 {
    public final /* synthetic */ byte D = 0;
    public final /* synthetic */ boolean E;
    public final /* synthetic */ h37 F;
    public final /* synthetic */ Object G;
    public final /* synthetic */ Object H;

    public /* synthetic */ re0(q94 q94Var, boolean z, sd4 sd4Var, h37 h37Var) {
        this.G = q94Var;
        this.E = z;
        this.H = sd4Var;
        this.F = h37Var;
    }

    @Override // defpackage.ge4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.D;
        Object obj3 = this.H;
        Object obj4 = this.G;
        switch (b) {
            case 0:
                int iIntValue = ((Integer) obj2).intValue();
                return te0.HomeContent$lambda$4((List) obj4, this.E, this.F, (p87) obj3, (ae2) obj, iIntValue);
            default:
                int iIntValue2 = ((Integer) obj2).intValue();
                return k68.PremiumDeviceConflictDialog$lambda$13((q94) obj4, this.E, (sd4) obj3, this.F, (ae2) obj, iIntValue2);
        }
    }

    public /* synthetic */ re0(List list, boolean z, h37 h37Var, p87 p87Var) {
        this.G = list;
        this.E = z;
        this.F = h37Var;
        this.H = p87Var;
    }
}
