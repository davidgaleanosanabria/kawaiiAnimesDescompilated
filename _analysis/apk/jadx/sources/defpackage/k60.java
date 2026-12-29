package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class k60 extends l60 {
    public float a;
    public float b;
    public float c;
    public float d;

    public k60(float f, float f2, float f3, float f4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
    }

    @Override // defpackage.l60
    public final float a(int i) {
        if (i == 0) {
            return this.a;
        }
        if (i == 1) {
            return this.b;
        }
        if (i == 2) {
            return this.c;
        }
        if (i != 3) {
            return 0.0f;
        }
        return this.d;
    }

    @Override // defpackage.l60
    public final int b() {
        return 4;
    }

    @Override // defpackage.l60
    public final l60 c() {
        return new k60(0.0f, 0.0f, 0.0f, 0.0f);
    }

    @Override // defpackage.l60
    public final void d() {
        this.a = 0.0f;
        this.b = 0.0f;
        this.c = 0.0f;
        this.d = 0.0f;
    }

    @Override // defpackage.l60
    public final void e(int i, float f) {
        if (i == 0) {
            this.a = f;
            return;
        }
        if (i == 1) {
            this.b = f;
        } else if (i == 2) {
            this.c = f;
        } else {
            if (i != 3) {
                return;
            }
            this.d = f;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof k60)) {
            return false;
        }
        k60 k60Var = (k60) obj;
        return k60Var.a == this.a && k60Var.b == this.b && k60Var.c == this.c && k60Var.d == this.d;
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + rz1.c(this.c, rz1.c(this.b, Float.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        float f = this.a;
        float f2 = this.b;
        float f3 = this.c;
        float f4 = this.d;
        StringBuilder sbR = rz1.r("AnimationVector4D: v1 = ", f, ", v2 = ", f2, ", v3 = ");
        sbR.append(f3);
        sbR.append(", v4 = ");
        sbR.append(f4);
        return sbR.toString();
    }
}
