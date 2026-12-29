package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class w79 implements kn7 {
    public static final w79 a = new w79();

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.kn7
    public final Object a(long j, ge4 ge4Var, oj2 oj2Var) {
        v79 v79Var;
        if (oj2Var instanceof v79) {
            v79Var = (v79) oj2Var;
            int i = v79Var.F;
            if ((i & Integer.MIN_VALUE) != 0) {
                v79Var.F = i - Integer.MIN_VALUE;
            } else {
                v79Var = new v79(this, oj2Var);
            }
        } else {
            v79Var = new v79(this, oj2Var);
        }
        Object obj = v79Var.D;
        int i2 = v79Var.F;
        if (i2 == 0) {
            jy0.F(obj);
            Object zkbVar = new zkb(j);
            v79Var.F = 1;
            Object objInvoke = ge4Var.invoke(zkbVar, v79Var);
            Object obj2 = il2.D;
            if (objInvoke == obj2) {
                return obj2;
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

    @Override // defpackage.kn7
    public final long b(long j, int i, vd4 vd4Var) {
        return ((zg7) vd4Var.invoke(new zg7(j))).a;
    }

    @Override // defpackage.kn7
    public final jz2 c() {
        return new cc7((byte) 1);
    }

    @Override // defpackage.kn7
    public final boolean d() {
        return false;
    }
}
