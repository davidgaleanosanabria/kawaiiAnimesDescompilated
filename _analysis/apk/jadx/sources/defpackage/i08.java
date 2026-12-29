package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class i08 implements ay7 {
    public final /* synthetic */ h37 a;
    public final /* synthetic */ h37 b;

    public i08(h37 h37Var, h37 h37Var2) {
        this.a = h37Var;
        this.b = h37Var2;
    }

    @Override // defpackage.ay7
    public final void b(hmb hmbVar) {
        hmbVar.getClass();
        this.b.setValue(hmbVar);
    }

    @Override // defpackage.ay7
    public final void m(int i) {
        this.a.setValue(Boolean.valueOf(i == 3));
    }
}
