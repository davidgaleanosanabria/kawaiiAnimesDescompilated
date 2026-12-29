package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class yi0 {
    public int a;
    public long b;
    public Object c;
    public int d;

    public yi0(z5c z5cVar) {
        z5cVar.getClass();
    }

    public static /* synthetic */ String b(int i, int i2, byte b, String str, String str2) {
        StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + b + String.valueOf(i).length());
        sb.append(str);
        sb.append(i2);
        sb.append(str2);
        sb.append(i);
        return sb.toString();
    }

    public final long a() {
        int i;
        long j = this.b;
        if (j == -1 || j == 0) {
            return -9223372036854775807L;
        }
        sz6 sz6Var = (sz6) this.c;
        long j2 = j * ((long) sz6Var.g);
        int i2 = this.a;
        if (i2 != -1 && (i = this.d) != -1) {
            j2 -= (long) (i2 + i);
        }
        if (j2 > 0) {
            return iib.T(sz6Var.d, j2 - 1);
        }
        return -9223372036854775807L;
    }
}
