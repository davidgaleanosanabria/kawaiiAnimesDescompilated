package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class qo1 {
    public final qo1 a;
    public final sp7 b = bw9.a(null);

    public qo1(qo1 qo1Var) {
        this.a = qo1Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final void a(rn7 rn7Var, ge4 ge4Var, oj2 oj2Var) {
        no1 no1Var;
        if (oj2Var instanceof no1) {
            no1Var = (no1) oj2Var;
            int i = no1Var.F;
            if ((i & Integer.MIN_VALUE) != 0) {
                no1Var.F = i - Integer.MIN_VALUE;
            } else {
                no1Var = new no1(this, oj2Var);
            }
        } else {
            no1Var = new no1(this, oj2Var);
        }
        Object obj = no1Var.D;
        int i2 = no1Var.F;
        if (i2 != 0) {
            if (i2 == 1) {
                throw hb6.d(obj);
            }
            fi3.n("call to 'resume' before 'invoke' with coroutine");
        } else {
            jy0.F(obj);
            y yVar = new y((Object) ge4Var, (Object) this, (mj2) null, (byte) 19);
            no1Var.F = 1;
            zw7.b(rn7Var, this.a, yVar, no1Var);
        }
    }
}
