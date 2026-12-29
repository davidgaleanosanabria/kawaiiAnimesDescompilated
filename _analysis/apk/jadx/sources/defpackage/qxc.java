package defpackage;

import com.google.android.gms.tasks.Task;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class qxc extends Task {
    public final Object a = new Object();
    public final ll0 b = new ll0((byte) 9);
    public boolean c;
    public volatile boolean d;
    public Object e;
    public Exception f;

    @Override // com.google.android.gms.tasks.Task
    public final qxc a(qi7 qi7Var) {
        b(vda.a, qi7Var);
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    public final qxc b(Executor executor, qi7 qi7Var) {
        this.b.q(new oic(executor, qi7Var));
        t();
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    public final qxc c(zi7 zi7Var) {
        d(vda.a, zi7Var);
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    public final qxc d(Executor executor, zi7 zi7Var) {
        this.b.q(new oic(executor, zi7Var));
        t();
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    public final qxc e(Executor executor, nj2 nj2Var) {
        qxc qxcVar = new qxc();
        this.b.q(new oec(executor, nj2Var, qxcVar, (byte) 1));
        t();
        return qxcVar;
    }

    @Override // com.google.android.gms.tasks.Task
    public final Exception f() {
        Exception exc;
        synchronized (this.a) {
            exc = this.f;
        }
        return exc;
    }

    @Override // com.google.android.gms.tasks.Task
    public final Object g() {
        Object obj;
        synchronized (this.a) {
            c6c.n("Task is not yet complete", this.c);
            if (this.d) {
                throw new CancellationException("Task is already canceled.");
            }
            Exception exc = this.f;
            if (exc != null) {
                throw new x19(exc);
            }
            obj = this.e;
        }
        return obj;
    }

    @Override // com.google.android.gms.tasks.Task
    public final boolean h() {
        boolean z;
        synchronized (this.a) {
            z = this.c;
        }
        return z;
    }

    @Override // com.google.android.gms.tasks.Task
    public final boolean i() {
        boolean z;
        synchronized (this.a) {
            z = false;
            if (this.c && !this.d && this.f == null) {
                z = true;
            }
        }
        return z;
    }

    public final qxc j(oi7 oi7Var) {
        this.b.q(new oic(vda.a, oi7Var));
        t();
        return this;
    }

    public final qxc k(Executor executor, oi7 oi7Var) {
        this.b.q(new oic(executor, oi7Var));
        t();
        return this;
    }

    public final qxc l(Executor executor, nj2 nj2Var) {
        qxc qxcVar = new qxc();
        this.b.q(new oec(executor, nj2Var, qxcVar, (byte) 0));
        t();
        return qxcVar;
    }

    public final qxc m(m8a m8aVar) {
        tt3 tt3Var = vda.a;
        qxc qxcVar = new qxc();
        this.b.q(new oic(tt3Var, m8aVar, qxcVar));
        t();
        return qxcVar;
    }

    public final qxc n(Executor executor, m8a m8aVar) {
        qxc qxcVar = new qxc();
        this.b.q(new oic(executor, m8aVar, qxcVar));
        t();
        return qxcVar;
    }

    public final void o(Object obj) {
        synchronized (this.a) {
            s();
            this.c = true;
            this.e = obj;
        }
        this.b.r(this);
    }

    public final boolean p(Object obj) {
        synchronized (this.a) {
            if (this.c) {
                return false;
            }
            this.c = true;
            this.e = obj;
            this.b.r(this);
            return true;
        }
    }

    public final void q(Exception exc) {
        c6c.m(exc, "Exception must not be null");
        synchronized (this.a) {
            s();
            this.c = true;
            this.f = exc;
        }
        this.b.r(this);
    }

    public final void r() {
        synchronized (this.a) {
            if (this.c) {
                return;
            }
            this.c = true;
            this.d = true;
            this.b.r(this);
        }
    }

    public final void s() {
        String strConcat;
        if (this.c) {
            if (!h()) {
                throw new IllegalStateException("DuplicateTaskCompletionException can only be created from completed Task.");
            }
            Exception excF = f();
            if (excF != null) {
                strConcat = "failure";
            } else if (i()) {
                strConcat = "result ".concat(String.valueOf(g()));
            } else {
                strConcat = this.d ? "cancellation" : "unknown issue";
            }
        }
    }

    public final void t() {
        synchronized (this.a) {
            if (this.c) {
                this.b.r(this);
            }
        }
    }
}
