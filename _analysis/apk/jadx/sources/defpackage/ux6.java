package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ux6 {
    public final ge a;
    public final int b;
    public final String c;
    public final String d;

    public ux6(ge geVar, int i, String str, String str2) {
        this.a = geVar;
        this.b = i;
        this.c = str;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ux6)) {
            return false;
        }
        ux6 ux6Var = (ux6) obj;
        return this.a == ux6Var.a && this.b == ux6Var.b && this.c.equals(ux6Var.c) && this.d.equals(ux6Var.d);
    }

    public final int hashCode() {
        return Objects.hash(this.a, Integer.valueOf(this.b), this.c, this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("(status=");
        sb.append(this.a);
        sb.append(", keyId=");
        sb.append(this.b);
        sb.append(", keyType='");
        return rz1.p(sb, this.c, "', keyPrefix='", this.d, "')");
    }
}
