package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class qn0 extends Exception {
    public final int D;
    public final boolean E;

    public qn0(int i, boolean z) {
        super(dl4.g(i, "AudioOutput write failed: "));
        this.E = z;
        this.D = i;
    }
}
