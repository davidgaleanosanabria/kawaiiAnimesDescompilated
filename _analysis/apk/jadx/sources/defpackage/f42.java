package defpackage;

import com.unity3d.ads.TokenConfiguration;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class f42 {
    public final si a;

    public f42(si siVar) {
        siVar.getClass();
        this.a = siVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(int i, TokenConfiguration tokenConfiguration, oj2 oj2Var) {
        e42 e42Var;
        if (oj2Var instanceof e42) {
            e42Var = (e42) oj2Var;
            int i2 = e42Var.F;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                e42Var.F = i2 - Integer.MIN_VALUE;
            } else {
                e42Var = new e42(this, oj2Var);
            }
        } else {
            e42Var = new e42(this, oj2Var);
        }
        Object objL = e42Var.D;
        int i3 = e42Var.F;
        if (i3 == 0) {
            jy0.F(objL);
            e42Var.F = 1;
            si siVar = this.a;
            siVar.getClass();
            objL = t6b.l(new ri(siVar, tokenConfiguration, i, null), e42Var);
            il2 il2Var = il2.D;
            if (objL == il2Var) {
                return il2Var;
            }
        } else {
            if (i3 != 1) {
                fi3.n("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            jy0.F(objL);
        }
        return objL;
    }
}
