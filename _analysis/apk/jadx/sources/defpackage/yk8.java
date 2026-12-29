package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class yk8 {
    public static final a3 D;

    static {
        Integer num = he5.a;
        D = (num == null || num.intValue() >= 34) ? new dx7() : new gy3();
    }

    public int a(int i) {
        return D.a(i);
    }

    public float b() {
        return a(24) / 1.6777216E7f;
    }

    public int c() {
        return D.c();
    }

    public long d() {
        return (((long) c()) << 32) + ((long) c());
    }

    public long e(long j, long j2) {
        long jD;
        long j3;
        long jC;
        int iC;
        if (j2 <= j) {
            rj6.w("Random range is empty: [", Long.valueOf(j), ", ", Long.valueOf(j2), ").");
            return 0L;
        }
        long j4 = j2 - j;
        if (j4 > 0) {
            if (((-j4) & j4) == j4) {
                int i = (int) j4;
                int i2 = (int) (j4 >>> 32);
                if (i != 0) {
                    iC = a(31 - Integer.numberOfLeadingZeros(i));
                } else if (i2 == 1) {
                    iC = c();
                } else {
                    jC = (((long) c()) & 4294967295L) + (((long) a(31 - Integer.numberOfLeadingZeros(i2))) << 32);
                }
                jC = ((long) iC) & 4294967295L;
            } else {
                do {
                    jD = d() >>> 1;
                    j3 = jD % j4;
                } while ((j4 - 1) + (jD - j3) < 0);
                jC = j3;
            }
            return j + jC;
        }
        while (true) {
            long jD2 = d();
            if (j <= jD2 && jD2 < j2) {
                return jD2;
            }
        }
    }

    public long f() {
        return e(0L, 1000L);
    }
}
