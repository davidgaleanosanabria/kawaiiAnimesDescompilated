package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class nx1 {
    public final String a;
    public final String b;
    public final String c;

    public nx1(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nx1)) {
            return false;
        }
        nx1 nx1Var = (nx1) obj;
        return this.a.equals(nx1Var.a) && this.b.equals(nx1Var.b) && this.c.equals(nx1Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ll7.e(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return rz1.o(rz1.s("ClientDeviceIdentity(id=", this.a, ", name=", this.b, ", platform="), this.c, ")");
    }
}
