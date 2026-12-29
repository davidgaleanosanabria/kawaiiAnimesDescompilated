package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class dt0 implements of7 {
    public static final dt0 a = new dt0();
    public static final xy3 b = new xy3("startMs", hb6.o(hb6.n(th8.class, new rl0(1))));
    public static final xy3 c = new xy3("endMs", hb6.o(hb6.n(th8.class, new rl0(2))));

    @Override // defpackage.tm3
    public final void a(Object obj, Object obj2) {
        lna lnaVar = (lna) obj;
        pf7 pf7Var = (pf7) obj2;
        pf7Var.g(b, lnaVar.a);
        pf7Var.g(c, lnaVar.b);
    }
}
