package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class w2a {
    public static final w2a D;
    public static final w2a E;
    public static final w2a F;
    public static final /* synthetic */ w2a[] G;

    static {
        w2a w2aVar = new w2a("PRIVATE", 0);
        D = w2aVar;
        w2a w2aVar2 = new w2a("PUBLIC", 1);
        E = w2aVar2;
        w2a w2aVar3 = new w2a("MEMORY", 2);
        F = w2aVar3;
        G = new w2a[]{w2aVar, w2aVar2, w2aVar3};
    }

    public static w2a valueOf(String str) {
        return (w2a) Enum.valueOf(w2a.class, str);
    }

    public static w2a[] values() {
        return (w2a[]) G.clone();
    }
}
