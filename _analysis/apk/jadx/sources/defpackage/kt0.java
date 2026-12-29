package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class kt0 implements of7 {
    public static final kt0 a = new kt0();
    public static final xy3 b = xy3.a("eventType");
    public static final xy3 c = xy3.a("sessionData");
    public static final xy3 d = xy3.a("applicationInfo");

    @Override // defpackage.tm3
    public final void a(Object obj, Object obj2) {
        ci9 ci9Var = (ci9) obj;
        pf7 pf7Var = (pf7) obj2;
        ci9Var.getClass();
        pf7Var.a(b, gt3.SESSION_START);
        pf7Var.a(c, ci9Var.a);
        pf7Var.a(d, ci9Var.b);
    }
}
