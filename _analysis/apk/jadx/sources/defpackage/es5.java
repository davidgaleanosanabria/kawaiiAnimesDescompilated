package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class es5 extends ds5 {
    public final long a;

    public es5(long j) {
        this.a = j;
    }

    @Override // defpackage.ds5
    public final Object a() {
        return Long.valueOf(this.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof es5) && this.a == ((es5) obj).a;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }
}
