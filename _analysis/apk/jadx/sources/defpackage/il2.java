package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class il2 {
    public static final il2 D;
    public static final il2 E;
    public static final il2 F;
    public static final /* synthetic */ il2[] G;

    static {
        il2 il2Var = new il2("COROUTINE_SUSPENDED", 0);
        D = il2Var;
        il2 il2Var2 = new il2("UNDECIDED", 1);
        E = il2Var2;
        il2 il2Var3 = new il2("RESUMED", 2);
        F = il2Var3;
        G = new il2[]{il2Var, il2Var2, il2Var3};
    }

    public static il2 valueOf(String str) {
        return (il2) Enum.valueOf(il2.class, str);
    }

    public static il2[] values() {
        return (il2[]) G.clone();
    }
}
