package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class rfc implements ServiceConnection {
    public final int D;
    public final boolean E;
    public final /* synthetic */ j01 F;

    public rfc(j01 j01Var, int i, boolean z) {
        this.F = j01Var;
        this.D = i;
        this.E = z;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        int i;
        j01 j01Var = this.F;
        if (iBinder == null) {
            int i2 = this.D;
            if (this.E) {
                j01Var.y = i2;
                i = 5;
            } else {
                i = 4;
            }
            ybc ybcVar = j01Var.g;
            ybcVar.sendMessage(ybcVar.obtainMessage(i, i2, 16));
            return;
        }
        synchronized (j01Var.i) {
            int i3 = this.D;
            if (i3 == j01Var.x.get()) {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
                j01Var.j = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof q3c)) ? new q3c(iBinder) : (q3c) iInterfaceQueryLocalInterface;
                chc chcVar = new chc(j01Var, 0, null, i3);
                ybc ybcVar2 = j01Var.g;
                ybcVar2.sendMessage(ybcVar2.obtainMessage(7, i3, -1, chcVar));
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        j01 j01Var = this.F;
        synchronized (j01Var.i) {
            j01Var.j = null;
        }
        j01 j01Var2 = this.F;
        int i = this.D;
        ybc ybcVar = j01Var2.g;
        ybcVar.sendMessage(ybcVar.obtainMessage(6, i, 1));
    }
}
