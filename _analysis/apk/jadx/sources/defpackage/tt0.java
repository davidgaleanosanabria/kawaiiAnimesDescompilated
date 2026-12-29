package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class tt0 extends mn2 {
    public final String b;
    public final String c;
    public final int d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;
    public final fu0 k;
    public final zt0 l;
    public final wt0 m;

    public tt0(String str, String str2, int i, String str3, String str4, String str5, String str6, String str7, String str8, fu0 fu0Var, zt0 zt0Var, wt0 wt0Var) {
        this.b = str;
        this.c = str2;
        this.d = i;
        this.e = str3;
        this.f = str4;
        this.g = str5;
        this.h = str6;
        this.i = str7;
        this.j = str8;
        this.k = fu0Var;
        this.l = zt0Var;
        this.m = wt0Var;
    }

    public final st0 a() {
        st0 st0Var = new st0();
        st0Var.a = this.b;
        st0Var.b = this.c;
        st0Var.c = this.d;
        st0Var.d = this.e;
        st0Var.e = this.f;
        st0Var.f = this.g;
        st0Var.g = this.h;
        st0Var.h = this.i;
        st0Var.i = this.j;
        st0Var.j = this.k;
        st0Var.k = this.l;
        st0Var.l = this.m;
        st0Var.m = (byte) 1;
        return st0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof mn2)) {
            return false;
        }
        tt0 tt0Var = (tt0) ((mn2) obj);
        if (!this.b.equals(tt0Var.b) || !this.c.equals(tt0Var.c) || this.d != tt0Var.d || !this.e.equals(tt0Var.e)) {
            return false;
        }
        String str = tt0Var.f;
        String str2 = this.f;
        if (str2 == null) {
            if (str != null) {
                return false;
            }
        } else if (!str2.equals(str)) {
            return false;
        }
        String str3 = tt0Var.g;
        String str4 = this.g;
        if (str4 == null) {
            if (str3 != null) {
                return false;
            }
        } else if (!str4.equals(str3)) {
            return false;
        }
        String str5 = tt0Var.h;
        String str6 = this.h;
        if (str6 == null) {
            if (str5 != null) {
                return false;
            }
        } else if (!str6.equals(str5)) {
            return false;
        }
        if (!this.i.equals(tt0Var.i) || !this.j.equals(tt0Var.j)) {
            return false;
        }
        fu0 fu0Var = tt0Var.k;
        fu0 fu0Var2 = this.k;
        if (fu0Var2 == null) {
            if (fu0Var != null) {
                return false;
            }
        } else if (!fu0Var2.equals(fu0Var)) {
            return false;
        }
        zt0 zt0Var = tt0Var.l;
        zt0 zt0Var2 = this.l;
        if (zt0Var2 == null) {
            if (zt0Var != null) {
                return false;
            }
        } else if (!zt0Var2.equals(zt0Var)) {
            return false;
        }
        wt0 wt0Var = tt0Var.m;
        wt0 wt0Var2 = this.m;
        if (wt0Var2 == null) {
            return wt0Var == null;
        }
        return wt0Var2.equals(wt0Var);
    }

    public final int hashCode() {
        int iHashCode = (((((((this.b.hashCode() ^ 1000003) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d) * 1000003) ^ this.e.hashCode()) * 1000003;
        String str = this.f;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.g;
        int iHashCode3 = (iHashCode2 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.h;
        int iHashCode4 = (((((iHashCode3 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003) ^ this.i.hashCode()) * 1000003) ^ this.j.hashCode()) * 1000003;
        fu0 fu0Var = this.k;
        int iHashCode5 = (iHashCode4 ^ (fu0Var == null ? 0 : fu0Var.hashCode())) * 1000003;
        zt0 zt0Var = this.l;
        int iHashCode6 = (iHashCode5 ^ (zt0Var == null ? 0 : zt0Var.hashCode())) * 1000003;
        wt0 wt0Var = this.m;
        return iHashCode6 ^ (wt0Var != null ? wt0Var.hashCode() : 0);
    }

    public final String toString() {
        return "CrashlyticsReport{sdkVersion=" + this.b + ", gmpAppId=" + this.c + ", platform=" + this.d + ", installationUuid=" + this.e + ", firebaseInstallationId=" + this.f + ", firebaseAuthenticationToken=" + this.g + ", appQualitySessionId=" + this.h + ", buildVersion=" + this.i + ", displayVersion=" + this.j + ", session=" + this.k + ", ndkPayload=" + this.l + ", appExitInfo=" + this.m + "}";
    }
}
