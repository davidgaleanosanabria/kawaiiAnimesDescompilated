package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class c19 extends d19 {
    public final cp7 b;
    public final double c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c19(l09 l09Var, cp7 cp7Var, double d) {
        super(l09Var);
        l09Var.getClass();
        cp7Var.getClass();
        this.b = cp7Var;
        this.c = d;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("SUCCESS");
        cp7 cp7Var = this.b;
        if (cp7Var.isEmpty()) {
            str = "";
        } else {
            str = "; " + cp7Var;
        }
        sb.append(str);
        sb.append(" @ ");
        sb.append(g95.U(this.a));
        return sb.toString();
    }
}
