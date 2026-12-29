package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class gi1 extends k3 {
    public final /* synthetic */ hi1 K;

    public gi1(hi1 hi1Var) {
        this.K = hi1Var;
    }

    @Override // defpackage.k3
    public final String g() {
        fi1 fi1Var = (fi1) this.K.D.get();
        if (fi1Var == null) {
            return "Completer object has been garbage collected, future will fail soon";
        }
        return "tag=[" + fi1Var.a + "]";
    }
}
