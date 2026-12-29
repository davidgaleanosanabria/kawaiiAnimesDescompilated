package defpackage;

import androidx.room.TriggerBasedInvalidationTracker;
import com.darkdeveloper.kawaiianimes.ui.navigation.TvDashboardKey;
import java.util.UUID;
import org.koin.core.parameter.ParametersHolderKt;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class fla implements sd4 {
    public final /* synthetic */ byte D;

    public /* synthetic */ fla(byte b) {
        this.D = b;
    }

    @Override // defpackage.sd4
    public final Object invoke() {
        byte b = this.D;
        oab oabVar = oab.a;
        switch (b) {
            case 0:
                return new ea5(0L);
            case 1:
                return new ea5(0L);
            case 2:
                return tx2.a;
            case 3:
                return oab.a;
            case 4:
                return oab.a;
            case 5:
                return oab.a;
            case 6:
                return oab.a;
            case 7:
                return Boolean.valueOf(TriggerBasedInvalidationTracker.onAllowRefresh$lambda$0());
            case 8:
                return bw9.a("HOME");
            case 9:
                return oabVar;
            case 10:
                return bw9.a(Boolean.FALSE);
            case 11:
            case 12:
                return oabVar;
            case 13:
                return bw9.a(null);
            case 14:
                return TvDashboardKey._init_$_anonymous_();
            case 15:
                return oabVar;
            case 16:
                return ParametersHolderKt.parametersOf("en_emision");
            case 17:
                return bw9.a("");
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
                return oabVar;
            case 23:
                return bw9.a("");
            case 24:
                throw new IllegalStateException("TvNavigationRuntime no fue provisto");
            case 25:
                return UUID.randomUUID().toString();
            case 26:
            case 27:
            case i57.RETRY_SHOW_WITH_CURRENT_ACTIVITY_FIELD_NUMBER /* 28 */:
            default:
                return oabVar;
        }
    }
}
