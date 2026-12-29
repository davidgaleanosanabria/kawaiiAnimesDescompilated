package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class nu0 extends cn2 {
    public final ou0 a;
    public final List b;
    public final List c;
    public final Boolean d;
    public final bn2 e;
    public final List f;
    public final int g;

    public nu0(ou0 ou0Var, List list, List list2, Boolean bool, bn2 bn2Var, List list3, int i) {
        this.a = ou0Var;
        this.b = list;
        this.c = list2;
        this.d = bool;
        this.e = bn2Var;
        this.f = list3;
        this.g = i;
    }

    public final mu0 a() {
        mu0 mu0Var = new mu0();
        mu0Var.a = this.a;
        mu0Var.b = this.b;
        mu0Var.c = this.c;
        mu0Var.d = this.d;
        mu0Var.e = this.e;
        mu0Var.f = this.f;
        mu0Var.g = this.g;
        mu0Var.h = (byte) 1;
        return mu0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof cn2)) {
            return false;
        }
        nu0 nu0Var = (nu0) ((cn2) obj);
        if (!this.a.equals(nu0Var.a)) {
            return false;
        }
        List list = nu0Var.b;
        List list2 = this.b;
        if (list2 == null) {
            if (list != null) {
                return false;
            }
        } else if (!list2.equals(list)) {
            return false;
        }
        List list3 = nu0Var.c;
        List list4 = this.c;
        if (list4 == null) {
            if (list3 != null) {
                return false;
            }
        } else if (!list4.equals(list3)) {
            return false;
        }
        Boolean bool = nu0Var.d;
        Boolean bool2 = this.d;
        if (bool2 == null) {
            if (bool != null) {
                return false;
            }
        } else if (!bool2.equals(bool)) {
            return false;
        }
        bn2 bn2Var = nu0Var.e;
        bn2 bn2Var2 = this.e;
        if (bn2Var2 == null) {
            if (bn2Var != null) {
                return false;
            }
        } else if (!bn2Var2.equals(bn2Var)) {
            return false;
        }
        List list5 = nu0Var.f;
        List list6 = this.f;
        if (list6 == null) {
            if (list5 != null) {
                return false;
            }
        } else if (!list6.equals(list5)) {
            return false;
        }
        return this.g == nu0Var.g;
    }

    public final int hashCode() {
        int iHashCode = (this.a.hashCode() ^ 1000003) * 1000003;
        List list = this.b;
        int iHashCode2 = (iHashCode ^ (list == null ? 0 : list.hashCode())) * 1000003;
        List list2 = this.c;
        int iHashCode3 = (iHashCode2 ^ (list2 == null ? 0 : list2.hashCode())) * 1000003;
        Boolean bool = this.d;
        int iHashCode4 = (iHashCode3 ^ (bool == null ? 0 : bool.hashCode())) * 1000003;
        bn2 bn2Var = this.e;
        int iHashCode5 = (iHashCode4 ^ (bn2Var == null ? 0 : bn2Var.hashCode())) * 1000003;
        List list3 = this.f;
        return ((iHashCode5 ^ (list3 != null ? list3.hashCode() : 0)) * 1000003) ^ this.g;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Application{execution=");
        sb.append(this.a);
        sb.append(", customAttributes=");
        sb.append(this.b);
        sb.append(", internalKeys=");
        sb.append(this.c);
        sb.append(", background=");
        sb.append(this.d);
        sb.append(", currentProcessDetails=");
        sb.append(this.e);
        sb.append(", appProcessDetails=");
        sb.append(this.f);
        sb.append(", uiOrientation=");
        return rz1.l(sb, this.g, "}");
    }
}
