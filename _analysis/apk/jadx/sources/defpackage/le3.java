package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class le3 implements uk2 {
    public final float a;

    public le3(float f) {
        this.a = f;
    }

    @Override // defpackage.uk2
    public final float a(long j, q03 q03Var) {
        return q03Var.s0(this.a);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof le3) && ke3.b(this.a, ((le3) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return Float.hashCode(this.a);
    }

    public final String toString() {
        return "CornerSize(size = " + this.a + ".dp)";
    }
}
