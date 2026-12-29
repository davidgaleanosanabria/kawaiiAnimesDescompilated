package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 db8[], still in use, count: 1, list:
  (r0v1 db8[]) from 0x0038: CONSTRUCTOR (r0v1 db8[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:57) call: wo3.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class db8 {
    E("Favoritos"),
    F("Viendo"),
    G("Terminados"),
    H("Ver Después");

    public static final /* synthetic */ wo3 J;
    public final String D;

    static {
        J = new wo3(db8VarArr);
    }

    public db8(String str) {
        super(str, i);
        this.D = str;
    }

    public static db8 valueOf(String str) {
        return (db8) Enum.valueOf(db8.class, str);
    }

    public static db8[] values() {
        return (db8[]) I.clone();
    }
}
