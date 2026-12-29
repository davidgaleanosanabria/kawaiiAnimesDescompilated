package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class bl8 {
    public final int a;
    public final int b;
    public final int c;

    public bl8(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bl8)) {
            return false;
        }
        bl8 bl8Var = (bl8) obj;
        return this.a == bl8Var.a && this.b == bl8Var.b && this.c == bl8Var.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + rz1.d(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return this.b + "," + this.c + ":" + this.a;
    }
}
