package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class w0a {
    public static final w0a D;
    public static final w0a E;
    public static final w0a F;
    public static final /* synthetic */ w0a[] G;

    static {
        w0a w0aVar = new w0a("BEGINNING", 0);
        D = w0aVar;
        w0a w0aVar2 = new w0a("MIDDLE", 1);
        E = w0aVar2;
        w0a w0aVar3 = new w0a("AFTER_DOT", 2);
        F = w0aVar3;
        G = new w0a[]{w0aVar, w0aVar2, w0aVar3};
    }

    public static w0a valueOf(String str) {
        return (w0a) Enum.valueOf(w0a.class, str);
    }

    public static w0a[] values() {
        return (w0a[]) G.clone();
    }
}
