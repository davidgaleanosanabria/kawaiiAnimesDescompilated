package defpackage;

import android.os.SystemClock;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class b0a implements sn6, skb {
    public boolean D;
    public long E;
    public long F;
    public Object G;

    @Override // defpackage.sn6
    public final void b(ix7 ix7Var) {
        if (this.D) {
            j(c());
        }
        this.G = ix7Var;
    }

    @Override // defpackage.sn6
    public final long c() {
        long j = this.E;
        if (!this.D) {
            return j;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.F;
        ix7 ix7Var = (ix7) this.G;
        return (ix7Var.a == 1.0f ? iib.M(jElapsedRealtime) : jElapsedRealtime * ((long) ix7Var.c)) + j;
    }

    @Override // defpackage.pkb
    public final long e(l60 l60Var, l60 l60Var2, l60 l60Var3) {
        return ((this.D ? 1L : 0L) * this.E) - this.F;
    }

    @Override // defpackage.sn6
    public final ix7 f() {
        return (ix7) this.G;
    }

    @Override // defpackage.pkb
    public final l60 g(long j, l60 l60Var, l60 l60Var2, l60 l60Var3) {
        return ((rkb) this.G).g(h(j), l60Var, l60Var2, i(j, l60Var, l60Var3, l60Var2));
    }

    public final long h(long j) {
        long j2 = this.E;
        long j3 = j + this.F;
        if (j3 <= 0) {
            return 0L;
        }
        return j3 - (Math.min(j3 / j2, (this.D ? 1L : 0L) - 1) * j2);
    }

    public final l60 i(long j, l60 l60Var, l60 l60Var2, l60 l60Var3) {
        long j2 = this.F;
        long j3 = j + j2;
        long j4 = this.E;
        return j3 > j4 ? g(j4 - j2, l60Var, l60Var2, l60Var3) : l60Var2;
    }

    public final void j(long j) {
        this.E = j;
        if (this.D) {
            this.F = SystemClock.elapsedRealtime();
        }
    }

    public final void k() {
        if (this.D) {
            return;
        }
        this.F = SystemClock.elapsedRealtime();
        this.D = true;
    }

    @Override // defpackage.pkb
    public final l60 s(long j, l60 l60Var, l60 l60Var2, l60 l60Var3) {
        return ((rkb) this.G).s(h(j), l60Var, l60Var2, i(j, l60Var, l60Var3, l60Var2));
    }
}
