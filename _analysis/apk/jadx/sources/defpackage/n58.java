package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class n58 extends jaa implements ge4 {
    public final /* synthetic */ byte D;
    public boolean E;
    public /* synthetic */ Object F;
    public final /* synthetic */ ge4 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n58(ge4 ge4Var, mj2 mj2Var, byte b) {
        super(2, mj2Var);
        this.D = b;
        this.G = ge4Var;
    }

    @Override // defpackage.wz0
    public final mj2 create(Object obj, mj2 mj2Var) {
        byte b = this.D;
        ge4 ge4Var = this.G;
        switch (b) {
            case 0:
                n58 n58Var = new n58(ge4Var, mj2Var, (byte) 0);
                n58Var.F = obj;
                return n58Var;
            default:
                n58 n58Var2 = new n58(ge4Var, mj2Var, (byte) 1);
                n58Var2.F = obj;
                return n58Var2;
        }
    }

    @Override // defpackage.ge4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.D;
        oab oabVar = oab.a;
        switch (b) {
            case 0:
                return ((n58) create((t27) obj, (mj2) obj2)).invokeSuspend(oabVar);
            default:
                return ((n58) create((hl2) obj, (mj2) obj2)).invokeSuspend(oabVar);
        }
    }

    @Override // defpackage.wz0
    public final Object invokeSuspend(Object obj) {
        byte b = this.D;
        ge4 ge4Var = this.G;
        il2 il2Var = il2.D;
        switch (b) {
            case 0:
                t27 t27Var = (t27) this.F;
                boolean z = this.E;
                if (!z) {
                    jy0.F(obj);
                    this.F = null;
                    this.E = true;
                    obj = ge4Var.invoke(t27Var, this);
                    if (obj == il2Var) {
                        return il2Var;
                    }
                } else {
                    if (!z) {
                        fi3.n("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    jy0.F(obj);
                }
                t27 t27Var2 = (t27) obj;
                t27Var2.getClass();
                ((AtomicBoolean) t27Var2.b.D).set(true);
                return t27Var2;
            default:
                boolean z2 = this.E;
                if (!z2) {
                    jy0.F(obj);
                    hl2 hl2Var = (hl2) this.F;
                    this.E = true;
                    if (ge4Var.invoke(hl2Var, this) == il2Var) {
                        return il2Var;
                    }
                } else {
                    if (!z2) {
                        fi3.n("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    jy0.F(obj);
                }
                return oab.a;
        }
    }
}
