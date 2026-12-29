package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class yc9 {
    public static final yc9 D;
    public static final /* synthetic */ yc9[] E;

    static {
        yc9 yc9Var = new yc9("EditableText", 0);
        D = yc9Var;
        E = new yc9[]{yc9Var, new yc9("StaticText", 1)};
    }

    public static yc9 valueOf(String str) {
        return (yc9) Enum.valueOf(yc9.class, str);
    }

    public static yc9[] values() {
        return (yc9[]) E.clone();
    }
}
