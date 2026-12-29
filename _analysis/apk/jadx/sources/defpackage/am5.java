package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class am5 extends cm5 {
    public final bw5 a;

    public am5(bw5 bw5Var) {
        this.a = bw5Var;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof am5) && this.a.equals(((am5) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "LocalClass(type=" + this.a + ')';
    }
}
