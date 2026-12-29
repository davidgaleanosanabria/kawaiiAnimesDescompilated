package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class qq5 extends ug4 {
    private static final qq5 DEFAULT_INSTANCE;
    public static final int OUTPUT_PREFIX_TYPE_FIELD_NUMBER = 3;
    private static volatile dq7 PARSER = null;
    public static final int TYPE_URL_FIELD_NUMBER = 1;
    public static final int VALUE_FIELD_NUMBER = 2;
    private int outputPrefixType_;
    private String typeUrl_ = "";
    private ud1 value_ = ud1.E;

    static {
        qq5 qq5Var = new qq5();
        DEFAULT_INSTANCE = qq5Var;
        ug4.u(qq5.class, qq5Var);
    }

    public static pq5 B() {
        return (pq5) DEFAULT_INSTANCE.i();
    }

    public static qq5 x() {
        return DEFAULT_INSTANCE;
    }

    public final ud1 A() {
        return this.value_;
    }

    public final void C(ym7 ym7Var) {
        this.outputPrefixType_ = ym7Var.b();
    }

    public final void D(String str) {
        str.getClass();
        this.typeUrl_ = str;
    }

    public final void E(md1 md1Var) {
        this.value_ = md1Var;
    }

    @Override // defpackage.ug4
    public final Object j(int i) {
        dq7 ng4Var;
        switch (hb6.z(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new hl8(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\n\u0003\f", new Object[]{"typeUrl_", "value_", "outputPrefixType_"});
            case 3:
                return new qq5();
            case 4:
                return new pq5(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                dq7 dq7Var = PARSER;
                if (dq7Var != null) {
                    return dq7Var;
                }
                synchronized (qq5.class) {
                    ng4Var = PARSER;
                    if (ng4Var == null) {
                        ng4Var = new ng4();
                        PARSER = ng4Var;
                    }
                    break;
                }
                return ng4Var;
            default:
                nb9.r();
                return null;
        }
    }

    public final ym7 y() {
        ym7 ym7VarA = ym7.a(this.outputPrefixType_);
        return ym7VarA == null ? ym7.UNRECOGNIZED : ym7VarA;
    }

    public final String z() {
        return this.typeUrl_;
    }
}
