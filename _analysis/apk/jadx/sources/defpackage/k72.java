package defpackage;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k72 implements sd4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ u72 E;

    public /* synthetic */ k72(u72 u72Var, byte b) {
        this.D = b;
        this.E = u72Var;
    }

    @Override // defpackage.sd4
    public final Object invoke() {
        byte b = this.D;
        byte b2 = 0;
        u72 u72Var = this.E;
        switch (b) {
            case 0:
                u72Var.reportFullyDrawn();
                return oab.a;
            case 1:
                return new rd4(u72Var.I, new k72(u72Var, b2));
            case 2:
                w63 w63Var = new w63();
                u72Var.getNavigationEventDispatcher().b(w63Var);
                return w63Var;
            case 3:
                return new i59(u72Var.getApplication(), u72Var, u72Var.getIntent() != null ? u72Var.getIntent().getExtras() : null);
            default:
                ki7 ki7Var = new ki7(new j72(u72Var, (byte) 0));
                if (Build.VERSION.SDK_INT >= 33) {
                    if (vc5.c(Looper.myLooper(), Looper.getMainLooper())) {
                        u72Var.D.a(new l72(ki7Var, u72Var, b2));
                    } else {
                        new Handler(Looper.getMainLooper()).post(new l8(u72Var, ki7Var, (byte) 12));
                    }
                }
                return ki7Var;
        }
    }
}
