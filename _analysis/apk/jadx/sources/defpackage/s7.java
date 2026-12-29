package defpackage;

import android.content.Context;
import java.net.InetAddress;
import java.net.UnknownHostException;
import org.json.JSONException;
import org.json.JSONObject;
import org.koin.core.parameter.ParametersHolderKt;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class s7 implements sd4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ String E;

    public /* synthetic */ s7(ph0 ph0Var, String str) {
        this.D = (byte) 6;
        this.E = str;
    }

    @Override // defpackage.sd4
    public final Object invoke() throws JSONException, UnknownHostException {
        byte b = this.D;
        String str = this.E;
        switch (b) {
            case 0:
                InetAddress[] allByName = InetAddress.getAllByName(str);
                allByName.getClass();
                return allByName;
            case 1:
                String str2 = zq7.E;
                return ui4.f(str.concat("/kawaii_prefs.preferences_pb"));
            case 2:
                return ParametersHolderKt.parametersOf(str);
            case 3:
                return bg6.b().b().a(str);
            case 4:
                return ParametersHolderKt.parametersOf(str);
            case 5:
                return ParametersHolderKt.parametersOf(str);
            case 6:
                Context context = by1.b;
                if (context != null) {
                    return fm5.h0(context, str);
                }
                fi3.n("DataStore: ApplicationContext not initialized");
                return null;
            default:
                JSONObject jSONObject = new JSONObject(str);
                String string = jSONObject.getString("eventType");
                String strOptString = jSONObject.optString("data");
                string.getClass();
                return new mi7(string, strOptString);
        }
    }

    public /* synthetic */ s7(String str, byte b) {
        this.D = b;
        this.E = str;
    }
}
