package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class alb {
    public static final alb D;
    public static final alb E;
    public static final /* synthetic */ alb[] F;

    static {
        alb albVar = new alb("Lsq2", 0);
        D = albVar;
        alb albVar2 = new alb("Impulse", 1);
        E = albVar2;
        F = new alb[]{albVar, albVar2};
    }

    public static alb valueOf(String str) {
        return (alb) Enum.valueOf(alb.class, str);
    }

    public static alb[] values() {
        return (alb[]) F.clone();
    }
}
