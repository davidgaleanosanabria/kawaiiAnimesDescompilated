package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class ym4 extends zk2 implements hz2 {
    public final Handler D;
    public final String E;
    public final boolean F;
    public final ym4 G;

    public ym4(Handler handler, String str, boolean z) {
        this.D = handler;
        this.E = str;
        this.F = z;
        this.G = z ? this : new ym4(handler, str, true);
    }

    @Override // defpackage.hz2
    public final w83 b(long j, Runnable runnable, xk2 xk2Var) {
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.D.postDelayed(runnable, j)) {
            return new xm4(this, runnable, (byte) 0);
        }
        i(xk2Var, runnable);
        return vc7.D;
    }

    @Override // defpackage.hz2
    public final void d(long j, rj1 rj1Var) {
        l8 l8Var = new l8(rj1Var, this, (byte) 26);
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.D.postDelayed(l8Var, j)) {
            rj1Var.w(new y03((Object) this, (Object) l8Var, (byte) 11));
        } else {
            i(rj1Var.H, l8Var);
        }
    }

    @Override // defpackage.zk2
    public final void dispatch(xk2 xk2Var, Runnable runnable) {
        if (this.D.post(runnable)) {
            return;
        }
        i(xk2Var, runnable);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ym4)) {
            return false;
        }
        ym4 ym4Var = (ym4) obj;
        return ym4Var.D == this.D && ym4Var.F == this.F;
    }

    public final int hashCode() {
        return System.identityHashCode(this.D) ^ (this.F ? 1231 : 1237);
    }

    public final void i(xk2 xk2Var, Runnable runnable) {
        qh8.h(xk2Var, new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed"));
        ex2 ex2Var = q73.a;
        xv2.D.dispatch(xk2Var, runnable);
    }

    @Override // defpackage.zk2
    public final boolean isDispatchNeeded(xk2 xk2Var) {
        return (this.F && vc5.c(Looper.myLooper(), this.D.getLooper())) ? false : true;
    }

    @Override // defpackage.zk2
    public final zk2 limitedParallelism(int i, String str) {
        qh0.k(i);
        return str != null ? new u47(this, str) : this;
    }

    @Override // defpackage.zk2
    public final String toString() {
        ym4 ym4Var;
        String str;
        ex2 ex2Var = q73.a;
        ym4 ym4Var2 = vj6.a;
        if (this == ym4Var2) {
            str = "Dispatchers.Main";
        } else {
            try {
                ym4Var = ym4Var2.G;
            } catch (UnsupportedOperationException unused) {
                ym4Var = null;
            }
            str = this == ym4Var ? "Dispatchers.Main.immediate" : null;
        }
        if (str != null) {
            return str;
        }
        String string = this.E;
        if (string == null) {
            string = this.D.toString();
        }
        return this.F ? ll7.w(string, ".immediate") : string;
    }

    public ym4(Handler handler) {
        this(handler, null, false);
    }
}
