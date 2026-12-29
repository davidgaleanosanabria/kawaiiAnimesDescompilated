package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class vf6 {
    public static final /* synthetic */ vf6[] D = {new vf6("Verbose", 0), new vf6("Debug", 1), new vf6("Info", 2), new vf6("Warn", 3), new vf6("Error", 4)};

    /* JADX INFO: Fake field, exist only in values array */
    vf6 EF5;

    public static vf6 valueOf(String str) {
        return (vf6) Enum.valueOf(vf6.class, str);
    }

    public static vf6[] values() {
        return (vf6[]) D.clone();
    }
}
