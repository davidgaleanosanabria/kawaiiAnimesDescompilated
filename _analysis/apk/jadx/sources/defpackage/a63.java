package defpackage;

import android.view.Window;
import android.view.WindowManager;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class a63 {
    public static final a63 a = new a63();

    public static void a(Window window, int i) {
        window.setBackgroundBlurRadius(i);
    }

    public final void b(Window window, int i) {
        if (i <= 0) {
            window.clearFlags(4);
            return;
        }
        window.addFlags(4);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.setBlurBehindRadius(i);
        window.setAttributes(attributes);
    }
}
