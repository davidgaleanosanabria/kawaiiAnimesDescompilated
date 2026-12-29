package defpackage;

import android.os.Build;
import android.view.View;
import android.view.Window;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public class hk3 extends gk3 {
    @Override // defpackage.fk3, defpackage.kk3
    public void b(xba xbaVar, xba xbaVar2, Window window, View view, boolean z, boolean z2) {
        d3b kubVar;
        xbaVar.getClass();
        xbaVar2.getClass();
        window.getClass();
        view.getClass();
        ql6.C0(window, false);
        window.setStatusBarColor(xbaVar.a(z));
        window.setNavigationBarColor(xbaVar2.a(z2));
        window.setStatusBarContrastEnforced(false);
        window.setNavigationBarContrastEnforced(false);
        qo6 qo6Var = new qo6(view);
        int i = Build.VERSION.SDK_INT;
        if (i >= 35) {
            kubVar = new mub(window, qo6Var);
        } else if (i >= 30) {
            kubVar = new lub(window, qo6Var);
        } else {
            kubVar = i >= 26 ? new kub(window, qo6Var) : new jub(window, qo6Var);
        }
        kubVar.S(!z);
        kubVar.R(!z2);
    }
}
