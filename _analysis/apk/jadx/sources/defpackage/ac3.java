package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;
import android.os.Handler;
import android.os.HandlerThread;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ac3 {
    public static final tu8 o = new tu8(1);
    public final Context a;
    public final lu2 b;
    public final xb3 c;
    public final b7 d;
    public int f;
    public int g;
    public boolean h;
    public int k;
    public boolean l;
    public lu5 n;
    public byte j = 3;
    public boolean i = true;
    public List m = Collections.EMPTY_LIST;
    public final CopyOnWriteArraySet e = new CopyOnWriteArraySet();

    public ac3(Context context, lu2 lu2Var, yx1 yx1Var) {
        this.a = context.getApplicationContext();
        this.b = lu2Var;
        Handler handlerP = iib.p(new tb3(this, (byte) 1));
        HandlerThread handlerThread = new HandlerThread("ExoPlayer:DownloadManager");
        handlerThread.start();
        xb3 xb3Var = new xb3(handlerThread, lu2Var, yx1Var, handlerP, this.j, this.i);
        this.c = xb3Var;
        b7 b7Var = new b7(this, (byte) 20);
        this.d = b7Var;
        lu5 lu5Var = new lu5(context, b7Var, o);
        this.n = lu5Var;
        int iB = lu5Var.b();
        this.k = iB;
        this.f = 1;
        xb3Var.obtainMessage(1, iB, 0).sendToTarget();
    }

    public final void a(ic3 ic3Var, int i) {
        this.f++;
        this.c.obtainMessage(7, i, 0, ic3Var).sendToTarget();
    }

    public final void b() {
        Iterator it = this.e.iterator();
        while (it.hasNext()) {
            ((yb3) it.next()).e(this, this.l);
        }
    }

    public final void c(lu5 lu5Var, int i) {
        Object obj = lu5Var.e;
        if (this.k != i) {
            this.k = i;
            this.f++;
            this.c.obtainMessage(3, i, 0).sendToTarget();
        }
        boolean zI = i();
        Iterator it = this.e.iterator();
        while (it.hasNext()) {
            ((yb3) it.next()).c();
        }
        if (zI) {
            b();
        }
    }

    public final void d(String str) {
        this.f++;
        this.c.obtainMessage(8, str).sendToTarget();
    }

    public final void e(boolean z) {
        if (this.i != z) {
            this.i = z;
            this.f++;
            this.c.obtainMessage(2, z ? 1 : 0, 0).sendToTarget();
            boolean zI = i();
            Iterator it = this.e.iterator();
            while (it.hasNext()) {
                ((yb3) it.next()).getClass();
            }
            if (zI) {
                b();
            }
        }
    }

    public final void f() {
        if (this.j == 2) {
            return;
        }
        this.j = (byte) 2;
        this.f++;
        this.c.obtainMessage(5, 2, 0).sendToTarget();
    }

    public final void g(tu8 tu8Var) {
        if (tu8Var.equals((tu8) this.n.e)) {
            return;
        }
        lu5 lu5Var = this.n;
        Context context = (Context) lu5Var.c;
        dn0 dn0Var = (dn0) lu5Var.g;
        dn0Var.getClass();
        context.unregisterReceiver(dn0Var);
        lu5Var.g = null;
        if (((vu8) lu5Var.h) != null) {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            connectivityManager.getClass();
            vu8 vu8Var = (vu8) lu5Var.h;
            vu8Var.getClass();
            connectivityManager.unregisterNetworkCallback(vu8Var);
            lu5Var.h = null;
        }
        lu5 lu5Var2 = new lu5(this.a, this.d, tu8Var);
        this.n = lu5Var2;
        c(this.n, lu5Var2.b());
    }

    public final void h(String str, int i) {
        this.f++;
        this.c.obtainMessage(4, i, 0, str).sendToTarget();
    }

    public final boolean i() {
        boolean z;
        if (!this.i && this.k != 0) {
            int i = 0;
            while (true) {
                if (i >= this.m.size()) {
                    z = false;
                    break;
                }
                if (((kb3) this.m.get(i)).b == 0) {
                    z = true;
                    break;
                }
                i++;
            }
        } else {
            z = false;
            break;
        }
        boolean z2 = this.l != z;
        this.l = z;
        return z2;
    }
}
