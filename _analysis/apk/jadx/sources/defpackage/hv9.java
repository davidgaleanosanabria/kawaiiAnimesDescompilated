package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class hv9 implements si3 {
    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    public hv9(int i) {
        this.a = i;
    }

    @Override // defpackage.f60
    public final rkb a(q5b q5bVar) {
        return new jn0(this.a);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof hv9) && ((hv9) obj).a == this.a;
    }

    public final int hashCode() {
        return this.a;
    }
}
