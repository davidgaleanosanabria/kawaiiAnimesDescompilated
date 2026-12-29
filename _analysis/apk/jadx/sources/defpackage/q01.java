package defpackage;

import android.os.SystemClock;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class q01 implements qv3 {
    public static final hl g = new hl(3);
    public final tta a;
    public final int b;
    public final int[] c;
    public final wb4[] d;
    public final long[] e;
    public int f;

    public q01(tta ttaVar, int[] iArr, Object obj) {
        wb4[] wb4VarArr;
        int i = 0;
        i6c.z(iArr.length > 0);
        ttaVar.getClass();
        this.a = ttaVar;
        int length = iArr.length;
        this.b = length;
        this.d = new wb4[length];
        int i2 = 0;
        while (true) {
            int length2 = iArr.length;
            wb4VarArr = this.d;
            if (i2 >= length2) {
                break;
            }
            wb4VarArr[i2] = ttaVar.d[iArr[i2]];
            i2++;
        }
        Arrays.sort(wb4VarArr, g);
        this.c = new int[this.b];
        while (true) {
            int i3 = this.b;
            if (i >= i3) {
                this.e = new long[i3];
                return;
            } else {
                this.c[i] = ttaVar.a(this.d[i]);
                i++;
            }
        }
    }

    @Override // defpackage.qv3
    public final boolean a(int i, long j) {
        return this.e[i] > j;
    }

    @Override // defpackage.qv3
    public final tta c() {
        return this.a;
    }

    @Override // defpackage.qv3
    public final void e() {
        Arrays.fill(this.e, 0L);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            q01 q01Var = (q01) obj;
            if (this.a.equals(q01Var.a) && Arrays.equals(this.c, q01Var.c)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.qv3
    public final wb4 h(int i) {
        return this.d[i];
    }

    public final int hashCode() {
        int i = this.f;
        if (i != 0) {
            return i;
        }
        int iHashCode = Arrays.hashCode(this.c) + (System.identityHashCode(this.a) * 31);
        this.f = iHashCode;
        return iHashCode;
    }

    @Override // defpackage.qv3
    public final int j(int i) {
        return this.c[i];
    }

    @Override // defpackage.qv3
    public int k(long j, List list) {
        return list.size();
    }

    @Override // defpackage.qv3
    public final int length() {
        return this.c.length;
    }

    @Override // defpackage.qv3
    public final int m() {
        return this.c[d()];
    }

    @Override // defpackage.qv3
    public final wb4 n() {
        return this.d[d()];
    }

    @Override // defpackage.qv3
    public final boolean p(int i, long j) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean zA = a(i, jElapsedRealtime);
        int i2 = 0;
        while (i2 < this.b && !zA) {
            zA = (i2 == i || a(i2, jElapsedRealtime)) ? false : true;
            i2++;
        }
        if (!zA) {
            return false;
        }
        long[] jArr = this.e;
        jArr[i] = Math.max(jArr[i], iib.a(jElapsedRealtime, j));
        return true;
    }

    @Override // defpackage.qv3
    public final int u(int i) {
        for (int i2 = 0; i2 < this.b; i2++) {
            if (this.c[i2] == i) {
                return i2;
            }
        }
        return -1;
    }

    @Override // defpackage.qv3
    public void i() {
    }

    @Override // defpackage.qv3
    public void l() {
    }

    @Override // defpackage.qv3
    public final void g(boolean z) {
    }

    @Override // defpackage.qv3
    public void q(float f) {
    }
}
