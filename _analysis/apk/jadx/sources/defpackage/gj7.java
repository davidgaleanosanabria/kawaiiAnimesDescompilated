package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class gj7 implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {
    public final View D;
    public ViewTreeObserver E;
    public final Runnable F;

    public gj7(View view, Runnable runnable) {
        this.D = view;
        this.E = view.getViewTreeObserver();
        this.F = runnable;
    }

    public static void a(View view, Runnable runnable) {
        if (view == null) {
            l24.r("view == null");
            return;
        }
        gj7 gj7Var = new gj7(view, runnable);
        view.getViewTreeObserver().addOnPreDrawListener(gj7Var);
        view.addOnAttachStateChangeListener(gj7Var);
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        boolean zIsAlive = this.E.isAlive();
        View view = this.D;
        if (zIsAlive) {
            this.E.removeOnPreDrawListener(this);
        } else {
            view.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        view.removeOnAttachStateChangeListener(this);
        this.F.run();
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.E = view.getViewTreeObserver();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        boolean zIsAlive = this.E.isAlive();
        View view2 = this.D;
        if (zIsAlive) {
            this.E.removeOnPreDrawListener(this);
        } else {
            view2.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        view2.removeOnAttachStateChangeListener(this);
    }
}
