package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class or0 {
    public final int a;

    public final boolean equals(Object obj) {
        if (obj instanceof or0) {
            return this.a == ((or0) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return dl4.h(this.a, "AutoClearFocusBehavior(value=", ")");
    }
}
