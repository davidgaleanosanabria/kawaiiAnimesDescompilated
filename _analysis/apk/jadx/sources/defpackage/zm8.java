package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class zm8 {
    public final jna a;
    public final vm8 b;
    public final ym8 c;

    public zm8(jna jnaVar, vm8 vm8Var, ym8 ym8Var) {
        this.a = jnaVar;
        this.b = vm8Var;
        this.c = ym8Var;
    }

    public static zm8 a(zm8 zm8Var, jna jnaVar, vm8 vm8Var, ym8 ym8Var, int i) {
        if ((i & 1) != 0) {
            jnaVar = zm8Var.a;
        }
        if ((i & 4) != 0) {
            ym8Var = zm8Var.c;
        }
        return new zm8(jnaVar, vm8Var, ym8Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zm8)) {
            return false;
        }
        zm8 zm8Var = (zm8) obj;
        return vc5.c(this.a, zm8Var.a) && vc5.c(this.b, zm8Var.b) && vc5.c(this.c, zm8Var.c);
    }

    public final int hashCode() {
        jna jnaVar = this.a;
        int iHashCode = (jnaVar == null ? 0 : Long.hashCode(jnaVar.D)) * 31;
        vm8 vm8Var = this.b;
        int iHashCode2 = (iHashCode + (vm8Var == null ? 0 : vm8Var.hashCode())) * 31;
        ym8 ym8Var = this.c;
        return iHashCode2 + (ym8Var != null ? ym8Var.hashCode() : 0);
    }

    public final String toString() {
        return "State(lastRequestedAt=" + this.a + ", inFlightCall=" + this.b + ", result=" + this.c + ')';
    }
}
