package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ps0 implements of7 {
    public static final ps0 a = new ps0();
    public static final xy3 b = xy3.a("rolloutVariant");
    public static final xy3 c = xy3.a("parameterKey");
    public static final xy3 d = xy3.a("parameterValue");
    public static final xy3 e = xy3.a("templateVersion");

    @Override // defpackage.tm3
    public final void a(Object obj, Object obj2) {
        gn2 gn2Var = (gn2) obj;
        pf7 pf7Var = (pf7) obj2;
        pf7Var.a(b, ((av0) gn2Var).a);
        av0 av0Var = (av0) gn2Var;
        pf7Var.a(c, av0Var.b);
        pf7Var.a(d, av0Var.c);
        pf7Var.g(e, av0Var.d);
    }
}
