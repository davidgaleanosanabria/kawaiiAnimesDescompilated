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
public final class dz3 {
    public static final dz3 E;
    public static final dz3 F;
    public static final dz3[] G;
    public static final /* synthetic */ dz3[] H;
    public final byte D;

    /* JADX INFO: Fake field, exist only in values array */
    dz3 EF0;

    static {
        kf5 kf5Var = kf5.DOUBLE;
        dz3 dz3Var = new dz3("DOUBLE", 0, 0, 1, kf5Var);
        kf5 kf5Var2 = kf5.FLOAT;
        dz3 dz3Var2 = new dz3("FLOAT", 1, 1, 1, kf5Var2);
        kf5 kf5Var3 = kf5.LONG;
        dz3 dz3Var3 = new dz3("INT64", 2, 2, 1, kf5Var3);
        dz3 dz3Var4 = new dz3("UINT64", 3, 3, 1, kf5Var3);
        kf5 kf5Var4 = kf5.INT;
        dz3 dz3Var5 = new dz3("INT32", 4, 4, 1, kf5Var4);
        dz3 dz3Var6 = new dz3("FIXED64", 5, 5, 1, kf5Var3);
        dz3 dz3Var7 = new dz3("FIXED32", 6, 6, 1, kf5Var4);
        kf5 kf5Var5 = kf5.BOOLEAN;
        dz3 dz3Var8 = new dz3("BOOL", 7, 7, 1, kf5Var5);
        kf5 kf5Var6 = kf5.STRING;
        dz3 dz3Var9 = new dz3("STRING", 8, 8, 1, kf5Var6);
        kf5 kf5Var7 = kf5.MESSAGE;
        dz3 dz3Var10 = new dz3("MESSAGE", 9, 9, 1, kf5Var7);
        kf5 kf5Var8 = kf5.BYTE_STRING;
        dz3 dz3Var11 = new dz3("BYTES", 10, 10, 1, kf5Var8);
        dz3 dz3Var12 = new dz3("UINT32", 11, 11, 1, kf5Var4);
        kf5 kf5Var9 = kf5.ENUM;
        dz3 dz3Var13 = new dz3("ENUM", 12, 12, 1, kf5Var9);
        dz3 dz3Var14 = new dz3("SFIXED32", 13, 13, 1, kf5Var4);
        dz3 dz3Var15 = new dz3("SFIXED64", 14, 14, 1, kf5Var3);
        dz3 dz3Var16 = new dz3("SINT32", 15, 15, 1, kf5Var4);
        dz3 dz3Var17 = new dz3("SINT64", 16, 16, 1, kf5Var3);
        dz3 dz3Var18 = new dz3("GROUP", 17, 17, 1, kf5Var7);
        dz3 dz3Var19 = new dz3("DOUBLE_LIST", 18, 18, 2, kf5Var);
        dz3 dz3Var20 = new dz3("FLOAT_LIST", 19, 19, 2, kf5Var2);
        dz3 dz3Var21 = new dz3("INT64_LIST", 20, 20, 2, kf5Var3);
        dz3 dz3Var22 = new dz3("UINT64_LIST", 21, 21, 2, kf5Var3);
        dz3 dz3Var23 = new dz3("INT32_LIST", 22, 22, 2, kf5Var4);
        dz3 dz3Var24 = new dz3("FIXED64_LIST", 23, 23, 2, kf5Var3);
        dz3 dz3Var25 = new dz3("FIXED32_LIST", 24, 24, 2, kf5Var4);
        dz3 dz3Var26 = new dz3("BOOL_LIST", 25, 25, 2, kf5Var5);
        dz3 dz3Var27 = new dz3("STRING_LIST", 26, 26, 2, kf5Var6);
        dz3 dz3Var28 = new dz3("MESSAGE_LIST", 27, 27, 2, kf5Var7);
        dz3 dz3Var29 = new dz3("BYTES_LIST", 28, 28, 2, kf5Var8);
        dz3 dz3Var30 = new dz3("UINT32_LIST", 29, 29, 2, kf5Var4);
        dz3 dz3Var31 = new dz3("ENUM_LIST", 30, 30, 2, kf5Var9);
        dz3 dz3Var32 = new dz3("SFIXED32_LIST", 31, 31, 2, kf5Var4);
        dz3 dz3Var33 = new dz3("SFIXED64_LIST", 32, 32, 2, kf5Var3);
        dz3 dz3Var34 = new dz3("SINT32_LIST", 33, 33, 2, kf5Var4);
        dz3 dz3Var35 = new dz3("SINT64_LIST", 34, 34, 2, kf5Var3);
        dz3 dz3Var36 = new dz3("DOUBLE_LIST_PACKED", 35, 35, 3, kf5Var);
        E = dz3Var36;
        dz3 dz3Var37 = new dz3("FLOAT_LIST_PACKED", 36, 36, 3, kf5Var2);
        dz3 dz3Var38 = new dz3("INT64_LIST_PACKED", 37, 37, 3, kf5Var3);
        dz3 dz3Var39 = new dz3("UINT64_LIST_PACKED", 38, 38, 3, kf5Var3);
        dz3 dz3Var40 = new dz3("INT32_LIST_PACKED", 39, 39, 3, kf5Var4);
        dz3 dz3Var41 = new dz3("FIXED64_LIST_PACKED", 40, 40, 3, kf5Var3);
        dz3 dz3Var42 = new dz3("FIXED32_LIST_PACKED", 41, 41, 3, kf5Var4);
        dz3 dz3Var43 = new dz3("BOOL_LIST_PACKED", 42, 42, 3, kf5Var5);
        dz3 dz3Var44 = new dz3("UINT32_LIST_PACKED", 43, 43, 3, kf5Var4);
        dz3 dz3Var45 = new dz3("ENUM_LIST_PACKED", 44, 44, 3, kf5Var9);
        dz3 dz3Var46 = new dz3("SFIXED32_LIST_PACKED", 45, 45, 3, kf5Var4);
        dz3 dz3Var47 = new dz3("SFIXED64_LIST_PACKED", 46, 46, 3, kf5Var3);
        dz3 dz3Var48 = new dz3("SINT32_LIST_PACKED", 47, 47, 3, kf5Var4);
        dz3 dz3Var49 = new dz3("SINT64_LIST_PACKED", 48, 48, 3, kf5Var3);
        F = dz3Var49;
        H = new dz3[]{dz3Var, dz3Var2, dz3Var3, dz3Var4, dz3Var5, dz3Var6, dz3Var7, dz3Var8, dz3Var9, dz3Var10, dz3Var11, dz3Var12, dz3Var13, dz3Var14, dz3Var15, dz3Var16, dz3Var17, dz3Var18, dz3Var19, dz3Var20, dz3Var21, dz3Var22, dz3Var23, dz3Var24, dz3Var25, dz3Var26, dz3Var27, dz3Var28, dz3Var29, dz3Var30, dz3Var31, dz3Var32, dz3Var33, dz3Var34, dz3Var35, dz3Var36, dz3Var37, dz3Var38, dz3Var39, dz3Var40, dz3Var41, dz3Var42, dz3Var43, dz3Var44, dz3Var45, dz3Var46, dz3Var47, dz3Var48, dz3Var49, new dz3("GROUP_LIST", 49, 49, 2, kf5Var7), new dz3("MAP", 50, 50, 4, kf5.VOID)};
        dz3[] dz3VarArrValues = values();
        G = new dz3[dz3VarArrValues.length];
        for (dz3 dz3Var50 : dz3VarArrValues) {
            G[dz3Var50.D] = dz3Var50;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public dz3(String str, int i, int i2, int i3, kf5 kf5Var) {
        super(str, i);
        this.D = i2;
        int iZ = hb6.z(i3);
        if (iZ == 1 || iZ == 3) {
            Class cls = kf5Var.D;
        }
        if (i3 == 1) {
            kf5Var.ordinal();
        }
    }

    public static dz3 valueOf(String str) {
        return (dz3) Enum.valueOf(dz3.class, str);
    }

    public static dz3[] values() {
        return (dz3[]) H.clone();
    }
}
