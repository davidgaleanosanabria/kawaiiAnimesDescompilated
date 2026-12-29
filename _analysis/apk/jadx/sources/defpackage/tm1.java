package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class tm1 {
    public static final tm1 D;
    public static final tm1 E;
    public static final tm1 F;
    public static final tm1 G;
    public static final tm1 H;
    public static final tm1 I;
    public static final tm1 J;
    public static final tm1 K;
    public static final tm1 L;
    public static final tm1 M;
    public static final tm1 N;
    public static final /* synthetic */ tm1[] O;

    static {
        tm1 tm1Var = new tm1("IDLE", 0);
        D = tm1Var;
        tm1 tm1Var2 = new tm1("PREPARING", 1);
        E = tm1Var2;
        tm1 tm1Var3 = new tm1("CONNECTING", 2);
        F = tm1Var3;
        tm1 tm1Var4 = new tm1("LOADING", 3);
        G = tm1Var4;
        tm1 tm1Var5 = new tm1("PLAYING", 4);
        H = tm1Var5;
        tm1 tm1Var6 = new tm1("PAUSED", 5);
        I = tm1Var6;
        tm1 tm1Var7 = new tm1("BUFFERING", 6);
        J = tm1Var7;
        tm1 tm1Var8 = new tm1("RECONNECTING", 7);
        K = tm1Var8;
        tm1 tm1Var9 = new tm1("FINISHED", 8);
        L = tm1Var9;
        tm1 tm1Var10 = new tm1("STOPPED", 9);
        M = tm1Var10;
        tm1 tm1Var11 = new tm1("FAILED", 10);
        N = tm1Var11;
        O = new tm1[]{tm1Var, tm1Var2, tm1Var3, tm1Var4, tm1Var5, tm1Var6, tm1Var7, tm1Var8, tm1Var9, tm1Var10, tm1Var11};
    }

    public static tm1 valueOf(String str) {
        return (tm1) Enum.valueOf(tm1.class, str);
    }

    public static tm1[] values() {
        return (tm1[]) O.clone();
    }

    public final boolean a() {
        return oj0.I0(new tm1[]{H, I, J}).contains(this);
    }

    public final boolean b() {
        return !oj0.I0(new tm1[]{D, M, N}).contains(this);
    }
}
