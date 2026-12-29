package defpackage;

import android.view.View;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class tw implements bx7, hl2 {
    public final View D;
    public final lka E;
    public final hl2 F;
    public final AtomicReference G = new AtomicReference(null);

    public tw(View view, lka lkaVar, hl2 hl2Var) {
        this.D = view;
        this.E = lkaVar;
        this.F = hl2Var;
    }

    @Override // defpackage.bx7
    public final View I() {
        return this.D;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.bx7
    public final void R(vw7 vw7Var, oj2 oj2Var) {
        sw swVar;
        if (oj2Var instanceof sw) {
            swVar = (sw) oj2Var;
            int i = swVar.F;
            if ((i & Integer.MIN_VALUE) != 0) {
                swVar.F = i - Integer.MIN_VALUE;
            } else {
                swVar = new sw(this, oj2Var);
            }
        } else {
            swVar = new sw(this, oj2Var);
        }
        Object obj = swVar.D;
        int i2 = swVar.F;
        if (i2 == 0) {
            jy0.F(obj);
            w wVar = new w((Object) vw7Var, (Object) this, (byte) 6);
            mj2 mj2Var = null;
            x xVar = new x(this, mj2Var, (byte) 11);
            swVar.F = 1;
            if (t6b.l(new vo((Object) wVar, (Object) this.G, (Object) xVar, mj2Var, (byte) 10), swVar) == il2.D) {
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
        return this.F.k();
    }
}
