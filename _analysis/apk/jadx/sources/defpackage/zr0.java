package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class zr0 implements of7 {
    public static final zr0 a = new zr0();
    public static final xy3 b = xy3.a("trigger");
    public static final xy3 c = xy3.a("isHeapDumpCollectionEnabled");
    public static final xy3 d = xy3.a("wasHeapDumpGenerated");

    @Override // defpackage.tm3
    public final void a(Object obj, Object obj2) {
        qm2 qm2Var = (qm2) obj;
        pf7 pf7Var = (pf7) obj2;
        pf7Var.e(b, ((du0) qm2Var).a);
        du0 du0Var = (du0) qm2Var;
        pf7Var.d(c, du0Var.b);
        pf7Var.d(d, du0Var.c);
    }
}
