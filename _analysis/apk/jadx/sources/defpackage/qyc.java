package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class qyc extends gyc implements Runnable {
    public final Runnable K;

    public qyc(Runnable runnable) {
        runnable.getClass();
        this.K = runnable;
    }

    @Override // defpackage.gyc
    public final String d() {
        String string = this.K.toString();
        StringBuilder sb = new StringBuilder(string.length() + 7);
        sb.append("task=[");
        sb.append(string);
        sb.append(s1.END_LIST);
        return sb.toString();
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.K.run();
        } catch (Throwable th) {
            if (kyc.J.a0(this, null, new eyc(th))) {
                gyc.f(this);
            }
            throw th;
        }
    }
}
