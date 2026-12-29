package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class by6 extends e1 implements Runnable {
    public final Runnable J;

    public by6(Runnable runnable) {
        runnable.getClass();
        this.J = runnable;
    }

    @Override // defpackage.j1
    public final String i() {
        return "task=[" + this.J + "]";
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.J.run();
        } catch (Throwable th) {
            if (p1.I.e(this, null, new w0(th))) {
                j1.g(this);
            }
            throw th;
        }
    }
}
