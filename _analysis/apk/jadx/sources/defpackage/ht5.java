package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class ht5 {
    public final short a;
    public final short b;
    public final short c;

    /* JADX WARN: Multi-variable type inference failed */
    public ht5(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ht5)) {
            return false;
        }
        ht5 ht5Var = (ht5) obj;
        return this.a == ht5Var.a && this.b == ht5Var.b && this.c == ht5Var.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + rz1.d(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append((int) this.a);
        sb.append('.');
        sb.append((int) this.b);
        sb.append('.');
        sb.append((int) this.c);
        return sb.toString();
    }
}
