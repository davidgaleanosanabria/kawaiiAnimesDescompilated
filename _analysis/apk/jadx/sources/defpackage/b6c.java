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
public final class b6c {
    public static final b6c E;
    public static final b6c F;
    public static final b6c[] G;
    public static final /* synthetic */ b6c[] H;
    public final byte D;

    /* JADX INFO: Fake field, exist only in values array */
    b6c EF0;

    static {
        t6c t6cVar = t6c.DOUBLE;
        b6c b6cVar = new b6c("DOUBLE", 0, 0, 1, t6cVar);
        t6c t6cVar2 = t6c.FLOAT;
        b6c b6cVar2 = new b6c("FLOAT", 1, 1, 1, t6cVar2);
        t6c t6cVar3 = t6c.LONG;
        b6c b6cVar3 = new b6c("INT64", 2, 2, 1, t6cVar3);
        b6c b6cVar4 = new b6c("UINT64", 3, 3, 1, t6cVar3);
        t6c t6cVar4 = t6c.INT;
        b6c b6cVar5 = new b6c("INT32", 4, 4, 1, t6cVar4);
        b6c b6cVar6 = new b6c("FIXED64", 5, 5, 1, t6cVar3);
        b6c b6cVar7 = new b6c("FIXED32", 6, 6, 1, t6cVar4);
        t6c t6cVar5 = t6c.BOOLEAN;
        b6c b6cVar8 = new b6c("BOOL", 7, 7, 1, t6cVar5);
        t6c t6cVar6 = t6c.STRING;
        b6c b6cVar9 = new b6c("STRING", 8, 8, 1, t6cVar6);
        t6c t6cVar7 = t6c.MESSAGE;
        b6c b6cVar10 = new b6c("MESSAGE", 9, 9, 1, t6cVar7);
        t6c t6cVar8 = t6c.BYTE_STRING;
        b6c b6cVar11 = new b6c("BYTES", 10, 10, 1, t6cVar8);
        b6c b6cVar12 = new b6c("UINT32", 11, 11, 1, t6cVar4);
        t6c t6cVar9 = t6c.ENUM;
        b6c b6cVar13 = new b6c("ENUM", 12, 12, 1, t6cVar9);
        b6c b6cVar14 = new b6c("SFIXED32", 13, 13, 1, t6cVar4);
        b6c b6cVar15 = new b6c("SFIXED64", 14, 14, 1, t6cVar3);
        b6c b6cVar16 = new b6c("SINT32", 15, 15, 1, t6cVar4);
        b6c b6cVar17 = new b6c("SINT64", 16, 16, 1, t6cVar3);
        b6c b6cVar18 = new b6c("GROUP", 17, 17, 1, t6cVar7);
        b6c b6cVar19 = new b6c("DOUBLE_LIST", 18, 18, 2, t6cVar);
        b6c b6cVar20 = new b6c("FLOAT_LIST", 19, 19, 2, t6cVar2);
        b6c b6cVar21 = new b6c("INT64_LIST", 20, 20, 2, t6cVar3);
        b6c b6cVar22 = new b6c("UINT64_LIST", 21, 21, 2, t6cVar3);
        b6c b6cVar23 = new b6c("INT32_LIST", 22, 22, 2, t6cVar4);
        b6c b6cVar24 = new b6c("FIXED64_LIST", 23, 23, 2, t6cVar3);
        b6c b6cVar25 = new b6c("FIXED32_LIST", 24, 24, 2, t6cVar4);
        b6c b6cVar26 = new b6c("BOOL_LIST", 25, 25, 2, t6cVar5);
        b6c b6cVar27 = new b6c("STRING_LIST", 26, 26, 2, t6cVar6);
        b6c b6cVar28 = new b6c("MESSAGE_LIST", 27, 27, 2, t6cVar7);
        b6c b6cVar29 = new b6c("BYTES_LIST", 28, 28, 2, t6cVar8);
        b6c b6cVar30 = new b6c("UINT32_LIST", 29, 29, 2, t6cVar4);
        b6c b6cVar31 = new b6c("ENUM_LIST", 30, 30, 2, t6cVar9);
        b6c b6cVar32 = new b6c("SFIXED32_LIST", 31, 31, 2, t6cVar4);
        b6c b6cVar33 = new b6c("SFIXED64_LIST", 32, 32, 2, t6cVar3);
        b6c b6cVar34 = new b6c("SINT32_LIST", 33, 33, 2, t6cVar4);
        b6c b6cVar35 = new b6c("SINT64_LIST", 34, 34, 2, t6cVar3);
        b6c b6cVar36 = new b6c("DOUBLE_LIST_PACKED", 35, 35, 3, t6cVar);
        E = b6cVar36;
        b6c b6cVar37 = new b6c("FLOAT_LIST_PACKED", 36, 36, 3, t6cVar2);
        b6c b6cVar38 = new b6c("INT64_LIST_PACKED", 37, 37, 3, t6cVar3);
        b6c b6cVar39 = new b6c("UINT64_LIST_PACKED", 38, 38, 3, t6cVar3);
        b6c b6cVar40 = new b6c("INT32_LIST_PACKED", 39, 39, 3, t6cVar4);
        b6c b6cVar41 = new b6c("FIXED64_LIST_PACKED", 40, 40, 3, t6cVar3);
        b6c b6cVar42 = new b6c("FIXED32_LIST_PACKED", 41, 41, 3, t6cVar4);
        b6c b6cVar43 = new b6c("BOOL_LIST_PACKED", 42, 42, 3, t6cVar5);
        b6c b6cVar44 = new b6c("UINT32_LIST_PACKED", 43, 43, 3, t6cVar4);
        b6c b6cVar45 = new b6c("ENUM_LIST_PACKED", 44, 44, 3, t6cVar9);
        b6c b6cVar46 = new b6c("SFIXED32_LIST_PACKED", 45, 45, 3, t6cVar4);
        b6c b6cVar47 = new b6c("SFIXED64_LIST_PACKED", 46, 46, 3, t6cVar3);
        b6c b6cVar48 = new b6c("SINT32_LIST_PACKED", 47, 47, 3, t6cVar4);
        b6c b6cVar49 = new b6c("SINT64_LIST_PACKED", 48, 48, 3, t6cVar3);
        F = b6cVar49;
        H = new b6c[]{b6cVar, b6cVar2, b6cVar3, b6cVar4, b6cVar5, b6cVar6, b6cVar7, b6cVar8, b6cVar9, b6cVar10, b6cVar11, b6cVar12, b6cVar13, b6cVar14, b6cVar15, b6cVar16, b6cVar17, b6cVar18, b6cVar19, b6cVar20, b6cVar21, b6cVar22, b6cVar23, b6cVar24, b6cVar25, b6cVar26, b6cVar27, b6cVar28, b6cVar29, b6cVar30, b6cVar31, b6cVar32, b6cVar33, b6cVar34, b6cVar35, b6cVar36, b6cVar37, b6cVar38, b6cVar39, b6cVar40, b6cVar41, b6cVar42, b6cVar43, b6cVar44, b6cVar45, b6cVar46, b6cVar47, b6cVar48, b6cVar49, new b6c("GROUP_LIST", 49, 49, 2, t6cVar7), new b6c("MAP", 50, 50, 4, t6c.VOID)};
        b6c[] b6cVarArrValues = values();
        G = new b6c[b6cVarArrValues.length];
        for (b6c b6cVar50 : b6cVarArrValues) {
            G[b6cVar50.D] = b6cVar50;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public b6c(String str, int i, int i2, int i3, t6c t6cVar) {
        super(str, i);
        this.D = i2;
        int i4 = i3 - 1;
        if (i4 == 1 || i4 == 3) {
            Class cls = t6cVar.D;
        }
        if (i3 == 1) {
            t6c t6cVar2 = t6c.VOID;
            t6cVar.ordinal();
        }
    }

    public static b6c[] values() {
        return (b6c[]) H.clone();
    }
}
