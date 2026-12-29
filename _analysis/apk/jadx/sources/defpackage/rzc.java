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
public final class rzc {
    public static final rzc E;
    public static final rzc F;
    public static final rzc[] G;
    public static final /* synthetic */ rzc[] H;
    public final byte D;

    /* JADX INFO: Fake field, exist only in values array */
    rzc EF0;

    static {
        j0d j0dVar = j0d.DOUBLE;
        rzc rzcVar = new rzc("DOUBLE", 0, 0, 1, j0dVar);
        j0d j0dVar2 = j0d.FLOAT;
        rzc rzcVar2 = new rzc("FLOAT", 1, 1, 1, j0dVar2);
        j0d j0dVar3 = j0d.LONG;
        rzc rzcVar3 = new rzc("INT64", 2, 2, 1, j0dVar3);
        rzc rzcVar4 = new rzc("UINT64", 3, 3, 1, j0dVar3);
        j0d j0dVar4 = j0d.INT;
        rzc rzcVar5 = new rzc("INT32", 4, 4, 1, j0dVar4);
        rzc rzcVar6 = new rzc("FIXED64", 5, 5, 1, j0dVar3);
        rzc rzcVar7 = new rzc("FIXED32", 6, 6, 1, j0dVar4);
        j0d j0dVar5 = j0d.BOOLEAN;
        rzc rzcVar8 = new rzc("BOOL", 7, 7, 1, j0dVar5);
        j0d j0dVar6 = j0d.STRING;
        rzc rzcVar9 = new rzc("STRING", 8, 8, 1, j0dVar6);
        j0d j0dVar7 = j0d.MESSAGE;
        rzc rzcVar10 = new rzc("MESSAGE", 9, 9, 1, j0dVar7);
        j0d j0dVar8 = j0d.BYTE_STRING;
        rzc rzcVar11 = new rzc("BYTES", 10, 10, 1, j0dVar8);
        rzc rzcVar12 = new rzc("UINT32", 11, 11, 1, j0dVar4);
        j0d j0dVar9 = j0d.ENUM;
        rzc rzcVar13 = new rzc("ENUM", 12, 12, 1, j0dVar9);
        rzc rzcVar14 = new rzc("SFIXED32", 13, 13, 1, j0dVar4);
        rzc rzcVar15 = new rzc("SFIXED64", 14, 14, 1, j0dVar3);
        rzc rzcVar16 = new rzc("SINT32", 15, 15, 1, j0dVar4);
        rzc rzcVar17 = new rzc("SINT64", 16, 16, 1, j0dVar3);
        rzc rzcVar18 = new rzc("GROUP", 17, 17, 1, j0dVar7);
        rzc rzcVar19 = new rzc("DOUBLE_LIST", 18, 18, 2, j0dVar);
        rzc rzcVar20 = new rzc("FLOAT_LIST", 19, 19, 2, j0dVar2);
        rzc rzcVar21 = new rzc("INT64_LIST", 20, 20, 2, j0dVar3);
        rzc rzcVar22 = new rzc("UINT64_LIST", 21, 21, 2, j0dVar3);
        rzc rzcVar23 = new rzc("INT32_LIST", 22, 22, 2, j0dVar4);
        rzc rzcVar24 = new rzc("FIXED64_LIST", 23, 23, 2, j0dVar3);
        rzc rzcVar25 = new rzc("FIXED32_LIST", 24, 24, 2, j0dVar4);
        rzc rzcVar26 = new rzc("BOOL_LIST", 25, 25, 2, j0dVar5);
        rzc rzcVar27 = new rzc("STRING_LIST", 26, 26, 2, j0dVar6);
        rzc rzcVar28 = new rzc("MESSAGE_LIST", 27, 27, 2, j0dVar7);
        rzc rzcVar29 = new rzc("BYTES_LIST", 28, 28, 2, j0dVar8);
        rzc rzcVar30 = new rzc("UINT32_LIST", 29, 29, 2, j0dVar4);
        rzc rzcVar31 = new rzc("ENUM_LIST", 30, 30, 2, j0dVar9);
        rzc rzcVar32 = new rzc("SFIXED32_LIST", 31, 31, 2, j0dVar4);
        rzc rzcVar33 = new rzc("SFIXED64_LIST", 32, 32, 2, j0dVar3);
        rzc rzcVar34 = new rzc("SINT32_LIST", 33, 33, 2, j0dVar4);
        rzc rzcVar35 = new rzc("SINT64_LIST", 34, 34, 2, j0dVar3);
        rzc rzcVar36 = new rzc("DOUBLE_LIST_PACKED", 35, 35, 3, j0dVar);
        E = rzcVar36;
        rzc rzcVar37 = new rzc("FLOAT_LIST_PACKED", 36, 36, 3, j0dVar2);
        rzc rzcVar38 = new rzc("INT64_LIST_PACKED", 37, 37, 3, j0dVar3);
        rzc rzcVar39 = new rzc("UINT64_LIST_PACKED", 38, 38, 3, j0dVar3);
        rzc rzcVar40 = new rzc("INT32_LIST_PACKED", 39, 39, 3, j0dVar4);
        rzc rzcVar41 = new rzc("FIXED64_LIST_PACKED", 40, 40, 3, j0dVar3);
        rzc rzcVar42 = new rzc("FIXED32_LIST_PACKED", 41, 41, 3, j0dVar4);
        rzc rzcVar43 = new rzc("BOOL_LIST_PACKED", 42, 42, 3, j0dVar5);
        rzc rzcVar44 = new rzc("UINT32_LIST_PACKED", 43, 43, 3, j0dVar4);
        rzc rzcVar45 = new rzc("ENUM_LIST_PACKED", 44, 44, 3, j0dVar9);
        rzc rzcVar46 = new rzc("SFIXED32_LIST_PACKED", 45, 45, 3, j0dVar4);
        rzc rzcVar47 = new rzc("SFIXED64_LIST_PACKED", 46, 46, 3, j0dVar3);
        rzc rzcVar48 = new rzc("SINT32_LIST_PACKED", 47, 47, 3, j0dVar4);
        rzc rzcVar49 = new rzc("SINT64_LIST_PACKED", 48, 48, 3, j0dVar3);
        F = rzcVar49;
        H = new rzc[]{rzcVar, rzcVar2, rzcVar3, rzcVar4, rzcVar5, rzcVar6, rzcVar7, rzcVar8, rzcVar9, rzcVar10, rzcVar11, rzcVar12, rzcVar13, rzcVar14, rzcVar15, rzcVar16, rzcVar17, rzcVar18, rzcVar19, rzcVar20, rzcVar21, rzcVar22, rzcVar23, rzcVar24, rzcVar25, rzcVar26, rzcVar27, rzcVar28, rzcVar29, rzcVar30, rzcVar31, rzcVar32, rzcVar33, rzcVar34, rzcVar35, rzcVar36, rzcVar37, rzcVar38, rzcVar39, rzcVar40, rzcVar41, rzcVar42, rzcVar43, rzcVar44, rzcVar45, rzcVar46, rzcVar47, rzcVar48, rzcVar49, new rzc("GROUP_LIST", 49, 49, 2, j0dVar7), new rzc("MAP", 50, 50, 4, j0d.VOID)};
        rzc[] rzcVarArrValues = values();
        G = new rzc[rzcVarArrValues.length];
        for (rzc rzcVar50 : rzcVarArrValues) {
            G[rzcVar50.D] = rzcVar50;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public rzc(String str, int i, int i2, int i3, j0d j0dVar) {
        super(str, i);
        this.D = i2;
        int i4 = i3 - 1;
        if (i4 == 1 || i4 == 3) {
            Class cls = j0dVar.D;
        }
        if (i3 == 1) {
            j0d j0dVar2 = j0d.VOID;
            j0dVar.ordinal();
        }
    }

    public static rzc[] values() {
        return (rzc[]) H.clone();
    }
}
