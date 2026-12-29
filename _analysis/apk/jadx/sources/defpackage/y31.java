package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class y31 implements bt2 {
    public final b35 a;
    public final ol7 b;
    public final le9 c;
    public final gu3 d;

    public y31(b35 b35Var, ol7 ol7Var, le9 le9Var, gu3 gu3Var) {
        this.a = b35Var;
        this.b = ol7Var;
        this.c = le9Var;
        this.d = gu3Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.bt2
    public final Object a(oj2 oj2Var) throws Throwable {
        x31 x31Var;
        le9 le9Var;
        Throwable th;
        le9 le9Var2;
        if (oj2Var instanceof x31) {
            x31Var = (x31) oj2Var;
            int i = x31Var.G;
            if ((i & Integer.MIN_VALUE) != 0) {
                x31Var.G = i - Integer.MIN_VALUE;
            } else {
                x31Var = new x31(this, oj2Var);
            }
        } else {
            x31Var = new x31(this, oj2Var);
        }
        Object obj = x31Var.E;
        int i2 = x31Var.G;
        mj2 mj2Var = null;
        il2 il2Var = il2.D;
        try {
            if (i2 == 0) {
                jy0.F(obj);
                le9Var = this.c;
                x31Var.D = le9Var;
                x31Var.G = 1;
                if (le9Var.a(x31Var) != il2Var) {
                }
                return il2Var;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    fi3.n("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                le9Var2 = x31Var.D;
                try {
                    jy0.F(obj);
                    ys2 ys2Var = (ys2) obj;
                    le9Var2.c();
                    return ys2Var;
                } catch (Throwable th2) {
                    th = th2;
                    le9Var2.c();
                    throw th;
                }
            }
            le9 le9Var3 = x31Var.D;
            jy0.F(obj);
            le9Var = le9Var3;
            cb cbVar = new cb(this, (byte) 27);
            x31Var.D = le9Var;
            x31Var.G = 2;
            Object objE0 = q61.e0(fm3.D, new qb(cbVar, mj2Var, (byte) 28), x31Var);
            if (objE0 != il2Var) {
                le9 le9Var4 = le9Var;
                obj = objE0;
                le9Var2 = le9Var4;
                ys2 ys2Var2 = (ys2) obj;
                le9Var2.c();
                return ys2Var2;
            }
            return il2Var;
        } catch (Throwable th3) {
            le9 le9Var5 = le9Var;
            th = th3;
            le9Var2 = le9Var5;
            le9Var2.c();
            throw th;
        }
    }
}
