package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class pe3 {
    public final long a;

    public static long a(long j, float f, float f2, int i) {
        if ((i & 1) != 0) {
            f = c(j);
        }
        if ((i & 2) != 0) {
            f2 = b(j);
        }
        return (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L);
    }

    public static final float b(long j) {
        return Float.intBitsToFloat((int) (j & 4294967295L)) + 0.0f;
    }

    public static final float c(long j) {
        return Float.intBitsToFloat((int) (j >> 32)) + 0.0f;
    }

    public static String d(long j) {
        return j != 9205357640488583168L ? dl4.n(ke3.c(c(j)), " x ", ke3.c(b(j))) : "DpSize.Unspecified";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof pe3) {
            return this.a == ((pe3) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return d(this.a);
    }
}
