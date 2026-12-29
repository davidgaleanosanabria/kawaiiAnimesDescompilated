package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class jna implements Comparable {
    public final long D;

    public /* synthetic */ jna(long j) {
        this.D = j;
    }

    public static long c(long j) {
        return ((j - 1) | 1) == Long.MAX_VALUE ? ri3.l(fm5.z(j)) : fm5.U(vx6.a(), j);
    }

    public static final long d(long j, long j2) {
        int i = vx6.E;
        if (((j2 - 1) | 1) != Long.MAX_VALUE) {
            return ((j - 1) | 1) == Long.MAX_VALUE ? fm5.z(j) : fm5.U(j, j2);
        }
        if (j != j2) {
            return ri3.l(fm5.z(j2));
        }
        mj4 mj4Var = ri3.E;
        return 0L;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(jna jnaVar) {
        jnaVar.getClass();
        return ri3.d(d(this.D, jnaVar.D), 0L);
    }

    public final long b() {
        return c(this.D);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof jna) {
            return this.D == ((jna) obj).D;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.D);
    }

    public final String toString() {
        return "ValueTimeMark(reading=" + this.D + ')';
    }
}
