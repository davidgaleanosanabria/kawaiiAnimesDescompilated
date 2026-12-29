package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class hs0 implements of7 {
    public static final hs0 a = new hs0();
    public static final xy3 b = xy3.a("type");
    public static final xy3 c = xy3.a("reason");
    public static final xy3 d = xy3.a("frames");
    public static final xy3 e = xy3.a("causedBy");
    public static final xy3 f = xy3.a("overflowCount");

    @Override // defpackage.tm3
    public final void a(Object obj, Object obj2) {
        wm2 wm2Var = (wm2) obj;
        pf7 pf7Var = (pf7) obj2;
        pf7Var.a(b, ((qu0) wm2Var).a);
        qu0 qu0Var = (qu0) wm2Var;
        pf7Var.a(c, qu0Var.b);
        pf7Var.a(d, qu0Var.c);
        pf7Var.a(e, qu0Var.d);
        pf7Var.e(f, qu0Var.e);
    }
}
