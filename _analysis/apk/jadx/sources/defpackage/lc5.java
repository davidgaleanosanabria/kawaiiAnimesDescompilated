package defpackage;

import com.unity3d.ads.LoadListener;
import com.unity3d.ads.UnityAdsError;
import com.unity3d.ads.UnityAdsErrorKt;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class lc5 implements Runnable {
    public final /* synthetic */ byte D;
    public final /* synthetic */ LoadListener E;

    public /* synthetic */ lc5(LoadListener loadListener, byte b) {
        this.D = b;
        this.E = loadListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.D;
        qr3 qr3Var = qr3.PUBLIC_ERROR_CODE_LOAD_NOT_INITIALIZED;
        LoadListener loadListener = this.E;
        switch (b) {
            case 0:
                loadListener.onAdLoaded(null, new UnityAdsError(qr3Var.a(), UnityAdsErrorKt.MSG_BOLD_LOAD_FAIL_SDK_NOT_INITIALIZED));
                break;
            case 1:
                loadListener.onAdLoaded(null, new UnityAdsError(qr3Var.a(), UnityAdsErrorKt.MSG_BOLD_LOAD_FAIL_SDK_NOT_INITIALIZED));
                break;
            default:
                loadListener.onAdLoaded(null, new UnityAdsError(qr3Var.a(), UnityAdsErrorKt.MSG_BOLD_LOAD_FAIL_SDK_NOT_INITIALIZED));
                break;
        }
    }
}
