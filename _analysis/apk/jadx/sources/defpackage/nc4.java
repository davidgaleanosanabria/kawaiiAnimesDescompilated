package defpackage;

import android.util.SparseArray;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class nc4 implements ta9 {
    public final SparseArray a;
    public final SparseArray b;
    public final long c;
    public final long d;
    public final int e;

    public nc4(SparseArray sparseArray, SparseArray sparseArray2, long j, long j2, int i) {
        this.a = sparseArray;
        this.b = sparseArray2;
        this.c = j;
        this.d = j2;
        this.e = i;
    }

    @Override // defpackage.ta9
    public final boolean c() {
        return true;
    }

    @Override // defpackage.ta9
    public final sa9 f(long j) {
        SparseArray sparseArray = this.a;
        int i = this.e;
        long[] jArr = (long[]) sparseArray.get(i);
        SparseArray sparseArray2 = this.b;
        long[] jArr2 = (long[]) sparseArray2.get(i);
        if (jArr == null || jArr2 == null) {
            jArr = (long[]) sparseArray.get(i);
            jArr2 = (long[]) sparseArray2.get(i);
            if (jArr == null || jArr2 == null) {
                jArr = (long[]) sparseArray.valueAt(0);
                jArr2 = (long[]) sparseArray2.valueAt(0);
            }
        }
        if (jArr.length == 0 || j < jArr[0]) {
            va9 va9Var = new va9(0L, this.d);
            return new sa9(va9Var, va9Var);
        }
        int iF = iib.f(jArr, j, true);
        va9 va9Var2 = new va9(jArr[iF], jArr2[iF]);
        return new sa9(va9Var2, va9Var2);
    }

    @Override // defpackage.ta9
    public final long h() {
        return this.c;
    }
}
