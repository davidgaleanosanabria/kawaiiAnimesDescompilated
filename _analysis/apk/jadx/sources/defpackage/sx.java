package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class sx implements ge4 {
    public final /* synthetic */ byte D = 0;
    public final /* synthetic */ sd4 E;
    public final /* synthetic */ float F;
    public final /* synthetic */ vd4 G;
    public final /* synthetic */ Object H;
    public final /* synthetic */ Object I;
    public final /* synthetic */ Object J;

    public /* synthetic */ sx(zw6 zw6Var, List list, sd4 sd4Var, float f, vd4 vd4Var, q94 q94Var) {
        this.H = zw6Var;
        this.I = list;
        this.E = sd4Var;
        this.F = f;
        this.G = vd4Var;
        this.J = q94Var;
    }

    @Override // defpackage.ge4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.D;
        Object obj3 = this.J;
        Object obj4 = this.I;
        Object obj5 = this.H;
        switch (b) {
            case 0:
                int iIntValue = ((Integer) obj2).intValue();
                return ay.AndroidPlayerControls$lambda$5$1((dy7) obj5, (ox7) obj4, this.E, (sd4) obj3, this.G, this.F, (ae2) obj, iIntValue);
            default:
                int iIntValue2 = ((Integer) obj2).intValue();
                return m3b.TvSpeedSelectionDialog$lambda$2((zw6) obj5, (List) obj4, this.E, this.F, this.G, (q94) obj3, (ae2) obj, iIntValue2);
        }
    }

    public /* synthetic */ sx(dy7 dy7Var, ox7 ox7Var, sd4 sd4Var, sd4 sd4Var2, vd4 vd4Var, float f) {
        this.H = dy7Var;
        this.I = ox7Var;
        this.E = sd4Var;
        this.J = sd4Var2;
        this.G = vd4Var;
        this.F = f;
    }
}
