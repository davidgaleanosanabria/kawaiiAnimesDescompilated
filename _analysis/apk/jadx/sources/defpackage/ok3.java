package defpackage;

import android.media.MediaRouter2;
import android.view.inputmethod.EditorInfo;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ok3 {
    public static int a(MediaRouter2.RoutingController routingController) {
        int transferReason = routingController.getRoutingSessionInfo().getTransferReason();
        if (transferReason == 2) {
            return 1;
        }
        if (transferReason == 1) {
            return 2;
        }
        return transferReason == 0 ? 3 : 0;
    }

    public static void b(EditorInfo editorInfo, boolean z) {
        editorInfo.setStylusHandwritingEnabled(z);
    }
}
