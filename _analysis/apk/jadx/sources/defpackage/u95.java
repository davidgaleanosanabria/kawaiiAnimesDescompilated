package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class u95 {
    public final long a;

    public /* synthetic */ u95(long j) {
        this.a = j;
    }

    public static long a(int i, int i2) {
        return (((long) i) << 32) | (((long) i2) & 4294967295L);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof u95) {
            return this.a == ((u95) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("(");
        long j = this.a;
        sb.append((int) (j >> 32));
        sb.append(", ");
        return dl4.q(sb, (int) (j & 4294967295L), ')');
    }
}
