package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class dm1 {
    public final boolean a;
    public final boolean b;
    public final ru1 c;
    public final String d;

    public /* synthetic */ dm1(ru1 ru1Var, int i) {
        this((i & 1) == 0, (i & 2) == 0, (i & 4) != 0 ? ru1.D : ru1Var, null);
    }

    public static dm1 a(dm1 dm1Var, ru1 ru1Var, int i) {
        boolean z = (i & 1) != 0 ? dm1Var.a : false;
        boolean z2 = (i & 2) != 0 ? dm1Var.b : true;
        if ((i & 4) != 0) {
            ru1Var = dm1Var.c;
        }
        String str = (i & 8) != 0 ? dm1Var.d : "No se pudo buscar por DLNA. Pulsa «Buscar de nuevo».";
        dm1Var.getClass();
        ru1Var.getClass();
        return new dm1(z, z2, ru1Var, str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dm1)) {
            return false;
        }
        dm1 dm1Var = (dm1) obj;
        return this.a == dm1Var.a && this.b == dm1Var.b && this.c == dm1Var.c && vc5.c(this.d, dm1Var.d);
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + rz1.e(Boolean.hashCode(this.a) * 31, 31, this.b)) * 31;
        String str = this.d;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "CastDiscoveryState(searching=" + this.a + ", finished=" + this.b + ", chromecastStatus=" + this.c + ", dlnaError=" + this.d + ")";
    }

    public dm1(boolean z, boolean z2, ru1 ru1Var, String str) {
        this.a = z;
        this.b = z2;
        this.c = ru1Var;
        this.d = str;
    }
}
