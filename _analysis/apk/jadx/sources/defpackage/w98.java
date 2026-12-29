package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class w98 {
    public final int a;

    public w98(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof w98) {
            return this.a == ((w98) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return this.a;
    }
}
