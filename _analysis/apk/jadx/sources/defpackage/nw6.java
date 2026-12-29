package defpackage;

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class nw6 implements OnBackAnimationCallback {
    public final /* synthetic */ wk8 a;
    public final /* synthetic */ ny5 b;
    public final /* synthetic */ vd4 c;
    public final /* synthetic */ sd4 d;
    public final /* synthetic */ sd4 e;

    public nw6(sd4 sd4Var, vd4 vd4Var, sd4 sd4Var2, wk8 wk8Var, ny5 ny5Var) {
        this.a = wk8Var;
        this.b = ny5Var;
        this.c = vd4Var;
        this.d = sd4Var;
        this.e = sd4Var2;
    }

    public final void onBackCancelled() {
        this.e.invoke();
    }

    public final void onBackInvoked() {
        this.d.invoke();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        boolean z = false;
        boolean z2 = backEvent.getSwipeEdge() == 0;
        boolean z3 = this.b == ny5.E;
        wk8 wk8Var = this.a;
        wk8Var.getClass();
        if (!z2 ? z3 : !z3) {
            z = true;
        }
        wk8Var.a.setValue(Boolean.valueOf(z));
        this.c.invoke(Float.valueOf(xx0.a.b(backEvent.getProgress())));
    }

    public final void onBackStarted(BackEvent backEvent) {
        boolean z = false;
        boolean z2 = backEvent.getSwipeEdge() == 0;
        boolean z3 = this.b == ny5.E;
        wk8 wk8Var = this.a;
        wk8Var.getClass();
        if (!z2 ? z3 : !z3) {
            z = true;
        }
        wk8Var.a.setValue(Boolean.valueOf(z));
        this.c.invoke(Float.valueOf(xx0.a.b(backEvent.getProgress())));
    }
}
