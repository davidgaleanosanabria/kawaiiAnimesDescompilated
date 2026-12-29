package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ns0 implements of7 {
    public static final ns0 a = new ns0();
    public static final xy3 b = xy3.a("timestamp");
    public static final xy3 c = xy3.a("type");
    public static final xy3 d = xy3.a("app");
    public static final xy3 e = xy3.a("device");
    public static final xy3 f = xy3.a("log");
    public static final xy3 g = xy3.a("rollouts");

    @Override // defpackage.tm3
    public final void a(Object obj, Object obj2) {
        in2 in2Var = (in2) obj;
        pf7 pf7Var = (pf7) obj2;
        pf7Var.g(b, ((lu0) in2Var).a);
        lu0 lu0Var = (lu0) in2Var;
        pf7Var.a(c, lu0Var.b);
        pf7Var.a(d, lu0Var.c);
        pf7Var.a(e, lu0Var.d);
        pf7Var.a(f, lu0Var.e);
        pf7Var.a(g, lu0Var.f);
    }
}
