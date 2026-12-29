package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ne3 {
    public final long a;

    public static String a(long j) {
        return j != 9205357640488583168L ? dl4.p("(", ke3.c(Float.intBitsToFloat((int) (j >> 32)) + 0.0f), ", ", ke3.c(Float.intBitsToFloat((int) (j & 4294967295L)) + 0.0f), ")") : "DpOffset.Unspecified";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ne3) {
            return this.a == ((ne3) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return a(this.a);
    }
}
