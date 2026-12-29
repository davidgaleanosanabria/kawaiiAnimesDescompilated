package defpackage;

import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public class bub extends aub {
    public static final iub w = iub.c(WindowInsets.CONSUMED, null);

    public bub(iub iubVar, WindowInsets windowInsets) {
        super(iubVar, windowInsets);
    }

    @Override // defpackage.wtb, defpackage.fub
    public p85 i(int i) {
        return p85.d(this.c.getInsets(gub.a(i)));
    }

    @Override // defpackage.wtb, defpackage.fub
    public p85 j(int i) {
        return p85.d(this.c.getInsetsIgnoringVisibility(gub.a(i)));
    }

    @Override // defpackage.wtb, defpackage.fub
    public boolean u(int i) {
        return this.c.isVisible(gub.a(i));
    }

    public bub(iub iubVar, bub bubVar) {
        super(iubVar, bubVar);
    }

    @Override // defpackage.wtb, defpackage.fub
    public final void d(View view) {
    }
}
