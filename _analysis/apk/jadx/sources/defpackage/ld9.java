package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ld9 {
    public final nm4 a;
    public final long b;
    public final kd9 c;
    public final boolean d;

    public ld9(nm4 nm4Var, long j, kd9 kd9Var, boolean z) {
        this.a = nm4Var;
        this.b = j;
        this.c = kd9Var;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ld9)) {
            return false;
        }
        ld9 ld9Var = (ld9) obj;
        return this.a == ld9Var.a && zg7.b(this.b, ld9Var.b) && this.c == ld9Var.c && this.d == ld9Var.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + ((this.c.hashCode() + dl4.d(this.a.hashCode() * 31, this.b, 31)) * 31);
    }

    public final String toString() {
        return "SelectionHandleInfo(handle=" + this.a + ", position=" + zg7.h(this.b) + ", anchor=" + this.c + ", visible=" + this.d + ")";
    }
}
