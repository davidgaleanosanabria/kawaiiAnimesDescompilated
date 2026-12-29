package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ms7 implements uk2 {
    public final float a;

    public ms7(float f) {
        this.a = f;
        if (f < 0.0f || f > 100.0f) {
            p75.a("The percent should be in the range of [0, 100]");
        }
    }

    @Override // defpackage.uk2
    public final float a(long j, q03 q03Var) {
        return (this.a / 100.0f) * jr9.c(j);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ms7) && Float.compare(this.a, ((ms7) obj).a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.a);
    }

    public final String toString() {
        return "CornerSize(size = " + this.a + "%)";
    }
}
