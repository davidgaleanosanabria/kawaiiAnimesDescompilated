package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class vfa {
    public static final vfa D;
    public static final vfa E;
    public static final vfa F;
    public static final vfa G;
    public static final /* synthetic */ vfa[] H;

    static {
        vfa vfaVar = new vfa("Start", 0);
        D = vfaVar;
        vfa vfaVar2 = new vfa("End", 1);
        E = vfaVar2;
        vfa vfaVar3 = new vfa("Inner", 2);
        F = vfaVar3;
        vfa vfaVar4 = new vfa("NotByUser", 3);
        G = vfaVar4;
        H = new vfa[]{vfaVar, vfaVar2, vfaVar3, vfaVar4};
    }

    public static vfa valueOf(String str) {
        return (vfa) Enum.valueOf(vfa.class, str);
    }

    public static vfa[] values() {
        return (vfa[]) H.clone();
    }
}
