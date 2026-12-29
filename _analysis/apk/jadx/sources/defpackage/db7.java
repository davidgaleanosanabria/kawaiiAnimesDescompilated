package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class db7 {
    public static final db7 D;
    public static final db7 E;
    public static final db7 F;
    public static final db7 G;
    public static final db7 H;
    public static final /* synthetic */ db7[] I;

    static {
        db7 db7Var = new db7("WIFI", 0);
        D = db7Var;
        db7 db7Var2 = new db7("ETHERNET", 1);
        E = db7Var2;
        db7 db7Var3 = new db7("CELLULAR", 2);
        F = db7Var3;
        db7 db7Var4 = new db7("OTHER", 3);
        G = db7Var4;
        db7 db7Var5 = new db7("NONE", 4);
        H = db7Var5;
        I = new db7[]{db7Var, db7Var2, db7Var3, db7Var4, db7Var5};
    }

    public static db7 valueOf(String str) {
        return (db7) Enum.valueOf(db7.class, str);
    }

    public static db7[] values() {
        return (db7[]) I.clone();
    }
}
