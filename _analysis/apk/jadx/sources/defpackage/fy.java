package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class fy implements i38 {
    public final short b;

    /* JADX WARN: Multi-variable type inference failed */
    public fy(int i) {
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!fy.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        return this.b == ((fy) obj).b;
    }

    public final int hashCode() {
        return this.b;
    }

    public final String toString() {
        return dl4.h(this.b, "AndroidPointerIcon(type=", ")");
    }
}
