package defpackage;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class fz8 {
    public static final lz8 a;

    static {
        vg5 vg5Var = new vg5();
        ft0 ft0Var = ft0.a;
        vg5Var.a(fz8.class, ft0Var);
        vg5Var.a(bw0.class, ft0Var);
        a = new lz8((Object) vg5Var, (byte) 22);
    }

    public static bw0 a(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        String string = jSONObject.getString("rolloutId");
        String string2 = jSONObject.getString("parameterKey");
        String string3 = jSONObject.getString("parameterValue");
        String string4 = jSONObject.getString("variantId");
        long j = jSONObject.getLong("templateVersion");
        if (string3.length() > 256) {
            string3 = string3.substring(0, 256);
        }
        return new bw0(j, string, string2, string3, string4);
    }
}
