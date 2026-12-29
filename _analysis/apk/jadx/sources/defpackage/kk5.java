package defpackage;

import com.unity3d.ads.metadata.MediationMetaData;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public enum kk5 {
    BOOLEAN(z88.I, "boolean", "Z", "java.lang.Boolean"),
    CHAR(z88.J, "char", "C", "java.lang.Character"),
    BYTE(z88.K, "byte", "B", "java.lang.Byte"),
    SHORT(z88.L, "short", "S", "java.lang.Short"),
    INT(z88.M, "int", "I", "java.lang.Integer"),
    FLOAT(z88.N, "float", "F", "java.lang.Float"),
    LONG(z88.O, "long", "J", "java.lang.Long"),
    DOUBLE(z88.P, "double", "D", "java.lang.Double");

    public static final HashMap P = new HashMap();
    public static final EnumMap Q = new EnumMap(z88.class);
    public static final HashMap R = new HashMap();
    public static final HashSet S = new HashSet();
    public static final HashMap T = new HashMap();
    public final z88 D;
    public final String E;
    public final String F;
    public final dc4 G;

    static {
        for (kk5 kk5Var : values()) {
            HashMap map = P;
            String str = kk5Var.E;
            String str2 = kk5Var.F;
            map.put(str, kk5Var);
            Q.put(kk5Var.c(), kk5Var);
            R.put(str2, kk5Var);
            String strReplace = kk5Var.G.a.a.replace('.', '/');
            S.add(strReplace);
            T.put(strReplace, dl4.p("(", str2, ")L", strReplace, ";"));
        }
    }

    kk5(z88 z88Var, String str, String str2, String str3) {
        if (z88Var == null) {
            a(8);
            throw null;
        }
        this.D = z88Var;
        this.E = str;
        this.F = str2;
        this.G = new dc4(str3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x000c  */
    public static /* synthetic */ void a(int i) {
        String str;
        int i2;
        if (i != 4 && i != 6) {
            switch (i) {
                case 12:
                case 13:
                case 14:
                case 15:
                    str = "@NotNull method %s.%s must not return null";
                    break;
                default:
                    str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i != 4 && i != 6) {
            switch (i) {
                case 12:
                case 13:
                case 14:
                case 15:
                    i2 = 2;
                    break;
                default:
                    i2 = 3;
                    break;
            }
        } else {
            i2 = 2;
        }
        Object[] objArr = new Object[i2];
        switch (i) {
            case 1:
                objArr[0] = "owner";
                break;
            case 2:
                objArr[0] = "methodDescriptor";
                break;
            case 3:
            case 9:
                objArr[0] = MediationMetaData.KEY_NAME;
                break;
            case 4:
            case 6:
            case 12:
            case 13:
            case 14:
            case 15:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType";
                break;
            case 5:
                objArr[0] = "type";
                break;
            case 7:
            case 10:
                objArr[0] = "desc";
                break;
            case 8:
                objArr[0] = "primitiveType";
                break;
            case 11:
                objArr[0] = "wrapperClassName";
                break;
            default:
                objArr[0] = "internalName";
                break;
        }
        if (i != 4 && i != 6) {
            switch (i) {
                case 12:
                    objArr[1] = "getPrimitiveType";
                    break;
                case 13:
                    objArr[1] = "getJavaKeywordName";
                    break;
                case 14:
                    objArr[1] = "getDesc";
                    break;
                case 15:
                    objArr[1] = "getWrapperFqName";
                    break;
                default:
                    objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType";
                    break;
            }
        } else {
            objArr[1] = "get";
        }
        switch (i) {
            case 1:
            case 2:
                objArr[2] = "isBoxingMethodDescriptor";
                break;
            case 3:
            case 5:
                objArr[2] = "get";
                break;
            case 4:
            case 6:
            case 12:
            case 13:
            case 14:
            case 15:
                break;
            case 7:
                objArr[2] = "getByDesc";
                break;
            case 8:
            case 9:
            case 10:
            case 11:
                objArr[2] = "<init>";
                break;
            default:
                objArr[2] = "isWrapperClassInternalName";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i != 4 && i != 6) {
            switch (i) {
                case 12:
                case 13:
                case 14:
                case 15:
                    break;
                default:
                    throw new IllegalArgumentException(str2);
            }
        }
        throw new IllegalStateException(str2);
    }

    public static kk5 b(String str) {
        kk5 kk5Var = (kk5) P.get(str);
        if (kk5Var != null) {
            return kk5Var;
        }
        throw new AssertionError("Non-primitive type name passed: ".concat(str));
    }

    public final z88 c() {
        z88 z88Var = this.D;
        if (z88Var != null) {
            return z88Var;
        }
        a(12);
        throw null;
    }
}
