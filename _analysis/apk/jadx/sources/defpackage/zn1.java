package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class zn1 extends g8a implements Comparable {
    public long N;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        zn1 zn1Var = (zn1) obj;
        if (c(4) != zn1Var.c(4)) {
            return c(4) ? 1 : -1;
        }
        long j = this.J - zn1Var.J;
        if (j == 0) {
            j = this.N - zn1Var.N;
            if (j == 0) {
                return 0;
            }
        }
        return j > 0 ? 1 : -1;
    }
}
