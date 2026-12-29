package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ur3 implements a35 {
    public final v15 a;
    public final r25 b;
    public final Throwable c;

    public ur3(v15 v15Var, r25 r25Var, Throwable th) {
        this.a = v15Var;
        this.b = r25Var;
        this.c = th;
    }

    @Override // defpackage.a35
    public final v15 a() {
        return this.a;
    }

    @Override // defpackage.a35
    public final r25 b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ur3)) {
            return false;
        }
        ur3 ur3Var = (ur3) obj;
        return vc5.c(this.a, ur3Var.a) && vc5.c(this.b, ur3Var.b) && this.c.equals(ur3Var.c);
    }

    public final int hashCode() {
        v15 v15Var = this.a;
        int iHashCode = v15Var == null ? 0 : v15Var.hashCode();
        return this.c.hashCode() + ((this.b.hashCode() + (iHashCode * 31)) * 31);
    }

    public final String toString() {
        return "ErrorResult(image=" + this.a + ", request=" + this.b + ", throwable=" + this.c + ")";
    }
}
