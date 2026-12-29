package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class jt0 implements of7 {
    public static final jt0 a = new jt0();
    public static final xy3 b = xy3.a("processName");
    public static final xy3 c = xy3.a("pid");
    public static final xy3 d = xy3.a("importance");
    public static final xy3 e = xy3.a("defaultProcess");

    @Override // defpackage.tm3
    public final void a(Object obj, Object obj2) {
        r98 r98Var = (r98) obj;
        pf7 pf7Var = (pf7) obj2;
        pf7Var.a(b, r98Var.a);
        pf7Var.e(c, r98Var.b);
        pf7Var.e(d, r98Var.c);
        pf7Var.d(e, r98Var.d);
    }
}
