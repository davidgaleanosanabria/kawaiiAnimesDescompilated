package defpackage;

import com.darkdeveloper.kawaiianimes.domain.model.ProfileAppearance;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ueb {
    public static final int i = ProfileAppearance.$stable;
    public final int a;
    public final String b;
    public final String c;
    public final String d;
    public final int e;
    public final int f;
    public final String g;
    public final ProfileAppearance h;

    public ueb(int i2, String str, String str2, String str3, int i3, int i4, String str4, ProfileAppearance profileAppearance) {
        str.getClass();
        str2.getClass();
        profileAppearance.getClass();
        this.a = i2;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = i3;
        this.f = i4;
        this.g = str4;
        this.h = profileAppearance;
    }

    public static ueb a(ueb uebVar, String str, ProfileAppearance profileAppearance, int i2) {
        int i3 = uebVar.a;
        String str2 = uebVar.b;
        String str3 = uebVar.c;
        if ((i2 & 8) != 0) {
            str = uebVar.d;
        }
        String str4 = str;
        int i4 = uebVar.e;
        int i5 = uebVar.f;
        String str5 = uebVar.g;
        if ((i2 & 128) != 0) {
            profileAppearance = uebVar.h;
        }
        ProfileAppearance profileAppearance2 = profileAppearance;
        uebVar.getClass();
        str2.getClass();
        str3.getClass();
        profileAppearance2.getClass();
        return new ueb(i3, str2, str3, str4, i4, i5, str5, profileAppearance2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ueb)) {
            return false;
        }
        ueb uebVar = (ueb) obj;
        return this.a == uebVar.a && vc5.c(this.b, uebVar.b) && vc5.c(this.c, uebVar.c) && vc5.c(this.d, uebVar.d) && this.e == uebVar.e && this.f == uebVar.f && vc5.c(this.g, uebVar.g) && vc5.c(this.h, uebVar.h);
    }

    public final int hashCode() {
        int iE = ll7.e(ll7.e(Integer.hashCode(this.a) * 31, 31, this.b), 31, this.c);
        String str = this.d;
        int iD = rz1.d(this.f, rz1.d(this.e, (iE + (str == null ? 0 : str.hashCode())) * 31, 31), 31);
        String str2 = this.g;
        return this.h.hashCode() + ((iD + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbQ = rz1.q(this.a, "User(id=", ", name=", this.b, ", email=");
        rz1.z(sbQ, this.c, ", avatar=", this.d, ", isPremium=");
        rz1.y(sbQ, this.e, ", pointKawaii=", this.f, ", lastAdAt=");
        sbQ.append(this.g);
        sbQ.append(", appearance=");
        sbQ.append(this.h);
        sbQ.append(")");
        return sbQ.toString();
    }
}
