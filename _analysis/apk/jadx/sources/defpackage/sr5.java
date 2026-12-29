package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class sr5 extends ls5 {
    public final rr5 a;

    public sr5(rr5 rr5Var) {
        this.a = rr5Var;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof sr5) && this.a.equals(((sr5) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "AnnotationValue(" + this.a + ')';
    }
}
