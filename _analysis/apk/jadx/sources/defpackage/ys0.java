package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ys0 implements of7 {
    public static final ys0 a = new ys0();
    public static final xy3 b = new xy3("projectNumber", hb6.o(hb6.n(th8.class, new rl0(1))));
    public static final xy3 c = new xy3("messageId", hb6.o(hb6.n(th8.class, new rl0(2))));
    public static final xy3 d = new xy3("instanceId", hb6.o(hb6.n(th8.class, new rl0(3))));
    public static final xy3 e = new xy3("messageType", hb6.o(hb6.n(th8.class, new rl0(4))));
    public static final xy3 f = new xy3("sdkPlatform", hb6.o(hb6.n(th8.class, new rl0(5))));
    public static final xy3 g = new xy3("packageName", hb6.o(hb6.n(th8.class, new rl0(6))));
    public static final xy3 h = new xy3("collapseKey", hb6.o(hb6.n(th8.class, new rl0(7))));
    public static final xy3 i = new xy3("priority", hb6.o(hb6.n(th8.class, new rl0(8))));
    public static final xy3 j = new xy3("ttl", hb6.o(hb6.n(th8.class, new rl0(9))));
    public static final xy3 k = new xy3("topic", hb6.o(hb6.n(th8.class, new rl0(10))));
    public static final xy3 l = new xy3("bulkId", hb6.o(hb6.n(th8.class, new rl0(11))));
    public static final xy3 m = new xy3("event", hb6.o(hb6.n(th8.class, new rl0(12))));
    public static final xy3 n = new xy3("analyticsLabel", hb6.o(hb6.n(th8.class, new rl0(13))));
    public static final xy3 o = new xy3("campaignId", hb6.o(hb6.n(th8.class, new rl0(14))));
    public static final xy3 p = new xy3("composerLabel", hb6.o(hb6.n(th8.class, new rl0(15))));

    @Override // defpackage.tm3
    public final void a(Object obj, Object obj2) {
        xu6 xu6Var = (xu6) obj;
        pf7 pf7Var = (pf7) obj2;
        pf7Var.g(b, xu6Var.a);
        pf7Var.a(c, xu6Var.b);
        pf7Var.a(d, xu6Var.c);
        pf7Var.a(e, xu6Var.d);
        pf7Var.a(f, wu6.ANDROID);
        pf7Var.a(g, xu6Var.e);
        pf7Var.a(h, xu6Var.f);
        pf7Var.e(i, xu6Var.g);
        pf7Var.e(j, xu6Var.h);
        pf7Var.a(k, xu6Var.i);
        pf7Var.g(l, 0L);
        pf7Var.a(m, uu6.MESSAGE_DELIVERED);
        pf7Var.a(n, xu6Var.j);
        pf7Var.g(o, 0L);
        pf7Var.a(p, xu6Var.k);
    }
}
