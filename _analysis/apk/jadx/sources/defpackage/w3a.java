package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class w3a {
    public static final w3a D;
    public static final w3a E;
    public static final w3a F;
    public static final w3a G;
    public static final w3a H;
    public static final /* synthetic */ w3a[] I;

    static {
        w3a w3aVar = new w3a("EMBED", 0);
        D = w3aVar;
        w3a w3aVar2 = new w3a("API", 1);
        E = w3aVar2;
        w3a w3aVar3 = new w3a("MASTER_PLAYLIST", 2);
        w3a w3aVar4 = new w3a("QUALITY_PLAYLIST", 3);
        F = w3aVar4;
        w3a w3aVar5 = new w3a("SEGMENT", 4);
        G = w3aVar5;
        w3a w3aVar6 = new w3a("ENCRYPTION_KEY", 5);
        H = w3aVar6;
        I = new w3a[]{w3aVar, w3aVar2, w3aVar3, w3aVar4, w3aVar5, w3aVar6};
    }

    public static w3a valueOf(String str) {
        return (w3a) Enum.valueOf(w3a.class, str);
    }

    public static w3a[] values() {
        return (w3a[]) I.clone();
    }
}
