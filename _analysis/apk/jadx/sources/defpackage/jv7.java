package defpackage;

import android.media.MediaRouter;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class jv7 extends kq6 {
    public final MediaRouter.RouteInfo a;

    public jv7(MediaRouter.RouteInfo routeInfo) {
        this.a = routeInfo;
    }

    @Override // defpackage.kq6
    public final void f(int i) {
        this.a.requestSetVolume(i);
    }

    @Override // defpackage.kq6
    public final void i(int i) {
        this.a.requestUpdateVolume(i);
    }
}
