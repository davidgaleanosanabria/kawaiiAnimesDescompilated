package defpackage;

import android.os.Bundle;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class p86 implements s86 {
    public final WeakReference a;
    public final Bundle b;

    public p86(WeakReference weakReference, Bundle bundle) {
        this.a = weakReference;
        this.b = bundle;
    }

    @Override // defpackage.s86
    public final WeakReference a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p86)) {
            return false;
        }
        p86 p86Var = (p86) obj;
        return this.a.equals(p86Var.a) && this.b.equals(p86Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "SaveInstanceState(activity=" + this.a + ", bundle=" + this.b + ')';
    }
}
