package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ho7 implements fo7 {
    public final float a;
    public final float b;
    public final float c;
    public final float d;

    public ho7(float f, float f2, float f3, float f4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        if (!((f >= 0.0f) & (f2 >= 0.0f) & (f3 >= 0.0f)) || !(f4 >= 0.0f)) {
            k75.a("Padding must be non-negative");
        }
    }

    @Override // defpackage.fo7
    public final float a() {
        return this.d;
    }

    @Override // defpackage.fo7
    public final float b(ny5 ny5Var) {
        return ny5Var == ny5.D ? this.a : this.c;
    }

    @Override // defpackage.fo7
    public final float c(ny5 ny5Var) {
        return ny5Var == ny5.D ? this.c : this.a;
    }

    @Override // defpackage.fo7
    public final float d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ho7)) {
            return false;
        }
        ho7 ho7Var = (ho7) obj;
        return ke3.b(this.a, ho7Var.a) && ke3.b(this.b, ho7Var.b) && ke3.b(this.c, ho7Var.c) && ke3.b(this.d, ho7Var.d);
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + rz1.c(this.c, rz1.c(this.b, Float.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        String strC = ke3.c(this.a);
        String strC2 = ke3.c(this.b);
        return rz1.p(rz1.s("PaddingValues(start=", strC, ", top=", strC2, ", end="), ke3.c(this.c), ", bottom=", ke3.c(this.d), ")");
    }
}
