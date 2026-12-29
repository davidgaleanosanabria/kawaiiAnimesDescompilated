package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class xs3 extends ys3 {
    public final Runnable F;

    public xs3(long j, Runnable runnable) {
        super(j);
        this.F = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.F.run();
    }

    @Override // defpackage.ys3
    public final String toString() {
        return super.toString() + this.F;
    }
}
