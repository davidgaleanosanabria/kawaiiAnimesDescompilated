package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class sr7 extends wr7 {
    public final float c;
    public final float d;
    public final float e;
    public final float f;

    public sr7(float f, float f2, float f3, float f4) {
        super(2);
        this.c = f;
        this.d = f2;
        this.e = f3;
        this.f = f4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sr7)) {
            return false;
        }
        sr7 sr7Var = (sr7) obj;
        return Float.compare(this.c, sr7Var.c) == 0 && Float.compare(this.d, sr7Var.d) == 0 && Float.compare(this.e, sr7Var.e) == 0 && Float.compare(this.f, sr7Var.f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f) + rz1.c(this.e, rz1.c(this.d, Float.hashCode(this.c) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sbR = rz1.r("RelativeReflectiveCurveTo(dx1=", this.c, ", dy1=", this.d, ", dx2=");
        sbR.append(this.e);
        sbR.append(", dy2=");
        sbR.append(this.f);
        sbR.append(")");
        return sbR.toString();
    }
}
