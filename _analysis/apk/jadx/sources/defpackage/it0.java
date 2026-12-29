package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class it0 implements of7 {
    public static final it0 a = new it0();
    public static final xy3 b = xy3.a("performance");
    public static final xy3 c = xy3.a("crashlytics");
    public static final xy3 d = xy3.a("sessionSamplingRate");

    @Override // defpackage.tm3
    public final void a(Object obj, Object obj2) {
        gq2 gq2Var = (gq2) obj;
        pf7 pf7Var = (pf7) obj2;
        pf7Var.a(b, gq2Var.a);
        pf7Var.a(c, gq2Var.b);
        pf7Var.f(d, gq2Var.c);
    }
}
