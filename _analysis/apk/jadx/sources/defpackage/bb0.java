package defpackage;

import android.view.SoundEffectConstants;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class bb0 {
    public static final void a(View view) {
        view.clearViewTranslationCallback();
    }

    public static final int b(int i, boolean z) {
        return SoundEffectConstants.getConstantForFocusDirection(i, z);
    }

    public static final void c(View view) {
        view.setViewTranslationCallback(ab0.a);
    }
}
