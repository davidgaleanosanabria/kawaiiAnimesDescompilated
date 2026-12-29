package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class i42 {
    public final ej a;
    public final dj9 b;
    public final qe9 c;
    public final di4 d;

    public i42(ej ejVar, dj9 dj9Var, qe9 qe9Var, di4 di4Var) {
        ejVar.getClass();
        dj9Var.getClass();
        qe9Var.getClass();
        di4Var.getClass();
        this.a = ejVar;
        this.b = dj9Var;
        this.c = qe9Var;
        this.d = di4Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(String str, mj2 mj2Var) {
        h42 h42Var;
        String strR1;
        long j;
        if (mj2Var instanceof h42) {
            h42Var = (h42) mj2Var;
            int i = h42Var.G;
            if ((i & Integer.MIN_VALUE) != 0) {
                h42Var.G = i - Integer.MIN_VALUE;
            } else {
                h42Var = new h42(this, mj2Var);
            }
        } else {
            h42Var = new h42(this, mj2Var);
        }
        Object objB = h42Var.E;
        int i2 = h42Var.G;
        if (i2 == 0) {
            jy0.F(objB);
            long jA = vx6.a();
            if (((u00) this.b).a().C()) {
                this.d.getClass();
                strR1 = di4.a(str);
            } else {
                strR1 = r5a.r1(str, "/");
            }
            h42Var.D = jA;
            h42Var.G = 1;
            objB = this.a.b(strR1, h42Var);
            il2 il2Var = il2.D;
            if (objB == il2Var) {
                return il2Var;
            }
            j = jA;
        } else {
            if (i2 != 1) {
                fi3.n("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = h42Var.D;
            jy0.F(objB);
        }
        Boolean bool = (Boolean) objB;
        jy0.s(this.c, bool.booleanValue() ? "native_show_is_file_cached_success_time" : "native_show_is_file_cached_failure_time", new Double(ri3.i(jna.c(j))), null, null, null, null, null, 252);
        return bool;
    }
}
