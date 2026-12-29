package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class hs2 extends vt7 {
    public final List E;
    public final xk2 F;
    public Object G;
    public int H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hs2(Object obj, List list, Object obj2, xk2 xk2Var) {
        super(obj);
        obj2.getClass();
        this.E = list;
        this.F = xk2Var;
        this.G = obj2;
    }

    @Override // defpackage.vt7
    public final Object a(mj2 mj2Var, Object obj) {
        this.H = 0;
        obj.getClass();
        this.G = obj;
        return f(mj2Var);
    }

    @Override // defpackage.vt7
    public final void c() {
        this.H = -1;
    }

    @Override // defpackage.vt7
    public final Object e() {
        return this.G;
    }

    @Override // defpackage.vt7
    public final Object f(mj2 mj2Var) {
        int i = this.H;
        if (i < 0) {
            return this.G;
        }
        if (i < this.E.size()) {
            return h(mj2Var);
        }
        this.H = -1;
        return this.G;
    }

    @Override // defpackage.vt7
    public final Object g(mj2 mj2Var, Object obj) {
        obj.getClass();
        this.G = obj;
        return f(mj2Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object h(mj2 mj2Var) {
        gs2 gs2Var;
        Object objInvoke;
        il2 il2Var;
        if (mj2Var instanceof gs2) {
            gs2Var = (gs2) mj2Var;
            int i = gs2Var.F;
            if ((i & Integer.MIN_VALUE) != 0) {
                gs2Var.F = i - Integer.MIN_VALUE;
            } else {
                gs2Var = new gs2(this, mj2Var);
            }
        } else {
            gs2Var = new gs2(this, mj2Var);
        }
        Object obj = gs2Var.D;
        int i2 = gs2Var.F;
        if (i2 != 0 && i2 != 1) {
            fi3.n("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        jy0.F(obj);
        do {
            int i3 = this.H;
            if (i3 != -1) {
                List list = this.E;
                if (i3 >= list.size()) {
                    this.H = -1;
                } else {
                    ie4 ie4Var = (ie4) list.get(i3);
                    this.H = i3 + 1;
                    Object obj2 = this.G;
                    gs2Var.F = 1;
                    objInvoke = ie4Var.invoke(this, obj2, gs2Var);
                    il2Var = il2.D;
                }
            }
            return this.G;
        } while (objInvoke != il2Var);
        return il2Var;
    }

    @Override // defpackage.hl2
    public final xk2 k() {
        return this.F;
    }
}
