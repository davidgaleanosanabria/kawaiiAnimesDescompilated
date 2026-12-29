package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class hpa {
    public static final hpa D;
    public static final hpa E;
    public static final hpa F;
    public static final /* synthetic */ hpa[] G;

    static {
        hpa hpaVar = new hpa("OVERRIDE", 0);
        D = hpaVar;
        hpa hpaVar2 = new hpa("BASE", 1);
        E = hpaVar2;
        hpa hpaVar3 = new hpa("DEFAULT", 2);
        F = hpaVar3;
        G = new hpa[]{hpaVar, hpaVar2, hpaVar3};
    }

    public static hpa valueOf(String str) {
        return (hpa) Enum.valueOf(hpa.class, str);
    }

    public static hpa[] values() {
        return (hpa[]) G.clone();
    }
}
