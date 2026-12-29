package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 e90[], still in use, count: 1, list:
  (r0v1 e90[]) from 0x0024: CONSTRUCTOR (r0v1 e90[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:37) call: wo3.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class e90 {
    FINISHED(0),
    AIRING(1),
    /* JADX INFO: Fake field, exist only in values array */
    PAUSED(2);

    public static final beb E = new beb(9);
    public static final /* synthetic */ wo3 I;
    public final byte D;

    static {
        I = new wo3(new e90[]{r0, r1, new e90(2)});
    }

    /* JADX WARN: Multi-variable type inference failed */
    public e90(int i) {
        super(str, i);
        this.D = i;
    }

    public static e90 valueOf(String str) {
        return (e90) Enum.valueOf(e90.class, str);
    }

    public static e90[] values() {
        return (e90[]) H.clone();
    }
}
