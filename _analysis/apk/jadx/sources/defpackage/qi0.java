package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class qi0 implements si0 {
    public final /* synthetic */ byte D;

    public /* synthetic */ qi0(byte b) {
        this.D = b;
    }

    @Override // defpackage.si0
    public final void g(q03 q03Var, int i, int[] iArr, ny5 ny5Var, int[] iArr2) {
        byte b = this.D;
        ny5 ny5Var2 = ny5.D;
        int i2 = 0;
        switch (b) {
            case 0:
                int length = iArr.length;
                int i3 = 0;
                int i4 = 0;
                while (i2 < length) {
                    int i5 = iArr[i2];
                    iArr2[i3] = i4;
                    i4 += i5;
                    i2++;
                    i3++;
                }
                break;
            case 1:
                int i6 = 0;
                for (int i7 : iArr) {
                    i6 += i7;
                }
                int i8 = i - i6;
                int length2 = iArr.length;
                int i9 = 0;
                while (i2 < length2) {
                    int i10 = iArr[i2];
                    iArr2[i9] = i8;
                    i8 += i10;
                    i2++;
                    i9++;
                }
                break;
            case 2:
                if (ny5Var == ny5Var2) {
                    eq2.A(i, iArr, iArr2, false);
                } else {
                    eq2.z(iArr, iArr2, true);
                }
                break;
            default:
                if (ny5Var == ny5Var2) {
                    eq2.z(iArr, iArr2, false);
                } else {
                    eq2.A(i, iArr, iArr2, true);
                }
                break;
        }
    }

    public final String toString() {
        switch (this.D) {
            case 0:
                return "AbsoluteArrangement#Left";
            case 1:
                return "AbsoluteArrangement#Right";
            case 2:
                return "Arrangement#End";
            default:
                return "Arrangement#Start";
        }
    }
}
