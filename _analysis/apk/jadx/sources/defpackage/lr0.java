package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class lr0 implements of7 {
    public static final lr0 a = new lr0();
    public static final xy3 b = xy3.a("eventTimeMs");
    public static final xy3 c = xy3.a("eventCode");
    public static final xy3 d = xy3.a("complianceData");
    public static final xy3 e = xy3.a("eventUptimeMs");
    public static final xy3 f = xy3.a("sourceExtension");
    public static final xy3 g = xy3.a("sourceExtensionJsonProto3");
    public static final xy3 h = xy3.a("timezoneOffsetSeconds");
    public static final xy3 i = xy3.a("networkConnectionInfo");
    public static final xy3 j = xy3.a("experimentIds");

    @Override // defpackage.tm3
    public final void a(Object obj, Object obj2) {
        if6 if6Var = (if6) obj;
        pf7 pf7Var = (pf7) obj2;
        pf7Var.g(b, ((tv0) if6Var).a);
        tv0 tv0Var = (tv0) if6Var;
        pf7Var.a(c, tv0Var.b);
        pf7Var.a(d, tv0Var.c);
        pf7Var.g(e, tv0Var.d);
        pf7Var.a(f, tv0Var.e);
        pf7Var.a(g, tv0Var.f);
        pf7Var.g(h, tv0Var.g);
        pf7Var.a(i, tv0Var.h);
        pf7Var.a(j, tv0Var.i);
    }
}
