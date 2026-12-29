package defpackage;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class k96 extends Service implements b96 {
    private final yg9 dispatcher = new yg9(this);

    @Override // defpackage.b96
    public w76 getLifecycle() {
        return this.dispatcher.a;
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        intent.getClass();
        yg9 yg9Var = this.dispatcher;
        yg9Var.getClass();
        yg9Var.a(u76.ON_START);
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        yg9 yg9Var = this.dispatcher;
        yg9Var.getClass();
        yg9Var.a(u76.ON_CREATE);
        super.onCreate();
    }

    @Override // android.app.Service
    public void onDestroy() {
        yg9 yg9Var = this.dispatcher;
        yg9Var.getClass();
        yg9Var.a(u76.ON_STOP);
        yg9Var.a(u76.ON_DESTROY);
        super.onDestroy();
    }

    @Override // android.app.Service
    @z03
    public void onStart(Intent intent, int i) {
        yg9 yg9Var = this.dispatcher;
        yg9Var.getClass();
        yg9Var.a(u76.ON_START);
        super.onStart(intent, i);
    }
}
