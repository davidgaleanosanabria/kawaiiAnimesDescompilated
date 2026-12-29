package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class rc4 {
    public final float a;
    public final float b;
    public final float c;

    public rc4(float f, float f2, float f3) {
        this.a = f;
        this.b = f2;
        this.c = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rc4)) {
            return false;
        }
        rc4 rc4Var = (rc4) obj;
        return Float.compare(this.a, rc4Var.a) == 0 && Float.compare(this.b, rc4Var.b) == 0 && Float.compare(this.c, rc4Var.c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.c) + rz1.c(this.b, Float.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbR = rz1.r("FrameArtworkPlacement(scale=", this.a, ", dx=", this.b, ", dy=");
        sbR.append(this.c);
        sbR.append(")");
        return sbR.toString();
    }
}
