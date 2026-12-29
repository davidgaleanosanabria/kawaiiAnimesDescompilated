package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class eka {
    public final n90 a;
    public final long b;
    public final ola c;

    public eka(n90 n90Var, long j, ola olaVar) {
        ola olaVar2;
        this.a = n90Var;
        this.b = rk3.i(n90Var.E.length(), j);
        if (olaVar != null) {
            olaVar2 = new ola(rk3.i(n90Var.E.length(), olaVar.a));
        } else {
            olaVar2 = null;
        }
        this.c = olaVar2;
    }

    public static eka a(eka ekaVar, n90 n90Var, long j, int i) {
        if ((i & 1) != 0) {
            n90Var = ekaVar.a;
        }
        if ((i & 2) != 0) {
            j = ekaVar.b;
        }
        ola olaVar = (i & 4) != 0 ? ekaVar.c : null;
        ekaVar.getClass();
        return new eka(n90Var, j, olaVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eka)) {
            return false;
        }
        eka ekaVar = (eka) obj;
        return ola.c(this.b, ekaVar.b) && vc5.c(this.c, ekaVar.c) && vc5.c(this.a, ekaVar.a);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        int i = ola.c;
        int iD = dl4.d(iHashCode, this.b, 31);
        ola olaVar = this.c;
        return iD + (olaVar != null ? Long.hashCode(olaVar.a) : 0);
    }

    public final String toString() {
        return "TextFieldValue(text='" + ((Object) this.a) + "', selection=" + ola.i(this.b) + ", composition=" + this.c + ")";
    }

    public eka(String str, long j, int i) {
        this(new n90((i & 1) != 0 ? "" : str), (i & 2) != 0 ? ola.b : j, (ola) null);
    }
}
