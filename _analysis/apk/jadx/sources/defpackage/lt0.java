package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class lt0 implements of7 {
    public static final lt0 a = new lt0();
    public static final xy3 b = xy3.a("sessionId");
    public static final xy3 c = xy3.a("firstSessionId");
    public static final xy3 d = xy3.a("sessionIndex");
    public static final xy3 e = xy3.a("eventTimestampUs");
    public static final xy3 f = xy3.a("dataCollectionStatus");
    public static final xy3 g = xy3.a("firebaseInstallationId");
    public static final xy3 h = xy3.a("firebaseAuthenticationToken");

    @Override // defpackage.tm3
    public final void a(Object obj, Object obj2) {
        ji9 ji9Var = (ji9) obj;
        pf7 pf7Var = (pf7) obj2;
        pf7Var.a(b, ji9Var.a);
        pf7Var.a(c, ji9Var.b);
        pf7Var.e(d, ji9Var.c);
        pf7Var.g(e, ji9Var.d);
        pf7Var.a(f, ji9Var.e);
        pf7Var.a(g, ji9Var.f);
        pf7Var.a(h, ji9Var.g);
    }
}
