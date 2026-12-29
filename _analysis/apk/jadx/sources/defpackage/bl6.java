package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class bl6 {
    public static final zk6 D;
    public static final al6 E;
    public static final /* synthetic */ bl6[] F;

    static {
        zk6 zk6Var = new zk6();
        D = zk6Var;
        al6 al6Var = new al6();
        E = al6Var;
        F = new bl6[]{zk6Var, al6Var};
    }

    public static bl6 valueOf(String str) {
        return (bl6) Enum.valueOf(bl6.class, str);
    }

    public static bl6[] values() {
        return (bl6[]) F.clone();
    }

    public fm5 a() {
        return fr3.I;
    }
}
