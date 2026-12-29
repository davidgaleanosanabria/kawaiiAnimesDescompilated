package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class bq4 implements Comparable {
    public final String D;
    public final aq4 E;
    public final long F;
    public final int G;
    public final long H;
    public final zh3 I;
    public final String J;
    public final String K;
    public final long L;
    public final long M;
    public final boolean N;

    public bq4(String str, aq4 aq4Var, long j, int i, long j2, zh3 zh3Var, String str2, String str3, long j3, long j4, boolean z) {
        this.D = str;
        this.E = aq4Var;
        this.F = j;
        this.G = i;
        this.H = j2;
        this.I = zh3Var;
        this.J = str2;
        this.K = str3;
        this.L = j3;
        this.M = j4;
        this.N = z;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        Long l = (Long) obj;
        long jLongValue = l.longValue();
        long j = this.H;
        if (j > jLongValue) {
            return 1;
        }
        return j < l.longValue() ? -1 : 0;
    }
}
