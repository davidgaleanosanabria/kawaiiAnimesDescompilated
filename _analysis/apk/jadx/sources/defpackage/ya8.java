package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ya8 {
    public final int a;
    public final long b;

    public ya8(int i, long j) {
        this.a = i;
        this.b = j;
    }

    public final String a() {
        long j = this.b;
        if (j <= 0) {
            return "0 min";
        }
        if (j < 60) {
            return ll7.j(j, "~", " min");
        }
        long j2 = j / 60;
        long j3 = j % 60;
        if (j2 >= 10) {
            return ll7.j((j + 30) / 60, "~", " h");
        }
        return j3 == 0 ? ll7.j(j2, "~", " h") : dl4.j(j3, " min", ll7.r(j2, "~", " h "));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ya8)) {
            return false;
        }
        ya8 ya8Var = (ya8) obj;
        return this.a == ya8Var.a && this.b == ya8Var.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "ProfileLibraryStats(uniqueAnimeCount=" + this.a + ", approximateMinutes=" + this.b + ")";
    }
}
