package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f2b implements ie4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ String E;
    public final /* synthetic */ Object F;
    public final /* synthetic */ Object G;
    public final /* synthetic */ sd4 H;
    public final /* synthetic */ vd4 I;
    public final /* synthetic */ sd4 J;
    public final /* synthetic */ Object K;
    public final /* synthetic */ Object L;

    public /* synthetic */ f2b(String str, dm1 dm1Var, ml1 ml1Var, List list, vd4 vd4Var, sd4 sd4Var, sd4 sd4Var2, sd4 sd4Var3) {
        this.D = (byte) 2;
        this.E = str;
        this.L = dm1Var;
        this.F = ml1Var;
        this.K = list;
        this.I = vd4Var;
        this.H = sd4Var;
        this.J = sd4Var2;
        this.G = sd4Var3;
    }

    @Override // defpackage.ie4
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.D;
        Object obj4 = this.G;
        Object obj5 = this.K;
        Object obj6 = this.F;
        Object obj7 = this.L;
        switch (b) {
            case 0:
                int iIntValue = ((Integer) obj3).intValue();
                return l2b.TvFilterableHeader$lambda$4$0$1(this.E, (q94) obj6, (c94) obj4, this.H, this.I, this.J, (q94) obj5, (String) obj7, (l71) obj, (ae2) obj2, iIntValue);
            case 1:
                int iIntValue2 = ((Integer) obj3).intValue();
                return a5b.TvSearchField$lambda$5(this.E, (q94) obj6, (c94) obj4, this.H, this.I, this.J, (q94) obj5, (String) obj7, (l71) obj, (ae2) obj2, iIntValue2);
            default:
                int iIntValue3 = ((Integer) obj3).intValue();
                return wl1.CastDevicePicker$lambda$0$0(this.E, (dm1) obj7, (ml1) obj6, (List) obj5, this.I, this.H, this.J, (sd4) obj4, (p71) obj, (ae2) obj2, iIntValue3);
        }
    }

    public /* synthetic */ f2b(String str, q94 q94Var, c94 c94Var, sd4 sd4Var, vd4 vd4Var, sd4 sd4Var2, q94 q94Var2, String str2, byte b) {
        this.D = b;
        this.E = str;
        this.F = q94Var;
        this.G = c94Var;
        this.H = sd4Var;
        this.I = vd4Var;
        this.J = sd4Var2;
        this.K = q94Var2;
        this.L = str2;
    }
}
