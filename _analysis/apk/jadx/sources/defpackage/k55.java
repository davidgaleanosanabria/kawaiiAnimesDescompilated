package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class k55 {
    public final int a;

    public final boolean equals(Object obj) {
        if (obj instanceof k55) {
            return this.a == ((k55) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return dl4.h(this.a, "IndirectPointerEventPrimaryDirectionalMotionAxis(value=", ")");
    }
}
