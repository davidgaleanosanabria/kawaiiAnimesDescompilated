package defpackage;

import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class r86 implements s86 {
    public final WeakReference a;

    public r86(WeakReference weakReference) {
        this.a = weakReference;
    }

    @Override // defpackage.s86
    public final WeakReference a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof r86) && this.a.equals(((r86) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Stopped(activity=" + this.a + ')';
    }
}
