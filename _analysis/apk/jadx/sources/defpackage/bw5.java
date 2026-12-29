package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class bw5 implements h90, fw5 {
    public int D;

    public at6 C() {
        return cs3.a(wr3.E, true, new String[0]);
    }

    public List I() {
        return im3.D;
    }

    public x5b R() {
        x5b.E.getClass();
        return x5b.F;
    }

    public abstract c6b W();

    public abstract boolean Z();

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bw5)) {
            return false;
        }
        bw5 bw5Var = (bw5) obj;
        if (Z() == bw5Var.Z()) {
            return q61.Z(py4.H, g0(), bw5Var.g0());
        }
        return false;
    }

    public abstract idb g0();

    @Override // defpackage.h90
    public final ia0 getAnnotations() {
        return ma0.a(R());
    }

    public final int hashCode() {
        int iHashCode;
        int i = this.D;
        if (i != 0) {
            return i;
        }
        if (fm5.C(this)) {
            iHashCode = super.hashCode();
        } else {
            iHashCode = (Z() ? 1 : 0) + ((I().hashCode() + (W().hashCode() * 31)) * 31);
        }
        this.D = iHashCode;
        return iHashCode;
    }

    public bw5 e0(iw5 iw5Var) {
        return this;
    }
}
