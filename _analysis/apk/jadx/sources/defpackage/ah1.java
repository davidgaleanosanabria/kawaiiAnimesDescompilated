package defpackage;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class ah1 {
    public final String a;
    public final String b;
    public final File c;
    public final String d;
    public final long e;
    public final String f;
    public final int g;

    public ah1(String str, String str2, File file, String str3, long j, String str4, int i) {
        hb6.v(str, str2, str4);
        this.a = str;
        this.b = str2;
        this.c = file;
        this.d = str3;
        this.e = j;
        this.f = str4;
        this.g = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ah1)) {
            return false;
        }
        ah1 ah1Var = (ah1) obj;
        return vc5.c(this.a, ah1Var.a) && vc5.c(this.b, ah1Var.b) && this.c.equals(ah1Var.c) && this.d.equals(ah1Var.d) && this.e == ah1Var.e && vc5.c(this.f, ah1Var.f) && this.g == ah1Var.g;
    }

    public final int hashCode() {
        return Integer.hashCode(this.g) + ll7.e(dl4.d(ll7.e((this.c.hashCode() + ll7.e(this.a.hashCode() * 31, 31, this.b)) * 31, 31, this.d), this.e, 31), 31, this.f);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CachedFile(url=");
        sb.append(this.a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", file=");
        sb.append(this.c);
        sb.append(", extension=");
        sb.append(this.d);
        sb.append(", contentLength=");
        sb.append(this.e);
        sb.append(", protocol=");
        sb.append(this.f);
        sb.append(", priority=");
        return dl4.q(sb, this.g, ')');
    }
}
