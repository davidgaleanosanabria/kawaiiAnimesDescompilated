package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class dzb extends po2 {
    public final /* synthetic */ byte m;

    public /* synthetic */ dzb(byte b) {
        this.m = b;
    }

    @Override // defpackage.po2
    public final lk4 c(Context context, Looper looper, la laVar, Object obj, rk4 rk4Var, sk4 sk4Var) {
        switch (this.m) {
            case 0:
                laVar.getClass();
                Integer num = (Integer) laVar.I;
                Bundle bundle = new Bundle();
                bundle.putParcelable("com.google.android.gms.signin.internal.clientRequestedAccount", null);
                if (num != null) {
                    bundle.putInt("com.google.android.gms.common.internal.ClientSettings.sessionId", num.intValue());
                }
                bundle.putBoolean("com.google.android.gms.signin.internal.offlineAccessRequested", false);
                bundle.putBoolean("com.google.android.gms.signin.internal.idTokenRequested", false);
                bundle.putString("com.google.android.gms.signin.internal.serverClientId", null);
                bundle.putBoolean("com.google.android.gms.signin.internal.usePromptModeForAuthCode", true);
                bundle.putBoolean("com.google.android.gms.signin.internal.forceCodeForRefreshToken", false);
                bundle.putString("com.google.android.gms.signin.internal.hostedDomain", null);
                bundle.putString("com.google.android.gms.signin.internal.logSessionId", null);
                bundle.putBoolean("com.google.android.gms.signin.internal.waitForAccessTokenRefresh", false);
                return new qp9(context, looper, laVar, bundle, rk4Var, sk4Var);
            case 1:
                throw hb6.h(obj);
            case 2:
            case 3:
            case 4:
            case 9:
            default:
                return super.c(context, looper, laVar, obj, rk4Var, sk4Var);
            case 5:
                il1 il1Var = (il1) obj;
                c6c.m(il1Var, "Setting the API options is required.");
                return new mxc(context, looper, laVar, il1Var.b, il1Var.d, il1Var.e, (szb) rk4Var, (szb) sk4Var);
            case 6:
                return new moc(context, looper, 161, laVar, rk4Var, sk4Var);
            case 7:
                il1 il1Var2 = (il1) obj;
                c6c.m(il1Var2, "Setting the API options is required.");
                return new vwc(context, looper, laVar, il1Var2.b, il1Var2.c, il1Var2.d, (szb) rk4Var, (szb) sk4Var);
            case 8:
                return new zhc(context, looper, laVar, (szb) rk4Var, (szb) sk4Var);
            case 10:
                return new yoc(context, looper, 51, laVar, rk4Var, sk4Var);
        }
    }

    @Override // defpackage.po2
    public final lk4 d(Context context, Looper looper, la laVar, Object obj, szb szbVar, szb szbVar2) {
        switch (this.m) {
            case 2:
                return new ozb(context, looper, 449, laVar, szbVar, szbVar2);
            case 3:
                return new a0c(context, looper, 483, laVar, szbVar, szbVar2);
            case 4:
                return new c1c(context, looper, laVar, (cea) obj, szbVar, szbVar2);
            case 9:
                return new lec(context, looper, 457, laVar, szbVar, szbVar2);
            default:
                return super.d(context, looper, laVar, obj, szbVar, szbVar2);
        }
    }
}
