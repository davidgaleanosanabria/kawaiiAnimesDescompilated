package defpackage;

import android.os.Build;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class di7 extends j87 {
    public final OnBackInvokedDispatcher c;
    public final int d;
    public final OnBackInvokedCallback e;
    public boolean f;

    public di7(OnBackInvokedDispatcher onBackInvokedDispatcher, int i) {
        this.c = onBackInvokedDispatcher;
        this.d = i;
        this.e = Build.VERSION.SDK_INT == 33 ? new lw6(this, (byte) 1) : new ci7(this);
    }

    @Override // defpackage.j87
    public final void b(boolean z) {
        d(z);
    }

    @Override // defpackage.j87
    public final void c() {
        d(false);
    }

    public final void d(boolean z) {
        boolean z2 = this.f;
        OnBackInvokedCallback onBackInvokedCallback = this.e;
        if (z) {
            if (z2) {
                return;
            }
            this.c.registerOnBackInvokedCallback(this.d, onBackInvokedCallback);
            this.f = true;
            return;
        }
        if (z2) {
            this.c.unregisterOnBackInvokedCallback(onBackInvokedCallback);
            this.f = false;
        }
    }
}
