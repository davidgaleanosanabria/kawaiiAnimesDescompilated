package defpackage;

import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class aq9 implements ct2 {
    public final zp9 a;
    public final gt2[] e;
    public final ht2[] f;
    public int g;
    public int h;
    public gt2 i;
    public et2 j;
    public boolean k;
    public boolean l;
    public final Object b = new Object();
    public long m = -9223372036854775807L;
    public final ArrayDeque c = new ArrayDeque();
    public final ArrayDeque d = new ArrayDeque();

    public aq9(gt2[] gt2VarArr, ht2[] ht2VarArr) {
        this.e = gt2VarArr;
        this.g = gt2VarArr.length;
        for (int i = 0; i < this.g; i++) {
            this.e[i] = f();
        }
        this.f = ht2VarArr;
        this.h = ht2VarArr.length;
        for (int i2 = 0; i2 < this.h; i2++) {
            this.f[i2] = g();
        }
        zp9 zp9Var = new zp9(this);
        this.a = zp9Var;
        zp9Var.start();
    }

    @Override // defpackage.ct2
    public final void a(long j) {
        synchronized (this.b) {
            i6c.z(this.g == this.e.length || this.k);
            this.m = j;
        }
    }

    @Override // defpackage.ct2
    public final Object d() {
        gt2 gt2Var;
        synchronized (this.b) {
            et2 et2Var = this.j;
            if (et2Var != null) {
                throw et2Var;
            }
            i6c.z(this.i == null);
            int i = this.g;
            if (i == 0) {
                gt2Var = null;
            } else {
                gt2[] gt2VarArr = this.e;
                int i2 = i - 1;
                this.g = i2;
                gt2Var = gt2VarArr[i2];
            }
            this.i = gt2Var;
        }
        return gt2Var;
    }

    public gt2 f() {
        return new gt2(1);
    }

    @Override // defpackage.ct2
    public final void flush() {
        synchronized (this.b) {
            this.k = true;
            gt2 gt2Var = this.i;
            if (gt2Var != null) {
                gt2Var.d();
                gt2[] gt2VarArr = this.e;
                int i = this.g;
                this.g = i + 1;
                gt2VarArr[i] = gt2Var;
                this.i = null;
            }
            while (!this.c.isEmpty()) {
                gt2 gt2Var2 = (gt2) this.c.removeFirst();
                gt2Var2.d();
                gt2[] gt2VarArr2 = this.e;
                int i2 = this.g;
                this.g = i2 + 1;
                gt2VarArr2[i2] = gt2Var2;
            }
            while (!this.d.isEmpty()) {
                ((ht2) this.d.removeFirst()).e();
            }
        }
    }

    public abstract ht2 g();

    public et2 h(Throwable th) {
        return new a25("Unexpected decode error", th);
    }

    public abstract et2 i(gt2 gt2Var, ht2 ht2Var, boolean z);

    public final boolean j() {
        boolean z;
        et2 et2VarH;
        synchronized (this.b) {
            while (!this.l) {
                if (!this.c.isEmpty() && this.h > 0) {
                    break;
                }
                this.b.wait();
            }
            if (this.l) {
                return false;
            }
            gt2 gt2Var = (gt2) this.c.removeFirst();
            ht2[] ht2VarArr = this.f;
            int i = this.h - 1;
            this.h = i;
            ht2 ht2Var = ht2VarArr[i];
            boolean z2 = this.k;
            this.k = false;
            if (gt2Var.c(4)) {
                ht2Var.a(4);
            } else {
                ht2Var.F = gt2Var.J;
                if (gt2Var.c(134217728)) {
                    ht2Var.a(134217728);
                }
                long j = gt2Var.J;
                synchronized (this.b) {
                    long j2 = this.m;
                    z = j2 == -9223372036854775807L || j >= j2;
                }
                if (!z) {
                    ht2Var.G = true;
                }
                try {
                    et2VarH = i(gt2Var, ht2Var, z2);
                } catch (OutOfMemoryError e) {
                    et2VarH = h(e);
                } catch (RuntimeException e2) {
                    et2VarH = h(e2);
                }
                if (et2VarH != null) {
                    synchronized (this.b) {
                        this.j = et2VarH;
                    }
                    return false;
                }
            }
            synchronized (this.b) {
                if (this.k || ht2Var.G) {
                    ht2Var.e();
                } else {
                    this.d.addLast(ht2Var);
                }
                gt2Var.d();
                gt2[] gt2VarArr = this.e;
                int i2 = this.g;
                this.g = i2 + 1;
                gt2VarArr[i2] = gt2Var;
            }
            return true;
        }
    }

    @Override // defpackage.ct2
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public final ht2 c() {
        synchronized (this.b) {
            et2 et2Var = this.j;
            if (et2Var != null) {
                throw et2Var;
            }
            if (this.d.isEmpty()) {
                return null;
            }
            return (ht2) this.d.removeFirst();
        }
    }

    @Override // defpackage.ct2
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public final void e(gt2 gt2Var) {
        synchronized (this.b) {
            et2 et2Var = this.j;
            if (et2Var != null) {
                throw et2Var;
            }
            i6c.p(gt2Var == this.i);
            this.c.addLast(gt2Var);
            if (!this.c.isEmpty() && this.h > 0) {
                this.b.notify();
            }
            this.i = null;
        }
    }

    public final void m(ht2 ht2Var) {
        synchronized (this.b) {
            ht2Var.d();
            ht2[] ht2VarArr = this.f;
            int i = this.h;
            this.h = i + 1;
            ht2VarArr[i] = ht2Var;
            if (!this.c.isEmpty() && this.h > 0) {
                this.b.notify();
            }
        }
    }

    @Override // defpackage.ct2
    public final void release() {
        synchronized (this.b) {
            this.l = true;
            this.b.notify();
        }
        try {
            this.a.join();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }
}
