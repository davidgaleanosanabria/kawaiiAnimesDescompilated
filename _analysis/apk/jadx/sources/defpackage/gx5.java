package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class gx5 {
    public final String a;
    public final String b;

    static {
        String str = iib.a;
    }

    public gx5(String str, String str2) {
        this.a = iib.N(str);
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && gx5.class == obj.getClass()) {
            gx5 gx5Var = (gx5) obj;
            if (Objects.equals(this.a, gx5Var.a) && Objects.equals(this.b, gx5Var.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.b.hashCode() * 31;
        String str = this.a;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("{ lang=");
        sb.append(this.a);
        sb.append(", '");
        return rz1.o(sb, this.b, "' }");
    }
}
