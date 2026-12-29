package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class kw9 {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final float g;
    public final float h;
    public final y34 i;

    public kw9(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, y34 y34Var) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = f5;
        this.f = f6;
        this.g = f7;
        this.h = f8;
        this.i = y34Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kw9)) {
            return false;
        }
        kw9 kw9Var = (kw9) obj;
        return Float.compare(this.a, kw9Var.a) == 0 && Float.compare(this.b, kw9Var.b) == 0 && Float.compare(this.c, kw9Var.c) == 0 && Float.compare(this.d, kw9Var.d) == 0 && Float.compare(this.e, kw9Var.e) == 0 && Float.compare(this.f, kw9Var.f) == 0 && Float.compare(this.g, kw9Var.g) == 0 && Float.compare(this.h, kw9Var.h) == 0 && this.i == kw9Var.i;
    }

    public final int hashCode() {
        return this.i.hashCode() + rz1.c(this.h, rz1.c(this.g, rz1.c(this.f, rz1.c(this.e, rz1.c(this.d, rz1.c(this.c, rz1.c(this.b, Float.hashCode(this.a) * 31, 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbR = rz1.r("SnowParticle(x=", this.a, ", y=", this.b, ", radius=");
        rz1.x(sbR, this.c, ", speed=", this.d, ", drift=");
        rz1.x(sbR, this.e, ", alpha=", this.f, ", phase=");
        rz1.x(sbR, this.g, ", spin=", this.h, ", shape=");
        sbR.append(this.i);
        sbR.append(")");
        return sbR.toString();
    }
}
