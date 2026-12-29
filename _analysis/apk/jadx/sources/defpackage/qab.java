package defpackage;

import com.unity3d.ads.IUnityAdsTokenListener;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qab implements Runnable {
    public final /* synthetic */ byte D;
    public final /* synthetic */ IUnityAdsTokenListener E;

    public /* synthetic */ qab(IUnityAdsTokenListener iUnityAdsTokenListener, byte b) {
        this.D = b;
        this.E = iUnityAdsTokenListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.D;
        IUnityAdsTokenListener iUnityAdsTokenListener = this.E;
        switch (b) {
            case 0:
                iUnityAdsTokenListener.onUnityAdsTokenReady(null);
                break;
            default:
                iUnityAdsTokenListener.onUnityAdsTokenReady(null);
                break;
        }
    }
}
