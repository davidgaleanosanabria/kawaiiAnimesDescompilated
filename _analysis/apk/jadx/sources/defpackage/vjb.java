package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public enum vjb {
    INVARIANT(true, 0),
    IN_VARIANCE(false, 1),
    OUT_VARIANCE(true, 2);

    public final String D;
    public final boolean E;

    vjb(boolean z, int i) {
        this.D = str;
        this.E = z;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.D;
    }
}
