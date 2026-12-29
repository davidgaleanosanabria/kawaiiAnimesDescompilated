package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class xb5 extends l15 {
    public final String b;
    public final String c;
    public final String d;

    public xb5(String str, String str2, String str3) {
        super("----");
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || xb5.class != obj.getClass()) {
            return false;
        }
        xb5 xb5Var = (xb5) obj;
        return this.c.equals(xb5Var.c) && this.b.equals(xb5Var.b) && this.d.equals(xb5Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ll7.e(ll7.e(527, 31, this.b), 31, this.c);
    }

    @Override // defpackage.l15
    public final String toString() {
        return this.a + ": domain=" + this.b + ", description=" + this.c;
    }
}
