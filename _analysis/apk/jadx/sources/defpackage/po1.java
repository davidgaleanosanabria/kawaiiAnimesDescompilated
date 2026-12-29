package defpackage;

import android.view.View;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class po1 implements bx7 {
    public final /* synthetic */ bx7 D;
    public final /* synthetic */ bx7 E;
    public final /* synthetic */ AtomicReference F;
    public final /* synthetic */ qo1 G;

    public po1(bx7 bx7Var, AtomicReference atomicReference, qo1 qo1Var) {
        this.E = bx7Var;
        this.F = atomicReference;
        this.G = qo1Var;
        this.D = bx7Var;
    }

    @Override // defpackage.bx7
    public final View I() {
        return this.D.I();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.bx7
    public final void R(vw7 vw7Var, oj2 oj2Var) {
        oo1 oo1Var;
        if (oj2Var instanceof oo1) {
            oo1Var = (oo1) oj2Var;
            int i = oo1Var.F;
            if ((i & Integer.MIN_VALUE) != 0) {
                oo1Var.F = i - Integer.MIN_VALUE;
            } else {
                oo1Var = new oo1(this, oj2Var);
            }
        } else {
            oo1Var = new oo1(this, oj2Var);
        }
        Object obj = oo1Var.D;
        int i2 = oo1Var.F;
        if (i2 == 0) {
            jy0.F(obj);
            ra1 ra1Var = new ra1((byte) 8);
            mj2 mj2Var = null;
            y yVar = new y((Object) this.G, (Object) vw7Var, (Object) this.E, mj2Var, (byte) 18);
            oo1Var.F = 1;
            if (t6b.l(new vo((Object) ra1Var, (Object) this.F, (Object) yVar, mj2Var, (byte) 10), oo1Var) == il2.D) {
                return;
            }
        } else {
            if (i2 != 1) {
                fi3.n("call to 'resume' before 'invoke' with coroutine");
                return;
            }
            jy0.F(obj);
        }
        bv2.f();
    }

    @Override // defpackage.hl2
    public final xk2 k() {
        return this.D.k();
    }
}
