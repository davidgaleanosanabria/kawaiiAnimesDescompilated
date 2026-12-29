package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class qqb {
    public final int a;
    public final String b;
    public final List c;
    public final String d;

    public qqb(String str, String str2, int i, List list) {
        this.a = i;
        this.b = str;
        this.c = list;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qqb)) {
            return false;
        }
        qqb qqbVar = (qqb) obj;
        return this.a == qqbVar.a && this.b.equals(qqbVar.b) && this.c.equals(qqbVar.c) && this.d.equals(qqbVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ll7.g(this.c, ll7.e(Integer.hashCode(this.a) * 31, 31, this.b), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WebViewConfiguration(version=");
        sb.append(this.a);
        sb.append(", entryPoint=");
        sb.append(this.b);
        sb.append(", additionalFiles=");
        sb.append(this.c);
        sb.append(", type=");
        return hb6.l(sb, this.d, ')');
    }
}
