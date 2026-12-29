package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ct0 implements of7 {
    public static final ct0 a = new ct0();
    public static final xy3 b = new xy3("currentCacheSizeBytes", hb6.o(hb6.n(th8.class, new rl0(1))));
    public static final xy3 c = new xy3("maxCacheSizeBytes", hb6.o(hb6.n(th8.class, new rl0(2))));

    @Override // defpackage.tm3
    public final void a(Object obj, Object obj2) {
        y2a y2aVar = (y2a) obj;
        pf7 pf7Var = (pf7) obj2;
        pf7Var.g(b, y2aVar.a);
        pf7Var.g(c, y2aVar.b);
    }
}
