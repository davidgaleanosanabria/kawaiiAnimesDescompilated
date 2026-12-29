package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class r31 {
    public static final r31 e = new r31(-3, -9223372036854775807L, -1);
    public final /* synthetic */ byte a;
    public final int b;
    public long c;
    public long d;

    public r31(e32 e32Var) {
        this.a = (byte) 2;
        this.b = e32Var.D;
        this.c = System.currentTimeMillis();
    }

    public static void b(r31 r31Var, long j, long j2, int i) {
        if ((i & 1) != 0) {
            j = 0;
        }
        if ((i & 2) != 0) {
            j2 = 0;
        }
        synchronized (r31Var) {
            try {
                if (j < 0) {
                    throw new IllegalStateException("Check failed.");
                }
                if (j2 < 0) {
                    throw new IllegalStateException("Check failed.");
                }
                long j3 = r31Var.c + j;
                r31Var.c = j3;
                long j4 = r31Var.d + j2;
                r31Var.d = j4;
                if (j4 > j3) {
                    throw new IllegalStateException("Check failed.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized long a() {
        return this.c - this.d;
    }

    public final String toString() {
        switch (this.a) {
            case 1:
                return "WindowCounter(streamId=" + this.b + ", total=" + this.c + ", acknowledged=" + this.d + ", unacknowledged=" + a() + ')';
            default:
                return super.toString();
        }
    }

    public r31(int i) {
        this.a = (byte) 1;
        this.b = i;
    }

    public r31(int i, long j, long j2) {
        this.a = (byte) 0;
        this.b = i;
        this.c = j;
        this.d = j2;
    }
}
