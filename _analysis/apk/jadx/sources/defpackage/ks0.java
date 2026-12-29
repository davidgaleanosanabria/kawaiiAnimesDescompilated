package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ks0 implements of7 {
    public static final ks0 a = new ks0();
    public static final xy3 b = xy3.a("pc");
    public static final xy3 c = xy3.a("symbol");
    public static final xy3 d = xy3.a("file");
    public static final xy3 e = xy3.a("offset");
    public static final xy3 f = xy3.a("importance");

    @Override // defpackage.tm3
    public final void a(Object obj, Object obj2) {
        ym2 ym2Var = (ym2) obj;
        pf7 pf7Var = (pf7) obj2;
        pf7Var.g(b, ((uu0) ym2Var).a);
        uu0 uu0Var = (uu0) ym2Var;
        pf7Var.a(c, uu0Var.b);
        pf7Var.a(d, uu0Var.c);
        pf7Var.g(e, uu0Var.d);
        pf7Var.e(f, uu0Var.e);
    }
}
