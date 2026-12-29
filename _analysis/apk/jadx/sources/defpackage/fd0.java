package defpackage;

import android.content.Context;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class fd0 extends bh4 {
    public final ph0 f;

    /* JADX WARN: Illegal instructions before constructor call */
    public fd0(ph0 ph0Var) {
        ph0Var.getClass();
        LinkedHashMap linkedHashMapV0 = pl6.V0(new no7("getInstance", new Class[]{Context.class}));
        try {
            Class<?> cls = Class.forName("com.applovin.communicator.AppLovinCommunicatorSubscriber");
            linkedHashMapV0.put("subscribe", new Class[]{cls, String.class});
            linkedHashMapV0.put("unsubscribe", new Class[]{cls, String.class});
        } catch (ClassNotFoundException unused) {
        }
        super(linkedHashMapV0, false);
        this.f = ph0Var;
    }

    public final Object f(l62 l62Var) {
        this.f.getClass();
        Context context = by1.b;
        Object objB = context == null ? null : b("getInstance", null, context);
        if (objB != null) {
            try {
                Object objB2 = l62Var.b();
                c("subscribe", objB, objB2, "max_revenue_events");
                return objB2;
            } catch (ClassNotFoundException unused) {
            }
        }
        return null;
    }
}
