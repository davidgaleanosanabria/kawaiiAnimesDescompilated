package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
@of9
public final class fna {
    public static final ena Companion = new ena();
    public final long a;
    public final long b;
    public final long c;

    public /* synthetic */ fna(int i, long j, long j2, long j3) {
        if (1 != (i & 1)) {
            qh8.L(dna.a.getDescriptor(), i, 1);
            throw null;
        }
        this.a = j;
        this.b = (i & 2) == 0 ? j * 1000 : j2;
        if ((i & 4) == 0) {
            this.c = j / 1000;
        } else {
            this.c = j3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof fna) && this.a == ((fna) obj).a;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return "Time(ms=" + this.a + ')';
    }

    public fna(long j) {
        this.a = j;
        this.b = j * 1000;
        this.c = j / 1000;
    }
}
