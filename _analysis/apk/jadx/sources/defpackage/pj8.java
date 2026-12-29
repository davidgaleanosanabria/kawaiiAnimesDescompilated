package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class pj8 implements mj8 {
    public static final i95 b = new i95(new mv7(5), new qa8(17), 23);
    public final s40 a;

    public pj8(s40 s40Var) {
        this.a = s40Var;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object a(oj2 oj2Var) {
        nj8 nj8Var;
        if (oj2Var instanceof nj8) {
            nj8Var = (nj8) oj2Var;
            int i = nj8Var.F;
            if ((i & Integer.MIN_VALUE) != 0) {
                nj8Var.F = i - Integer.MIN_VALUE;
            } else {
                nj8Var = new nj8(this, oj2Var);
            }
        } else {
            nj8Var = new nj8(this, oj2Var);
        }
        nj8 nj8Var2 = nj8Var;
        Object obj = nj8Var2.D;
        int i2 = nj8Var2.F;
        if (i2 == 0) {
            jy0.F(obj);
            Float f = new Float(0.0f);
            nj8Var2.F = 1;
            Object objA = s40.a(this.a, f, null, null, nj8Var2, 14);
            il2 il2Var = il2.D;
            if (objA == il2Var) {
                return il2Var;
            }
        } else {
            if (i2 != 1) {
                fi3.n("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            jy0.F(obj);
        }
        return oab.a;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object b(oj2 oj2Var) {
        oj8 oj8Var;
        if (oj2Var instanceof oj8) {
            oj8Var = (oj8) oj2Var;
            int i = oj8Var.F;
            if ((i & Integer.MIN_VALUE) != 0) {
                oj8Var.F = i - Integer.MIN_VALUE;
            } else {
                oj8Var = new oj8(this, oj2Var);
            }
        } else {
            oj8Var = new oj8(this, oj2Var);
        }
        oj8 oj8Var2 = oj8Var;
        Object obj = oj8Var2.D;
        int i2 = oj8Var2.F;
        if (i2 == 0) {
            jy0.F(obj);
            Float f = new Float(1.0f);
            oj8Var2.F = 1;
            Object objA = s40.a(this.a, f, null, null, oj8Var2, 14);
            il2 il2Var = il2.D;
            if (objA == il2Var) {
                return il2Var;
            }
        } else {
            if (i2 != 1) {
                fi3.n("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            jy0.F(obj);
        }
        return oab.a;
    }

    public final float c() {
        return ((Number) this.a.d()).floatValue();
    }
}
