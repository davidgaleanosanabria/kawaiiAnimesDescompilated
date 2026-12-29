package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class vu1 {
    public final boolean a;
    public final boolean b;
    public final long c;
    public final long d;
    public final boolean e;
    public final Integer f;
    public final String g;
    public final boolean h;
    public final boolean i;
    public final Float j;
    public final boolean k;

    public /* synthetic */ vu1(int i, Integer num) {
        this(false, false, 0L, 0L, false, (i & 32) != 0 ? null : num, null, false, false, null, false);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vu1)) {
            return false;
        }
        vu1 vu1Var = (vu1) obj;
        return this.a == vu1Var.a && this.b == vu1Var.b && this.c == vu1Var.c && this.d == vu1Var.d && this.e == vu1Var.e && vc5.c(this.f, vu1Var.f) && vc5.c(this.g, vu1Var.g) && this.h == vu1Var.h && this.i == vu1Var.i && vc5.c(this.j, vu1Var.j) && this.k == vu1Var.k;
    }

    public final int hashCode() {
        int iE = rz1.e(dl4.d(dl4.d(rz1.e(Boolean.hashCode(this.a) * 31, 31, this.b), this.c, 31), this.d, 31), 31, this.e);
        Integer num = this.f;
        int iHashCode = (iE + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.g;
        int iE2 = rz1.e(rz1.e((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.h), 31, this.i);
        Float f = this.j;
        return Boolean.hashCode(this.k) + ((iE2 + (f != null ? f.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ChromecastPlaybackStatus(hasMedia=");
        sb.append(this.a);
        sb.append(", playing=");
        sb.append(this.b);
        sb.append(", positionMs=");
        sb.append(this.c);
        ll7.t(sb, ", durationMs=", this.d, ", finished=");
        sb.append(this.e);
        sb.append(", errorCode=");
        sb.append(this.f);
        sb.append(", contentUrl=");
        sb.append(this.g);
        sb.append(", buffering=");
        sb.append(this.h);
        sb.append(", canceled=");
        sb.append(this.i);
        sb.append(", volume=");
        sb.append(this.j);
        sb.append(", paused=");
        return ll7.p(")", sb, this.k);
    }

    public vu1(boolean z, boolean z2, long j, long j2, boolean z3, Integer num, String str, boolean z4, boolean z5, Float f, boolean z6) {
        this.a = z;
        this.b = z2;
        this.c = j;
        this.d = j2;
        this.e = z3;
        this.f = num;
        this.g = str;
        this.h = z4;
        this.i = z5;
        this.j = f;
        this.k = z6;
    }
}
