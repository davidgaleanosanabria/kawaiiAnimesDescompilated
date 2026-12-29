package defpackage;

import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class x94 implements z94 {
    public final WeakReference a;

    public x94(WeakReference weakReference) {
        this.a = weakReference;
    }

    @Override // defpackage.z94
    public final WeakReference a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof x94) && this.a.equals(((x94) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Focused(activity=" + this.a + ')';
    }
}
