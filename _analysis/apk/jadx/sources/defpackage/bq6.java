package defpackage;

import android.media.MediaRouter2;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class bq6 extends kq6 {
    public final String a;
    public final aq6 b;

    public bq6(String str, aq6 aq6Var) {
        this.a = str;
        this.b = aq6Var;
    }

    @Override // defpackage.kq6
    public final void f(int i) {
        aq6 aq6Var;
        String str = this.a;
        if (str == null || (aq6Var = this.b) == null) {
            return;
        }
        Messenger messenger = aq6Var.h;
        MediaRouter2.RoutingController routingController = aq6Var.g;
        if (routingController == null || routingController.isReleased() || messenger == null) {
            return;
        }
        int andIncrement = aq6Var.l.getAndIncrement();
        Message messageObtain = Message.obtain();
        messageObtain.what = 7;
        messageObtain.arg1 = andIncrement;
        Bundle bundle = new Bundle();
        bundle.putInt("volume", i);
        bundle.putString("routeId", str);
        messageObtain.setData(bundle);
        messageObtain.replyTo = aq6Var.i;
        try {
            messenger.send(messageObtain);
        } catch (DeadObjectException | RemoteException unused) {
        }
    }

    @Override // defpackage.kq6
    public final void i(int i) {
        aq6 aq6Var;
        String str = this.a;
        if (str == null || (aq6Var = this.b) == null) {
            return;
        }
        Messenger messenger = aq6Var.h;
        MediaRouter2.RoutingController routingController = aq6Var.g;
        if (routingController == null || routingController.isReleased() || messenger == null) {
            return;
        }
        int andIncrement = aq6Var.l.getAndIncrement();
        Message messageObtain = Message.obtain();
        messageObtain.what = 8;
        messageObtain.arg1 = andIncrement;
        Bundle bundle = new Bundle();
        bundle.putInt("volume", i);
        bundle.putString("routeId", str);
        messageObtain.setData(bundle);
        messageObtain.replyTo = aq6Var.i;
        try {
            messenger.send(messageObtain);
        } catch (DeadObjectException | RemoteException unused) {
        }
    }
}
