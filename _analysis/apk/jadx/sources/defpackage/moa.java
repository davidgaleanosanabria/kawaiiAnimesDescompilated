package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class moa {
    public final jfb a;

    public moa(jfb jfbVar) {
        this.a = jfbVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(int i, boolean z, oj2 oj2Var) {
        loa loaVar;
        if (oj2Var instanceof loa) {
            loaVar = (loa) oj2Var;
            int i2 = loaVar.F;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                loaVar.F = i2 - Integer.MIN_VALUE;
            } else {
                loaVar = new loa(this, oj2Var);
            }
        } else {
            loaVar = new loa(this, oj2Var);
        }
        Object obj = loaVar.D;
        int i3 = loaVar.F;
        if (i3 != 0) {
            if (i3 == 1 || i3 == 2) {
                jy0.F(obj);
                return ((uw8) obj).D;
            }
            fi3.n("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        jy0.F(obj);
        il2 il2Var = il2.D;
        jfb jfbVar = this.a;
        if (z) {
            loaVar.F = 1;
            Object objT = ((thb) jfbVar).t(i, loaVar);
            if (objT != il2Var) {
                return objT;
            }
        } else {
            loaVar.F = 2;
            Object objE = ((thb) jfbVar).e(i, loaVar);
            if (objE != il2Var) {
                return objE;
            }
        }
        return il2Var;
    }
}
