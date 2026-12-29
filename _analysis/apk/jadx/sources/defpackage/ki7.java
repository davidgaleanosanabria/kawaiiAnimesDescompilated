package defpackage;

import android.window.OnBackInvokedDispatcher;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ki7 {
    public final Runnable a;
    public final rba b = new rba(new m97(this, 6));

    public ki7(Runnable runnable) {
        this.a = runnable;
    }

    public final ii7 a() {
        return (ii7) this.b.getValue();
    }

    public final void b(OnBackInvokedDispatcher onBackInvokedDispatcher) {
        a().c.c(new bi7(onBackInvokedDispatcher, 0), 1);
        a().c.c(new ei7(onBackInvokedDispatcher, 1000000), 0);
    }
}
