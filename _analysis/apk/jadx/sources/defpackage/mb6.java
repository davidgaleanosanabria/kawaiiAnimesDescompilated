package defpackage;

import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityManager$AccessibilityServicesStateChangeListener;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class mb6 implements AccessibilityManager$AccessibilityServicesStateChangeListener {
    public final sp7 a;
    public final sp7 b;

    public mb6(ob6 ob6Var) {
        Boolean bool = Boolean.FALSE;
        this.a = bw9.a(bool);
        this.b = bw9.a(bool);
    }

    public final void onAccessibilityServicesStateChanged(AccessibilityManager accessibilityManager) {
        this.a.setValue(Boolean.valueOf(ob6.b(accessibilityManager)));
        this.b.setValue(Boolean.valueOf(ob6.d(accessibilityManager)));
    }
}
