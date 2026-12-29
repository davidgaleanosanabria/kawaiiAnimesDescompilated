package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public class ng2 {
    public final x02 a;
    public final x02 b;
    public final x02 c;
    public final float[] d;

    /* JADX WARN: Code duplicated, block: B:20:0x0041  */
    /* JADX WARN: Code duplicated, block: B:21:0x0046  */
    /* JADX WARN: Code duplicated, block: B:23:0x0049  */
    /* JADX WARN: Illegal instructions before constructor call */
    public ng2(x02 x02Var, x02 x02Var2, int i) {
        urb urbVar;
        float[] fArrA;
        x02 x02VarB = zzc.n(x02Var.b, 12884901888L) ? ol.b(x02Var) : x02Var;
        x02 x02VarB2 = zzc.n(x02Var2.b, 12884901888L) ? ol.b(x02Var2) : x02Var2;
        float[] fArrA2 = vc5.f;
        float[] fArr = null;
        if (i == 3) {
            boolean zN = zzc.n(x02Var.b, 12884901888L);
            boolean zN2 = zzc.n(x02Var2.b, 12884901888L);
            if (zN) {
                if (!zN2) {
                    urbVar = ((hy8) x02Var).d;
                    if (zN) {
                        fArrA = urbVar.a();
                    } else {
                        fArrA = fArrA2;
                    }
                    fArrA2 = zN2 ? urbVar.a() : fArrA2;
                    fArr = new float[]{fArrA[0] / fArrA2[0], fArrA[1] / fArrA2[1], fArrA[2] / fArrA2[2]};
                }
            } else if (zN2) {
                x02Var = x02Var2;
                urbVar = ((hy8) x02Var).d;
                if (zN) {
                    fArrA = urbVar.a();
                } else {
                    fArrA = fArrA2;
                }
                if (zN2) {
                }
                fArr = new float[]{fArrA[0] / fArrA2[0], fArrA[1] / fArrA2[1], fArrA[2] / fArrA2[2]};
            }
        }
        this(x02Var2, x02VarB, x02VarB2, fArr);
    }

    public long a(long j) {
        float fG = k02.g(j);
        float f = k02.f(j);
        float fD = k02.d(j);
        float fC = k02.c(j);
        x02 x02Var = this.b;
        long jD = x02Var.d(fG, f, fD);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jD >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jD & 4294967295L));
        float fE = x02Var.e(fG, f, fD);
        float[] fArr = this.d;
        if (fArr != null) {
            fIntBitsToFloat *= fArr[0];
            fIntBitsToFloat2 *= fArr[1];
            fE *= fArr[2];
        }
        float f2 = fIntBitsToFloat;
        float f3 = fIntBitsToFloat2;
        return this.c.f(f2, f3, fE, fC, this.a);
    }

    public ng2(x02 x02Var, x02 x02Var2, x02 x02Var3, float[] fArr) {
        this.a = x02Var;
        this.b = x02Var2;
        this.c = x02Var3;
        this.d = fArr;
    }
}
