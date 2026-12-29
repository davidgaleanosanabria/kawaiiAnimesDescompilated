package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ms0 implements of7 {
    public static final ms0 a = new ms0();
    public static final xy3 b = xy3.a("batteryLevel");
    public static final xy3 c = xy3.a("batteryVelocity");
    public static final xy3 d = xy3.a("proximityOn");
    public static final xy3 e = xy3.a("orientation");
    public static final xy3 f = xy3.a("ramUsed");
    public static final xy3 g = xy3.a("diskUsed");

    @Override // defpackage.tm3
    public final void a(Object obj, Object obj2) {
        dn2 dn2Var = (dn2) obj;
        pf7 pf7Var = (pf7) obj2;
        pf7Var.a(b, ((xu0) dn2Var).a);
        xu0 xu0Var = (xu0) dn2Var;
        pf7Var.e(c, xu0Var.b);
        pf7Var.d(d, xu0Var.c);
        pf7Var.e(e, xu0Var.d);
        pf7Var.g(f, xu0Var.e);
        pf7Var.g(g, xu0Var.f);
    }
}
