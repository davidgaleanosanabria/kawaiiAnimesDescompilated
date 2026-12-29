package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class kh4 {
    public final gh4 a;
    public final int b;

    public kh4(gh4 gh4Var, int i) {
        gh4Var.getClass();
        this.a = gh4Var;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kh4)) {
            return false;
        }
        kh4 kh4Var = (kh4) obj;
        return vc5.c(this.a, kh4Var.a) && this.b == kh4Var.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "GenreEntry(genre=" + this.a + ", count=" + this.b + ")";
    }
}
