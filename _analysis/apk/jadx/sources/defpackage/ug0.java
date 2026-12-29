package defpackage;

import com.darkdeveloper.kawaiianimes.domain.model.ProfileAppearance;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ug0 implements ie4 {
    public final /* synthetic */ byte D = 0;
    public final /* synthetic */ ua8 E;
    public final /* synthetic */ String F;
    public final /* synthetic */ ProfileAppearance G;

    public /* synthetic */ ug0(ua8 ua8Var, String str, ProfileAppearance profileAppearance) {
        this.E = ua8Var;
        this.F = str;
        this.G = profileAppearance;
    }

    @Override // defpackage.ie4
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.D) {
            case 0:
                int iIntValue = ((Integer) obj3).intValue();
                return hh0.AppearanceFrameCard$lambda$0$0$0(this.F, this.E, this.G, (p71) obj, (ae2) obj2, iIntValue);
            default:
                int iIntValue2 = ((Integer) obj3).intValue();
                return hh0.AppearanceFrameCard$lambda$0(this.E, this.F, this.G, (q19) obj, (ae2) obj2, iIntValue2);
        }
    }

    public /* synthetic */ ug0(String str, ua8 ua8Var, ProfileAppearance profileAppearance) {
        this.F = str;
        this.E = ua8Var;
        this.G = profileAppearance;
    }
}
