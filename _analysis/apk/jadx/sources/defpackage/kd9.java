package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class kd9 {
    public static final kd9 D;
    public static final kd9 E;
    public static final kd9 F;
    public static final /* synthetic */ kd9[] G;

    static {
        kd9 kd9Var = new kd9("Left", 0);
        D = kd9Var;
        kd9 kd9Var2 = new kd9("Middle", 1);
        E = kd9Var2;
        kd9 kd9Var3 = new kd9("Right", 2);
        F = kd9Var3;
        G = new kd9[]{kd9Var, kd9Var2, kd9Var3};
    }

    public static kd9 valueOf(String str) {
        return (kd9) Enum.valueOf(kd9.class, str);
    }

    public static kd9[] values() {
        return (kd9[]) G.clone();
    }
}
