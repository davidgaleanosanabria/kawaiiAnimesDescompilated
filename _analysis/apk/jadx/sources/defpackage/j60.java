package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class j60 extends l60 {
    public float a;
    public float b;
    public float c;

    public j60(float f, float f2, float f3) {
        this.a = f;
        this.b = f2;
        this.c = f3;
    }

    @Override // defpackage.l60
    public final float a(int i) {
        if (i == 0) {
            return this.a;
        }
        if (i == 1) {
            return this.b;
        }
        if (i != 2) {
            return 0.0f;
        }
        return this.c;
    }

    @Override // defpackage.l60
    public final int b() {
        return 3;
    }

    @Override // defpackage.l60
    public final l60 c() {
        return new j60(0.0f, 0.0f, 0.0f);
    }

    @Override // defpackage.l60
    public final void d() {
        this.a = 0.0f;
        this.b = 0.0f;
        this.c = 0.0f;
    }

    @Override // defpackage.l60
    public final void e(int i, float f) {
        if (i == 0) {
            this.a = f;
        } else if (i == 1) {
            this.b = f;
        } else {
            if (i != 2) {
                return;
            }
            this.c = f;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof j60)) {
            return false;
        }
        j60 j60Var = (j60) obj;
        return j60Var.a == this.a && j60Var.b == this.b && j60Var.c == this.c;
    }

    public final int hashCode() {
        return Float.hashCode(this.c) + rz1.c(this.b, Float.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        float f = this.a;
        float f2 = this.b;
        float f3 = this.c;
        StringBuilder sbR = rz1.r("AnimationVector3D: v1 = ", f, ", v2 = ", f2, ", v3 = ");
        sbR.append(f3);
        return sbR.toString();
    }
}
