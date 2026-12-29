package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class xz2 extends iq9 {
    @Override // defpackage.bw5
    public final at6 C() {
        return m0().C();
    }

    @Override // defpackage.bw5
    public final List I() {
        return m0().I();
    }

    @Override // defpackage.bw5
    public x5b R() {
        return m0().R();
    }

    @Override // defpackage.bw5
    public final c6b W() {
        return m0().W();
    }

    @Override // defpackage.bw5
    public boolean Z() {
        return m0().Z();
    }

    public abstract iq9 m0();

    @Override // defpackage.idb
    /* JADX INFO: renamed from: n0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public iq9 i0(iw5 iw5Var) {
        iq9 iq9VarM0 = m0();
        iq9VarM0.getClass();
        return o0(iq9VarM0);
    }

    public xz2 o0(iq9 iq9Var) {
        return new jd7(iq9Var);
    }
}
