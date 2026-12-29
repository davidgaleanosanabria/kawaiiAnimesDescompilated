package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class wo6 {
    public final long a;
    public final long b;
    public final long c;
    public final float d;
    public final float e;

    static {
        new wo6(new vo6());
        String str = iib.a;
    }

    public wo6(vo6 vo6Var) {
        long j = vo6Var.a;
        long j2 = vo6Var.b;
        long j3 = vo6Var.c;
        float f = vo6Var.d;
        float f2 = vo6Var.e;
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = f;
        this.e = f2;
    }

    public final vo6 a() {
        vo6 vo6Var = new vo6();
        vo6Var.a = this.a;
        vo6Var.b = this.b;
        vo6Var.c = this.c;
        vo6Var.d = this.d;
        vo6Var.e = this.e;
        return vo6Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wo6)) {
            return false;
        }
        wo6 wo6Var = (wo6) obj;
        return this.a == wo6Var.a && this.b == wo6Var.b && this.c == wo6Var.c && this.d == wo6Var.d && this.e == wo6Var.e;
    }

    public final int hashCode() {
        long j = this.a;
        long j2 = this.b;
        int i = ((((int) (j ^ (j >>> 32))) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.c;
        int i2 = (i + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        float f = this.d;
        int iFloatToIntBits = (i2 + (f != 0.0f ? Float.floatToIntBits(f) : 0)) * 31;
        float f2 = this.e;
        return iFloatToIntBits + (f2 != 0.0f ? Float.floatToIntBits(f2) : 0);
    }
}
