package defpackage;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class rj8 extends bh4 {
    public final Object f;
    public final Object g;

    public rj8(Object obj) {
        j31 j31Var = new j31();
        j31Var.put("getSignature", new Class[0]);
        j31 j31Var2 = new j31();
        j31Var2.put("getOriginalJson", new Class[0]);
        j31Var.putAll(j31Var2);
        super(j31Var, true);
        this.f = obj;
        this.g = obj;
    }

    @Override // defpackage.bh4
    public final String d() {
        return "com.android.billingclient.api.Purchase";
    }

    public final JSONObject f() {
        try {
            return new JSONObject((String) b("getOriginalJson", this.f, new Object[0]));
        } catch (JSONException e) {
            String message = e.getMessage();
            boolean z = e53.a;
            e53.c("Couldn't parse BillingResponse JSON : " + message);
            return null;
        }
    }
}
