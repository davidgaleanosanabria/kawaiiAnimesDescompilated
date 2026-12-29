package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class e7b implements w5b {
    public vjb a() {
        return vjb.OUT_VARIANCE;
    }

    public abstract bw5 b();

    public boolean c() {
        return true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e7b)) {
            return false;
        }
        e7b e7bVar = (e7b) obj;
        return c() == e7bVar.c() && a() == e7bVar.a() && b().equals(e7bVar.b());
    }

    public final int hashCode() {
        int iHashCode = a().hashCode() * 31;
        if (q7b.l(b())) {
            return iHashCode + 19;
        }
        return iHashCode + (c() ? 17 : b().hashCode());
    }

    public final String toString() {
        if (c()) {
            return "*";
        }
        if (a() == vjb.INVARIANT) {
            return b().toString();
        }
        return a() + " " + b();
    }

    public e7b d(iw5 iw5Var) {
        return this;
    }
}
