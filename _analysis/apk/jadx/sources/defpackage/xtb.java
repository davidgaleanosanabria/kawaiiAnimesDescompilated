package defpackage;

import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public class xtb extends wtb {
    public p85 s;

    public xtb(iub iubVar, xtb xtbVar) {
        super(iubVar, xtbVar);
        this.s = null;
        this.s = xtbVar.s;
    }

    @Override // defpackage.fub
    public iub b() {
        return iub.c(this.c.consumeStableInsets(), null);
    }

    @Override // defpackage.fub
    public iub c() {
        return iub.c(this.c.consumeSystemWindowInsets(), null);
    }

    @Override // defpackage.fub
    public final p85 l() {
        p85 p85Var = this.s;
        if (p85Var != null) {
            return p85Var;
        }
        WindowInsets windowInsets = this.c;
        p85 p85VarC = p85.c(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
        this.s = p85VarC;
        return p85VarC;
    }

    @Override // defpackage.fub
    public boolean s() {
        return this.c.isConsumed();
    }

    @Override // defpackage.fub
    public void z(p85 p85Var) {
        this.s = p85Var;
    }

    public xtb(iub iubVar, WindowInsets windowInsets) {
        super(iubVar, windowInsets);
        this.s = null;
    }
}
