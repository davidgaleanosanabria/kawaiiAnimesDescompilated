package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class sg4 implements Comparable {
    public final short D;
    public final yvb E;
    public final boolean F;

    /* JADX WARN: Multi-variable type inference failed */
    public sg4(int i, yvb yvbVar, boolean z) {
        this.D = i;
        this.E = yvbVar;
        this.F = z;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.D - ((sg4) obj).D;
    }
}
