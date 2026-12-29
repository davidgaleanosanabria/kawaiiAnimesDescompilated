package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class p34 extends vg4 {
    public static final int CONSTRAINED_VALUES_FIELD_NUMBER = 8;
    private static final p34 DEFAULT_INSTANCE;
    private static volatile eq7 PARSER;
    private qb5 constrainedValues_ = xh8.G;

    static {
        p34 p34Var = new p34();
        DEFAULT_INSTANCE = p34Var;
        vg4.u(p34.class, p34Var);
    }

    public static p34 y() {
        return DEFAULT_INSTANCE;
    }

    @Override // defpackage.vg4
    public final Object i(int i) {
        eq7 og4Var;
        switch (hb6.z(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new il8(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\b\b\u0001\u0000\u0001\u0000\b\u001b", new Object[]{"constrainedValues_", o34.class});
            case 3:
                return new p34();
            case 4:
                return new d8(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                eq7 eq7Var = PARSER;
                if (eq7Var != null) {
                    return eq7Var;
                }
                synchronized (p34.class) {
                    og4Var = PARSER;
                    if (og4Var == null) {
                        og4Var = new og4();
                        PARSER = og4Var;
                    }
                    break;
                }
                return og4Var;
            default:
                nb9.r();
                return null;
        }
    }

    public final qb5 x() {
        return this.constrainedValues_;
    }
}
