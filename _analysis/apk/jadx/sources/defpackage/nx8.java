package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class nx8 {
    public static final /* synthetic */ nx8[] D;
    public static final /* synthetic */ wo3 E;

    /* JADX INFO: Fake field, exist only in values array */
    nx8 EF5;

    static {
        nx8[] nx8VarArr = {new nx8("UNSPECIFIED", 0), new nx8("MUST_USE", 1), new nx8("EXPLICITLY_IGNORABLE", 2)};
        D = nx8VarArr;
        E = new wo3(nx8VarArr);
    }

    public static nx8 valueOf(String str) {
        return (nx8) Enum.valueOf(nx8.class, str);
    }

    public static nx8[] values() {
        return (nx8[]) D.clone();
    }
}
