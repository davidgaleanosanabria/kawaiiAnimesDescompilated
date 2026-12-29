package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public interface mf4 extends t54 {
    static /* synthetic */ t54 b(mf4 mf4Var, xk2 xk2Var, int i, r81 r81Var, int i2) {
        if ((i2 & 1) != 0) {
            xk2Var = fm3.D;
        }
        if ((i2 & 2) != 0) {
            i = -3;
        }
        if ((i2 & 4) != 0) {
            r81Var = r81.D;
        }
        return mf4Var.a(xk2Var, i, r81Var);
    }

    t54 a(xk2 xk2Var, int i, r81 r81Var);
}
