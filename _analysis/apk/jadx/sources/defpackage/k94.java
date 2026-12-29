package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k94 implements qe4 {
    public final /* synthetic */ vd4 D;

    public k94(vd4 vd4Var) {
        this.D = vd4Var;
    }

    @Override // defpackage.qe4
    public final he4 b() {
        return this.D;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof k94)) {
            return false;
        }
        return vc5.c(this.D, ((qe4) obj).b());
    }

    public final int hashCode() {
        return this.D.hashCode();
    }
}
