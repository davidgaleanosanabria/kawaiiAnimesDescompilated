package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class hv0 {
    public final Integer a;
    public final Object b;
    public final d98 c;
    public final aw0 d;

    public hv0(Integer num, Object obj, d98 d98Var, aw0 aw0Var) {
        this.a = num;
        this.b = obj;
        this.c = d98Var;
        this.d = aw0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof hv0)) {
            return false;
        }
        hv0 hv0Var = (hv0) obj;
        Integer num = hv0Var.a;
        Integer num2 = this.a;
        if (num2 == null) {
            if (num != null) {
                return false;
            }
        } else if (!num2.equals(num)) {
            return false;
        }
        if (!this.b.equals(hv0Var.b) || !this.c.equals(hv0Var.c)) {
            return false;
        }
        aw0 aw0Var = hv0Var.d;
        aw0 aw0Var2 = this.d;
        if (aw0Var2 == null) {
            return aw0Var == null;
        }
        return aw0Var2.equals(aw0Var);
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = ((((((num == null ? 0 : num.hashCode()) ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003;
        aw0 aw0Var = this.d;
        return (iHashCode ^ (aw0Var != null ? aw0Var.hashCode() : 0)) * 1000003;
    }

    public final String toString() {
        return "Event{code=" + this.a + ", payload=" + this.b + ", priority=" + this.c + ", productData=" + this.d + ", eventContext=null}";
    }
}
