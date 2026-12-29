package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public class u69 extends n0 implements jl2 {
    public final mj2 G;

    public u69(mj2 mj2Var, xk2 xk2Var) {
        super(xk2Var, true);
        this.G = mj2Var;
    }

    @Override // defpackage.fg5
    public void B(Object obj) throws j73 {
        c6c.L(rk3.y(this.G), jy0.A(obj));
    }

    @Override // defpackage.fg5
    public void D(Object obj) {
        this.G.resumeWith(jy0.A(obj));
    }

    @Override // defpackage.fg5
    public final boolean f0() {
        return true;
    }

    @Override // defpackage.jl2
    public final jl2 getCallerFrame() {
        mj2 mj2Var = this.G;
        if (mj2Var instanceof jl2) {
            return (jl2) mj2Var;
        }
        return null;
    }

    public void w0() {
    }
}
