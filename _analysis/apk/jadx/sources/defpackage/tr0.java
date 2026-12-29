package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class tr0 implements of7 {
    public static final tr0 a = new tr0();
    public static final xy3 b = xy3.a("pid");
    public static final xy3 c = xy3.a("processName");
    public static final xy3 d = xy3.a("reasonCode");
    public static final xy3 e = xy3.a("importance");
    public static final xy3 f = xy3.a("pss");
    public static final xy3 g = xy3.a("rss");
    public static final xy3 h = xy3.a("timestamp");
    public static final xy3 i = xy3.a("traceFile");
    public static final xy3 j = xy3.a("buildIdMappingForArch");

    @Override // defpackage.tm3
    public final void a(Object obj, Object obj2) {
        mm2 mm2Var = (mm2) obj;
        pf7 pf7Var = (pf7) obj2;
        pf7Var.e(b, ((wt0) mm2Var).a);
        wt0 wt0Var = (wt0) mm2Var;
        pf7Var.a(c, wt0Var.b);
        pf7Var.e(d, wt0Var.c);
        pf7Var.e(e, wt0Var.d);
        pf7Var.g(f, wt0Var.e);
        pf7Var.g(g, wt0Var.f);
        pf7Var.g(h, wt0Var.g);
        pf7Var.a(i, wt0Var.h);
        pf7Var.a(j, wt0Var.i);
    }
}
