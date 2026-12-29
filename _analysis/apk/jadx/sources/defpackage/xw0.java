package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public class xw0 implements ta9 {
    public final /* synthetic */ byte a;
    public final long b;
    public final Object c;

    public xw0(long j, long j2) {
        this.a = (byte) 2;
        this.b = j;
        va9 va9Var = j2 == 0 ? va9.c : new va9(0L, j2);
        this.c = new sa9(va9Var, va9Var);
    }

    @Override // defpackage.ta9
    public final boolean c() {
        switch (this.a) {
            case 0:
            case 1:
                return true;
            default:
                return false;
        }
    }

    @Override // defpackage.ta9
    public final sa9 f(long j) {
        long j2;
        long j3;
        byte b = this.a;
        int i = 1;
        Object obj = this.c;
        switch (b) {
            case 0:
                zw0 zw0Var = (zw0) obj;
                sa9 sa9VarB = zw0Var.i[0].b(j);
                while (true) {
                    av1[] av1VarArr = zw0Var.i;
                    if (i >= av1VarArr.length) {
                        return sa9VarB;
                    }
                    sa9 sa9VarB2 = av1VarArr[i].b(j);
                    if (sa9VarB2.a.b < sa9VarB.a.b) {
                        sa9VarB = sa9VarB2;
                    }
                    i++;
                }
                break;
            case 1:
                e34 e34Var = (e34) obj;
                e34Var.k.getClass();
                b85 b85Var = e34Var.k;
                long[] jArr = (long[]) b85Var.E;
                long[] jArr2 = (long[]) b85Var.F;
                int iF = iib.f(jArr, iib.k((((long) e34Var.e) * j) / 1000000, 0L, e34Var.j - 1), false);
                if (iF == -1) {
                    j3 = 0;
                    j2 = 0;
                } else {
                    j2 = jArr[iF];
                    j3 = jArr2[iF];
                }
                int i2 = e34Var.e;
                long j4 = (j2 * 1000000) / ((long) i2);
                long j5 = this.b;
                va9 va9Var = new va9(j4, j3 + j5);
                if (j4 == j || iF == jArr.length - 1) {
                    return new sa9(va9Var, va9Var);
                }
                int i3 = iF + 1;
                return new sa9(va9Var, new va9((jArr[i3] * 1000000) / ((long) i2), j5 + jArr2[i3]));
            default:
                return (sa9) obj;
        }
    }

    @Override // defpackage.ta9
    public final long h() {
        switch (this.a) {
            case 0:
                return this.b;
            case 1:
                return ((e34) this.c).b();
            default:
                return this.b;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public xw0(long j) {
        this(j, 0L);
        this.a = (byte) 2;
    }

    public /* synthetic */ xw0(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }
}
