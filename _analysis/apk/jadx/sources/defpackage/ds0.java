package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ds0 implements of7 {
    public static final ds0 a = new ds0();
    public static final xy3 b = xy3.a("generator");
    public static final xy3 c = xy3.a("identifier");
    public static final xy3 d = xy3.a("appQualitySessionId");
    public static final xy3 e = xy3.a("startedAt");
    public static final xy3 f = xy3.a("endedAt");
    public static final xy3 g = xy3.a("crashed");
    public static final xy3 h = xy3.a("app");
    public static final xy3 i = xy3.a("user");
    public static final xy3 j = xy3.a("os");
    public static final xy3 k = xy3.a("device");
    public static final xy3 l = xy3.a("events");
    public static final xy3 m = xy3.a("generatorType");

    @Override // defpackage.tm3
    public final void a(Object obj, Object obj2) {
        ln2 ln2Var = (ln2) obj;
        pf7 pf7Var = (pf7) obj2;
        pf7Var.a(b, ((fu0) ln2Var).a);
        fu0 fu0Var = (fu0) ln2Var;
        pf7Var.a(c, fu0Var.b.getBytes(mn2.a));
        pf7Var.a(d, fu0Var.c);
        pf7Var.g(e, fu0Var.d);
        pf7Var.a(f, fu0Var.e);
        pf7Var.d(g, fu0Var.f);
        pf7Var.a(h, fu0Var.g);
        pf7Var.a(i, fu0Var.h);
        pf7Var.a(j, fu0Var.i);
        pf7Var.a(k, fu0Var.j);
        pf7Var.a(l, fu0Var.k);
        pf7Var.e(m, fu0Var.l);
    }
}
