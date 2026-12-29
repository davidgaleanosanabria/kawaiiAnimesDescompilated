package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class h9a {
    public final long a;
    public final long b;

    public h9a(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || h9a.class != obj.getClass()) {
            return false;
        }
        h9a h9aVar = (h9a) obj;
        return f9b.a(this.a, h9aVar.a) && f9b.a(this.b, h9aVar.b);
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SurfaceColors(containerColor=");
        hb6.r(this.a, ", contentColor=", sb);
        sb.append((Object) k02.h(this.b));
        sb.append(')');
        return sb.toString();
    }
}
