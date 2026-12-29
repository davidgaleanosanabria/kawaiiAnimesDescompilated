package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ji9 {
    public final String a;
    public final String b;
    public final int c;
    public final long d;
    public final gq2 e;
    public final String f;
    public final String g;

    public ji9(String str, String str2, int i, long j, gq2 gq2Var, String str3, String str4) {
        hb6.v(str, str2, str4);
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = j;
        this.e = gq2Var;
        this.f = str3;
        this.g = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ji9)) {
            return false;
        }
        ji9 ji9Var = (ji9) obj;
        return vc5.c(this.a, ji9Var.a) && vc5.c(this.b, ji9Var.b) && this.c == ji9Var.c && this.d == ji9Var.d && this.e.equals(ji9Var.e) && this.f.equals(ji9Var.f) && vc5.c(this.g, ji9Var.g);
    }

    public final int hashCode() {
        return this.g.hashCode() + ll7.e((this.e.hashCode() + dl4.d(rz1.d(this.c, ll7.e(this.a.hashCode() * 31, 31, this.b), 31), this.d, 31)) * 31, 31, this.f);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SessionInfo(sessionId=");
        sb.append(this.a);
        sb.append(", firstSessionId=");
        sb.append(this.b);
        sb.append(", sessionIndex=");
        sb.append(this.c);
        sb.append(", eventTimestampUs=");
        sb.append(this.d);
        sb.append(", dataCollectionStatus=");
        sb.append(this.e);
        sb.append(", firebaseInstallationId=");
        sb.append(this.f);
        sb.append(", firebaseAuthenticationToken=");
        return hb6.l(sb, this.g, ')');
    }
}
