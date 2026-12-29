package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class gja {
    public static final gja D;
    public static final gja E;
    public static final gja F;
    public static final /* synthetic */ gja[] G;

    static {
        gja gjaVar = new gja("None", 0);
        D = gjaVar;
        gja gjaVar2 = new gja("Touch", 1);
        E = gjaVar2;
        gja gjaVar3 = new gja("Mouse", 2);
        F = gjaVar3;
        G = new gja[]{gjaVar, gjaVar2, gjaVar3};
    }

    public static gja valueOf(String str) {
        return (gja) Enum.valueOf(gja.class, str);
    }

    public static gja[] values() {
        return (gja[]) G.clone();
    }
}
