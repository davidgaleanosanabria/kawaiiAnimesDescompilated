package defpackage;

import android.content.Context;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class i31 extends bh4 {
    public static final j31 g;
    public static final /* synthetic */ int h = 0;
    public final Object f;

    static {
        j31 j31Var = new j31();
        j31Var.put("newBuilder", new Class[]{Context.class});
        g = j31Var;
    }

    public i31(Object obj, Map map) {
        j31 j31Var = new j31();
        j31Var.put("newBuilder", new Class[]{Context.class});
        j31Var.put("startConnection", new Class[]{Class.forName("com.android.billingclient.api.BillingClientStateListener")});
        j31Var.put("endConnection", new Class[0]);
        j31Var.put("isFeatureSupported", new Class[]{String.class});
        j31Var.put("isReady", new Class[0]);
        map.putAll(j31Var);
        super(map, true);
        this.f = obj;
    }

    @Override // defpackage.bh4
    public final String d() {
        return "com.android.billingclient.api.BillingClient";
    }
}
