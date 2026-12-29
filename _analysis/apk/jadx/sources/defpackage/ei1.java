package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class ei1 extends yo1 {
    public final ge4 I;

    public ei1(ge4 ge4Var, xk2 xk2Var, int i, r81 r81Var) {
        super(ge4Var, xk2Var, i, r81Var, (byte) 0);
        this.I = ge4Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.yo1, defpackage.xo1
    public final Object f(ca8 ca8Var, mj2 mj2Var) {
        di1 di1Var;
        if (mj2Var instanceof di1) {
            di1Var = (di1) mj2Var;
            int i = di1Var.G;
            if ((i & Integer.MIN_VALUE) != 0) {
                di1Var.G = i - Integer.MIN_VALUE;
            } else {
                di1Var = new di1(this, (oj2) mj2Var);
            }
        } else {
            di1Var = new di1(this, (oj2) mj2Var);
        }
        Object obj = di1Var.E;
        int i2 = di1Var.G;
        if (i2 == 0) {
            jy0.F(obj);
            di1Var.D = ca8Var;
            di1Var.G = 1;
            Object objF = super.f(ca8Var, di1Var);
            Object obj2 = il2.D;
            if (objF == obj2) {
                return obj2;
            }
        } else {
            if (i2 != 1) {
                fi3.n("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ca8Var = di1Var.D;
            jy0.F(obj);
        }
        if (((ba8) ca8Var).G.z()) {
            return oab.a;
        }
        fi3.n("'awaitClose { yourCallbackOrListener.cancel() }' should be used in the end of callbackFlow block.\nOtherwise, a callback/listener may leak in case of external cancellation.\nSee callbackFlow API documentation for the details.");
        return null;
    }

    @Override // defpackage.yo1, defpackage.xo1
    public final xo1 g(xk2 xk2Var, int i, r81 r81Var) {
        return new ei1(this.I, xk2Var, i, r81Var);
    }
}
