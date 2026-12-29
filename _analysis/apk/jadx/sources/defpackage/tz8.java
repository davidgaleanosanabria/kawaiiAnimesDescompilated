package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class tz8 extends sk2 {
    public final Object c(Object obj, float f) {
        if (vc5.c(obj, sb7.c) || obj == null) {
            tz8 tz8Var = vz8.a;
            sj8 sj8Var = new sj8();
            obj = new tz8(sj8Var, sj8Var, sj8Var, sj8Var);
        }
        if (!(obj instanceof tz8)) {
            return null;
        }
        tz8 tz8Var2 = (tz8) obj;
        tz8 tz8Var3 = vz8.a;
        return new tz8(new uz8(this.a, tz8Var2.a, f), new uz8(this.b, tz8Var2.b, f), new uz8(this.c, tz8Var2.c, f), new uz8(this.d, tz8Var2.d, f));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tz8)) {
            return false;
        }
        tz8 tz8Var = (tz8) obj;
        return vc5.c(this.a, tz8Var.a) && vc5.c(this.b, tz8Var.b) && vc5.c(this.c, tz8Var.c) && vc5.c(this.d, tz8Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "RoundedCornerShape(topStart = " + this.a + ", topEnd = " + this.b + ", bottomEnd = " + this.c + ", bottomStart = " + this.d + ")";
    }
}
