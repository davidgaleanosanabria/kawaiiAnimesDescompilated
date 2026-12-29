package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class goa {
    public final jfb a;

    public goa(jfb jfbVar) {
        this.a = jfbVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(int i, boolean z, oj2 oj2Var) {
        foa foaVar;
        if (oj2Var instanceof foa) {
            foaVar = (foa) oj2Var;
            int i2 = foaVar.F;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                foaVar.F = i2 - Integer.MIN_VALUE;
            } else {
                foaVar = new foa(this, oj2Var);
            }
        } else {
            foaVar = new foa(this, oj2Var);
        }
        Object obj = foaVar.D;
        int i3 = foaVar.F;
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
            foaVar.F = 1;
            Object objP = ((thb) jfbVar).p(i, foaVar);
            if (objP != il2Var) {
                return objP;
            }
        } else {
            foaVar.F = 2;
            Object objA = ((thb) jfbVar).a(i, foaVar);
            if (objA != il2Var) {
                return objA;
            }
        }
        return il2Var;
    }
}
