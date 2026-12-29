package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class c16 {
    public final int a;
    public final b16[] b;
    public final g16 c;
    public final List d;
    public final boolean e;
    public final int f;
    public final int g;
    public final int h;

    public c16(int i, b16[] b16VarArr, g16 g16Var, List list, boolean z, int i2) {
        this.a = i;
        this.b = b16VarArr;
        this.c = g16Var;
        this.d = list;
        this.e = z;
        this.f = i2;
        int iMax = 0;
        for (b16 b16Var : b16VarArr) {
            iMax = Math.max(iMax, b16Var.m);
        }
        this.g = iMax;
        int i3 = iMax + this.f;
        this.h = i3 >= 0 ? i3 : 0;
    }

    public final b16[] a(int i, int i2, int i3) {
        int i4;
        int i5;
        b16[] b16VarArr = this.b;
        int length = b16VarArr.length;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        while (i6 < length) {
            b16 b16Var = b16VarArr[i6];
            int i9 = i7 + 1;
            int i10 = (int) ((xl4) this.d.get(i7)).a;
            int i11 = this.c.b[i8];
            boolean z = this.e;
            int i12 = this.a;
            if (z) {
                i5 = i8;
                i4 = i12;
            } else {
                i4 = i8;
                i5 = i12;
            }
            b16Var.m(i, i11, i2, i3, i4, i5);
            i8 += i10;
            i6++;
            i7 = i9;
        }
        return b16VarArr;
    }
}
