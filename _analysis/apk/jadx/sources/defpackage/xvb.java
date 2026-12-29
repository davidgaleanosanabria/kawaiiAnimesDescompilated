package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'EF2' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public class xvb {
    public static final lvb F;
    public static final ovb G;
    public static final rvb H;
    public static final uvb I;
    public static final xvb J;
    public static final /* synthetic */ xvb[] K;
    public final awb D;
    public final byte E;

    /* JADX INFO: Fake field, exist only in values array */
    xvb EF0;

    /* JADX INFO: Fake field, exist only in values array */
    xvb EF1;

    /* JADX INFO: Fake field, exist only in values array */
    xvb EF2;

    static {
        xvb xvbVar = new xvb("DOUBLE", 0, awb.G, 1);
        xvb xvbVar2 = new xvb("FLOAT", 1, awb.F, 5);
        awb awbVar = awb.E;
        xvb xvbVar3 = new xvb("INT64", 2, awbVar, 0);
        xvb xvbVar4 = new xvb("UINT64", 3, awbVar, 0);
        awb awbVar2 = awb.D;
        xvb xvbVar5 = new xvb("INT32", 4, awbVar2, 0);
        xvb xvbVar6 = new xvb("FIXED64", 5, awbVar, 1);
        xvb xvbVar7 = new xvb("FIXED32", 6, awbVar2, 5);
        xvb xvbVar8 = new xvb("BOOL", 7, awb.H, 0);
        lvb lvbVar = new lvb("STRING", 8, awb.I, 2);
        F = lvbVar;
        awb awbVar3 = awb.L;
        ovb ovbVar = new ovb("GROUP", 9, awbVar3, 3);
        G = ovbVar;
        rvb rvbVar = new rvb("MESSAGE", 10, awbVar3, 2);
        H = rvbVar;
        uvb uvbVar = new uvb("BYTES", 11, awb.J, 2);
        I = uvbVar;
        xvb xvbVar9 = new xvb("UINT32", 12, awbVar2, 0);
        J = xvbVar9;
        K = new xvb[]{xvbVar, xvbVar2, xvbVar3, xvbVar4, xvbVar5, xvbVar6, xvbVar7, xvbVar8, lvbVar, ovbVar, rvbVar, uvbVar, xvbVar9, new xvb("ENUM", 13, awb.K, 0), new xvb("SFIXED32", 14, awbVar2, 5), new xvb("SFIXED64", 15, awbVar, 1), new xvb("SINT32", 16, awbVar2, 0), new xvb("SINT64", 17, awbVar, 0)};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public xvb(String str, int i, awb awbVar, int i2) {
        super(str, i);
        this.D = awbVar;
        this.E = i2;
    }

    public static xvb valueOf(String str) {
        return (xvb) Enum.valueOf(xvb.class, str);
    }

    public static xvb[] values() {
        return (xvb[]) K.clone();
    }
}
