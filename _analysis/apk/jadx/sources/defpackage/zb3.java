package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class zb3 extends Thread {
    public final ic3 D;
    public final vc3 E;
    public final ec3 F;
    public final boolean G;
    public final int H;
    public volatile xb3 I;
    public volatile boolean J;
    public Exception K;
    public long L = -1;

    public zb3(ic3 ic3Var, vc3 vc3Var, ec3 ec3Var, boolean z, int i, xb3 xb3Var) {
        this.D = ic3Var;
        this.E = vc3Var;
        this.F = ec3Var;
        this.G = z;
        this.H = i;
        this.I = xb3Var;
    }

    public final void a(boolean z) {
        if (z) {
            this.I = null;
        }
        if (this.J) {
            return;
        }
        this.J = true;
        this.E.cancel();
        interrupt();
    }

    public final void b(long j, long j2, float f) {
        this.F.a = j2;
        this.F.b = f;
        if (j != this.L) {
            this.L = j;
            xb3 xb3Var = this.I;
            if (xb3Var != null) {
                xb3Var.obtainMessage(11, (int) (j >> 32), (int) j, this).sendToTarget();
            }
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        try {
            if (this.G) {
                this.E.remove();
            } else {
                long j = -1;
                int i = 0;
                while (!this.J) {
                    try {
                        this.E.a(this);
                        break;
                    } catch (IOException e) {
                        if (!this.J) {
                            long j2 = this.F.a;
                            if (j2 != j) {
                                i = 0;
                                j = j2;
                            }
                            int i2 = i + 1;
                            if (i2 > this.H) {
                                throw e;
                            }
                            Thread.sleep(Math.min(i * 1000, 5000));
                            i = i2;
                        }
                    }
                }
            }
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        } catch (Exception e2) {
            this.K = e2;
        }
        xb3 xb3Var = this.I;
        if (xb3Var != null) {
            xb3Var.obtainMessage(10, this).sendToTarget();
        }
    }
}
