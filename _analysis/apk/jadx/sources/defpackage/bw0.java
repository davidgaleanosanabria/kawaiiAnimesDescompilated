package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class bw0 extends fz8 {
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final long f;

    public bw0(long j, String str, String str2, String str3, String str4) {
        if (str == null) {
            l24.r("Null rolloutId");
            throw null;
        }
        this.b = str;
        if (str2 == null) {
            l24.r("Null parameterKey");
            throw null;
        }
        this.c = str2;
        this.d = str3;
        if (str4 == null) {
            l24.r("Null variantId");
            throw null;
        }
        this.e = str4;
        this.f = j;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof fz8)) {
            return false;
        }
        bw0 bw0Var = (bw0) ((fz8) obj);
        return this.b.equals(bw0Var.b) && this.c.equals(bw0Var.c) && this.d.equals(bw0Var.d) && this.e.equals(bw0Var.e) && this.f == bw0Var.f;
    }

    public final int hashCode() {
        int iHashCode = (((((((this.b.hashCode() ^ 1000003) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003) ^ this.e.hashCode()) * 1000003;
        long j = this.f;
        return iHashCode ^ ((int) ((j >>> 32) ^ j));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RolloutAssignment{rolloutId=");
        sb.append(this.b);
        sb.append(", parameterKey=");
        sb.append(this.c);
        sb.append(", parameterValue=");
        sb.append(this.d);
        sb.append(", variantId=");
        sb.append(this.e);
        sb.append(", templateVersion=");
        return dl4.j(this.f, "}", sb);
    }
}
