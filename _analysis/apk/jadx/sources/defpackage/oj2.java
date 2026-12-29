package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class oj2 extends wz0 {
    private final xk2 _context;
    private transient mj2 intercepted;

    public oj2(mj2 mj2Var) {
        this(mj2Var, mj2Var != null ? mj2Var.getContext() : null);
    }

    @Override // defpackage.mj2
    public xk2 getContext() {
        xk2 xk2Var = this._context;
        xk2Var.getClass();
        return xk2Var;
    }

    public final mj2 intercepted() {
        mj2 mj2VarInterceptContinuation = this.intercepted;
        if (mj2VarInterceptContinuation == null) {
            pj2 pj2Var = (pj2) getContext().get(beb.E);
            if (pj2Var == null || (mj2VarInterceptContinuation = pj2Var.interceptContinuation(this)) == null) {
                mj2VarInterceptContinuation = this;
            }
            this.intercepted = mj2VarInterceptContinuation;
        }
        return mj2VarInterceptContinuation;
    }

    @Override // defpackage.wz0
    public void releaseIntercepted() {
        mj2 mj2Var = this.intercepted;
        if (mj2Var != null && mj2Var != this) {
            vk2 vk2Var = getContext().get(beb.E);
            vk2Var.getClass();
            ((pj2) vk2Var).releaseInterceptedContinuation(mj2Var);
        }
        this.intercepted = z62.E;
    }

    public oj2(mj2 mj2Var, xk2 xk2Var) {
        super(mj2Var);
        this._context = xk2Var;
    }
}
