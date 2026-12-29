package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class vz9 implements mj2, jl2 {
    public final mj2 D;
    public final xk2 E;

    public vz9(mj2 mj2Var, xk2 xk2Var) {
        this.D = mj2Var;
        this.E = xk2Var;
    }

    @Override // defpackage.jl2
    public final jl2 getCallerFrame() {
        mj2 mj2Var = this.D;
        if (mj2Var instanceof jl2) {
            return (jl2) mj2Var;
        }
        return null;
    }

    @Override // defpackage.mj2
    public final xk2 getContext() {
        return this.E;
    }

    @Override // defpackage.mj2
    public final void resumeWith(Object obj) {
        this.D.resumeWith(obj);
    }
}
