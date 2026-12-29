package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class v1 implements gz2, f44, kq9, v5b, ln5 {
    public final mq8 D;

    public v1(sd4 sd4Var) {
        mq8 mq8VarQ = null;
        mq8 mq8Var = sd4Var instanceof mq8 ? (mq8) sd4Var : null;
        if (mq8Var != null) {
            mq8VarQ = mq8Var;
        } else if (sd4Var != null) {
            mq8VarQ = gyb.q(null, sd4Var);
        }
        this.D = mq8VarQ;
    }

    public v1 A() {
        return null;
    }

    public v1 B(boolean z) {
        if (!z) {
            return this;
        }
        l24.u(this, "Definitely not null captured type is not supported yet: ");
        return null;
    }

    public abstract v1 C(boolean z);

    public v1 D() {
        return null;
    }

    public ln5 c() {
        return null;
    }

    public boolean equals(Object obj) {
        return (obj instanceof v1) && q61.Z(cg7.I, this, (fw5) obj);
    }

    public int hashCode() {
        gm5 gm5VarU = u();
        int iHashCode = gm5VarU != null ? gm5VarU.hashCode() : 0;
        return Boolean.hashCode(k()) + ((t().hashCode() + (iHashCode * 31)) * 31);
    }

    public ql5 n() {
        return null;
    }

    public boolean r() {
        return false;
    }

    public String toString() {
        return l39.v(this, false);
    }

    public boolean v() {
        return false;
    }

    public boolean w() {
        return false;
    }

    public boolean z() {
        return false;
    }
}
