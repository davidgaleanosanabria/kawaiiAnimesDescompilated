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
/* JADX INFO: loaded from: classes2.dex */
public class yvb {
    public static final yvb F;
    public static final yvb G;
    public static final pvb H;
    public static final svb I;
    public static final yvb J;
    public static final /* synthetic */ yvb[] K;
    public final bwb D;
    public final byte E;

    /* JADX INFO: Fake field, exist only in values array */
    yvb EF0;

    /* JADX INFO: Fake field, exist only in values array */
    yvb EF1;

    /* JADX INFO: Fake field, exist only in values array */
    yvb EF2;

    static {
        yvb yvbVar = new yvb("DOUBLE", 0, bwb.H, 1);
        yvb yvbVar2 = new yvb("FLOAT", 1, bwb.G, 5);
        bwb bwbVar = bwb.F;
        yvb yvbVar3 = new yvb("INT64", 2, bwbVar, 0);
        yvb yvbVar4 = new yvb("UINT64", 3, bwbVar, 0);
        bwb bwbVar2 = bwb.E;
        yvb yvbVar5 = new yvb("INT32", 4, bwbVar2, 0);
        F = yvbVar5;
        yvb yvbVar6 = new yvb("FIXED64", 5, bwbVar, 1);
        yvb yvbVar7 = new yvb("FIXED32", 6, bwbVar2, 5);
        yvb yvbVar8 = new yvb("BOOL", 7, bwb.I, 0);
        G = yvbVar8;
        mvb mvbVar = new mvb("STRING", 8, bwb.J, 2);
        bwb bwbVar3 = bwb.M;
        pvb pvbVar = new pvb("GROUP", 9, bwbVar3, 3);
        H = pvbVar;
        svb svbVar = new svb("MESSAGE", 10, bwbVar3, 2);
        I = svbVar;
        vvb vvbVar = new vvb("BYTES", 11, bwb.K, 2);
        yvb yvbVar9 = new yvb("UINT32", 12, bwbVar2, 0);
        yvb yvbVar10 = new yvb("ENUM", 13, bwb.L, 0);
        J = yvbVar10;
        K = new yvb[]{yvbVar, yvbVar2, yvbVar3, yvbVar4, yvbVar5, yvbVar6, yvbVar7, yvbVar8, mvbVar, pvbVar, svbVar, vvbVar, yvbVar9, yvbVar10, new yvb("SFIXED32", 14, bwbVar2, 5), new yvb("SFIXED64", 15, bwbVar, 1), new yvb("SINT32", 16, bwbVar2, 0), new yvb("SINT64", 17, bwbVar, 0)};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public yvb(String str, int i, bwb bwbVar, int i2) {
        super(str, i);
        this.D = bwbVar;
        this.E = i2;
    }

    public static yvb valueOf(String str) {
        return (yvb) Enum.valueOf(yvb.class, str);
    }

    public static yvb[] values() {
        return (yvb[]) K.clone();
    }

    public boolean a() {
        return !(this instanceof mvb);
    }
}
