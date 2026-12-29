package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class yaa {
    public final aba a;

    public yaa(aba abaVar) {
        this.a = abaVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(oj2 oj2Var) {
        xaa xaaVar;
        if (oj2Var instanceof xaa) {
            xaaVar = (xaa) oj2Var;
            int i = xaaVar.F;
            if ((i & Integer.MIN_VALUE) != 0) {
                xaaVar.F = i - Integer.MIN_VALUE;
            } else {
                xaaVar = new xaa(this, oj2Var);
            }
        } else {
            xaaVar = new xaa(this, oj2Var);
        }
        Object obj = xaaVar.D;
        int i2 = xaaVar.F;
        if (i2 != 0) {
            if (i2 == 1) {
                jy0.F(obj);
                return ((uw8) obj).D;
            }
            fi3.n("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        jy0.F(obj);
        xaaVar.F = 1;
        Object objC = ((eba) this.a).c(xaaVar);
        il2 il2Var = il2.D;
        return objC == il2Var ? il2Var : objC;
    }
}
