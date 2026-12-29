package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class lu0 extends in2 {
    public final long a;
    public final String b;
    public final nu0 c;
    public final xu0 d;
    public final yu0 e;
    public final cv0 f;

    public lu0(long j, String str, nu0 nu0Var, xu0 xu0Var, yu0 yu0Var, cv0 cv0Var) {
        this.a = j;
        this.b = str;
        this.c = nu0Var;
        this.d = xu0Var;
        this.e = yu0Var;
        this.f = cv0Var;
    }

    public final ku0 a() {
        ku0 ku0Var = new ku0();
        ku0Var.a = this.a;
        ku0Var.b = this.b;
        ku0Var.c = this.c;
        ku0Var.d = this.d;
        ku0Var.e = this.e;
        ku0Var.f = this.f;
        ku0Var.g = (byte) 1;
        return ku0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof in2)) {
            return false;
        }
        lu0 lu0Var = (lu0) ((in2) obj);
        if (this.a != lu0Var.a || !this.b.equals(lu0Var.b) || !this.c.equals(lu0Var.c) || !this.d.equals(lu0Var.d)) {
            return false;
        }
        yu0 yu0Var = lu0Var.e;
        yu0 yu0Var2 = this.e;
        if (yu0Var2 == null) {
            if (yu0Var != null) {
                return false;
            }
        } else if (!yu0Var2.equals(yu0Var)) {
            return false;
        }
        cv0 cv0Var = lu0Var.f;
        cv0 cv0Var2 = this.f;
        if (cv0Var2 == null) {
            return cv0Var == null;
        }
        return cv0Var2.equals(cv0Var);
    }

    public final int hashCode() {
        long j = this.a;
        int iHashCode = (((((((((int) ((j >>> 32) ^ j)) ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003;
        yu0 yu0Var = this.e;
        int iHashCode2 = (iHashCode ^ (yu0Var == null ? 0 : yu0Var.hashCode())) * 1000003;
        cv0 cv0Var = this.f;
        return iHashCode2 ^ (cv0Var != null ? cv0Var.hashCode() : 0);
    }

    public final String toString() {
        return "Event{timestamp=" + this.a + ", type=" + this.b + ", app=" + this.c + ", device=" + this.d + ", log=" + this.e + ", rollouts=" + this.f + "}";
    }
}
