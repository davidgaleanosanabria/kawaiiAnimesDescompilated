package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class mua extends r01 implements lua {
    public final Object a(boolean z, vd4 vd4Var) {
        f10 f10Var = (f10) getDriver();
        ThreadLocal threadLocal = f10Var.E;
        kua kuaVar = (kua) threadLocal.get();
        d10 d10Var = new d10(f10Var, kuaVar);
        threadLocal.set(d10Var);
        if (kuaVar == null) {
            f10Var.k().beginTransactionNonExclusive();
        }
        Object obj = null;
        kua kuaVar2 = d10Var.h;
        if (kuaVar2 != null && z) {
            fi3.n("Already in a transaction");
            return null;
        }
        try {
            Object objInvoke = vd4Var.invoke(new zua());
            try {
                d10Var.f = true;
                d10Var.a();
                return postTransactionCleanup(d10Var, kuaVar2, null, objInvoke);
            } catch (Throwable th) {
                th = th;
                obj = objInvoke;
                d10Var.a();
                return postTransactionCleanup(d10Var, kuaVar2, th, obj);
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // defpackage.lua
    public void transaction(boolean z, vd4 vd4Var) {
        vd4Var.getClass();
        a(z, vd4Var);
    }

    @Override // defpackage.lua
    public <R> R transactionWithResult(boolean z, vd4 vd4Var) {
        vd4Var.getClass();
        return (R) a(z, vd4Var);
    }
}
