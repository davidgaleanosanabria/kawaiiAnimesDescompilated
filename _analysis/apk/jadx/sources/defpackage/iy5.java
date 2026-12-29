package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class iy5 {
    public static final iy5 a;

    static {
        iy5 iy5Var = new iy5();
        if (ke3.a(0.0f, 0.0f) < 0 || ke3.a(0.0f, 0.0f) < 0 || ke3.a(0.0f, 0.0f) < 0 || ke3.a(0.0f, 0.0f) < 0) {
            l75.a("Layer outsets must be non-negative");
        }
        a = iy5Var;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof iy5) && ke3.b(0.0f, 0.0f) && ke3.b(0.0f, 0.0f) && ke3.b(0.0f, 0.0f) && ke3.b(0.0f, 0.0f);
        }
        return true;
    }

    public final int hashCode() {
        return 0;
    }

    public final String toString() {
        String strC = ke3.c(0.0f);
        String strC2 = ke3.c(0.0f);
        return rz1.p(rz1.s("LayerOutsets(left=", strC, ", top=", strC2, ", right="), ke3.c(0.0f), ", bottom=", ke3.c(0.0f), ")");
    }
}
