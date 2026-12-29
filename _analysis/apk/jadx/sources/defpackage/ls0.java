package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ls0 implements of7 {
    public static final ls0 a = new ls0();
    public static final xy3 b = xy3.a("processName");
    public static final xy3 c = xy3.a("pid");
    public static final xy3 d = xy3.a("importance");
    public static final xy3 e = xy3.a("defaultProcess");

    @Override // defpackage.tm3
    public final void a(Object obj, Object obj2) {
        bn2 bn2Var = (bn2) obj;
        pf7 pf7Var = (pf7) obj2;
        pf7Var.a(b, ((vu0) bn2Var).a);
        vu0 vu0Var = (vu0) bn2Var;
        pf7Var.e(c, vu0Var.b);
        pf7Var.e(d, vu0Var.c);
        pf7Var.d(e, vu0Var.d);
    }
}
