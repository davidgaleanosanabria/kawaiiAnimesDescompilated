package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class fq implements jw7 {
    public final int D;

    public fq(int i) {
        this.D = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof fq) && this.D == ((fq) obj).D;
    }

    public final int hashCode() {
        return Integer.hashCode(this.D);
    }

    public final String toString() {
        return dl4.h(this.D, "AndroidFontResolveInterceptor(fontWeightAdjustment=", ")");
    }
}
