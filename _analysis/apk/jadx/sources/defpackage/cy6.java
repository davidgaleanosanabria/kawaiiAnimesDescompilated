package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class cy6 extends f1 implements Runnable {
    public final Runnable K;

    public cy6(Runnable runnable) {
        runnable.getClass();
        this.K = runnable;
    }

    @Override // defpackage.k1
    public final String i() {
        return "task=[" + this.K + "]";
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.K.run();
        } catch (Throwable th) {
            l(th);
            throw th;
        }
    }
}
