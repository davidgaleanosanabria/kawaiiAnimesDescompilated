package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class tm6 implements Comparable {
    public final long D;
    public final long E;
    public final long F;

    public tm6(long j, long j2, long j3) {
        this.D = j;
        this.E = j2;
        this.F = j3;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Long.compare(this.D, ((tm6) obj).D);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tm6)) {
            return false;
        }
        tm6 tm6Var = (tm6) obj;
        return this.D == tm6Var.D && this.E == tm6Var.E && this.F == tm6Var.F;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.D), Long.valueOf(this.E), Long.valueOf(this.F));
    }
}
