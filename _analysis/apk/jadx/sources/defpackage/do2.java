package defpackage;

import org.chromium.net.UrlRequest;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class do2 extends UrlRequest.StatusListener {
    public final /* synthetic */ int[] a;
    public final /* synthetic */ uf2 b;

    public do2(int[] iArr, uf2 uf2Var) {
        this.a = iArr;
        this.b = uf2Var;
    }

    @Override // org.chromium.net.UrlRequest.StatusListener
    public final void onStatus(int i) {
        this.a[0] = i;
        this.b.f();
    }
}
