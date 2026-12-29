package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 p70[], still in use, count: 1, list:
  (r0v1 p70[]) from 0x0049: CONSTRUCTOR (r0v1 p70[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:74) call: wo3.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class p70 {
    J("0", "Subtitulado", "🇯🇵", "SUB", -62602949385256960L),
    /* JADX INFO: Fake field, exist only in values array */
    EF41("1", "Latino", "🇲🇽", "LAT", -50472737675673600L),
    /* JADX INFO: Fake field, exist only in values array */
    EF62("2", "Castellano", "🇪🇸", "CAST", -114349209288704L);

    public static final mdb I = new mdb(9);
    public static final /* synthetic */ wo3 L;
    public final String D;
    public final String E;
    public final String F;
    public final String G;
    public final long H;

    static {
        L = new wo3(new p70[]{r0, new p70("1", "Latino", "🇲🇽", "LAT", -50472737675673600L), new p70("2", "Castellano", "🇪🇸", "CAST", -114349209288704L)});
    }

    public p70(String str, String str2, String str3, String str4, long j) {
        super(str, i);
        this.D = str;
        this.E = str2;
        this.F = str3;
        this.G = str4;
        this.H = j;
    }

    public static p70 valueOf(String str) {
        return (p70) Enum.valueOf(p70.class, str);
    }

    public static p70[] values() {
        return (p70[]) K.clone();
    }
}
