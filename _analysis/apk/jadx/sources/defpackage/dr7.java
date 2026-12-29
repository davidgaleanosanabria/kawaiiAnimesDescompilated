package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class dr7 extends wr7 {
    public final float c;
    public final float d;
    public final float e;
    public final boolean f;
    public final boolean g;
    public final float h;
    public final float i;

    public dr7(float f, float f2, float f3, boolean z, boolean z2, float f4, float f5) {
        super(3);
        this.c = f;
        this.d = f2;
        this.e = f3;
        this.f = z;
        this.g = z2;
        this.h = f4;
        this.i = f5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dr7)) {
            return false;
        }
        dr7 dr7Var = (dr7) obj;
        return Float.compare(this.c, dr7Var.c) == 0 && Float.compare(this.d, dr7Var.d) == 0 && Float.compare(this.e, dr7Var.e) == 0 && this.f == dr7Var.f && this.g == dr7Var.g && Float.compare(this.h, dr7Var.h) == 0 && Float.compare(this.i, dr7Var.i) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.i) + rz1.c(this.h, rz1.e(rz1.e(rz1.c(this.e, rz1.c(this.d, Float.hashCode(this.c) * 31, 31), 31), 31, this.f), 31, this.g), 31);
    }

    public final String toString() {
        StringBuilder sbR = rz1.r("ArcTo(horizontalEllipseRadius=", this.c, ", verticalEllipseRadius=", this.d, ", theta=");
        sbR.append(this.e);
        sbR.append(", isMoreThanHalf=");
        sbR.append(this.f);
        sbR.append(", isPositiveArc=");
        sbR.append(this.g);
        sbR.append(", arcStartX=");
        sbR.append(this.h);
        sbR.append(", arcStartY=");
        sbR.append(this.i);
        sbR.append(")");
        return sbR.toString();
    }
}
