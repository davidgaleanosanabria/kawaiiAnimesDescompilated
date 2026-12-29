package defpackage;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class xn9 {
    public final Set a;
    public final sd4 b;
    public final vd4 c;
    public final boolean d;
    public final kh e;
    public r14 f;
    public r14 g;

    public xn9(Set set, sd4 sd4Var, yn9 yn9Var, vd4 vd4Var, boolean z) {
        this.a = set;
        this.b = sd4Var;
        this.c = vd4Var;
        this.d = z;
        if (!set.contains(yn9.E)) {
            fi3.j("Expanded must be one of the enabled values.");
            throw null;
        }
        if (!set.contains(yn9Var)) {
            fi3.j("The initial value must be one of the enabled values.");
            throw null;
        }
        int i = un9.a;
        this.e = new kh(yn9Var, vd4Var);
        this.f = sbc.H();
        this.g = sbc.H();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(j61 j61Var, float f, oj2 oj2Var) {
        vn9 vn9Var;
        vo8 vo8Var;
        if (oj2Var instanceof vn9) {
            vn9Var = (vn9) oj2Var;
            int i = vn9Var.G;
            if ((i & Integer.MIN_VALUE) != 0) {
                vn9Var.G = i - Integer.MIN_VALUE;
            } else {
                vn9Var = new vn9(this, oj2Var);
            }
        } else {
            vn9Var = new vn9(this, oj2Var);
        }
        Object obj = vn9Var.E;
        int i2 = vn9Var.G;
        if (i2 == 0) {
            jy0.F(obj);
            vo8 vo8Var2 = new vo8();
            wn9 wn9Var = new wn9(vo8Var2, j61Var, this, f, null);
            vn9Var.D = vo8Var2;
            vn9Var.G = 1;
            Object objB = kh.b(this.e, wn9Var, vn9Var);
            il2 il2Var = il2.D;
            if (objB == il2Var) {
                return il2Var;
            }
            vo8Var = vo8Var2;
        } else {
            if (i2 != 1) {
                fi3.n("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            vo8Var = vn9Var.D;
            jy0.F(obj);
        }
        return new Float(vo8Var.D);
    }

    public final Object b(yn9 yn9Var, r14 r14Var, jaa jaaVar) {
        kh khVar = this.e;
        Object objA = khVar.a(yn9Var, p37.D, new tg(khVar, r14Var, null), jaaVar);
        oab oabVar = oab.a;
        il2 il2Var = il2.D;
        if (objA != il2Var) {
            objA = oabVar;
        }
        return objA == il2Var ? objA : oabVar;
    }

    public final yn9 c() {
        return (yn9) this.e.h.getValue();
    }

    public final Object d(jaa jaaVar) {
        Object objB;
        Set set = this.a;
        yn9 yn9Var = yn9.D;
        if (set.contains(yn9Var)) {
            return (((Boolean) this.c.invoke(yn9Var)).booleanValue() && (objB = b(yn9Var, this.g, jaaVar)) == il2.D) ? objB : oab.a;
        }
        fi3.n("Attempted to animate to hidden when skipHiddenState was enabled. Set skipHiddenState to false to use this function.");
        return null;
    }

    public final boolean e() {
        return this.e.g.getValue() != yn9.D;
    }

    public final Object f(jaa jaaVar) {
        Object objB;
        Set set = this.a;
        yn9 yn9Var = yn9.F;
        if (set.contains(yn9Var)) {
            return (((Boolean) this.c.invoke(yn9Var)).booleanValue() && (objB = b(yn9Var, this.g, jaaVar)) == il2.D) ? objB : oab.a;
        }
        fi3.n("Attempted to animate to partial expanded when skipPartiallyExpanded was enabled. Set skipPartiallyExpanded to false to use this function.");
        return null;
    }

    public final Object g(jaa jaaVar) {
        Object objB;
        mu2 mu2VarC = this.e.c();
        yn9 yn9Var = yn9.F;
        if (!mu2VarC.c(yn9Var)) {
            yn9Var = yn9.E;
        }
        return (((Boolean) this.c.invoke(yn9Var)).booleanValue() && (objB = b(yn9Var, this.f, jaaVar)) == il2.D) ? objB : oab.a;
    }
}
