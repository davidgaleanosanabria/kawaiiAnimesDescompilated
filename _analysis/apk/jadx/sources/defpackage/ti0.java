package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ti0 implements si0, vi0 {
    public final float D;
    public final ui0 E;
    public final float F;

    public ti0(float f, ui0 ui0Var) {
        this.D = f;
        this.E = ui0Var;
        this.F = f;
    }

    @Override // defpackage.si0
    public final float b() {
        return this.F;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ti0)) {
            return false;
        }
        ti0 ti0Var = (ti0) obj;
        return ke3.b(this.D, ti0Var.D) && this.E.equals(ti0Var.E);
    }

    @Override // defpackage.si0
    public final void g(q03 q03Var, int i, int[] iArr, ny5 ny5Var, int[] iArr2) {
        int i2;
        if (iArr.length != 0) {
            int iG0 = q03Var.G0(this.D);
            boolean z = ny5Var == ny5.E;
            if (z) {
                int length = iArr.length;
                int i3 = 0;
                int iMin = 0;
                int i4 = 0;
                while (i3 < length) {
                    int iMax = Math.max(0, i - iArr[i3]);
                    iArr2[i4] = iMax;
                    iMin = Math.min(iG0, iMax);
                    i = iArr2[i4] - iMin;
                    i3++;
                    i4++;
                }
                i2 = i + iMin;
            } else {
                int length2 = iArr.length;
                int i5 = 0;
                int i6 = 0;
                int i7 = 0;
                int i8 = 0;
                while (i5 < length2) {
                    int i9 = iArr[i5];
                    int iMin2 = Math.min(i6, i - i9);
                    iArr2[i8] = iMin2;
                    int iMin3 = Math.min(iG0, (i - iMin2) - i9);
                    int i10 = iArr2[i8] + i9 + iMin3;
                    i5++;
                    i7 = iMin3;
                    i6 = i10;
                    i8++;
                }
                i2 = i - (i6 - i7);
            }
            if (i2 > 0) {
                int iA = this.E.a(i2, ny5Var);
                if (z) {
                    iA -= i2;
                }
                if (iA != 0) {
                    int length3 = iArr2.length;
                    for (int i11 = 0; i11 < length3; i11++) {
                        iArr2[i11] = iArr2[i11] + iA;
                    }
                }
            }
        }
    }

    public final int hashCode() {
        return this.E.hashCode() + (((Float.hashCode(this.D) * 31) + 1231) * 31);
    }

    @Override // defpackage.vi0
    public final void j(q03 q03Var, int i, int[] iArr, int[] iArr2) {
        g(q03Var, i, iArr, ny5.D, iArr2);
    }

    public final String toString() {
        return "Arrangement#spacedAligned(" + ke3.c(this.D) + ", " + this.E + ")";
    }
}
