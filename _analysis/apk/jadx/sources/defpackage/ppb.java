package defpackage;

import java.math.RoundingMode;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ppb implements ta9 {
    public final opb a;
    public final int b;
    public final long c;
    public final long d;
    public final long e;

    public ppb(opb opbVar, int i, long j, long j2) {
        this.a = opbVar;
        this.b = i;
        this.c = j;
        long j3 = (j2 - j) / ((long) opbVar.c);
        this.d = j3;
        this.e = i(j3);
    }

    @Override // defpackage.ta9
    public final boolean c() {
        return true;
    }

    @Override // defpackage.ta9
    public final sa9 f(long j) {
        opb opbVar = this.a;
        long j2 = (((long) opbVar.b) * j) / (((long) this.b) * 1000000);
        long j3 = this.d - 1;
        long jK = iib.k(j2, 0L, j3);
        int i = opbVar.c;
        long j4 = this.c;
        long jI = i(jK);
        va9 va9Var = new va9(jI, (((long) i) * jK) + j4);
        if (jI >= j || jK == j3) {
            return new sa9(va9Var, va9Var);
        }
        long j5 = jK + 1;
        return new sa9(va9Var, new va9(i(j5), (((long) i) * j5) + j4));
    }

    @Override // defpackage.ta9
    public final long h() {
        return this.e;
    }

    public final long i(long j) {
        long j2 = j * ((long) this.b);
        long j3 = this.a.b;
        String str = iib.a;
        return iib.V(j2, 1000000L, j3, RoundingMode.DOWN);
    }
}
