package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class sr0 implements of7 {
    public static final sr0 a = new sr0();
    public static final xy3 b = xy3.a("arch");
    public static final xy3 c = xy3.a("libraryName");
    public static final xy3 d = xy3.a("buildId");

    @Override // defpackage.tm3
    public final void a(Object obj, Object obj2) {
        lm2 lm2Var = (lm2) obj;
        pf7 pf7Var = (pf7) obj2;
        pf7Var.a(b, ((xt0) lm2Var).a);
        xt0 xt0Var = (xt0) lm2Var;
        pf7Var.a(c, xt0Var.b);
        pf7Var.a(d, xt0Var.c);
    }
}
