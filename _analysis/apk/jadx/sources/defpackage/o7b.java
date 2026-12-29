package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class o7b {
    public static final o7b D;
    public static final o7b E;
    public static final /* synthetic */ o7b[] F;

    static {
        o7b o7bVar = new o7b("SUPERTYPE", 0);
        D = o7bVar;
        o7b o7bVar2 = new o7b("COMMON", 1);
        E = o7bVar2;
        F = new o7b[]{o7bVar, o7bVar2};
    }

    public static o7b valueOf(String str) {
        return (o7b) Enum.valueOf(o7b.class, str);
    }

    public static o7b[] values() {
        return (o7b[]) F.clone();
    }
}
