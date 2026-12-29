package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class dp3 {
    public static final dp3 D;
    public static final dp3 E;
    public static final /* synthetic */ dp3[] F;
    public static final /* synthetic */ wo3 G;

    static {
        dp3 dp3Var = new dp3("EVERY_EPISODE", 0);
        D = dp3Var;
        dp3 dp3Var2 = new dp3("EVERY_TWO_EPISODES", 1);
        E = dp3Var2;
        dp3[] dp3VarArr = {dp3Var, dp3Var2};
        F = dp3VarArr;
        G = new wo3(dp3VarArr);
    }

    public static dp3 valueOf(String str) {
        return (dp3) Enum.valueOf(dp3.class, str);
    }

    public static dp3[] values() {
        return (dp3[]) F.clone();
    }
}
