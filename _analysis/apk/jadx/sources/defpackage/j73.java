package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class j73 extends Exception {
    public final Throwable D;

    public j73(Throwable th, zk2 zk2Var, xk2 xk2Var) {
        super("Coroutine dispatcher " + zk2Var + " threw an exception, context = " + xk2Var, th);
        this.D = th;
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.D;
    }
}
