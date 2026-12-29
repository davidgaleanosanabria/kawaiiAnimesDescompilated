package defpackage;

import com.unity3d.ads.InitializationListener;
import com.unity3d.ads.UnityAdsError;
import com.unity3d.ads.UnityAdsErrorKt;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class bv implements Runnable {
    public final /* synthetic */ byte D;
    public final /* synthetic */ InitializationListener E;

    public /* synthetic */ bv(InitializationListener initializationListener, byte b) {
        this.D = b;
        this.E = initializationListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.D;
        InitializationListener initializationListener = this.E;
        switch (b) {
            case 0:
                initializationListener.onInitializationComplete(new UnityAdsError(qr3.PUBLIC_ERROR_CODE_INIT_MISSING_CONTEXT.a(), UnityAdsErrorKt.MSG_INIT_FAIL_MISSING_CONTEXT));
                break;
            default:
                initializationListener.onInitializationComplete(null);
                break;
        }
    }
}
