package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class zd3 {
    public final int a;
    public final String b;
    public final List c;

    public zd3(int i, String str, List list) {
        this.a = i;
        this.b = str;
        this.c = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zd3)) {
            return false;
        }
        zd3 zd3Var = (zd3) obj;
        return this.a == zd3Var.a && this.b.equals(zd3Var.b) && this.c.equals(zd3Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ll7.e(Integer.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sbQ = rz1.q(this.a, "DownloadLanguageGroup(language=", ", languageName=", this.b, ", episodes=");
        sbQ.append(this.c);
        sbQ.append(")");
        return sbQ.toString();
    }
}
