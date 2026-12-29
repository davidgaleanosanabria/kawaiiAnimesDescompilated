package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class vu4 {
    public static final py4 D;
    public static final tu4 E;
    public static final du4 F;
    public static final cu4 G;
    public static final ku4 H;
    public static final lu4 I;
    public static final bu4 J;
    public static final fu4 K;
    public static final uu4 L;
    public static final pu4 M;
    public static final ru4 N;
    public static final gu4 O;
    public static final iu4 P;
    public static final qu4 Q;
    public static final mu4 R;
    public static final hu4 S;
    public static final nu4 T;
    public static final ou4 U;
    public static final su4 V;
    public static final zt4 W;
    public static final ju4 X;
    public static final au4 Y;
    public static final xt4 Z;
    public static final yt4 a0;
    public static final eu4 b0;
    public static final /* synthetic */ vu4[] c0;

    static {
        tu4 tu4Var = new tu4();
        E = tu4Var;
        du4 du4Var = new du4();
        F = du4Var;
        cu4 cu4Var = new cu4();
        G = cu4Var;
        ku4 ku4Var = new ku4();
        H = ku4Var;
        lu4 lu4Var = new lu4();
        I = lu4Var;
        bu4 bu4Var = new bu4();
        J = bu4Var;
        fu4 fu4Var = new fu4();
        K = fu4Var;
        uu4 uu4Var = new uu4();
        L = uu4Var;
        pu4 pu4Var = new pu4();
        M = pu4Var;
        ru4 ru4Var = new ru4();
        N = ru4Var;
        gu4 gu4Var = new gu4();
        O = gu4Var;
        iu4 iu4Var = new iu4();
        P = iu4Var;
        qu4 qu4Var = new qu4();
        Q = qu4Var;
        mu4 mu4Var = new mu4();
        R = mu4Var;
        hu4 hu4Var = new hu4();
        S = hu4Var;
        nu4 nu4Var = new nu4();
        T = nu4Var;
        ou4 ou4Var = new ou4();
        U = ou4Var;
        su4 su4Var = new su4();
        V = su4Var;
        zt4 zt4Var = new zt4();
        W = zt4Var;
        ju4 ju4Var = new ju4();
        X = ju4Var;
        au4 au4Var = new au4();
        Y = au4Var;
        xt4 xt4Var = new xt4();
        Z = xt4Var;
        yt4 yt4Var = new yt4();
        a0 = yt4Var;
        eu4 eu4Var = new eu4();
        b0 = eu4Var;
        c0 = new vu4[]{tu4Var, du4Var, cu4Var, ku4Var, lu4Var, bu4Var, fu4Var, uu4Var, pu4Var, ru4Var, gu4Var, iu4Var, qu4Var, mu4Var, hu4Var, nu4Var, ou4Var, su4Var, zt4Var, ju4Var, au4Var, xt4Var, yt4Var, eu4Var};
        D = new py4((byte) 13);
    }

    public static vu4 valueOf(String str) {
        return (vu4) Enum.valueOf(vu4.class, str);
    }

    public static vu4[] values() {
        return (vu4[]) c0.clone();
    }

    public boolean a(qz1 qz1Var, wt4 wt4Var) {
        if (qz1Var.d()) {
            wt4Var.z((voa) qz1Var);
            return true;
        }
        if (qz1Var.e() || (qz1Var.h() && ((zoa) qz1Var).v0().equals("html"))) {
            return K.a(qz1Var, wt4Var);
        }
        D.getClass();
        if (py4.D(qz1Var)) {
            wt4Var.y((uoa) qz1Var, wt4Var.p());
            return true;
        }
        if (qz1Var.f()) {
            return true;
        }
        wt4Var.k(this);
        wt4Var.Q();
        return wt4Var.K(qz1Var);
    }
}
