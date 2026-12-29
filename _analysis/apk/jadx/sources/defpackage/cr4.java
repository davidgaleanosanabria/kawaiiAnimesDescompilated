package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class cr4 {
    public final wb4 a;
    public final String b;
    public final String c;

    public cr4(wb4 wb4Var, String str, String str2) {
        vb4 vb4VarA = wb4Var.a();
        vb4VarA.a = null;
        vb4VarA.l = null;
        this.a = new wb4(vb4VarA);
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cr4)) {
            return false;
        }
        cr4 cr4Var = (cr4) obj;
        return this.a.equals(cr4Var.a) && Objects.equals(this.b, cr4Var.b) && Objects.equals(this.c, cr4Var.c);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c);
    }
}
