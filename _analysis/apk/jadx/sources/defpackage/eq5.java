package defpackage;

import android.view.KeyEvent;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class eq5 {
    public final KeyEvent a;

    public final boolean equals(Object obj) {
        if (obj instanceof eq5) {
            return vc5.c(this.a, ((eq5) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "KeyEvent(nativeKeyEvent=" + this.a + ")";
    }
}
