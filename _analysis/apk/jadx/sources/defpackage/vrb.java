package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class vrb {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;

    public vrb(long j, long j2, long j3, long j4, long j5) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof vrb)) {
            return false;
        }
        vrb vrbVar = (vrb) obj;
        return f9b.a(this.a, vrbVar.a) && f9b.a(this.b, vrbVar.b) && f9b.a(this.c, vrbVar.c) && f9b.a(this.d, vrbVar.d);
    }

    public final int hashCode() {
        return Long.hashCode(this.e) + dl4.d(dl4.d(dl4.d(Long.hashCode(this.a) * 31, this.b, 31), this.c, 31), this.d, 31);
    }
}
