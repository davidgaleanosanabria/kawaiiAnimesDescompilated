package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class e63 implements kg7 {
    public final /* synthetic */ f63 D;

    public e63(f63 f63Var) {
        this.D = f63Var;
    }

    @Override // defpackage.kg7
    public final void onChanged(Object obj) {
        if (((b96) obj) != null) {
            f63 f63Var = this.D;
            if (f63Var.O) {
                throw new IllegalStateException("Fragment " + f63Var + " did not return a View from onCreateView() or this was called before onCreateView().");
            }
        }
    }
}
