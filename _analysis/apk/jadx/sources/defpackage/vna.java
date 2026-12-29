package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class vna extends u69 implements Runnable {
    public final long H;

    public vna(long j, mj2 mj2Var) {
        super(mj2Var, mj2Var.getContext());
        this.H = j;
    }

    @Override // defpackage.n0, defpackage.fg5
    public final String i0() {
        return super.i0() + "(timeMillis=" + this.H + ')';
    }

    @Override // java.lang.Runnable
    public final void run() {
        xk2 xk2Var = this.F;
        kg2.q(xk2Var);
        cl2 cl2Var = (cl2) xk2Var.get(cl2.E);
        String str = cl2Var != null ? cl2Var.D : null;
        String strJ = ll7.j(this.H, "Timed out waiting for ", " ms");
        if (str != null) {
            StringBuilder sbT = dl4.t("Coroutine \"", str, "\" ");
            if (strJ.length() > 0) {
                strJ = Character.toLowerCase(strJ.charAt(0)) + strJ.substring(1);
            }
            sbT.append(strJ);
            strJ = sbT.toString();
        }
        H(new una(strJ, this));
    }
}
