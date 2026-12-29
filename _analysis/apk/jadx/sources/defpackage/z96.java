package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class z96 {
    public static final z96 d;
    public final float a;
    public final int b;
    public final int c;

    static {
        w96.a(-1.0f);
        d = new z96(-1.0f, 17, 0);
    }

    public z96(float f, int i, int i2) {
        this.a = f;
        this.b = i;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z96)) {
            return false;
        }
        z96 z96Var = (z96) obj;
        return Float.compare(this.a, z96Var.a) == 0 && this.b == z96Var.b && this.c == z96Var.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + rz1.d(this.b, Float.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        String str;
        String strB = w96.b(this.a);
        String str2 = "Invalid";
        int i = this.b;
        if (i == 1) {
            str = "LineHeightStyle.Trim.FirstLineTop";
        } else if (i == 16) {
            str = "LineHeightStyle.Trim.LastLineBottom";
        } else if (i == 17) {
            str = "LineHeightStyle.Trim.Both";
        } else {
            str = i == 0 ? "LineHeightStyle.Trim.None" : "Invalid";
        }
        int i2 = this.c;
        if (i2 == 0) {
            str2 = "LineHeightStyle.Mode.Fixed";
        } else if (i2 == 1) {
            str2 = "LineHeightStyle.Mode.Minimum";
        } else if (i2 == 2) {
            str2 = "LineHeightStyle.Mode.Tight";
        } else if (i2 == 3) {
            str2 = "LineHeightStyle.Mode.PerLine";
        }
        return rz1.o(rz1.s("LineHeightStyle(alignment=", strB, ", trim=", str, ",mode="), str2, ")");
    }
}
