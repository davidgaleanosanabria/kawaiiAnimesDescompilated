package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class tf implements n48 {
    public final kf D;
    public final long E;

    public tf(kf kfVar, long j) {
        this.D = kfVar;
        this.E = j;
    }

    @Override // defpackage.n48
    public final long k(long j, long j2, ia5 ia5Var, ny5 ny5Var) {
        long jA = this.D.a(0L, (((long) ia5Var.d()) << 32) | (((long) ia5Var.b()) & 4294967295L), ny5Var);
        long jA2 = this.D.a(0L, j2, ny5Var);
        long j3 = (((long) (-((int) (jA2 >> 32)))) << 32) | (((long) (-((int) (jA2 & 4294967295L)))) & 4294967295L);
        long j4 = this.E;
        return ea5.c(ea5.c(ea5.c(ia5Var.c(), jA), j3), (((long) (((int) (j4 >> 32)) * (ny5Var == ny5.D ? 1 : -1))) << 32) | (((long) ((int) (j4 & 4294967295L))) & 4294967295L));
    }
}
