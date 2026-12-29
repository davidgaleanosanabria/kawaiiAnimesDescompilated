package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class mx0 implements ox0 {
    public final float a;
    public final float b;
    public final float c;
    public final saa d;

    public mx0(float f, float f2, float f3, saa saaVar) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = saaVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mx0)) {
            return false;
        }
        mx0 mx0Var = (mx0) obj;
        return Float.compare(this.a, mx0Var.a) == 0 && Float.compare(this.b, mx0Var.b) == 0 && Float.compare(this.c, mx0Var.c) == 0 && this.d == mx0Var.d;
    }

    public final int hashCode() {
        return this.d.hashCode() + rz1.c(this.c, rz1.c(this.b, Float.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sbR = rz1.r("InProgress(touchX=", this.a, ", touchY=", this.b, ", progress=");
        sbR.append(this.c);
        sbR.append(", swipeEdge=");
        sbR.append(this.d);
        sbR.append(")");
        return sbR.toString();
    }
}
