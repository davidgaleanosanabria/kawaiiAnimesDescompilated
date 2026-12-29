package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class fr7 extends wr7 {
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final float g;
    public final float h;

    public fr7(float f, float f2, float f3, float f4, float f5, float f6) {
        super(2);
        this.c = f;
        this.d = f2;
        this.e = f3;
        this.f = f4;
        this.g = f5;
        this.h = f6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fr7)) {
            return false;
        }
        fr7 fr7Var = (fr7) obj;
        return Float.compare(this.c, fr7Var.c) == 0 && Float.compare(this.d, fr7Var.d) == 0 && Float.compare(this.e, fr7Var.e) == 0 && Float.compare(this.f, fr7Var.f) == 0 && Float.compare(this.g, fr7Var.g) == 0 && Float.compare(this.h, fr7Var.h) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.h) + rz1.c(this.g, rz1.c(this.f, rz1.c(this.e, rz1.c(this.d, Float.hashCode(this.c) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbR = rz1.r("CurveTo(x1=", this.c, ", y1=", this.d, ", x2=");
        rz1.x(sbR, this.e, ", y2=", this.f, ", x3=");
        sbR.append(this.g);
        sbR.append(", y3=");
        sbR.append(this.h);
        sbR.append(")");
        return sbR.toString();
    }
}
