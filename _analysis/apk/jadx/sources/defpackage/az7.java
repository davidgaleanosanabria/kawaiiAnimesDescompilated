package defpackage;

import android.media.metrics.LogSessionId;
import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class az7 {
    public static final az7 c = new az7("");
    public static final az7 d = new az7("preload");
    public final String a;
    public final zy7 b;

    public az7(String str) {
        zy7 zy7Var;
        this.a = str;
        if (Build.VERSION.SDK_INT >= 31) {
            zy7Var = new zy7();
            zy7Var.a = LogSessionId.LOG_SESSION_ID_NONE;
        } else {
            zy7Var = null;
        }
        this.b = zy7Var;
    }

    public final synchronized LogSessionId a() {
        zy7 zy7Var;
        zy7Var = this.b;
        zy7Var.getClass();
        return zy7Var.a;
    }
}
