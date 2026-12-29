package defpackage;

import android.media.MediaRouter2;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Messenger;
import android.util.SparseArray;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class aq6 extends jq6 {
    public final String f;
    public final MediaRouter2.RoutingController g;
    public final Messenger h;
    public final Messenger i;
    public final Handler k;
    public fq6 o;
    public final SparseArray j = new SparseArray();
    public final AtomicInteger l = new AtomicInteger(1);
    public final zp6 m = new zp6(this, 0);
    public int n = -1;

    public aq6(MediaRouter2.RoutingController routingController, String str) {
        this.g = routingController;
        this.f = str;
        int i = eq6.W;
        Bundle controlHints = routingController.getControlHints();
        Messenger messenger = controlHints == null ? null : (Messenger) controlHints.getParcelable("androidx.mediarouter.media.KEY_MESSENGER");
        this.h = messenger;
        this.i = messenger != null ? new Messenger(new nl0(this)) : null;
        this.k = new Handler(Looper.getMainLooper());
    }

    @Override // defpackage.kq6
    public final void d() {
        this.g.release();
    }

    @Override // defpackage.kq6
    public final void f(int i) {
        MediaRouter2.RoutingController routingController = this.g;
        if (routingController == null) {
            return;
        }
        routingController.setVolume(i);
        this.n = i;
        Handler handler = this.k;
        zp6 zp6Var = this.m;
        handler.removeCallbacks(zp6Var);
        handler.postDelayed(zp6Var, 1000L);
    }

    @Override // defpackage.kq6
    public final void i(int i) {
        MediaRouter2.RoutingController routingController = this.g;
        if (routingController == null) {
            return;
        }
        int volume = this.n;
        if (volume < 0) {
            volume = routingController.getVolume();
        }
        int iMax = Math.max(0, Math.min(volume + i, this.g.getVolumeMax()));
        this.n = iMax;
        this.g.setVolume(iMax);
        Handler handler = this.k;
        zp6 zp6Var = this.m;
        handler.removeCallbacks(zp6Var);
        handler.postDelayed(zp6Var, 1000L);
    }
}
