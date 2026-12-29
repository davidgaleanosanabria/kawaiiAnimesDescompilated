package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class mz6 implements ta9 {
    public final long a;
    public final nz6[] b;
    public final int c;

    public mz6(long j, nz6[] nz6VarArr, int i) {
        this.a = j;
        this.b = nz6VarArr;
        this.c = i;
    }

    @Override // defpackage.ta9
    public final boolean c() {
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x005f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x0061  */
    /* JADX WARN: Code duplicated, block: B:31:0x0072  */
    /* JADX WARN: Code duplicated, block: B:33:0x0078  */
    /* JADX WARN: Code duplicated, block: B:36:0x0082  */
    /* JADX WARN: Code duplicated, block: B:38:0x0088  */
    /* JADX WARN: Code duplicated, block: B:40:0x008e  */
    /* JADX WARN: Code duplicated, block: B:44:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:50:0x0094 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x0094 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x0094 A[SYNTHETIC] */
    @Override // defpackage.ta9
    public final sa9 f(long j) {
        long j2;
        long j3;
        long jMin;
        long j4;
        int i;
        long jMin2;
        xta xtaVar;
        long[] jArr;
        int iA;
        int iA2;
        int iB;
        nz6[] nz6VarArr = this.b;
        int length = nz6VarArr.length;
        va9 va9Var = va9.c;
        if (length == 0) {
            return new sa9(va9Var, va9Var);
        }
        int i2 = this.c;
        if (i2 != -1) {
            xta xtaVar2 = nz6VarArr[i2].b;
            int iA3 = xtaVar2.a(j);
            if (iA3 == -1) {
                iA3 = xtaVar2.b(j);
            }
            long[] jArr2 = xtaVar2.c;
            long[] jArr3 = xtaVar2.f;
            if (iA3 == -1) {
                return new sa9(va9Var, va9Var);
            }
            j3 = jArr3[iA3];
            j2 = jArr2[iA3];
            if (j3 < j && iA3 < xtaVar2.b - 1 && (iB = xtaVar2.b(j)) != -1 && iB != iA3) {
                j4 = jArr3[iB];
                jMin = jArr2[iB];
            }
            jMin2 = j2;
            for (i = 0; i < nz6VarArr.length; i++) {
                if (i != i2) {
                    xtaVar = nz6VarArr[i].b;
                    jArr = xtaVar.c;
                    iA = xtaVar.a(j3);
                    if (iA == -1) {
                        iA = xtaVar.b(j3);
                    }
                    if (iA != -1) {
                        jMin2 = Math.min(jArr[iA], jMin2);
                    }
                    if (j4 == -9223372036854775807L) {
                        iA2 = xtaVar.a(j4);
                        if (iA2 == -1) {
                            iA2 = xtaVar.b(j4);
                        }
                        if (iA2 != -1) {
                            jMin = Math.min(jArr[iA2], jMin);
                        }
                    }
                }
            }
            va9 va9Var2 = new va9(j3, jMin2);
            return j4 == -9223372036854775807L ? new sa9(va9Var2, va9Var2) : new sa9(va9Var2, new va9(j4, jMin));
        }
        j2 = Long.MAX_VALUE;
        j3 = j;
        jMin = -1;
        j4 = -9223372036854775807L;
        jMin2 = j2;
        while (i < nz6VarArr.length) {
            if (i != i2) {
                xtaVar = nz6VarArr[i].b;
                jArr = xtaVar.c;
                iA = xtaVar.a(j3);
                if (iA == -1) {
                    iA = xtaVar.b(j3);
                }
                if (iA != -1) {
                    jMin2 = Math.min(jArr[iA], jMin2);
                }
                if (j4 == -9223372036854775807L) {
                    iA2 = xtaVar.a(j4);
                    if (iA2 == -1) {
                        iA2 = xtaVar.b(j4);
                    }
                    if (iA2 != -1) {
                        jMin = Math.min(jArr[iA2], jMin);
                    }
                }
            }
        }
        va9 va9Var3 = new va9(j3, jMin2);
        if (j4 == -9223372036854775807L) {
        }
    }

    @Override // defpackage.ta9
    public final long h() {
        return this.a;
    }
}
