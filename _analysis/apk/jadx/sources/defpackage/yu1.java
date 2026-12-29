package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class yu1 implements ta9 {
    public final int a;
    public final int[] b;
    public final long[] c;
    public final long[] d;
    public final long[] e;
    public final long f;

    public yu1(int[] iArr, long[] jArr, long[] jArr2, long[] jArr3) {
        this.b = iArr;
        this.c = jArr;
        this.d = jArr2;
        this.e = jArr3;
        int length = iArr.length;
        this.a = length;
        if (length <= 0) {
            this.f = 0L;
        } else {
            int i = length - 1;
            this.f = jArr2[i] + jArr3[i];
        }
    }

    @Override // defpackage.ta9
    public final boolean c() {
        return true;
    }

    @Override // defpackage.ta9
    public final sa9 f(long j) {
        long[] jArr = this.e;
        int iF = iib.f(jArr, j, true);
        long j2 = jArr[iF];
        long[] jArr2 = this.c;
        va9 va9Var = new va9(j2, jArr2[iF]);
        if (j2 >= j || iF == this.a - 1) {
            return new sa9(va9Var, va9Var);
        }
        int i = iF + 1;
        return new sa9(va9Var, new va9(jArr[i], jArr2[i]));
    }

    @Override // defpackage.ta9
    public final long h() {
        return this.f;
    }

    public final String toString() {
        return "ChunkIndex(length=" + this.a + ", sizes=" + Arrays.toString(this.b) + ", offsets=" + Arrays.toString(this.c) + ", timeUs=" + Arrays.toString(this.e) + ", durationsUs=" + Arrays.toString(this.d) + ")";
    }
}
