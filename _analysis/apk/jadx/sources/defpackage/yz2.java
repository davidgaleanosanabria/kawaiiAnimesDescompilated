package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class yz2 extends xz2 {
    public final iq9 E;

    public yz2(iq9 iq9Var) {
        this.E = iq9Var;
    }

    @Override // defpackage.iq9
    /* JADX INFO: renamed from: k0 */
    public final iq9 h0(boolean z) {
        return z == Z() ? this : this.E.h0(z).j0(R());
    }

    @Override // defpackage.idb
    /* JADX INFO: renamed from: l0, reason: merged with bridge method [inline-methods] */
    public final iq9 j0(x5b x5bVar) {
        x5bVar.getClass();
        return x5bVar != R() ? new lq9(this, x5bVar) : this;
    }

    @Override // defpackage.xz2
    public final iq9 m0() {
        return this.E;
    }
}
