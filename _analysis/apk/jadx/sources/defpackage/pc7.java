package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class pc7 {
    public static final pc7 D;
    public static final pc7 E;
    public static final /* synthetic */ pc7[] F;

    static {
        pc7 pc7Var = new pc7("Min", 0);
        D = pc7Var;
        pc7 pc7Var2 = new pc7("Max", 1);
        E = pc7Var2;
        F = new pc7[]{pc7Var, pc7Var2};
    }

    public static pc7 valueOf(String str) {
        return (pc7) Enum.valueOf(pc7.class, str);
    }

    public static pc7[] values() {
        return (pc7[]) F.clone();
    }
}
