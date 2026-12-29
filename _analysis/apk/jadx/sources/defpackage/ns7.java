package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ns7 {
    public final double a;
    public final long b;

    public ns7(double d, long j) {
        this.a = d;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ns7)) {
            return false;
        }
        ns7 ns7Var = (ns7) obj;
        return Double.compare(this.a, ns7Var.a) == 0 && this.b == ns7Var.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (Double.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PersistedDownloadProgress(progress=");
        sb.append(this.a);
        sb.append(", downloadedBytes=");
        return dl4.j(this.b, ")", sb);
    }
}
