package defpackage;

import android.os.SystemClock;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class f71 implements lh7, pkb {
    public long D;
    public long E;
    public Object F;
    public Object G;

    public f71(long j, int i) {
        i6c.z(((uf) this.F) == null);
        this.D = j;
        this.E = j + ((long) i);
    }

    @Override // defpackage.pkb
    public final boolean a() {
        return true;
    }

    @Override // defpackage.lh7
    public final long b(ox3 ox3Var) {
        long j = this.E;
        if (j < 0) {
            return -1L;
        }
        long j2 = -(j + 2);
        this.E = -1L;
        return j2;
    }

    public final void c(Object obj, Object obj2, on8 on8Var) {
        on8 on8Var2 = (on8) obj2;
        ((c72) ((zn0) this.G).b).f((dt6) obj, on8Var2.a, on8Var2.b, on8Var2.c);
    }

    public final long d() {
        long j = this.E;
        if (j != -1) {
            return j;
        }
        long jK = 0;
        for (Map.Entry entry : ((LinkedHashMap) this.F).entrySet()) {
            jK += k(entry.getKey(), entry.getValue());
        }
        this.E = jK;
        return jK;
    }

    @Override // defpackage.pkb
    public final long e(l60 l60Var, l60 l60Var2, l60 l60Var3) {
        return Long.MAX_VALUE;
    }

    @Override // defpackage.lh7
    public final ta9 f() {
        i6c.z(this.D != -1);
        return new xw0((e34) this.F, this.D, (byte) 1);
    }

    @Override // defpackage.pkb
    public final l60 g(long j, l60 l60Var, l60 l60Var2, l60 l60Var3) {
        return ((rkb) this.F).g(i(j), l60Var, l60Var2, j(j, l60Var, l60Var3, l60Var2));
    }

    @Override // defpackage.lh7
    public final void h(long j) {
        long[] jArr = (long[]) ((b85) this.G).E;
        this.E = jArr[iib.f(jArr, j, true)];
    }

    public final long i(long j) {
        long j2 = j + this.E;
        if (j2 <= 0) {
            return 0L;
        }
        long j3 = this.D;
        long j4 = j2 / j3;
        return (((xt8) this.G) == xt8.D || j4 % 2 == 0) ? j2 - (j4 * j3) : ((j4 + 1) * j3) - j2;
    }

    public final l60 j(long j, l60 l60Var, l60 l60Var2, l60 l60Var3) {
        long j2 = this.E;
        long j3 = j + j2;
        long j4 = this.D;
        return j3 > j4 ? ((rkb) this.F).g(j4 - j2, l60Var, l60Var3, l60Var2) : l60Var2;
    }

    public final long k(Object obj, Object obj2) throws Exception {
        try {
            long j = ((on8) obj2).c;
            if (j >= 0) {
                return j;
            }
            throw new IllegalStateException(("sizeOf(" + obj + ", " + obj2 + ") returned a negative value: " + j).toString());
        } catch (Exception e) {
            this.E = -1L;
            throw e;
        }
    }

    public final void l(Exception exc) {
        boolean z;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (((Exception) this.F) == null) {
            this.F = exc;
        }
        if (this.D == -9223372036854775807L) {
            ((au2) this.G).s.getClass();
            synchronized (uo0.r) {
                z = uo0.t > 0;
            }
            if (!z) {
                this.D = 200 + jElapsedRealtime;
            }
        }
        long j = this.D;
        if (j == -9223372036854775807L || jElapsedRealtime < j) {
            this.E = jElapsedRealtime + 50;
            return;
        }
        Exception exc2 = (Exception) this.F;
        if (exc2 != exc) {
            exc2.addSuppressed(exc);
        }
        Exception exc3 = (Exception) this.F;
        this.F = null;
        this.D = -9223372036854775807L;
        this.E = -9223372036854775807L;
        throw exc3;
    }

    public final void m(long j) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.F;
        while (d() > j) {
            if (linkedHashMap.isEmpty()) {
                if (d() != 0) {
                    fi3.n("sizeOf() is returning inconsistent values");
                    return;
                }
                return;
            } else {
                Map.Entry entry = (Map.Entry) e02.r0(linkedHashMap.entrySet());
                Object key = entry.getKey();
                Object value = entry.getValue();
                linkedHashMap.remove(key);
                this.E = d() - k(key, value);
                c(key, value, null);
            }
        }
    }

    @Override // defpackage.pkb
    public final l60 s(long j, l60 l60Var, l60 l60Var2, l60 l60Var3) {
        return ((rkb) this.F).s(i(j), l60Var, l60Var2, j(j, l60Var, l60Var3, l60Var2));
    }

    public f71(au2 au2Var) {
        this.G = au2Var;
        this.D = -9223372036854775807L;
        this.E = -9223372036854775807L;
    }

    public f71(String str, byte[] bArr, long j, long j2) {
        this.F = str;
        this.G = bArr;
        this.D = j;
        this.E = j2;
    }
}
