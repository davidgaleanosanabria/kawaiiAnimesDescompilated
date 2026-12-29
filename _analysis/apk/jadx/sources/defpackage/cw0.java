package defpackage;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class cw0 {
    public final oy1 a;
    public final HashMap b;

    public cw0(oy1 oy1Var, HashMap map) {
        this.a = oy1Var;
        this.b = map;
    }

    public final long a(d98 d98Var, long j, int i, boolean z) {
        long jB = j - this.a.b();
        dw0 dw0Var = (dw0) this.b.get(d98Var);
        long j2 = z ? 1L : dw0Var.a;
        int i2 = i - 1;
        return Math.min(Math.max((long) (Math.pow(3.0d, i2) * j2 * Math.max(1.0d, 9.210340371976184d / Math.log((j2 > 1 ? j2 : 2L) * ((long) i2)))), jB), dw0Var.b);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof cw0)) {
            return false;
        }
        cw0 cw0Var = (cw0) obj;
        return this.a.equals(cw0Var.a) && this.b.equals(cw0Var.b);
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode();
    }

    public final String toString() {
        return "SchedulerConfig{clock=" + this.a + ", values=" + this.b + "}";
    }
}
