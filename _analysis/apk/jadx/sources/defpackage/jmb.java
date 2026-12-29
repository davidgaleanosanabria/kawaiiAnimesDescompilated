package defpackage;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class jmb implements View.OnApplyWindowInsetsListener {
    public iub a = null;
    public final /* synthetic */ View b;
    public final /* synthetic */ ai7 c;

    public jmb(View view, ai7 ai7Var) {
        this.b = view;
        this.c = ai7Var;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        iub iubVarC = iub.c(windowInsets, view);
        int i = Build.VERSION.SDK_INT;
        ai7 ai7Var = this.c;
        if (i < 30) {
            kmb.a(windowInsets, this.b);
            if (iubVarC.equals(this.a)) {
                return ai7Var.g(view, iubVarC).b();
            }
        }
        this.a = iubVarC;
        iub iubVarG = ai7Var.g(view, iubVarC);
        if (i >= 30) {
            return iubVarG.b();
        }
        int i2 = pmb.a;
        view.requestApplyInsets();
        return iubVarG.b();
    }
}
