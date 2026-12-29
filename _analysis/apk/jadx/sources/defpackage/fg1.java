package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class fg1 extends hg1 {
    public final ag1 a;
    public final mg1 b;
    public final Throwable c;

    public /* synthetic */ fg1(ag1 ag1Var, mg1 mg1Var, int i) {
        this(ag1Var, (i & 2) != 0 ? mg1.D : mg1Var, (Throwable) null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fg1)) {
            return false;
        }
        fg1 fg1Var = (fg1) obj;
        return this.a == fg1Var.a && this.b == fg1Var.b && vc5.c(this.c, fg1Var.c);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        Throwable th = this.c;
        return iHashCode + (th == null ? 0 : th.hashCode());
    }

    public final String toString() {
        return "Failure(error=" + this.a + ", source=" + this.b + ", reason=" + this.c + ')';
    }

    public fg1(ag1 ag1Var, mg1 mg1Var, Throwable th) {
        this.a = ag1Var;
        this.b = mg1Var;
        this.c = th;
    }
}
