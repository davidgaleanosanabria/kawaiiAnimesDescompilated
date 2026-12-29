package defpackage;

import com.darkdeveloper.kawaiianimes.data.ads.ChristmasGiftWindow;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ut1 {
    public final ChristmasGiftWindow a;
    public final long b;
    public final long c;
    public final long d;

    public ut1(ChristmasGiftWindow christmasGiftWindow, long j, long j2, long j3) {
        this.a = christmasGiftWindow;
        this.b = j;
        this.c = j2;
        this.d = j3;
    }

    public final yt1 a(long j) {
        long j2 = this.d;
        ChristmasGiftWindow christmasGiftWindow = this.a;
        long j3 = this.c;
        if (j >= j2 || j3 > j) {
            return (j >= j3 || this.b > j) ? new yt1(null, null, 3) : new yt1(null, christmasGiftWindow, 1);
        }
        return new yt1(christmasGiftWindow, null, 2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ut1)) {
            return false;
        }
        ut1 ut1Var = (ut1) obj;
        return this.a.equals(ut1Var.a) && this.b == ut1Var.b && this.c == ut1Var.c && this.d == ut1Var.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + dl4.d(dl4.d(this.a.hashCode() * 31, this.b, 31), this.c, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VerifiedWindow(window=");
        sb.append(this.a);
        sb.append(", reminder=");
        sb.append(this.b);
        ll7.t(sb, ", start=", this.c, ", end=");
        return dl4.j(this.d, ")", sb);
    }
}
