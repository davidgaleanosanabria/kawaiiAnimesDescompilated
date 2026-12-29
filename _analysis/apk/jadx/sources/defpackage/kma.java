package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class kma implements ima {
    public final Object D;
    public final ThreadLocal E;
    public final mma F;

    public kma(ThreadLocal threadLocal, Object obj) {
        this.D = obj;
        this.E = threadLocal;
        this.F = new mma(threadLocal);
    }

    @Override // defpackage.ima
    public final Object E() {
        ThreadLocal threadLocal = this.E;
        Object obj = threadLocal.get();
        threadLocal.set(this.D);
        return obj;
    }

    @Override // defpackage.ima
    public final void K(Object obj) {
        this.E.set(obj);
    }

    @Override // defpackage.xk2
    public final Object fold(Object obj, ge4 ge4Var) {
        return ge4Var.invoke(obj, this);
    }

    @Override // defpackage.xk2
    public final vk2 get(wk2 wk2Var) {
        if (this.F.equals(wk2Var)) {
            return this;
        }
        return null;
    }

    @Override // defpackage.vk2
    public final wk2 getKey() {
        return this.F;
    }

    @Override // defpackage.xk2
    public final xk2 minusKey(wk2 wk2Var) {
        return this.F.equals(wk2Var) ? fm3.D : this;
    }

    @Override // defpackage.xk2
    public final xk2 plus(xk2 xk2Var) {
        return qh8.H(this, xk2Var);
    }

    public final String toString() {
        return "ThreadLocal(value=" + this.D + ", threadLocal = " + this.E + ')';
    }
}
