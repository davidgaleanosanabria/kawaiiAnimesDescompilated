package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ioa {
    public final jfb a;

    public ioa(jfb jfbVar) {
        this.a = jfbVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(int i, boolean z, oj2 oj2Var) {
        hoa hoaVar;
        if (oj2Var instanceof hoa) {
            hoaVar = (hoa) oj2Var;
            int i2 = hoaVar.F;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                hoaVar.F = i2 - Integer.MIN_VALUE;
            } else {
                hoaVar = new hoa(this, oj2Var);
            }
        } else {
            hoaVar = new hoa(this, oj2Var);
        }
        Object obj = hoaVar.D;
        int i3 = hoaVar.F;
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
            hoaVar.F = 1;
            Object objR = ((thb) jfbVar).r(i, hoaVar);
            if (objR != il2Var) {
                return objR;
            }
        } else {
            hoaVar.F = 2;
            Object objC = ((thb) jfbVar).c(i, hoaVar);
            if (objC != il2Var) {
                return objC;
            }
        }
        return il2Var;
    }
}
