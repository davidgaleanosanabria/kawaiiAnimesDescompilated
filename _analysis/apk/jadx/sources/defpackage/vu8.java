package defpackage;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class vu8 extends ConnectivityManager.NetworkCallback {
    public boolean a;
    public boolean b;
    public final /* synthetic */ lu5 c;

    public vu8(lu5 lu5Var) {
        this.c = lu5Var;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
        ((Handler) this.c.f).post(new uu8(this, (byte) 0));
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onBlockedStatusChanged(Network network, boolean z) {
        if (z) {
            return;
        }
        ((Handler) this.c.f).post(new uu8(this, (byte) 1));
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        boolean zHasCapability = networkCapabilities.hasCapability(16);
        boolean z = this.a;
        byte b = 1;
        lu5 lu5Var = this.c;
        if (z && this.b == zHasCapability) {
            if (zHasCapability) {
                ((Handler) lu5Var.f).post(new uu8(this, b));
            }
        } else {
            this.a = true;
            this.b = zHasCapability;
            ((Handler) lu5Var.f).post(new uu8(this, (byte) 0));
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        ((Handler) this.c.f).post(new uu8(this, (byte) 0));
    }
}
