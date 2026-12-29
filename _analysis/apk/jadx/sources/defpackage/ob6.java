package defpackage;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.os.Build;
import android.view.accessibility.AccessibilityManager;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ob6 implements AccessibilityManager.AccessibilityStateChangeListener, x0a {
    public final boolean D;
    public final boolean E;
    public final sp7 F = bw9.a(Boolean.FALSE);
    public final nb6 G;
    public final mb6 H;

    public ob6(boolean z, boolean z2, boolean z3) {
        this.D = z2;
        this.E = z3;
        mb6 mb6Var = null;
        this.G = z ? new nb6() : null;
        if ((z2 || z3) && Build.VERSION.SDK_INT >= 33) {
            mb6Var = new mb6(this);
        }
        this.H = mb6Var;
    }

    public static boolean b(AccessibilityManager accessibilityManager) {
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(16);
        int size = enabledAccessibilityServiceList.size();
        for (int i = 0; i < size; i++) {
            String settingsActivityName = enabledAccessibilityServiceList.get(i).getSettingsActivityName();
            if (settingsActivityName != null && r5a.G0(settingsActivityName, "SwitchAccess", true)) {
                return true;
            }
        }
        return false;
    }

    public static boolean d(AccessibilityManager accessibilityManager) {
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(16);
        int size = enabledAccessibilityServiceList.size();
        for (int i = 0; i < size; i++) {
            String settingsActivityName = enabledAccessibilityServiceList.get(i).getSettingsActivityName();
            if (settingsActivityName != null && r5a.G0(settingsActivityName, "VoiceAccess", true)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x004b  */
    @Override // defpackage.x0a
    public final Object getValue() {
        boolean z;
        if (((Boolean) this.F.getValue()).booleanValue()) {
            z = true;
            nb6 nb6Var = this.G;
            if (nb6Var == null || !((Boolean) nb6Var.D.getValue()).booleanValue()) {
                boolean z2 = this.D;
                mb6 mb6Var = this.H;
                if ((!z2 || mb6Var == null || !((Boolean) mb6Var.a.getValue()).booleanValue()) && (!this.E || mb6Var == null || !((Boolean) mb6Var.b.getValue()).booleanValue())) {
                    z = false;
                }
            }
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
    public final void onAccessibilityStateChanged(boolean z) {
        this.F.setValue(Boolean.valueOf(z));
    }
}
