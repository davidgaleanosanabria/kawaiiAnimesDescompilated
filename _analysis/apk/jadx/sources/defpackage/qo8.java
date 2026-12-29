package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class qo8 {
    public static final qo8 e = new qo8(0.0f, 0.0f, 0.0f, 0.0f);
    public final float a;
    public final float b;
    public final float c;
    public final float d;

    public qo8(float f, float f2, float f3, float f4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
    }

    public static qo8 b(qo8 qo8Var, float f, float f2, int i) {
        if ((i & 1) != 0) {
            f = qo8Var.a;
        }
        return new qo8(f, qo8Var.b, f2, qo8Var.d);
    }

    public final boolean a(long j) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
        return (fIntBitsToFloat >= this.a) & (fIntBitsToFloat < this.c) & (fIntBitsToFloat2 >= this.b) & (fIntBitsToFloat2 < this.d);
    }

    public final long c() {
        float f = this.c;
        float f2 = this.a;
        return (((long) Float.floatToRawIntBits(((f - f2) / 2.0f) + f2)) << 32) | (((long) Float.floatToRawIntBits(this.d)) & 4294967295L);
    }

    public final long d() {
        float f = this.c;
        float f2 = this.a;
        float f3 = ((f - f2) / 2.0f) + f2;
        float f4 = this.d;
        float f5 = this.b;
        float f6 = ((f4 - f5) / 2.0f) + f5;
        return (((long) Float.floatToRawIntBits(f3)) << 32) | (((long) Float.floatToRawIntBits(f6)) & 4294967295L);
    }

    public final float e() {
        return Math.min(Math.abs(this.c - this.a), Math.abs(this.d - this.b));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qo8)) {
            return false;
        }
        qo8 qo8Var = (qo8) obj;
        return Float.compare(this.a, qo8Var.a) == 0 && Float.compare(this.b, qo8Var.b) == 0 && Float.compare(this.c, qo8Var.c) == 0 && Float.compare(this.d, qo8Var.d) == 0;
    }

    public final long f() {
        float f = this.c - this.a;
        float f2 = this.d - this.b;
        return (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L);
    }

    public final long g() {
        return (((long) Float.floatToRawIntBits(this.a)) << 32) | (((long) Float.floatToRawIntBits(this.b)) & 4294967295L);
    }

    public final qo8 h(qo8 qo8Var) {
        return new qo8(Math.max(this.a, qo8Var.a), Math.max(this.b, qo8Var.b), Math.min(this.c, qo8Var.c), Math.min(this.d, qo8Var.d));
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + rz1.c(this.c, rz1.c(this.b, Float.hashCode(this.a) * 31, 31), 31);
    }

    public final boolean i() {
        return (this.a >= this.c) | (this.b >= this.d);
    }

    public final boolean j(qo8 qo8Var) {
        return (this.a < qo8Var.c) & (qo8Var.a < this.c) & (this.b < qo8Var.d) & (qo8Var.b < this.d);
    }

    public final qo8 k(float f, float f2) {
        return new qo8(this.a + f, this.b + f2, this.c + f, this.d + f2);
    }

    public final qo8 l(long j) {
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        return new qo8(Float.intBitsToFloat(i) + this.a, Float.intBitsToFloat(i2) + this.b, Float.intBitsToFloat(i) + this.c, Float.intBitsToFloat(i2) + this.d);
    }

    public final String toString() {
        String strY = fpc.Y(this.a);
        String strY2 = fpc.Y(this.b);
        return rz1.p(rz1.s("Rect.fromLTRB(", strY, ", ", strY2, ", "), fpc.Y(this.c), ", ", fpc.Y(this.d), ")");
    }
}
