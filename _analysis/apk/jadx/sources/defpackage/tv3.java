package defpackage;

import java.util.List;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r5v5 tv3[], still in use, count: 1, list:
  (r5v5 tv3[]) from 0x0068: CONSTRUCTOR (r5v5 tv3[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:105) call: wo3.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class tv3 {
    H("en_emision", "En Emisión"),
    I("animes", "Animes"),
    /* JADX INFO: Fake field, exist only in values array */
    EF2("movies", "Películas"),
    J("latinos", "Latinos"),
    K("castellanos", "Castellano"),
    L("most_viewed", "Más Vistos"),
    M("populars", "Populares");

    public static final sj9 F;
    public static final List G;
    public static final /* synthetic */ wo3 O;
    public final String D;
    public final String E;

    static {
        tv3 tv3Var = H;
        tv3 tv3Var2 = I;
        tv3 tv3Var3 = J;
        tv3 tv3Var4 = K;
        O = new wo3(tv3VarArr);
        F = new sj9((byte) 12);
        G = vec.H(tv3Var, tv3Var2, tv3Var, tv3Var3, tv3Var4);
    }

    public tv3(String str, String str2) {
        super(str, i);
        this.D = str;
        this.E = str2;
    }

    public static tv3 valueOf(String str) {
        return (tv3) Enum.valueOf(tv3.class, str);
    }

    public static tv3[] values() {
        return (tv3[]) N.clone();
    }
}
