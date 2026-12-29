package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class sa9 {
    public final va9 a;
    public final va9 b;

    public sa9(va9 va9Var, va9 va9Var2) {
        this.a = va9Var;
        this.b = va9Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || sa9.class != obj.getClass()) {
            return false;
        }
        sa9 sa9Var = (sa9) obj;
        return this.a.equals(sa9Var.a) && this.b.equals(sa9Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("[");
        va9 va9Var = this.a;
        sb.append(va9Var);
        va9 va9Var2 = this.b;
        if (va9Var.equals(va9Var2)) {
            str = "";
        } else {
            str = ", " + va9Var2;
        }
        return rz1.o(sb, str, "]");
    }
}
