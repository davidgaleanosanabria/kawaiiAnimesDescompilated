package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class vq5 {
    public final xw9 a;
    public wq5 b;
    public c94 c;

    public vq5(xw9 xw9Var) {
        this.a = xw9Var;
    }

    public final wq5 a() {
        wq5 wq5Var = this.b;
        if (wq5Var != null) {
            return wq5Var;
        }
        vc5.b0("keyboardActions");
        throw null;
    }

    public final boolean b(int i) {
        vd4 vd4Var;
        xw9 xw9Var;
        if (i == 7) {
            vd4Var = a().a;
        } else {
            if (i == 2) {
                a();
            } else if (i == 6) {
                vd4Var = a().b;
            } else if (i == 5) {
                a();
            } else if (i == 3) {
                vd4Var = a().c;
            } else if (i == 4) {
                a();
            } else if (i != 1 && i != 0) {
                fi3.n("invalid ImeAction");
                return false;
            }
            vd4Var = null;
        }
        if (vd4Var != null) {
            vd4Var.invoke(this);
            return true;
        }
        if (i == 6) {
            c94 c94Var = this.c;
            if (c94Var != null) {
                ((f94) c94Var).h(1, true);
                return true;
            }
            vc5.b0("focusManager");
            throw null;
        }
        if (i != 5) {
            if (i != 7 || (xw9Var = this.a) == null) {
                return false;
            }
            ((zz2) xw9Var).a();
            return true;
        }
        c94 c94Var2 = this.c;
        if (c94Var2 != null) {
            ((f94) c94Var2).h(2, true);
            return true;
        }
        vc5.b0("focusManager");
        throw null;
    }
}
