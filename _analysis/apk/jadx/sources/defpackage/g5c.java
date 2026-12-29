package defpackage;

import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class g5c implements zi7, qi7, ni7 {
    public final Object D = new Object();
    public final int E;
    public final qxc F;
    public int G;
    public int H;
    public int I;
    public Exception J;
    public boolean K;

    public g5c(int i, qxc qxcVar) {
        this.E = i;
        this.F = qxcVar;
    }

    public final void a() {
        int i = this.G;
        int i2 = this.H;
        int i3 = i + i2 + this.I;
        int i4 = this.E;
        if (i3 == i4) {
            Exception exc = this.J;
            qxc qxcVar = this.F;
            if (exc == null) {
                if (this.K) {
                    qxcVar.r();
                    return;
                } else {
                    qxcVar.o(null);
                    return;
                }
            }
            int length = String.valueOf(i2).length();
            StringBuilder sb = new StringBuilder(String.valueOf(i4).length() + length + 8 + 24);
            sb.append(i2);
            sb.append(" out of ");
            sb.append(i4);
            sb.append(" underlying tasks failed");
            qxcVar.q(new ExecutionException(sb.toString(), this.J));
        }
    }

    @Override // defpackage.ni7
    public final void e() {
        synchronized (this.D) {
            this.I++;
            this.K = true;
            a();
        }
    }

    @Override // defpackage.zi7
    public final void h(Object obj) {
        synchronized (this.D) {
            this.G++;
            a();
        }
    }

    @Override // defpackage.qi7
    public final void s(Exception exc) {
        synchronized (this.D) {
            this.H++;
            this.J = exc;
            a();
        }
    }
}
