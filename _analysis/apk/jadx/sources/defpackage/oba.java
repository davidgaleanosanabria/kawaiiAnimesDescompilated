package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class oba {
    public final jfb a;

    public oba(jfb jfbVar) {
        this.a = jfbVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(oj2 oj2Var) {
        nba nbaVar;
        if (oj2Var instanceof nba) {
            nbaVar = (nba) oj2Var;
            int i = nbaVar.F;
            if ((i & Integer.MIN_VALUE) != 0) {
                nbaVar.F = i - Integer.MIN_VALUE;
            } else {
                nbaVar = new nba(this, oj2Var);
            }
        } else {
            nbaVar = new nba(this, oj2Var);
        }
        Object obj = nbaVar.D;
        int i2 = nbaVar.F;
        if (i2 != 0) {
            if (i2 == 1) {
                jy0.F(obj);
                return ((uw8) obj).D;
            }
            fi3.n("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        jy0.F(obj);
        nbaVar.F = 1;
        Object objY = ((thb) this.a).y(nbaVar);
        il2 il2Var = il2.D;
        return objY == il2Var ? il2Var : objY;
    }
}
