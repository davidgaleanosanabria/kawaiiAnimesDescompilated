package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class rj4 {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final long e;

    public rj4(float f, float f2, float f3, float f4, long j) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rj4)) {
            return false;
        }
        rj4 rj4Var = (rj4) obj;
        return Float.compare(this.a, rj4Var.a) == 0 && Float.compare(this.b, rj4Var.b) == 0 && Float.compare(this.c, rj4Var.c) == 0 && Float.compare(this.d, rj4Var.d) == 0 && f9b.a(this.e, rj4Var.e);
    }

    public final int hashCode() {
        return Long.hashCode(this.e) + rz1.c(this.d, rz1.c(this.c, rz1.c(this.b, Float.hashCode(this.a) * 31, 31), 31), 31);
    }

    public final String toString() {
        String strH = k02.h(this.e);
        StringBuilder sbR = rz1.r("GiftParticle(x=", this.a, ", speed=", this.b, ", phase=");
        rz1.x(sbR, this.c, ", size=", this.d, ", color=");
        return rz1.o(sbR, strH, ")");
    }
}
