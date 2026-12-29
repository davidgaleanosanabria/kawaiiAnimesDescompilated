package defpackage;

import android.os.Build;
import android.view.DisplayCutout;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class r73 {
    public final DisplayCutout a;

    public r73(DisplayCutout displayCutout) {
        this.a = displayCutout;
    }

    public final p85 a() {
        return Build.VERSION.SDK_INT >= 30 ? p85.d(k5.g(this.a)) : p85.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || r73.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((r73) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "DisplayCutoutCompat{" + this.a + "}";
    }
}
