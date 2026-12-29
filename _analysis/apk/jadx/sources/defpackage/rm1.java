package defpackage;

import com.darkdeveloper.kawaiianimes.domain.model.PremiumDevice;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class rm1 implements sd4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ vd4 E;
    public final /* synthetic */ h37 F;

    public /* synthetic */ rm1(vd4 vd4Var, h37 h37Var, byte b) {
        this.D = b;
        this.E = vd4Var;
        this.F = h37Var;
    }

    @Override // defpackage.sd4
    public final Object invoke() {
        byte b = this.D;
        oab oabVar = oab.a;
        h37 h37Var = this.F;
        vd4 vd4Var = this.E;
        switch (b) {
            case 0:
                Float f = (Float) h37Var.getValue();
                if (f != null) {
                    vd4Var.invoke(f);
                }
                h37Var.setValue(null);
                break;
            case 1:
                PremiumDevice premiumDevice = (PremiumDevice) h37Var.getValue();
                premiumDevice.getClass();
                vd4Var.invoke(premiumDevice.getDeviceId());
                h37Var.setValue(null);
                break;
            case 2:
                String upperCase = ((String) h37Var.getValue()).toUpperCase(Locale.ROOT);
                upperCase.getClass();
                vd4Var.invoke(upperCase);
                break;
            case 3:
                im3 im3Var = im3.D;
                h37Var.setValue(im3Var);
                vd4Var.invoke(im3Var);
                break;
            default:
                h37Var.setValue(i14.a((i14) h37Var.getValue(), null, null, null, null, im3.D, null, 47));
                vd4Var.invoke((i14) h37Var.getValue());
                break;
        }
        return oabVar;
    }
}
