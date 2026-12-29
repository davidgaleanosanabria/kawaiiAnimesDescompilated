package defpackage;

import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j68 implements ge4 {
    public final /* synthetic */ byte D = 0;
    public final /* synthetic */ boolean E;
    public final /* synthetic */ h78 F;
    public final /* synthetic */ boolean G;
    public final /* synthetic */ boolean H;
    public final /* synthetic */ boolean I;
    public final /* synthetic */ LinkedHashSet J;
    public final /* synthetic */ h37 K;
    public final /* synthetic */ h37 L;
    public final /* synthetic */ Object M;

    public /* synthetic */ j68(LinkedHashSet linkedHashSet, boolean z, boolean z2, boolean z3, boolean z4, vd4 vd4Var, h37 h37Var, h37 h37Var2, h78 h78Var) {
        this.J = linkedHashSet;
        this.E = z;
        this.G = z2;
        this.H = z3;
        this.I = z4;
        this.M = vd4Var;
        this.K = h37Var;
        this.L = h37Var2;
        this.F = h78Var;
    }

    @Override // defpackage.ge4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.D;
        Object obj3 = this.M;
        switch (b) {
            case 0:
                int iIntValue = ((Integer) obj2).intValue();
                return k68.PremiumDeviceConflictDialog$lambda$12(this.J, this.E, this.G, this.H, this.I, (vd4) obj3, this.K, this.L, this.F, (ae2) obj, iIntValue);
            default:
                int iIntValue2 = ((Integer) obj2).intValue();
                return k68.PremiumDeviceConflictDialog$lambda$15(this.E, this.F, this.G, this.H, (String) obj3, this.I, this.J, this.K, this.L, (ae2) obj, iIntValue2);
        }
    }

    public /* synthetic */ j68(boolean z, h78 h78Var, boolean z2, boolean z3, String str, boolean z4, LinkedHashSet linkedHashSet, h37 h37Var, h37 h37Var2) {
        this.E = z;
        this.F = h78Var;
        this.G = z2;
        this.H = z3;
        this.M = str;
        this.I = z4;
        this.J = linkedHashSet;
        this.K = h37Var;
        this.L = h37Var2;
    }
}
