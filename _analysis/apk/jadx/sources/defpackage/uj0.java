package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class uj0 {
    public long a;
    public long b;

    public uj0() {
        this.a = -9223372036854775807L;
        this.b = -9223372036854775807L;
    }

    public final boolean a(int i) {
        if ((i >>> 7) != 0) {
            return false;
        }
        return (((i < 64 ? this.a : this.b) >>> i) & 1) == 1;
    }

    public final uj0 b(uj0 uj0Var) {
        return new uj0(this.a | uj0Var.a, this.b | uj0Var.b);
    }

    public /* synthetic */ uj0(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public uj0(int i, long j, long j2) {
        this.a = j;
        this.b = j2;
    }
}
