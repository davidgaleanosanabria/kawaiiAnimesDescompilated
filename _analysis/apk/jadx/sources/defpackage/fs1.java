package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class fs1 implements si0, b38 {
    public final float D;
    public final float E;
    public final float F;

    public fs1(float f, float f2) {
        this.D = f;
        this.E = f2;
        this.F = (f + f2) / 2.0f;
    }

    @Override // defpackage.b38
    public final long a(float f, float f2) {
        float f3 = f + this.D;
        float f4 = this.E;
        return t44.a(f3 / f4, (f2 + this.F) / f4);
    }

    @Override // defpackage.si0
    public final float b() {
        return this.F;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x002d  */
    @Override // defpackage.si0
    public final void g(q03 q03Var, int i, int[] iArr, ny5 ny5Var, int[] iArr2) {
        int i2;
        if (iArr.length != 0) {
            int iG0 = q03Var.G0(this.D);
            int iG1 = q03Var.G0(this.E);
            int length = iArr.length;
            int i3 = 0;
            int i4 = 0;
            while (i3 < length) {
                int i5 = iArr[i3];
                int i6 = i4 + 1;
                if (i4 == 0) {
                    i2 = 0;
                } else if (i4 == 1) {
                    int i7 = iArr[0];
                    i2 = i7 + (i7 > 0 ? iG0 : iG1);
                } else if (i4 == 2) {
                    i2 = i - i5;
                } else {
                    i2 = 0;
                }
                if (ny5Var != ny5.D) {
                    i2 = (i - i2) - i5;
                }
                iArr2[i4] = i2;
                i3++;
                i4 = i6;
            }
        }
    }

    public fs1(float f, float f2, float f3) {
        this.D = f;
        this.E = f2;
        this.F = f3;
    }
}
