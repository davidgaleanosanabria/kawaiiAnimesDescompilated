package defpackage;

import java.util.ArrayList;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 ic9[], still in use, count: 1, list:
  (r0v1 ic9[]) from 0x0033: CONSTRUCTOR (r1v2 wo3) = (r0v1 ic9[]) A[MD:(java.lang.Enum[]):void (m)] (LINE:52) call: wo3.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class ic9 {
    READ(1),
    WRITE(4),
    ACCEPT(16),
    /* JADX INFO: Fake field, exist only in values array */
    CONNECT(8);

    public static final py4 E;
    public static final ic9[] F;
    public static final int[] G;
    public static final /* synthetic */ wo3 L;
    public final byte D;

    static {
        wo3 wo3Var = new wo3(ic9VarArr);
        L = wo3Var;
        E = new py4((byte) 16);
        F = (ic9[]) y28.I(wo3Var, new ic9[0]);
        ArrayList arrayList = new ArrayList(f02.a0(wo3Var, 10));
        x1 x1Var = new x1(wo3Var, (byte) 0);
        while (x1Var.hasNext()) {
            arrayList.add(Integer.valueOf(((ic9) x1Var.next()).D));
        }
        G = e02.Z0(arrayList);
        L.e();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ic9(int i) {
        super(str, i);
        this.D = i;
    }

    public static ic9 valueOf(String str) {
        return (ic9) Enum.valueOf(ic9.class, str);
    }

    public static ic9[] values() {
        return (ic9[]) K.clone();
    }
}
