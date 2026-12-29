package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class mrb implements Comparable {
    public final int D;
    public final irb E;

    public mrb(int i, irb irbVar) {
        this.D = i;
        this.E = irbVar;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Integer.compare(this.D, ((mrb) obj).D);
    }
}
