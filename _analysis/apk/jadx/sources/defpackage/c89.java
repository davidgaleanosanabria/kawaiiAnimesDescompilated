package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class c89 implements da7 {
    public final o89 D;
    public boolean E;

    public c89(o89 o89Var, boolean z) {
        this.D = o89Var;
        this.E = z;
    }

    @Override // defpackage.da7
    public final long A0(int i, long j, long j2) {
        if (!this.E) {
            return 0L;
        }
        o89 o89Var = this.D;
        if (o89Var.a.a()) {
            return 0L;
        }
        return o89Var.i(o89Var.e(o89Var.a.e(o89Var.e(o89Var.h(j2)))));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.da7
    public final Object H(long j, long j2, mj2 mj2Var) throws Throwable {
        b89 b89Var;
        long jD;
        if (mj2Var instanceof b89) {
            b89Var = (b89) mj2Var;
            int i = b89Var.G;
            if ((i & Integer.MIN_VALUE) != 0) {
                b89Var.G = i - Integer.MIN_VALUE;
            } else {
                b89Var = new b89(this, (oj2) mj2Var);
            }
        } else {
            b89Var = new b89(this, (oj2) mj2Var);
        }
        Object objA = b89Var.E;
        int i2 = b89Var.G;
        if (i2 == 0) {
            jy0.F(objA);
            jD = 0;
            if (this.E) {
                o89 o89Var = this.D;
                if (!o89Var.i) {
                    b89Var.D = j2;
                    b89Var.G = 1;
                    objA = o89Var.a(j2, b89Var);
                    il2 il2Var = il2.D;
                    if (objA == il2Var) {
                        return il2Var;
                    }
                }
                jD = zkb.d(j2, jD);
            }
            return new zkb(jD);
        }
        if (i2 != 1) {
            fi3.n("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        j2 = b89Var.D;
        jy0.F(objA);
        jD = ((zkb) objA).a;
        jD = zkb.d(j2, jD);
        return new zkb(jD);
    }
}
