package defpackage;

import java.math.RoundingMode;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class zna {
    public long a;
    public long b;
    public long c;
    public final ThreadLocal d = new ThreadLocal();

    public zna(long j) {
        f(j);
    }

    public final synchronized long a(long j) {
        if (j == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        if (!e()) {
            long jLongValue = this.a;
            if (jLongValue == 9223372036854775806L) {
                Long l = (Long) this.d.get();
                l.getClass();
                jLongValue = l.longValue();
            }
            this.b = jLongValue - j;
            notifyAll();
        }
        this.c = j;
        return j + this.b;
    }

    public final synchronized long b(long j) {
        if (j == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        long j2 = this.c;
        if (j2 != -9223372036854775807L) {
            String str = iib.a;
            long jV = iib.V(j2, 90000L, 1000000L, RoundingMode.DOWN);
            long j3 = (4294967296L + jV) / 8589934592L;
            long j4 = ((j3 - 1) * 8589934592L) + j;
            long j5 = (j3 * 8589934592L) + j;
            j = Math.abs(j4 - jV) < Math.abs(j5 - jV) ? j4 : j5;
        }
        long j6 = j;
        String str2 = iib.a;
        return a(iib.V(j6, 1000000L, 90000L, RoundingMode.DOWN));
    }

    public final synchronized long c(long j) {
        if (j == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        long j2 = this.c;
        if (j2 != -9223372036854775807L) {
            String str = iib.a;
            long jV = iib.V(j2, 90000L, 1000000L, RoundingMode.DOWN);
            long j3 = jV / 8589934592L;
            long j4 = (j3 * 8589934592L) + j;
            j = j4 >= jV ? j4 : ((j3 + 1) * 8589934592L) + j;
        }
        long j5 = j;
        String str2 = iib.a;
        return a(iib.V(j5, 1000000L, 90000L, RoundingMode.DOWN));
    }

    public final synchronized long d() {
        long j;
        j = this.a;
        if (j == Long.MAX_VALUE || j == 9223372036854775806L) {
            j = -9223372036854775807L;
        }
        return j;
    }

    public final synchronized boolean e() {
        return this.b != -9223372036854775807L;
    }

    public final synchronized void f(long j) {
        this.a = j;
        this.b = j == Long.MAX_VALUE ? 0L : -9223372036854775807L;
        this.c = -9223372036854775807L;
    }

    public final synchronized void g(long j, boolean z) {
        i6c.z(this.a == 9223372036854775806L);
        if (e()) {
            return;
        }
        if (z) {
            this.d.set(Long.valueOf(j));
        } else {
            while (!e()) {
                wait();
            }
        }
    }
}
