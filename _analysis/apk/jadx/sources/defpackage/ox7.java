package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ox7 {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final long d;
    public final long e;
    public final long f;
    public final gx7 g;
    public final boolean h;

    public ox7(boolean z, boolean z2, boolean z3, long j, long j2, long j3, gx7 gx7Var, boolean z4) {
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = j;
        this.e = j2;
        this.f = j3;
        this.g = gx7Var;
        this.h = z4;
    }

    public static ox7 a(ox7 ox7Var, boolean z, boolean z2, boolean z3, long j, long j2, long j3, gx7 gx7Var, boolean z4, int i) {
        if ((i & 1) != 0) {
            z = ox7Var.a;
        }
        boolean z5 = z;
        if ((i & 2) != 0) {
            z2 = ox7Var.b;
        }
        boolean z6 = z2;
        if ((i & 4) != 0) {
            z3 = ox7Var.c;
        }
        boolean z7 = z3;
        long j4 = (i & 8) != 0 ? ox7Var.d : j;
        long j5 = (i & 16) != 0 ? ox7Var.e : j2;
        long j6 = (i & 32) != 0 ? ox7Var.f : j3;
        gx7 gx7Var2 = (i & 64) != 0 ? ox7Var.g : gx7Var;
        boolean z8 = (i & 128) != 0 ? ox7Var.h : z4;
        ox7Var.getClass();
        return new ox7(z5, z6, z7, j4, j5, j6, gx7Var2, z8);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ox7)) {
            return false;
        }
        ox7 ox7Var = (ox7) obj;
        return this.a == ox7Var.a && this.b == ox7Var.b && this.c == ox7Var.c && this.d == ox7Var.d && this.e == ox7Var.e && this.f == ox7Var.f && vc5.c(this.g, ox7Var.g) && this.h == ox7Var.h;
    }

    public final int hashCode() {
        int iD = dl4.d(dl4.d(dl4.d(rz1.e(rz1.e(Boolean.hashCode(this.a) * 31, 31, this.b), 31, this.c), this.d, 31), this.e, 31), this.f, 31);
        gx7 gx7Var = this.g;
        return Boolean.hashCode(this.h) + ((iD + (gx7Var == null ? 0 : gx7Var.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PlaybackState(isPlaying=");
        sb.append(this.a);
        sb.append(", isBuffering=");
        sb.append(this.b);
        sb.append(", isEnded=");
        sb.append(this.c);
        sb.append(", positionMs=");
        sb.append(this.d);
        ll7.t(sb, ", durationMs=", this.e, ", bufferedPositionMs=");
        sb.append(this.f);
        sb.append(", error=");
        sb.append(this.g);
        sb.append(", isWaitingForMedia=");
        sb.append(this.h);
        sb.append(")");
        return sb.toString();
    }

    public /* synthetic */ ox7() {
        this(false, false, false, 0L, 0L, 0L, null, false);
    }
}
