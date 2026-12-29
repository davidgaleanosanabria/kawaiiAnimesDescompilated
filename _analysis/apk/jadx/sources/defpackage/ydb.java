package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ydb {
    public static final ydb D;
    public static final ydb E;
    public static final ydb F;
    public static final ydb G;
    public static final /* synthetic */ ydb[] H;

    static {
        ydb ydbVar = new ydb("ANDROID", 0);
        D = ydbVar;
        ydb ydbVar2 = new ydb("WINDOWS", 1);
        E = ydbVar2;
        ydb ydbVar3 = new ydb("MACOS", 2);
        F = ydbVar3;
        ydb ydbVar4 = new ydb("LINUX", 3);
        G = ydbVar4;
        H = new ydb[]{ydbVar, ydbVar2, ydbVar3, ydbVar4, new ydb("IOS", 4)};
    }

    public static ydb valueOf(String str) {
        return (ydb) Enum.valueOf(ydb.class, str);
    }

    public static ydb[] values() {
        return (ydb[]) H.clone();
    }
}
