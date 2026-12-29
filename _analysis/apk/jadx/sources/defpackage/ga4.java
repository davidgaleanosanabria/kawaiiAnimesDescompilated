package defpackage;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ga4 extends yw6 implements l94 {
    @Override // defpackage.l94
    public final void J(g94 g94Var) {
        View viewW = sb7.w(this);
        g94Var.d(this.D.Q && sb7.w(this).hasFocusable());
        View viewFindFocus = viewW.findFocus();
        if (viewFindFocus != null) {
            g94Var.f(z84.a(viewFindFocus, viewW));
        }
    }
}
