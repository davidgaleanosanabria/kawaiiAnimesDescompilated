package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class gt6 implements si0 {
    public final float D;
    public final boolean E;
    public final boolean F;
    public final float G;

    public gt6(float f, boolean z, boolean z2) {
        this.D = f;
        this.E = z;
        this.F = z2;
        this.G = (f + f) / 2.0f;
    }

    @Override // defpackage.si0
    public final float b() {
        return this.G;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0026  */
    /* JADX WARN: Code duplicated, block: B:19:0x002c  */
    @Override // defpackage.si0
    public final void g(q03 q03Var, int i, int[] iArr, ny5 ny5Var, int[] iArr2) {
        int i2;
        if (iArr.length != 0) {
            int iG0 = q03Var.G0(this.D);
            int length = iArr.length;
            int i3 = 0;
            int i4 = 0;
            while (i3 < length) {
                int i5 = iArr[i3];
                int i6 = i4 + 1;
                if (i4 == 0) {
                    i2 = 0;
                } else if (i4 == 1) {
                    boolean z = this.E;
                    if (z) {
                        i2 = iArr[0] + iG0;
                    } else {
                        if (z || !this.F) {
                            if (i4 != 2) {
                                i2 = 0;
                            }
                        }
                        i2 = i - i5;
                    }
                } else if (i4 != 2) {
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
}
