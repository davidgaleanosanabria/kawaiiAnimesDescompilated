package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public interface wta {
    void a(long j, int i, int i2, int i3, vta vtaVar);

    void b(yp7 yp7Var, int i, int i2);

    int c(lq2 lq2Var, int i, boolean z);

    default void e(int i, yp7 yp7Var) {
        b(yp7Var, i, 0);
    }

    default int f(lq2 lq2Var, int i, boolean z) {
        return c(lq2Var, i, z);
    }

    void g(wb4 wb4Var);

    default void d(long j) {
    }
}
