package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class qe6 {
    public final Object a;
    public final sd4 b;

    public qe6(Object obj, sd4 sd4Var) {
        this.a = obj;
        this.b = sd4Var;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return obj != null && qe6.class == obj.getClass() && this.a.equals(((qe6) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
