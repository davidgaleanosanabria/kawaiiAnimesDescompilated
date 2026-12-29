package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class w6b {
    public static final w6b D;
    public static final w6b E;
    public static final /* synthetic */ w6b[] F;

    static {
        w6b w6bVar = new w6b("NOT_NULL", 0);
        D = w6bVar;
        w6b w6bVar2 = new w6b("NULLABLE", 1);
        w6b w6bVar3 = new w6b("FLEXIBLE", 2);
        E = w6bVar3;
        F = new w6b[]{w6bVar, w6bVar2, w6bVar3};
    }

    public static w6b valueOf(String str) {
        return (w6b) Enum.valueOf(w6b.class, str);
    }

    public static w6b[] values() {
        return (w6b[]) F.clone();
    }
}
