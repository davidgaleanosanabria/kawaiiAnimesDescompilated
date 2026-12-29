package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 g5b[], still in use, count: 1, list:
  (r0v1 g5b[]) from 0x0070: CONSTRUCTOR (r0v1 g5b[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:113) call: wo3.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(Unknown Source)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class g5b {
    HOME((y4a) e4a.p.getValue(), vc5.z()),
    /* JADX INFO: Fake field, exist only in values array */
    SEARCH((y4a) e4a.r.getValue(), hib.y()),
    /* JADX INFO: Fake field, exist only in values array */
    GENRES((y4a) e4a.o.getValue(), q61.G()),
    /* JADX INFO: Fake field, exist only in values array */
    DIRECTORY((y4a) e4a.n.getValue(), m8b.n()),
    PROFILE((y4a) e4a.q.getValue(), is2.t());

    public static final /* synthetic */ wo3 I;
    public final y4a D;
    public final f35 E;

    static {
        I = new wo3(g5bVarArr);
    }

    public g5b(y4a y4aVar, f35 f35Var) {
        super(str, i);
        this.D = y4aVar;
        this.E = f35Var;
    }

    public static g5b valueOf(String str) {
        return (g5b) Enum.valueOf(g5b.class, str);
    }

    public static g5b[] values() {
        return (g5b[]) H.clone();
    }
}
