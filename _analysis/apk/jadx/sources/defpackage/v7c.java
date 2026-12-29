package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'EF0' uses external variables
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
public final class v7c {
    public static final v7c F;
    public static final v7c G;
    public static final v7c H;
    public static final /* synthetic */ v7c[] I;
    public final w7c D;
    public final byte E;

    /* JADX INFO: Fake field, exist only in values array */
    v7c EF1;

    /* JADX INFO: Fake field, exist only in values array */
    v7c EF2;

    /* JADX INFO: Fake field, exist only in values array */
    v7c EF0;

    static {
        v7c v7cVar = new v7c("DOUBLE", 0, w7c.G, 1);
        v7c v7cVar2 = new v7c("FLOAT", 1, w7c.F, 5);
        w7c w7cVar = w7c.E;
        v7c v7cVar3 = new v7c("INT64", 2, w7cVar, 0);
        v7c v7cVar4 = new v7c("UINT64", 3, w7cVar, 0);
        w7c w7cVar2 = w7c.D;
        v7c v7cVar5 = new v7c("INT32", 4, w7cVar2, 0);
        v7c v7cVar6 = new v7c("FIXED64", 5, w7cVar, 1);
        v7c v7cVar7 = new v7c("FIXED32", 6, w7cVar2, 5);
        v7c v7cVar8 = new v7c("BOOL", 7, w7c.H, 0);
        v7c v7cVar9 = new v7c("STRING", 8, w7c.I, 2);
        F = v7cVar9;
        w7c w7cVar3 = w7c.L;
        v7c v7cVar10 = new v7c("GROUP", 9, w7cVar3, 3);
        G = v7cVar10;
        v7c v7cVar11 = new v7c("MESSAGE", 10, w7cVar3, 2);
        H = v7cVar11;
        I = new v7c[]{v7cVar, v7cVar2, v7cVar3, v7cVar4, v7cVar5, v7cVar6, v7cVar7, v7cVar8, v7cVar9, v7cVar10, v7cVar11, new v7c("BYTES", 11, w7c.J, 2), new v7c("UINT32", 12, w7cVar2, 0), new v7c("ENUM", 13, w7c.K, 0), new v7c("SFIXED32", 14, w7cVar2, 5), new v7c("SFIXED64", 15, w7cVar, 1), new v7c("SINT32", 16, w7cVar2, 0), new v7c("SINT64", 17, w7cVar, 0)};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public v7c(String str, int i, w7c w7cVar, int i2) {
        super(str, i);
        this.D = w7cVar;
        this.E = i2;
    }

    public static v7c[] values() {
        return (v7c[]) I.clone();
    }
}
