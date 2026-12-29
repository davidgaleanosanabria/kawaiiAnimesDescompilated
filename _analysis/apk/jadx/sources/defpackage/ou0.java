package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ou0 extends an2 {
    public final List a;
    public final qu0 b;
    public final mm2 c;
    public final rm2 d;
    public final ru0 e;
    public final List f;

    public ou0(List list, qu0 qu0Var, mm2 mm2Var, rm2 rm2Var, ru0 ru0Var, List list2) {
        this.a = list;
        this.b = qu0Var;
        this.c = mm2Var;
        this.d = rm2Var;
        this.e = ru0Var;
        this.f = list2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof an2)) {
            return false;
        }
        an2 an2Var = (an2) obj;
        List list = this.a;
        if (list == null) {
            if (((ou0) an2Var).a != null) {
                return false;
            }
        } else if (!list.equals(((ou0) an2Var).a)) {
            return false;
        }
        qu0 qu0Var = this.b;
        if (qu0Var == null) {
            if (((ou0) an2Var).b != null) {
                return false;
            }
        } else if (!qu0Var.equals(((ou0) an2Var).b)) {
            return false;
        }
        mm2 mm2Var = this.c;
        if (mm2Var == null) {
            if (((ou0) an2Var).c != null) {
                return false;
            }
        } else if (!mm2Var.equals(((ou0) an2Var).c)) {
            return false;
        }
        rm2 rm2Var = this.d;
        if (rm2Var == null) {
            if (((ou0) an2Var).d != null) {
                return false;
            }
        } else if (!rm2Var.equals(((ou0) an2Var).d)) {
            return false;
        }
        ou0 ou0Var = (ou0) an2Var;
        return this.e.equals(ou0Var.e) && this.f.equals(ou0Var.f);
    }

    public final int hashCode() {
        List list = this.a;
        int iHashCode = ((list == null ? 0 : list.hashCode()) ^ 1000003) * 1000003;
        qu0 qu0Var = this.b;
        int iHashCode2 = (iHashCode ^ (qu0Var == null ? 0 : qu0Var.hashCode())) * 1000003;
        mm2 mm2Var = this.c;
        int iHashCode3 = (iHashCode2 ^ (mm2Var == null ? 0 : mm2Var.hashCode())) * 1000003;
        rm2 rm2Var = this.d;
        return ((((iHashCode3 ^ (rm2Var != null ? rm2Var.hashCode() : 0)) * 1000003) ^ this.e.hashCode()) * 1000003) ^ this.f.hashCode();
    }

    public final String toString() {
        return "Execution{threads=" + this.a + ", exception=" + this.b + ", appExitInfo=" + this.c + ", profilingManagerInfo=" + this.d + ", signal=" + this.e + ", binaries=" + this.f + "}";
    }
}
