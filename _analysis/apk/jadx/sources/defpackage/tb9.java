package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class tb9 implements Comparable {
    public final long D;
    public final tq2 E;

    public tb9(long j, tq2 tq2Var) {
        this.D = j;
        this.E = tq2Var;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Long.compare(this.D, ((tb9) obj).D);
    }
}
