package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class gw0 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final byte e;
    public final tk6 f;

    /* JADX WARN: Multi-variable type inference failed */
    public gw0(String str, String str2, String str3, String str4, int i, tk6 tk6Var) {
        if (str == null) {
            l24.r("Null appIdentifier");
            throw null;
        }
        this.a = str;
        if (str2 == null) {
            l24.r("Null versionCode");
            throw null;
        }
        this.b = str2;
        if (str3 == null) {
            l24.r("Null versionName");
            throw null;
        }
        this.c = str3;
        if (str4 == null) {
            l24.r("Null installUuid");
            throw null;
        }
        this.d = str4;
        this.e = i;
        this.f = tk6Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof gw0) {
            gw0 gw0Var = (gw0) obj;
            return this.a.equals(gw0Var.a) && this.b.equals(gw0Var.b) && this.c.equals(gw0Var.c) && this.d.equals(gw0Var.d) && this.e == gw0Var.e && this.f == gw0Var.f;
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003) ^ this.e) * 1000003) ^ this.f.hashCode();
    }

    public final String toString() {
        return "AppData{appIdentifier=" + this.a + ", versionCode=" + this.b + ", versionName=" + this.c + ", installUuid=" + this.d + ", deliveryMechanism=" + ((int) this.e) + ", developmentPlatformProvider=" + this.f + "}";
    }
}
