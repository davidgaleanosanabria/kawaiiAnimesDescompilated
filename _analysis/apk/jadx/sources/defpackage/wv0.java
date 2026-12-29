package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class wv0 extends qa7 {
    public final pa7 a;
    public final oa7 b;

    public wv0(pa7 pa7Var, oa7 oa7Var) {
        this.a = pa7Var;
        this.b = oa7Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof qa7) {
            qa7 qa7Var = (qa7) obj;
            pa7 pa7Var = this.a;
            if (pa7Var != null ? pa7Var.equals(((wv0) qa7Var).a) : ((wv0) qa7Var).a == null) {
                oa7 oa7Var = this.b;
                wv0 wv0Var = (wv0) qa7Var;
                if (oa7Var != null ? oa7Var.equals(wv0Var.b) : wv0Var.b == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        pa7 pa7Var = this.a;
        int iHashCode = ((pa7Var == null ? 0 : pa7Var.hashCode()) ^ 1000003) * 1000003;
        oa7 oa7Var = this.b;
        return iHashCode ^ (oa7Var != null ? oa7Var.hashCode() : 0);
    }

    public final String toString() {
        return "NetworkConnectionInfo{networkType=" + this.a + ", mobileSubtype=" + this.b + "}";
    }
}
