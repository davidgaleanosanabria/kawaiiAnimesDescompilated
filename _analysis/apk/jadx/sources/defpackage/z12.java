package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class z12 extends l15 {
    public final String b;
    public final String c;
    public final String d;

    public z12(String str, String str2, String str3) {
        super("COMM");
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || z12.class != obj.getClass()) {
            return false;
        }
        z12 z12Var = (z12) obj;
        return this.c.equals(z12Var.c) && this.b.equals(z12Var.b) && Objects.equals(this.d, z12Var.d);
    }

    public final int hashCode() {
        int iE = ll7.e(ll7.e(527, 31, this.b), 31, this.c);
        String str = this.d;
        return iE + (str != null ? str.hashCode() : 0);
    }

    @Override // defpackage.l15
    public final String toString() {
        return this.a + ": language=" + this.b + ", description=" + this.c + ", text=" + this.d;
    }
}
