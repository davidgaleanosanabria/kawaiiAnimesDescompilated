package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class f9b implements Comparable {
    public final long D;

    public /* synthetic */ f9b(long j) {
        this.D = j;
    }

    public static final boolean a(long j, long j2) {
        return j == j2;
    }

    public static String b(long j) {
        if (j >= 0) {
            g95.l(10);
            String string = Long.toString(j, 10);
            string.getClass();
            return string;
        }
        long j2 = ((j >>> 1) / 10) << 1;
        long j3 = j - (j2 * 10);
        if (j3 >= 10) {
            j3 -= 10;
            j2++;
        }
        g95.l(10);
        String string2 = Long.toString(j2, 10);
        string2.getClass();
        g95.l(10);
        String string3 = Long.toString(j3, 10);
        string3.getClass();
        return string2.concat(string3);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return vc5.g(this.D ^ Long.MIN_VALUE, ((f9b) obj).D ^ Long.MIN_VALUE);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof f9b) {
            return this.D == ((f9b) obj).D;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.D);
    }

    public final String toString() {
        return b(this.D);
    }
}
