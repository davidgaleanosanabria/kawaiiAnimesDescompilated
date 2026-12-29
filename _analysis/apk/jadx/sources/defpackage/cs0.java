package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class cs0 implements of7 {
    public static final cs0 a = new cs0();
    public static final xy3 b = xy3.a("arch");
    public static final xy3 c = xy3.a("model");
    public static final xy3 d = xy3.a("cores");
    public static final xy3 e = xy3.a("ram");
    public static final xy3 f = xy3.a("diskSpace");
    public static final xy3 g = xy3.a("simulator");
    public static final xy3 h = xy3.a("state");
    public static final xy3 i = xy3.a("manufacturer");
    public static final xy3 j = xy3.a("modelClass");

    @Override // defpackage.tm3
    public final void a(Object obj, Object obj2) {
        um2 um2Var = (um2) obj;
        pf7 pf7Var = (pf7) obj2;
        pf7Var.e(b, ((ju0) um2Var).a);
        ju0 ju0Var = (ju0) um2Var;
        pf7Var.a(c, ju0Var.b);
        pf7Var.e(d, ju0Var.c);
        pf7Var.g(e, ju0Var.d);
        pf7Var.g(f, ju0Var.e);
        pf7Var.d(g, ju0Var.f);
        pf7Var.e(h, ju0Var.g);
        pf7Var.a(i, ju0Var.h);
        pf7Var.a(j, ju0Var.i);
    }
}
