package defpackage;

import android.os.Handler;
import android.view.Choreographer;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class r20 extends zk2 {
    public static final yz5 N = hib.D(e66.D, new q4(12));
    public static final yc O = new yc(4);
    public final Choreographer D;
    public final Handler E;
    public boolean J;
    public boolean K;
    public final t20 M;
    public final Object F = new Object();
    public final aj0 G = new aj0();
    public ArrayList H = new ArrayList();
    public ArrayList I = new ArrayList();
    public final q20 L = new q20(this);

    public r20(Choreographer choreographer, Handler handler) {
        this.D = choreographer;
        this.E = handler;
        this.M = new t20(choreographer, this);
    }

    @Override // defpackage.zk2
    public final void dispatch(xk2 xk2Var, Runnable runnable) {
        synchronized (this.F) {
            this.G.addLast(runnable);
            if (!this.J) {
                this.J = true;
                this.E.post(this.L);
                if (!this.K) {
                    this.K = true;
                    this.D.postFrameCallback(this.L);
                }
            }
        }
    }

    public final void i() {
        Runnable runnable;
        boolean z;
        do {
            synchronized (this.F) {
                aj0 aj0Var = this.G;
                runnable = (Runnable) (aj0Var.isEmpty() ? null : aj0Var.removeFirst());
            }
            while (runnable != null) {
                runnable.run();
                synchronized (this.F) {
                    aj0 aj0Var2 = this.G;
                    runnable = (Runnable) (aj0Var2.isEmpty() ? null : aj0Var2.removeFirst());
                }
            }
            synchronized (this.F) {
                if (this.G.isEmpty()) {
                    z = false;
                    this.J = false;
                } else {
                    z = true;
                }
            }
        } while (z);
    }
}
