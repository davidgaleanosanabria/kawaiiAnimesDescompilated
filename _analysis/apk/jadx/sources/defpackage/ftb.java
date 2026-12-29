package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ftb extends AnimatorListenerAdapter {
    public final /* synthetic */ ntb a;
    public final /* synthetic */ View b;

    public ftb(ntb ntbVar, View view) {
        this.a = ntbVar;
        this.b = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ntb ntbVar = this.a;
        ntbVar.a.e(1.0f);
        itb.f(ntbVar, this.b);
    }
}
