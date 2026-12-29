package defpackage;

import com.unity3d.ads.IUnityAdsInitializationListener;
import com.unity3d.ads.UnityAds;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class rab implements Runnable {
    public final /* synthetic */ byte D;
    public final /* synthetic */ IUnityAdsInitializationListener E;
    public final /* synthetic */ Throwable F;

    public /* synthetic */ rab(IUnityAdsInitializationListener iUnityAdsInitializationListener, Throwable th, byte b) {
        this.D = b;
        this.E = iUnityAdsInitializationListener;
        this.F = th;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.D;
        Throwable th = this.F;
        IUnityAdsInitializationListener iUnityAdsInitializationListener = this.E;
        switch (b) {
            case 0:
                iUnityAdsInitializationListener.onInitializationFailed(UnityAds.UnityAdsInitializationError.INTERNAL_ERROR, "Unity Ads SDK initialization failed due to unexpected error: " + th.getMessage());
                break;
            default:
                iUnityAdsInitializationListener.onInitializationFailed(UnityAds.UnityAdsInitializationError.INTERNAL_ERROR, "Unity Ads SDK initialization failed due to unexpected error: " + th.getMessage());
                break;
        }
    }
}
