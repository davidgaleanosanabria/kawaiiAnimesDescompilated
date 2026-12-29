package defpackage;

import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public class ptb extends vtb {
    public final WindowInsets.Builder e;

    public ptb(iub iubVar) {
        super(iubVar);
        WindowInsets windowInsetsB = iubVar.b();
        this.e = windowInsetsB != null ? hr6.i(windowInsetsB) : hr6.h();
    }

    @Override // defpackage.vtb
    public iub b() {
        a();
        iub iubVarC = iub.c(this.e.build(), null);
        p85[] p85VarArr = this.b;
        fub fubVar = iubVarC.a;
        fubVar.w(p85VarArr);
        fubVar.v(null);
        fubVar.B(this.c);
        fubVar.C(this.d);
        return iubVarC;
    }

    @Override // defpackage.vtb
    public void e(p85 p85Var) {
        this.e.setMandatorySystemGestureInsets(p85Var.e());
    }

    @Override // defpackage.vtb
    public void f(p85 p85Var) {
        this.e.setStableInsets(p85Var.e());
    }

    @Override // defpackage.vtb
    public void g(p85 p85Var) {
        this.e.setSystemGestureInsets(p85Var.e());
    }

    @Override // defpackage.vtb
    public void h(p85 p85Var) {
        this.e.setSystemWindowInsets(p85Var.e());
    }

    @Override // defpackage.vtb
    public void i(p85 p85Var) {
        this.e.setTappableElementInsets(p85Var.e());
    }

    public ptb() {
        this.e = hr6.h();
    }
}
