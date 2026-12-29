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
public class zvb {
    public static final nvb F;
    public static final qvb G;
    public static final tvb H;
    public static final /* synthetic */ zvb[] I;
    public final cwb D;
    public final byte E;

    /* JADX INFO: Fake field, exist only in values array */
    zvb EF0;

    /* JADX INFO: Fake field, exist only in values array */
    zvb EF1;

    /* JADX INFO: Fake field, exist only in values array */
    zvb EF2;

    static {
        zvb zvbVar = new zvb("DOUBLE", 0, cwb.G, 1);
        zvb zvbVar2 = new zvb("FLOAT", 1, cwb.F, 5);
        cwb cwbVar = cwb.E;
        zvb zvbVar3 = new zvb("INT64", 2, cwbVar, 0);
        zvb zvbVar4 = new zvb("UINT64", 3, cwbVar, 0);
        cwb cwbVar2 = cwb.D;
        zvb zvbVar5 = new zvb("INT32", 4, cwbVar2, 0);
        zvb zvbVar6 = new zvb("FIXED64", 5, cwbVar, 1);
        zvb zvbVar7 = new zvb("FIXED32", 6, cwbVar2, 5);
        zvb zvbVar8 = new zvb("BOOL", 7, cwb.H, 0);
        nvb nvbVar = new nvb("STRING", 8, cwb.I, 2);
        F = nvbVar;
        cwb cwbVar3 = cwb.L;
        qvb qvbVar = new qvb("GROUP", 9, cwbVar3, 3);
        G = qvbVar;
        tvb tvbVar = new tvb("MESSAGE", 10, cwbVar3, 2);
        H = tvbVar;
        I = new zvb[]{zvbVar, zvbVar2, zvbVar3, zvbVar4, zvbVar5, zvbVar6, zvbVar7, zvbVar8, nvbVar, qvbVar, tvbVar, new wvb("BYTES", 11, cwb.J, 2), new zvb("UINT32", 12, cwbVar2, 0), new zvb("ENUM", 13, cwb.K, 0), new zvb("SFIXED32", 14, cwbVar2, 5), new zvb("SFIXED64", 15, cwbVar, 1), new zvb("SINT32", 16, cwbVar2, 0), new zvb("SINT64", 17, cwbVar, 0)};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public zvb(String str, int i, cwb cwbVar, int i2) {
        super(str, i);
        this.D = cwbVar;
        this.E = i2;
    }

    public static zvb valueOf(String str) {
        return (zvb) Enum.valueOf(zvb.class, str);
    }

    public static zvb[] values() {
        return (zvb[]) I.clone();
    }
}
