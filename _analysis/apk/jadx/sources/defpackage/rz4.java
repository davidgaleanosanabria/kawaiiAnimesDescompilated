package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class rz4 {
    public Long a;
    public Long b;
    public Long c;

    static {
        ln5 ln5VarC;
        pq8.a.b(rz4.class);
        try {
            ln5VarC = pq8.c(rz4.class);
        } catch (Throwable unused) {
            ln5VarC = null;
        }
        if (ln5VarC != null && ln5VarC.k()) {
            nb9.j("TypeInfo for nullable kotlinType ", ln5VarC, " must have isNullable set to true");
        } else if (r5a.U0("TimeoutConfiguration")) {
            fi3.j("Name can't be blank");
        }
    }

    public rz4() {
        this.a = 0L;
        this.b = 0L;
        this.c = 0L;
        this.a = null;
        this.b = null;
        this.c = null;
    }

    public static void a(Long l) {
        if (l == null || l.longValue() > 0) {
            return;
        }
        fi3.j("Only positive timeout values are allowed, for infinite timeout use HttpTimeoutConfig.INFINITE_TIMEOUT_MS");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || rz4.class != obj.getClass()) {
            return false;
        }
        rz4 rz4Var = (rz4) obj;
        return vc5.c(this.a, rz4Var.a) && vc5.c(this.b, rz4Var.b) && vc5.c(this.c, rz4Var.c);
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (l != null ? l.hashCode() : 0) * 31;
        Long l2 = this.b;
        int iHashCode2 = (iHashCode + (l2 != null ? l2.hashCode() : 0)) * 31;
        Long l3 = this.c;
        return iHashCode2 + (l3 != null ? l3.hashCode() : 0);
    }
}
