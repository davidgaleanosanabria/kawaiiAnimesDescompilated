package defpackage;

import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class lmb {
    public static iub a(View view) {
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets == null) {
            return null;
        }
        iub iubVarC = iub.c(rootWindowInsets, null);
        fub fubVar = iubVarC.a;
        fubVar.y(iubVarC);
        View rootView = view.getRootView();
        fubVar.d(rootView);
        fubVar.p(rootView);
        fubVar.q();
        return iubVarC;
    }
}
