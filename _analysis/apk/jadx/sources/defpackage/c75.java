package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class c75 extends vg4 {
    public static final int AD_FORMAT_FIELD_NUMBER = 1;
    private static final c75 DEFAULT_INSTANCE;
    private static volatile eq7 PARSER;
    private int adFormat_;

    static {
        c75 c75Var = new c75();
        DEFAULT_INSTANCE = c75Var;
        vg4.u(c75.class, c75Var);
    }

    public static c75 x() {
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
                return new il8(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\f", new Object[]{"adFormat_"});
            case 3:
                return new c75();
            case 4:
                return new d8(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                eq7 eq7Var = PARSER;
                if (eq7Var != null) {
                    return eq7Var;
                }
                synchronized (c75.class) {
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
}
