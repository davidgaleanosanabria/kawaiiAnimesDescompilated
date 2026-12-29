package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class mr0 implements of7 {
    public static final mr0 a = new mr0();
    public static final xy3 b = xy3.a("requestTimeMs");
    public static final xy3 c = xy3.a("requestUptimeMs");
    public static final xy3 d = xy3.a("clientInfo");
    public static final xy3 e = xy3.a("logSource");
    public static final xy3 f = xy3.a("logSourceName");
    public static final xy3 g = xy3.a("logEvent");
    public static final xy3 h = xy3.a("qosTier");

    @Override // defpackage.tm3
    public final void a(Object obj, Object obj2) {
        of6 of6Var = (of6) obj;
        pf7 pf7Var = (pf7) obj2;
        pf7Var.g(b, ((uv0) of6Var).a);
        uv0 uv0Var = (uv0) of6Var;
        pf7Var.g(c, uv0Var.b);
        pf7Var.a(d, uv0Var.c);
        pf7Var.a(e, uv0Var.d);
        pf7Var.a(f, uv0Var.e);
        pf7Var.a(g, uv0Var.f);
        pf7Var.a(h, tj8.D);
    }
}
