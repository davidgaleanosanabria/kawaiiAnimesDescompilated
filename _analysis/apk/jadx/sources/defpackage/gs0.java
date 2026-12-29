package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class gs0 implements of7 {
    public static final gs0 a = new gs0();
    public static final xy3 b = xy3.a("threads");
    public static final xy3 c = xy3.a("exception");
    public static final xy3 d = xy3.a("appExitInfo");
    public static final xy3 e = xy3.a("profilingManagerInfo");
    public static final xy3 f = xy3.a("signal");
    public static final xy3 g = xy3.a("binaries");

    @Override // defpackage.tm3
    public final void a(Object obj, Object obj2) {
        an2 an2Var = (an2) obj;
        pf7 pf7Var = (pf7) obj2;
        pf7Var.a(b, ((ou0) an2Var).a);
        ou0 ou0Var = (ou0) an2Var;
        pf7Var.a(c, ou0Var.b);
        pf7Var.a(d, ou0Var.c);
        pf7Var.a(e, ou0Var.d);
        pf7Var.a(f, ou0Var.e);
        pf7Var.a(g, ou0Var.f);
    }
}
