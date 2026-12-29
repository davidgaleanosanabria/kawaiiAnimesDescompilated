package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class uy6 {
    public final long a;
    public final long b;

    public uy6(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final uy6 a(uy6 uy6Var) {
        return new uy6(zg7.f(this.a, uy6Var.a), Math.max(this.b, uy6Var.b));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uy6)) {
            return false;
        }
        uy6 uy6Var = (uy6) obj;
        return zg7.b(this.a, uy6Var.a) && this.b == uy6Var.b;
    }

    public final int hashCode() {
        return ((Long.hashCode(this.b) + (Long.hashCode(this.a) * 31)) * 31) + 1237;
    }

    public final String toString() {
        return "MouseWheelScrollDelta(value=" + zg7.h(this.a) + ", timeMillis=" + this.b + ", shouldApplyImmediately=false)";
    }
}
