package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class kb3 {
    public final ic3 a;
    public final int b;
    public final long c;
    public final long d;
    public final long e;
    public final int f;
    public final int g;
    public final ec3 h;

    public kb3(ic3 ic3Var, int i, long j, long j2, long j3, int i2, int i3, ec3 ec3Var) {
        ec3Var.getClass();
        boolean z = false;
        i6c.p((i3 == 0) == (i != 4));
        if (i2 != 0) {
            if (i != 2 && i != 0) {
                z = true;
            }
            i6c.p(z);
        }
        this.a = ic3Var;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.e = j3;
        this.f = i2;
        this.g = i3;
        this.h = ec3Var;
    }

    public kb3(ic3 ic3Var, int i, long j, long j2, int i2) {
        this(ic3Var, i, j, j2, -1L, i2, 0, new ec3());
    }
}
