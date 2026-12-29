package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class cx7 {
    public final tw7 a;
    public final pv7 b;

    public cx7() {
        this(null, new pv7());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cx7)) {
            return false;
        }
        cx7 cx7Var = (cx7) obj;
        return vc5.c(this.b, cx7Var.b) && vc5.c(this.a, cx7Var.a);
    }

    public final int hashCode() {
        tw7 tw7Var = this.a;
        int iHashCode = (tw7Var != null ? tw7Var.hashCode() : 0) * 31;
        pv7 pv7Var = this.b;
        return iHashCode + (pv7Var != null ? pv7Var.hashCode() : 0);
    }

    public final String toString() {
        return "PlatformTextStyle(spanStyle=" + this.a + ", paragraphSyle=" + this.b + ")";
    }

    public cx7(tw7 tw7Var, pv7 pv7Var) {
        this.a = tw7Var;
        this.b = pv7Var;
    }
}
