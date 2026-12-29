package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 yd3[], still in use, count: 1, list:
  (r0v1 yd3[]) from 0x0046: CONSTRUCTOR (r0v1 yd3[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:71) call: wo3.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class yd3 {
    E("Todas"),
    /* JADX INFO: Fake field, exist only in values array */
    EF19("Descargando"),
    /* JADX INFO: Fake field, exist only in values array */
    EF29("En cola"),
    /* JADX INFO: Fake field, exist only in values array */
    EF39("Pausadas"),
    /* JADX INFO: Fake field, exist only in values array */
    EF49("Completadas"),
    /* JADX INFO: Fake field, exist only in values array */
    EF59("Fallidas");

    public static final /* synthetic */ wo3 G;
    public final String D;

    static {
        G = new wo3(yd3VarArr);
    }

    public yd3(String str) {
        super(str, i);
        this.D = str;
    }

    public static yd3 valueOf(String str) {
        return (yd3) Enum.valueOf(yd3.class, str);
    }

    public static yd3[] values() {
        return (yd3[]) F.clone();
    }
}
