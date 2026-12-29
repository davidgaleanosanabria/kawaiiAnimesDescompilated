package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class bw1 implements mj2 {
    public final xk2 D;
    public final /* synthetic */ oj2 E;
    public final /* synthetic */ ClassLoader F;

    public bw1(oj2 oj2Var, ClassLoader classLoader) {
        this.E = oj2Var;
        this.F = classLoader;
        this.D = oj2Var.getContext();
    }

    @Override // defpackage.mj2
    public final xk2 getContext() {
        return this.D;
    }

    @Override // defpackage.mj2
    public final void resumeWith(Object obj) {
        Thread.currentThread().setContextClassLoader(this.F);
        this.E.resumeWith(obj);
    }
}
