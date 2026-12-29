package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class zo4 {
    public static final zo4 d;
    public final boolean a;
    public final xo4 b;
    public final yo4 c;

    static {
        xo4 xo4Var = xo4.a;
        yo4 yo4Var = yo4.f;
        d = new zo4(false, xo4Var, yo4Var);
        new zo4(true, xo4Var, yo4Var);
    }

    public zo4(boolean z, xo4 xo4Var, yo4 yo4Var) {
        xo4Var.getClass();
        yo4Var.getClass();
        this.a = z;
        this.b = xo4Var;
        this.c = yo4Var;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("HexFormat(\n    upperCase = ");
        sb.append(this.a);
        sb.append(",\n    bytes = BytesHexFormat(\n");
        this.b.a(sb, "        ");
        sb.append('\n');
        sb.append("    ),");
        sb.append('\n');
        sb.append("    number = NumberHexFormat(");
        sb.append('\n');
        this.c.a(sb, "        ");
        sb.append('\n');
        sb.append("    )");
        sb.append('\n');
        sb.append(")");
        return sb.toString();
    }
}
