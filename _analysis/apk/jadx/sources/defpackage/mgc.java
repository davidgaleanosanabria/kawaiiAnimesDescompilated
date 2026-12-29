package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class mgc {
    public static final mgc D;
    public static final mgc E;
    public static final /* synthetic */ mgc[] F;

    static {
        mgc mgcVar = new mgc("CONSENT", 0);
        D = mgcVar;
        mgc mgcVar2 = new mgc("LEGITIMATE_INTEREST", 1);
        mgc mgcVar3 = new mgc("FLEXIBLE_CONSENT", 2);
        mgc mgcVar4 = new mgc("FLEXIBLE_LEGITIMATE_INTEREST", 3);
        E = mgcVar4;
        F = new mgc[]{mgcVar, mgcVar2, mgcVar3, mgcVar4};
    }

    public static mgc[] values() {
        return (mgc[]) F.clone();
    }
}
