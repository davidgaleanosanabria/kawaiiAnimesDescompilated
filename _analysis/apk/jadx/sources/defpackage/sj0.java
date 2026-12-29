package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class sj0 implements s44 {
    public final float D;
    public final float E;

    public sj0(float f, q03 q03Var) {
        this.D = f;
        this.E = q03Var.b() * 386.0878f * 160.0f * 0.84f;
    }

    public final i44 a(float f) {
        double dB = b(f);
        return new i44(f, (float) (Math.exp(1.7362676463664735d * dB) * ((double) (this.D * this.E))), (long) (Math.exp(dB / 1.3582017421722412d) * 1000.0d));
    }

    public final double b(float f) {
        float[] fArr = eq.a;
        return Math.log(((double) (Math.abs(f) * 0.35f)) / ((double) (this.D * this.E)));
    }

    @Override // defpackage.s44
    public final float d() {
        return this.D;
    }

    @Override // defpackage.s44
    public final float j(float f, long j) {
        return f * ((float) Math.exp(((j / 1000000) / 1000.0f) * this.E));
    }

    @Override // defpackage.s44
    public final float k(float f, float f2, long j) {
        float f3 = this.E;
        return ((f2 / f3) * ((float) Math.exp((f3 * (j / 1000000)) / 1000.0f))) + (f - (f2 / f3));
    }

    @Override // defpackage.s44
    public final long m(float f) {
        return ((long) ((((float) Math.log(this.D / Math.abs(f))) * 1000.0f) / this.E)) * 1000000;
    }

    @Override // defpackage.s44
    public final float p(float f, float f2) {
        float fAbs = Math.abs(f2);
        float f3 = this.D;
        if (fAbs <= f3) {
            return f;
        }
        double dLog = Math.log(Math.abs(f3 / f2));
        float f4 = this.E;
        return ((f2 / f4) * ((float) Math.exp((((double) f4) * ((dLog / ((double) f4)) * 1000.0d)) / 1000.0d))) + (f - (f2 / f4));
    }

    public sj0() {
        this.D = 0.1f;
        this.E = -4.2f;
    }

    public sj0(float f, float f2, float f3, float f4) {
        this.D = f3;
        this.E = f4;
    }
}
