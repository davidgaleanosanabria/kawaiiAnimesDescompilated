package defpackage;

import android.app.UiModeManager;
import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class lk implements dn1 {
    public final Context a;
    public final SharedPreferences b;

    public lk(Context context) {
        this.a = context;
        this.b = context.getSharedPreferences("kawaii_catalog_security", 0);
    }

    public final String b() {
        Object systemService = this.a.getSystemService("uimode");
        UiModeManager uiModeManager = systemService instanceof UiModeManager ? (UiModeManager) systemService : null;
        return (uiModeManager == null || uiModeManager.getCurrentModeType() != 4) ? "android" : "android_tv";
    }
}
