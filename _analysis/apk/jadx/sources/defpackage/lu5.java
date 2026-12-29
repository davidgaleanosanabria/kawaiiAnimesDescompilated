package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class lu5 {
    public final /* synthetic */ byte a;
    public int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public Object g;
    public Object h;

    public lu5(ku5 ku5Var, nv6 nv6Var, String[] strArr, String[] strArr2, String[] strArr3, String str, int i) {
        this.a = (byte) 0;
        ku5Var.getClass();
        this.c = ku5Var;
        this.d = nv6Var;
        this.e = strArr;
        this.f = strArr2;
        this.g = strArr3;
        this.h = str;
        this.b = i;
    }

    public final void a() {
        int iA = ((tu8) this.e).a((Context) this.c);
        if (this.b != iA) {
            this.b = iA;
            ((ac3) ((b7) this.d).E).c(this, iA);
        }
    }

    public final int b() {
        tu8 tu8Var = (tu8) this.e;
        Context context = (Context) this.c;
        this.b = tu8Var.a(context);
        IntentFilter intentFilter = new IntentFilter();
        int i = tu8Var.D;
        if ((i & 1) != 0) {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            connectivityManager.getClass();
            vu8 vu8Var = new vu8(this);
            this.h = vu8Var;
            connectivityManager.registerDefaultNetworkCallback(vu8Var);
        }
        if ((i & 8) != 0) {
            intentFilter.addAction("android.intent.action.ACTION_POWER_CONNECTED");
            intentFilter.addAction("android.intent.action.ACTION_POWER_DISCONNECTED");
        }
        if ((i & 4) != 0) {
            intentFilter.addAction("android.os.action.DEVICE_IDLE_MODE_CHANGED");
        }
        if ((i & 16) != 0) {
            intentFilter.addAction("android.intent.action.DEVICE_STORAGE_LOW");
            intentFilter.addAction("android.intent.action.DEVICE_STORAGE_OK");
        }
        dn0 dn0Var = new dn0(this, (byte) 3);
        this.g = dn0Var;
        context.registerReceiver(dn0Var, intentFilter, null, (Handler) this.f);
        return this.b;
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                return ((ku5) this.c) + " version=" + ((nv6) this.d);
            default:
                return super.toString();
        }
    }

    public lu5(Context context, b7 b7Var, tu8 tu8Var) {
        this.a = (byte) 1;
        this.c = context.getApplicationContext();
        this.d = b7Var;
        this.e = tu8Var;
        this.f = iib.p(null);
    }
}
