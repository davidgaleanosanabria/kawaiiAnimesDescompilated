package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class dab extends zk2 {
    public static final dab D = new dab();

    @Override // defpackage.zk2
    public final void dispatch(xk2 xk2Var, Runnable runnable) {
        xxb xxbVar = (xxb) xk2Var.get(xxb.E);
        if (xxbVar != null) {
            xxbVar.D = true;
        } else {
            rj6.u("Dispatchers.Unconfined.dispatch function can only be used by the yield function. If you wrap Unconfined dispatcher in your code, make sure you properly delegate isDispatchNeeded and dispatch calls.");
        }
    }

    @Override // defpackage.zk2
    public final zk2 limitedParallelism(int i, String str) {
        throw new UnsupportedOperationException("limitedParallelism is not supported for Dispatchers.Unconfined");
    }

    @Override // defpackage.zk2
    public final String toString() {
        return "Dispatchers.Unconfined";
    }
}
