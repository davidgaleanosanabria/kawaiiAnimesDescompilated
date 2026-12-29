package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class no0 extends Exception {
    public final int D;
    public final boolean E;
    public final wb4 F;

    public no0(int i, wb4 wb4Var, boolean z) {
        super(dl4.g(i, "AudioTrack write failed: "));
        this.E = z;
        this.D = i;
        this.F = wb4Var;
    }
}
