package defpackage;

import com.darkdeveloper.kawaiianimes.domain.model.PremiumDevice;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i68 implements sd4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ PremiumDevice E;
    public final /* synthetic */ h37 F;

    public /* synthetic */ i68(PremiumDevice premiumDevice, h37 h37Var, byte b) {
        this.D = b;
        this.E = premiumDevice;
        this.F = h37Var;
    }

    @Override // defpackage.sd4
    public final Object invoke() {
        byte b = this.D;
        oab oabVar = oab.a;
        h37 h37Var = this.F;
        PremiumDevice premiumDevice = this.E;
        switch (b) {
            case 0:
                String deviceId = premiumDevice.getDeviceId();
                h37Var.setValue(((Set) h37Var.getValue()).contains(deviceId) ? xj9.K((Set) h37Var.getValue(), deviceId) : xj9.O((Set) h37Var.getValue(), deviceId));
                break;
            default:
                h37Var.setValue(premiumDevice);
                break;
        }
        return oabVar;
    }
}
