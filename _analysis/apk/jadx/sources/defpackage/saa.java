package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class saa {
    public static final saa D;
    public static final saa E;
    public static final saa F;
    public static final /* synthetic */ saa[] G;

    static {
        saa saaVar = new saa("Left", 0);
        D = saaVar;
        saa saaVar2 = new saa("Right", 1);
        E = saaVar2;
        saa saaVar3 = new saa("None", 2);
        F = saaVar3;
        G = new saa[]{saaVar, saaVar2, saaVar3};
    }

    public static saa valueOf(String str) {
        return (saa) Enum.valueOf(saa.class, str);
    }

    public static saa[] values() {
        return (saa[]) G.clone();
    }
}
