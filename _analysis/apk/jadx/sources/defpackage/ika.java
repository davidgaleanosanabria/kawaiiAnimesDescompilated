package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ika {
    public final boolean a;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ika(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ika) {
            return this.a == ((ika) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a ? 1 : 0);
    }

    public final String toString() {
        return dl4.h(this.a ? 1 : 0, "TextHighlightType(value=", ")");
    }
}
