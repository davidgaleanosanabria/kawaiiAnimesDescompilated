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
public final class ez3 {
    public static final ez3 E;
    public static final ez3 F;
    public static final ez3[] G;
    public static final /* synthetic */ ez3[] H;
    public final byte D;

    /* JADX INFO: Fake field, exist only in values array */
    ez3 EF0;

    static {
        lf5 lf5Var = lf5.DOUBLE;
        ez3 ez3Var = new ez3("DOUBLE", 0, 0, 1, lf5Var);
        lf5 lf5Var2 = lf5.FLOAT;
        ez3 ez3Var2 = new ez3("FLOAT", 1, 1, 1, lf5Var2);
        lf5 lf5Var3 = lf5.LONG;
        ez3 ez3Var3 = new ez3("INT64", 2, 2, 1, lf5Var3);
        ez3 ez3Var4 = new ez3("UINT64", 3, 3, 1, lf5Var3);
        lf5 lf5Var4 = lf5.INT;
        ez3 ez3Var5 = new ez3("INT32", 4, 4, 1, lf5Var4);
        ez3 ez3Var6 = new ez3("FIXED64", 5, 5, 1, lf5Var3);
        ez3 ez3Var7 = new ez3("FIXED32", 6, 6, 1, lf5Var4);
        lf5 lf5Var5 = lf5.BOOLEAN;
        ez3 ez3Var8 = new ez3("BOOL", 7, 7, 1, lf5Var5);
        lf5 lf5Var6 = lf5.STRING;
        ez3 ez3Var9 = new ez3("STRING", 8, 8, 1, lf5Var6);
        lf5 lf5Var7 = lf5.MESSAGE;
        ez3 ez3Var10 = new ez3("MESSAGE", 9, 9, 1, lf5Var7);
        lf5 lf5Var8 = lf5.BYTE_STRING;
        ez3 ez3Var11 = new ez3("BYTES", 10, 10, 1, lf5Var8);
        ez3 ez3Var12 = new ez3("UINT32", 11, 11, 1, lf5Var4);
        lf5 lf5Var9 = lf5.ENUM;
        ez3 ez3Var13 = new ez3("ENUM", 12, 12, 1, lf5Var9);
        ez3 ez3Var14 = new ez3("SFIXED32", 13, 13, 1, lf5Var4);
        ez3 ez3Var15 = new ez3("SFIXED64", 14, 14, 1, lf5Var3);
        ez3 ez3Var16 = new ez3("SINT32", 15, 15, 1, lf5Var4);
        ez3 ez3Var17 = new ez3("SINT64", 16, 16, 1, lf5Var3);
        ez3 ez3Var18 = new ez3("GROUP", 17, 17, 1, lf5Var7);
        ez3 ez3Var19 = new ez3("DOUBLE_LIST", 18, 18, 2, lf5Var);
        ez3 ez3Var20 = new ez3("FLOAT_LIST", 19, 19, 2, lf5Var2);
        ez3 ez3Var21 = new ez3("INT64_LIST", 20, 20, 2, lf5Var3);
        ez3 ez3Var22 = new ez3("UINT64_LIST", 21, 21, 2, lf5Var3);
        ez3 ez3Var23 = new ez3("INT32_LIST", 22, 22, 2, lf5Var4);
        ez3 ez3Var24 = new ez3("FIXED64_LIST", 23, 23, 2, lf5Var3);
        ez3 ez3Var25 = new ez3("FIXED32_LIST", 24, 24, 2, lf5Var4);
        ez3 ez3Var26 = new ez3("BOOL_LIST", 25, 25, 2, lf5Var5);
        ez3 ez3Var27 = new ez3("STRING_LIST", 26, 26, 2, lf5Var6);
        ez3 ez3Var28 = new ez3("MESSAGE_LIST", 27, 27, 2, lf5Var7);
        ez3 ez3Var29 = new ez3("BYTES_LIST", 28, 28, 2, lf5Var8);
        ez3 ez3Var30 = new ez3("UINT32_LIST", 29, 29, 2, lf5Var4);
        ez3 ez3Var31 = new ez3("ENUM_LIST", 30, 30, 2, lf5Var9);
        ez3 ez3Var32 = new ez3("SFIXED32_LIST", 31, 31, 2, lf5Var4);
        ez3 ez3Var33 = new ez3("SFIXED64_LIST", 32, 32, 2, lf5Var3);
        ez3 ez3Var34 = new ez3("SINT32_LIST", 33, 33, 2, lf5Var4);
        ez3 ez3Var35 = new ez3("SINT64_LIST", 34, 34, 2, lf5Var3);
        ez3 ez3Var36 = new ez3("DOUBLE_LIST_PACKED", 35, 35, 3, lf5Var);
        E = ez3Var36;
        ez3 ez3Var37 = new ez3("FLOAT_LIST_PACKED", 36, 36, 3, lf5Var2);
        ez3 ez3Var38 = new ez3("INT64_LIST_PACKED", 37, 37, 3, lf5Var3);
        ez3 ez3Var39 = new ez3("UINT64_LIST_PACKED", 38, 38, 3, lf5Var3);
        ez3 ez3Var40 = new ez3("INT32_LIST_PACKED", 39, 39, 3, lf5Var4);
        ez3 ez3Var41 = new ez3("FIXED64_LIST_PACKED", 40, 40, 3, lf5Var3);
        ez3 ez3Var42 = new ez3("FIXED32_LIST_PACKED", 41, 41, 3, lf5Var4);
        ez3 ez3Var43 = new ez3("BOOL_LIST_PACKED", 42, 42, 3, lf5Var5);
        ez3 ez3Var44 = new ez3("UINT32_LIST_PACKED", 43, 43, 3, lf5Var4);
        ez3 ez3Var45 = new ez3("ENUM_LIST_PACKED", 44, 44, 3, lf5Var9);
        ez3 ez3Var46 = new ez3("SFIXED32_LIST_PACKED", 45, 45, 3, lf5Var4);
        ez3 ez3Var47 = new ez3("SFIXED64_LIST_PACKED", 46, 46, 3, lf5Var3);
        ez3 ez3Var48 = new ez3("SINT32_LIST_PACKED", 47, 47, 3, lf5Var4);
        ez3 ez3Var49 = new ez3("SINT64_LIST_PACKED", 48, 48, 3, lf5Var3);
        F = ez3Var49;
        H = new ez3[]{ez3Var, ez3Var2, ez3Var3, ez3Var4, ez3Var5, ez3Var6, ez3Var7, ez3Var8, ez3Var9, ez3Var10, ez3Var11, ez3Var12, ez3Var13, ez3Var14, ez3Var15, ez3Var16, ez3Var17, ez3Var18, ez3Var19, ez3Var20, ez3Var21, ez3Var22, ez3Var23, ez3Var24, ez3Var25, ez3Var26, ez3Var27, ez3Var28, ez3Var29, ez3Var30, ez3Var31, ez3Var32, ez3Var33, ez3Var34, ez3Var35, ez3Var36, ez3Var37, ez3Var38, ez3Var39, ez3Var40, ez3Var41, ez3Var42, ez3Var43, ez3Var44, ez3Var45, ez3Var46, ez3Var47, ez3Var48, ez3Var49, new ez3("GROUP_LIST", 49, 49, 2, lf5Var7), new ez3("MAP", 50, 50, 4, lf5.VOID)};
        ez3[] ez3VarArrValues = values();
        G = new ez3[ez3VarArrValues.length];
        for (ez3 ez3Var50 : ez3VarArrValues) {
            G[ez3Var50.D] = ez3Var50;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ez3(String str, int i, int i2, int i3, lf5 lf5Var) {
        super(str, i);
        this.D = i2;
        int iZ = hb6.z(i3);
        if (iZ == 1 || iZ == 3) {
            Class cls = lf5Var.D;
        }
        if (i3 == 1) {
            lf5Var.ordinal();
        }
    }

    public static ez3 valueOf(String str) {
        return (ez3) Enum.valueOf(ez3.class, str);
    }

    public static ez3[] values() {
        return (ez3[]) H.clone();
    }
}
