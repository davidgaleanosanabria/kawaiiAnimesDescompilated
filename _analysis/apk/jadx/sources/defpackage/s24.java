package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class s24 implements dtb {
    public final float a;

    public s24(float f) {
        this.a = f;
    }

    @Override // defpackage.dtb
    public final int a(q03 q03Var) {
        return q03Var.G0(0.0f);
    }

    @Override // defpackage.dtb
    public final int b(q03 q03Var, ny5 ny5Var) {
        return q03Var.G0(0.0f);
    }

    @Override // defpackage.dtb
    public final int c(q03 q03Var) {
        return q03Var.G0(this.a);
    }

    @Override // defpackage.dtb
    public final int d(q03 q03Var, ny5 ny5Var) {
        return q03Var.G0(0.0f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof s24) {
            return ke3.b(0.0f, 0.0f) && ke3.b(0.0f, 0.0f) && ke3.b(0.0f, 0.0f) && ke3.b(this.a, ((s24) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.a);
    }

    public final String toString() {
        String strC = ke3.c(0.0f);
        String strC2 = ke3.c(0.0f);
        return rz1.p(rz1.s("Insets(left=", strC, ", top=", strC2, ", right="), ke3.c(0.0f), ", bottom=", ke3.c(this.a), ")");
    }
}
