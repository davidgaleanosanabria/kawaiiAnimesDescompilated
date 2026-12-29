package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class pl1 implements ge4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ String E;
    public final /* synthetic */ Object F;
    public final /* synthetic */ Object G;
    public final /* synthetic */ Object H;
    public final /* synthetic */ Object I;
    public final /* synthetic */ Object J;
    public final /* synthetic */ he4 K;
    public final /* synthetic */ he4 L;

    public /* synthetic */ pl1(String str, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, he4 he4Var, he4 he4Var2, byte b) {
        this.D = b;
        this.E = str;
        this.F = obj;
        this.G = obj2;
        this.H = obj3;
        this.I = obj4;
        this.J = obj5;
        this.K = he4Var;
        this.L = he4Var2;
    }

    @Override // defpackage.ge4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.D;
        he4 he4Var = this.L;
        he4 he4Var2 = this.K;
        Object obj3 = this.J;
        Object obj4 = this.I;
        Object obj5 = this.H;
        Object obj6 = this.G;
        Object obj7 = this.F;
        switch (b) {
            case 0:
                int iIntValue = ((Integer) obj2).intValue();
                return wl1.CastDevicePicker$lambda$0(this.E, (dm1) obj7, (ml1) obj6, (List) obj5, (vd4) obj4, (sd4) obj3, (sd4) he4Var2, (sd4) he4Var, (ae2) obj, iIntValue);
            default:
                int iIntValue2 = ((Integer) obj2).intValue();
                return s97.NavigationSuiteScaffold_LDyHd3E$lambda$0(this.E, (t97) obj7, (ge4) obj6, (hf) obj5, (g97) obj4, (vi0) obj3, (ge4) he4Var2, (ge4) he4Var, (ae2) obj, iIntValue2);
        }
    }
}
