package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class is5 extends ds5 {
    public final int a;

    public is5(int i) {
        this.a = i;
    }

    @Override // defpackage.ds5
    public final Object a() {
        return new a9b(this.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof is5) && this.a == ((is5) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }
}
