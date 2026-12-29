package defpackage;

import android.util.Pair;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class cw6 implements kb9 {
    public final long[] a;
    public final long[] b;
    public final long c;

    public cw6(long j, long[] jArr, long[] jArr2) {
        this.a = jArr;
        this.b = jArr2;
        this.c = j == -9223372036854775807L ? iib.M(jArr2[jArr2.length - 1]) : j;
    }

    public static Pair i(long j, long[] jArr, long[] jArr2) {
        int iF = iib.f(jArr, j, true);
        long j2 = jArr[iF];
        long j3 = jArr2[iF];
        int i = iF + 1;
        if (i == jArr.length) {
            return Pair.create(Long.valueOf(j2), Long.valueOf(j3));
        }
        long j4 = jArr[i];
        return Pair.create(Long.valueOf(j), Long.valueOf(((long) ((j4 == j2 ? 0.0d : (j - j2) / (j4 - j2)) * (jArr2[i] - j3))) + j3));
    }

    @Override // defpackage.kb9
    public final long a() {
        return -1L;
    }

    @Override // defpackage.kb9
    public final long b() {
        return 0L;
    }

    @Override // defpackage.ta9
    public final boolean c() {
        return true;
    }

    @Override // defpackage.kb9
    public final long d(long j) {
        return iib.M(((Long) i(j, this.a, this.b).second).longValue());
    }

    @Override // defpackage.ta9
    public final sa9 f(long j) {
        Pair pairI = i(iib.a0(iib.k(j, 0L, this.c)), this.b, this.a);
        va9 va9Var = new va9(iib.M(((Long) pairI.first).longValue()), ((Long) pairI.second).longValue());
        return new sa9(va9Var, va9Var);
    }

    @Override // defpackage.kb9
    public final int g() {
        return -2147483647;
    }

    @Override // defpackage.ta9
    public final long h() {
        return this.c;
    }
}
