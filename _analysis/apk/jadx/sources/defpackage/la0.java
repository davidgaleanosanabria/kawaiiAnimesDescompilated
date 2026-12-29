package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class la0 {
    public final ia0 a;

    public la0(ia0 ia0Var) {
        ia0Var.getClass();
        this.a = ia0Var;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof la0) {
            return vc5.c(((la0) obj).a, this.a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
