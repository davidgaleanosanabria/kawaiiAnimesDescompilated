package defpackage;

import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class yq0 {
    public final boolean a;
    public final String b;
    public final no8 c;
    public final bp0 d;
    public final boolean e;
    public final h78 f;
    public final String g;
    public final List h;
    public final Set i;
    public final int j;
    public final boolean k;

    public yq0(boolean z, String str, no8 no8Var, bp0 bp0Var, boolean z2, h78 h78Var, String str2, List list, Set set, int i, boolean z3) {
        this.a = z;
        this.b = str;
        this.c = no8Var;
        this.d = bp0Var;
        this.e = z2;
        this.f = h78Var;
        this.g = str2;
        this.h = list;
        this.i = set;
        this.j = i;
        this.k = z3;
    }

    public static yq0 a(yq0 yq0Var, boolean z, String str, no8 no8Var, bp0 bp0Var, boolean z2, h78 h78Var, String str2, List list, Set set, int i, boolean z3, int i2) {
        if ((i2 & 1) != 0) {
            z = yq0Var.a;
        }
        boolean z4 = z;
        if ((i2 & 2) != 0) {
            str = yq0Var.b;
        }
        String str3 = str;
        if ((i2 & 4) != 0) {
            no8Var = yq0Var.c;
        }
        no8 no8Var2 = no8Var;
        bp0 bp0Var2 = (i2 & 8) != 0 ? yq0Var.d : bp0Var;
        boolean z5 = (i2 & 16) != 0 ? yq0Var.e : z2;
        h78 h78Var2 = (i2 & 32) != 0 ? yq0Var.f : h78Var;
        String str4 = (i2 & 64) != 0 ? yq0Var.g : str2;
        List list2 = (i2 & 128) != 0 ? yq0Var.h : list;
        Set set2 = (i2 & 256) != 0 ? yq0Var.i : set;
        int i3 = (i2 & 512) != 0 ? yq0Var.j : i;
        boolean z6 = (i2 & 1024) != 0 ? yq0Var.k : z3;
        yq0Var.getClass();
        list2.getClass();
        return new yq0(z4, str3, no8Var2, bp0Var2, z5, h78Var2, str4, list2, set2, i3, z6);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yq0)) {
            return false;
        }
        yq0 yq0Var = (yq0) obj;
        return this.a == yq0Var.a && vc5.c(this.b, yq0Var.b) && this.c == yq0Var.c && vc5.c(this.d, yq0Var.d) && this.e == yq0Var.e && vc5.c(this.f, yq0Var.f) && vc5.c(this.g, yq0Var.g) && this.h.equals(yq0Var.h) && this.i.equals(yq0Var.i) && this.j == yq0Var.j && this.k == yq0Var.k;
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.a) * 31;
        String str = this.b;
        int iHashCode2 = (this.c.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31)) * 31;
        bp0 bp0Var = this.d;
        int iE = rz1.e((iHashCode2 + (bp0Var == null ? 0 : bp0Var.hashCode())) * 31, 31, this.e);
        h78 h78Var = this.f;
        int iHashCode3 = (iE + (h78Var == null ? 0 : h78Var.hashCode())) * 31;
        String str2 = this.g;
        return Boolean.hashCode(this.k) + rz1.d(this.j, (this.i.hashCode() + ll7.g(this.h, (iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31, 31)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AuthUiState(isLoading=");
        sb.append(this.a);
        sb.append(", error=");
        sb.append(this.b);
        sb.append(", recoveryStep=");
        sb.append(this.c);
        sb.append(", navigationTarget=");
        sb.append(this.d);
        sb.append(", premiumLoginPrompt=");
        sb.append(this.e);
        sb.append(", premiumLoginStatus=");
        sb.append(this.f);
        sb.append(", premiumLoginError=");
        sb.append(this.g);
        sb.append(", loginDevices=");
        sb.append(this.h);
        sb.append(", selectedLoginDevices=");
        sb.append(this.i);
        sb.append(", requiredReplacements=");
        sb.append(this.j);
        sb.append(", loginNetworkNotice=");
        return ll7.p(")", sb, this.k);
    }
}
