package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class aq3 {
    public final bp3 a;
    public final String b;
    public final String c;
    public final String d;

    public aq3(bp3 bp3Var, String str, String str2, String str3) {
        str.getClass();
        this.a = bp3Var;
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof aq3)) {
            return false;
        }
        aq3 aq3Var = (aq3) obj;
        return this.a.equals(aq3Var.a) && vc5.c(this.b, aq3Var.b) && vc5.c(this.c, aq3Var.c) && vc5.c(this.d, aq3Var.d);
    }

    public final int hashCode() {
        int iE = ll7.e(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        int iHashCode = (iE + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EpisodeWithAnime(episode=");
        sb.append(this.a);
        sb.append(", animeName=");
        sb.append(this.b);
        sb.append(", animePoster=");
        return rz1.p(sb, this.c, ", animeBanner=", this.d, ")");
    }
}
