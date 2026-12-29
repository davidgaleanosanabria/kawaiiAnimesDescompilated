package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class rr7 extends wr7 {
    public final float c;
    public final float d;
    public final float e;
    public final float f;

    public rr7(float f, float f2, float f3, float f4) {
        super(1);
        this.c = f;
        this.d = f2;
        this.e = f3;
        this.f = f4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rr7)) {
            return false;
        }
        rr7 rr7Var = (rr7) obj;
        return Float.compare(this.c, rr7Var.c) == 0 && Float.compare(this.d, rr7Var.d) == 0 && Float.compare(this.e, rr7Var.e) == 0 && Float.compare(this.f, rr7Var.f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f) + rz1.c(this.e, rz1.c(this.d, Float.hashCode(this.c) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sbR = rz1.r("RelativeQuadTo(dx1=", this.c, ", dy1=", this.d, ", dx2=");
        sbR.append(this.e);
        sbR.append(", dy2=");
        sbR.append(this.f);
        sbR.append(")");
        return sbR.toString();
    }
}
