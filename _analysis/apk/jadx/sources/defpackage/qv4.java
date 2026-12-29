package defpackage;

import java.io.IOException;
import java.util.ArrayDeque;
import java.util.TimeZone;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class qv4 implements ow9 {
    public final int D;
    public final jv4 E;
    public final r31 F;
    public long G;
    public long H;
    public final ArrayDeque I;
    public boolean J;
    public final ov4 K;
    public final nv4 L;
    public final pv4 M;
    public final pv4 N;
    public jr3 O;
    public IOException P;

    public qv4(int i, jv4 jv4Var, boolean z, boolean z2, go4 go4Var) {
        jv4Var.getClass();
        this.D = i;
        this.E = jv4Var;
        this.F = new r31(i);
        this.H = jv4Var.U.a();
        ArrayDeque arrayDeque = new ArrayDeque();
        this.I = arrayDeque;
        this.K = new ov4(this, jv4Var.T.a(), z2);
        this.L = new nv4(this, z);
        this.M = new pv4(this);
        this.N = new pv4(this);
        if (go4Var == null) {
            if (h()) {
                return;
            }
            fi3.n("remotely-initiated streams should have headers");
            throw null;
        }
        if (h()) {
            fi3.n("locally-initiated streams shouldn't have headers yet");
            throw null;
        }
        arrayDeque.add(go4Var);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0019  */
    public final void a() {
        boolean z;
        boolean zI;
        TimeZone timeZone = myb.a;
        synchronized (this) {
            ov4 ov4Var = this.K;
            if (ov4Var.E || !ov4Var.H) {
                z = false;
            } else {
                nv4 nv4Var = this.L;
                if (nv4Var.D || nv4Var.F) {
                    z = true;
                } else {
                    z = false;
                }
            }
            zI = i();
        }
        if (z) {
            c(jr3.CANCEL, null);
        } else {
            if (zI) {
                return;
            }
            this.E.e(this.D);
        }
    }

    public final void b() throws IOException {
        nv4 nv4Var = this.L;
        if (nv4Var.F) {
            l24.j("stream closed");
            return;
        }
        if (nv4Var.D) {
            l24.j("stream finished");
            return;
        }
        if (g() != null) {
            IOException iOException = this.P;
            if (iOException != null) {
                throw iOException;
            }
            jr3 jr3VarG = g();
            jr3VarG.getClass();
            throw new n3a(jr3VarG);
        }
    }

    public final void c(jr3 jr3Var, IOException iOException) {
        if (e(jr3Var, iOException)) {
            jv4 jv4Var = this.E;
            jv4Var.getClass();
            jv4Var.Z.m(this.D, jr3Var);
        }
    }

    @Override // defpackage.ow9
    public final void cancel() {
        f(jr3.CANCEL);
    }

    @Override // defpackage.ow9
    public final jx9 d() {
        return this.K;
    }

    public final boolean e(jr3 jr3Var, IOException iOException) {
        TimeZone timeZone = myb.a;
        synchronized (this) {
            if (g() == null) {
                this.O = jr3Var;
                this.P = iOException;
                notifyAll();
                if (!this.K.E || !this.L.D) {
                    this.E.e(this.D);
                    return true;
                }
            }
            return false;
        }
    }

    public final void f(jr3 jr3Var) {
        if (e(jr3Var, null)) {
            this.E.m(this.D, jr3Var);
        }
    }

    public final jr3 g() {
        jr3 jr3Var;
        synchronized (this) {
            jr3Var = this.O;
        }
        return jr3Var;
    }

    public final boolean h() {
        boolean z = (this.D & 1) == 1;
        this.E.getClass();
        return true == z;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x001c A[Catch: all -> 0x0025, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0008, B:7:0x000e, B:9:0x0012, B:11:0x0018, B:13:0x001c), top: B:23:0x0001 }] */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x001e, code lost:
    
        if (r3.J == false) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean i() {
        /*
            r3 = this;
            monitor-enter(r3)
            jr3 r0 = r3.g()     // Catch: java.lang.Throwable -> L25
            r1 = 0
            if (r0 != 0) goto L20
            ov4 r0 = r3.K     // Catch: java.lang.Throwable -> L25
            boolean r2 = r0.E     // Catch: java.lang.Throwable -> L25
            if (r2 != 0) goto L12
            boolean r0 = r0.H     // Catch: java.lang.Throwable -> L25
            if (r0 == 0) goto L22
        L12:
            nv4 r0 = r3.L     // Catch: java.lang.Throwable -> L25
            boolean r2 = r0.D     // Catch: java.lang.Throwable -> L25
            if (r2 != 0) goto L1c
            boolean r0 = r0.F     // Catch: java.lang.Throwable -> L25
            if (r0 == 0) goto L22
        L1c:
            boolean r0 = r3.J     // Catch: java.lang.Throwable -> L25
            if (r0 == 0) goto L22
        L20:
            monitor-exit(r3)
            return r1
        L22:
            monitor-exit(r3)
            r3 = 1
            return r3
        L25:
            r0 = move-exception
            monitor-exit(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qv4.i():boolean");
    }

    public final void j(go4 go4Var, boolean z) {
        boolean zI;
        go4Var.getClass();
        TimeZone timeZone = myb.a;
        synchronized (this) {
            if (this.J && go4Var.e(":status") == null && go4Var.e(":method") == null) {
                this.K.getClass();
            } else {
                this.J = true;
                this.I.add(go4Var);
            }
            if (z) {
                this.K.E = true;
            }
            zI = i();
            notifyAll();
        }
        if (zI) {
            return;
        }
        this.E.e(this.D);
    }

    @Override // defpackage.ow9
    public final gr9 q() {
        return this.L;
    }
}
