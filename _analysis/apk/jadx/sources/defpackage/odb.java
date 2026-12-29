package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class odb {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final List f;

    public odb(String str, String str2, String str3, String str4, String str5, List list) {
        str.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof odb)) {
            return false;
        }
        odb odbVar = (odb) obj;
        return vc5.c(this.a, odbVar.a) && this.b.equals(odbVar.b) && this.c.equals(odbVar.c) && this.d.equals(odbVar.d) && this.e.equals(odbVar.e) && this.f.equals(odbVar.f);
    }

    public final int hashCode() {
        return ((this.f.hashCode() + ll7.e(ll7.e(ll7.e(ll7.e(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e)) * 31) + 1231;
    }

    public final String toString() {
        StringBuilder sbS = rz1.s("UpdateInfo(latestVersion=", this.a, ", currentVersion=", this.b, ", downloadUrl=");
        rz1.z(sbS, this.c, ", downloadUrlWeb=", this.d, ", changelog=");
        sbS.append(this.e);
        sbS.append(", changelogList=");
        sbS.append(this.f);
        sbS.append(", isRequired=true)");
        return sbS.toString();
    }
}
