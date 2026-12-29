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
public final class fz3 {
    public static final fz3 E;
    public static final fz3 F;
    public static final fz3[] G;
    public static final /* synthetic */ fz3[] H;
    public final byte D;

    /* JADX INFO: Fake field, exist only in values array */
    fz3 EF0;

    static {
        mf5 mf5Var = mf5.DOUBLE;
        fz3 fz3Var = new fz3("DOUBLE", 0, 0, 1, mf5Var);
        mf5 mf5Var2 = mf5.FLOAT;
        fz3 fz3Var2 = new fz3("FLOAT", 1, 1, 1, mf5Var2);
        mf5 mf5Var3 = mf5.LONG;
        fz3 fz3Var3 = new fz3("INT64", 2, 2, 1, mf5Var3);
        fz3 fz3Var4 = new fz3("UINT64", 3, 3, 1, mf5Var3);
        mf5 mf5Var4 = mf5.INT;
        fz3 fz3Var5 = new fz3("INT32", 4, 4, 1, mf5Var4);
        fz3 fz3Var6 = new fz3("FIXED64", 5, 5, 1, mf5Var3);
        fz3 fz3Var7 = new fz3("FIXED32", 6, 6, 1, mf5Var4);
        mf5 mf5Var5 = mf5.BOOLEAN;
        fz3 fz3Var8 = new fz3("BOOL", 7, 7, 1, mf5Var5);
        mf5 mf5Var6 = mf5.STRING;
        fz3 fz3Var9 = new fz3("STRING", 8, 8, 1, mf5Var6);
        mf5 mf5Var7 = mf5.MESSAGE;
        fz3 fz3Var10 = new fz3("MESSAGE", 9, 9, 1, mf5Var7);
        mf5 mf5Var8 = mf5.BYTE_STRING;
        fz3 fz3Var11 = new fz3("BYTES", 10, 10, 1, mf5Var8);
        fz3 fz3Var12 = new fz3("UINT32", 11, 11, 1, mf5Var4);
        mf5 mf5Var9 = mf5.ENUM;
        fz3 fz3Var13 = new fz3("ENUM", 12, 12, 1, mf5Var9);
        fz3 fz3Var14 = new fz3("SFIXED32", 13, 13, 1, mf5Var4);
        fz3 fz3Var15 = new fz3("SFIXED64", 14, 14, 1, mf5Var3);
        fz3 fz3Var16 = new fz3("SINT32", 15, 15, 1, mf5Var4);
        fz3 fz3Var17 = new fz3("SINT64", 16, 16, 1, mf5Var3);
        fz3 fz3Var18 = new fz3("GROUP", 17, 17, 1, mf5Var7);
        fz3 fz3Var19 = new fz3("DOUBLE_LIST", 18, 18, 2, mf5Var);
        fz3 fz3Var20 = new fz3("FLOAT_LIST", 19, 19, 2, mf5Var2);
        fz3 fz3Var21 = new fz3("INT64_LIST", 20, 20, 2, mf5Var3);
        fz3 fz3Var22 = new fz3("UINT64_LIST", 21, 21, 2, mf5Var3);
        fz3 fz3Var23 = new fz3("INT32_LIST", 22, 22, 2, mf5Var4);
        fz3 fz3Var24 = new fz3("FIXED64_LIST", 23, 23, 2, mf5Var3);
        fz3 fz3Var25 = new fz3("FIXED32_LIST", 24, 24, 2, mf5Var4);
        fz3 fz3Var26 = new fz3("BOOL_LIST", 25, 25, 2, mf5Var5);
        fz3 fz3Var27 = new fz3("STRING_LIST", 26, 26, 2, mf5Var6);
        fz3 fz3Var28 = new fz3("MESSAGE_LIST", 27, 27, 2, mf5Var7);
        fz3 fz3Var29 = new fz3("BYTES_LIST", 28, 28, 2, mf5Var8);
        fz3 fz3Var30 = new fz3("UINT32_LIST", 29, 29, 2, mf5Var4);
        fz3 fz3Var31 = new fz3("ENUM_LIST", 30, 30, 2, mf5Var9);
        fz3 fz3Var32 = new fz3("SFIXED32_LIST", 31, 31, 2, mf5Var4);
        fz3 fz3Var33 = new fz3("SFIXED64_LIST", 32, 32, 2, mf5Var3);
        fz3 fz3Var34 = new fz3("SINT32_LIST", 33, 33, 2, mf5Var4);
        fz3 fz3Var35 = new fz3("SINT64_LIST", 34, 34, 2, mf5Var3);
        fz3 fz3Var36 = new fz3("DOUBLE_LIST_PACKED", 35, 35, 3, mf5Var);
        E = fz3Var36;
        fz3 fz3Var37 = new fz3("FLOAT_LIST_PACKED", 36, 36, 3, mf5Var2);
        fz3 fz3Var38 = new fz3("INT64_LIST_PACKED", 37, 37, 3, mf5Var3);
        fz3 fz3Var39 = new fz3("UINT64_LIST_PACKED", 38, 38, 3, mf5Var3);
        fz3 fz3Var40 = new fz3("INT32_LIST_PACKED", 39, 39, 3, mf5Var4);
        fz3 fz3Var41 = new fz3("FIXED64_LIST_PACKED", 40, 40, 3, mf5Var3);
        fz3 fz3Var42 = new fz3("FIXED32_LIST_PACKED", 41, 41, 3, mf5Var4);
        fz3 fz3Var43 = new fz3("BOOL_LIST_PACKED", 42, 42, 3, mf5Var5);
        fz3 fz3Var44 = new fz3("UINT32_LIST_PACKED", 43, 43, 3, mf5Var4);
        fz3 fz3Var45 = new fz3("ENUM_LIST_PACKED", 44, 44, 3, mf5Var9);
        fz3 fz3Var46 = new fz3("SFIXED32_LIST_PACKED", 45, 45, 3, mf5Var4);
        fz3 fz3Var47 = new fz3("SFIXED64_LIST_PACKED", 46, 46, 3, mf5Var3);
        fz3 fz3Var48 = new fz3("SINT32_LIST_PACKED", 47, 47, 3, mf5Var4);
        fz3 fz3Var49 = new fz3("SINT64_LIST_PACKED", 48, 48, 3, mf5Var3);
        F = fz3Var49;
        H = new fz3[]{fz3Var, fz3Var2, fz3Var3, fz3Var4, fz3Var5, fz3Var6, fz3Var7, fz3Var8, fz3Var9, fz3Var10, fz3Var11, fz3Var12, fz3Var13, fz3Var14, fz3Var15, fz3Var16, fz3Var17, fz3Var18, fz3Var19, fz3Var20, fz3Var21, fz3Var22, fz3Var23, fz3Var24, fz3Var25, fz3Var26, fz3Var27, fz3Var28, fz3Var29, fz3Var30, fz3Var31, fz3Var32, fz3Var33, fz3Var34, fz3Var35, fz3Var36, fz3Var37, fz3Var38, fz3Var39, fz3Var40, fz3Var41, fz3Var42, fz3Var43, fz3Var44, fz3Var45, fz3Var46, fz3Var47, fz3Var48, fz3Var49, new fz3("GROUP_LIST", 49, 49, 2, mf5Var7), new fz3("MAP", 50, 50, 4, mf5.VOID)};
        fz3[] fz3VarArrValues = values();
        G = new fz3[fz3VarArrValues.length];
        for (fz3 fz3Var50 : fz3VarArrValues) {
            G[fz3Var50.D] = fz3Var50;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public fz3(String str, int i, int i2, int i3, mf5 mf5Var) {
        super(str, i);
        this.D = i2;
        int iZ = hb6.z(i3);
        if (iZ == 1 || iZ == 3) {
            Class cls = mf5Var.D;
        }
        if (i3 == 1) {
            mf5Var.ordinal();
        }
    }

    public static fz3 valueOf(String str) {
        return (fz3) Enum.valueOf(fz3.class, str);
    }

    public static fz3[] values() {
        return (fz3[]) H.clone();
    }
}
