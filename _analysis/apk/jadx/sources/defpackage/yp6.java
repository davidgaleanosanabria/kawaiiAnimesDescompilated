package defpackage;

import android.media.MediaRouter2;
import android.media.MediaRouter2$ControllerCallback;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class yp6 extends MediaRouter2$ControllerCallback {
    public final /* synthetic */ eq6 a;

    public yp6(eq6 eq6Var) {
        this.a = eq6Var;
    }

    public final void onControllerUpdated(MediaRouter2.RoutingController routingController) {
        this.a.i(routingController);
    }
}
