package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 uw6[], still in use, count: 1, list:
  (r0v1 uw6[]) from 0x0030: CONSTRUCTOR (r0v1 uw6[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:49) call: wo3.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
/* JADX INFO: loaded from: classes2.dex */
public final class uw6 {
    FINAL(0),
    OPEN(1),
    ABSTRACT(2),
    SEALED(3);

    public static final /* synthetic */ wo3 J;
    public final m34 D;

    static {
        J = new wo3(uw6VarArr);
    }

    public uw6(int i) {
        super(str, i);
        s34 s34Var = v34.e;
        s34Var.getClass();
        this.D = new m34(s34Var, i);
    }

    public static uw6 valueOf(String str) {
        return (uw6) Enum.valueOf(uw6.class, str);
    }

    public static uw6[] values() {
        return (uw6[]) I.clone();
    }
}
