package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class jw5 implements Comparable {
    public static final jw5 H = new jw5(2, 4, 21);
    public final byte D;
    public final byte E;
    public final byte F;
    public final int G;

    /* JADX WARN: Multi-variable type inference failed */
    public jw5(int i, int i2, int i3) {
        this.D = i;
        this.E = i2;
        this.F = i3;
        if (i >= 0 && i < 256 && i2 >= 0 && i2 < 256 && i3 >= 0 && i3 < 256) {
            this.G = (i << 16) + (i2 << 8) + i3;
            return;
        }
        throw new IllegalArgumentException(("Version components are out of range: " + i + '.' + i2 + '.' + i3).toString());
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        jw5 jw5Var = (jw5) obj;
        jw5Var.getClass();
        return this.G - jw5Var.G;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        jw5 jw5Var = obj instanceof jw5 ? (jw5) obj : null;
        return jw5Var != null && this.G == jw5Var.G;
    }

    public final int hashCode() {
        return this.G;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append((int) this.D);
        sb.append('.');
        sb.append((int) this.E);
        sb.append('.');
        sb.append((int) this.F);
        return sb.toString();
    }
}
