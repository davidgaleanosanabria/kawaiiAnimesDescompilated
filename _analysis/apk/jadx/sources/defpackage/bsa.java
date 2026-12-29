package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class bsa {
    public static final bsa D;
    public static final bsa E;
    public static final bsa F;
    public static final /* synthetic */ bsa[] G;

    static {
        bsa bsaVar = new bsa("Uninitialized", 0);
        D = bsaVar;
        bsa bsaVar2 = new bsa("Detached", 1);
        E = bsaVar2;
        bsa bsaVar3 = new bsa("Attached", 2);
        F = bsaVar3;
        G = new bsa[]{bsaVar, bsaVar2, bsaVar3};
    }

    public static bsa valueOf(String str) {
        return (bsa) Enum.valueOf(bsa.class, str);
    }

    public static bsa[] values() {
        return (bsa[]) G.clone();
    }
}
