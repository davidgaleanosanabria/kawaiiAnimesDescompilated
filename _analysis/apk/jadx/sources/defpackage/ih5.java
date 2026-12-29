package defpackage;

import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ih5 {
    public static final yg5 InvalidFloatingPointDecoded(wg5 wg5Var, Number number, String str, sd4 sd4Var) {
        wg5Var.getClass();
        number.getClass();
        str.getClass();
        sd4Var.getClass();
        String strNonFiniteFpMessage = nonFiniteFpMessage(number, str);
        String string = wg5Var.getJson().getConfiguration().getExceptionsWithDebugInfo() ? minify$default((CharSequence) sd4Var.invoke(), 0, 1, null).toString() : null;
        return new yg5(formatDecodingException(-1, strNonFiniteFpMessage, null, s1.specialFlowingValuesHint, string), strNonFiniteFpMessage, -1, null, string, s1.specialFlowingValuesHint);
    }

    public static final gh5 InvalidFloatingPointEncoded(Number number, String str) {
        number.getClass();
        return new gh5(nonFiniteFpMessage(number, str), null, s1.specialFlowingValuesHint, 2, null);
    }

    public static /* synthetic */ gh5 InvalidFloatingPointEncoded$default(Number number, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        return InvalidFloatingPointEncoded(number, str);
    }

    public static final gh5 InvalidKeyKindException(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        return new gh5("Value of type '" + serialDescriptor.getSerialName() + "' can't be used in JSON as a key in the map. It should have either primitive or enum kind, but its kind is '" + serialDescriptor.getKind() + '\'', serialDescriptor.getSerialName(), s1.allowStructuredMapKeysHint);
    }

    public static final yg5 decodingExceptionOf(wg5 wg5Var, String str, String str2, String str3, sd4 sd4Var) {
        wg5Var.getClass();
        str.getClass();
        sd4Var.getClass();
        String string = wg5Var.getJson().getConfiguration().getExceptionsWithDebugInfo() ? minify$default((CharSequence) sd4Var.invoke(), 0, 1, null).toString() : null;
        return new yg5(formatDecodingException(-1, str, str2, str3, string), str, -1, str2, string, str3);
    }

    public static /* synthetic */ yg5 decodingExceptionOf$default(wg5 wg5Var, String str, String str2, String str3, sd4 sd4Var, int i, Object obj) {
        String str4 = (i & 2) != 0 ? null : str2;
        String str5 = (i & 4) != 0 ? null : str3;
        wg5Var.getClass();
        str.getClass();
        sd4Var.getClass();
        String string = wg5Var.getJson().getConfiguration().getExceptionsWithDebugInfo() ? minify$default((CharSequence) sd4Var.invoke(), 0, 1, null).toString() : null;
        return new yg5(formatDecodingException(-1, str, str4, str5, string), str, -1, str4, string, str5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String formatDecodingException(int i, String str, String str2, String str3, String str4) {
        StringBuilder sb = new StringBuilder();
        if (i >= 0) {
            sb.append("Unexpected JSON token at offset " + i + ": ");
        }
        sb.append(str);
        if (str2 != null && !r5a.U0(str2)) {
            sb.append(" at path: ");
            sb.append(str2);
        }
        if (str3 != null && !r5a.U0(str3)) {
            sb.append("\n" + str3);
        }
        if (str4 != null) {
            sb.append("\nJSON input: ");
            sb.append(str4);
        }
        return sb.toString();
    }

    public static final String formatEncodingException(String str, String str2) {
        str.getClass();
        return str.concat((str2 == null || r5a.U0(str2)) ? "" : ll7.n("\n", str2));
    }

    private static final String ifDebugInput(qg5 qg5Var, sd4 sd4Var) {
        if (qg5Var.getExceptionsWithDebugInfo()) {
            return (String) sd4Var.invoke();
        }
        return null;
    }

    public static final Void invalidTrailingComma(r1 r1Var, String str) {
        r1Var.getClass();
        str.getClass();
        r1Var.fail("Trailing comma before the end of JSON ".concat(str), r1Var.currentPosition - 1, "Trailing commas are non-complaint JSON and not allowed by default. Use 'allowTrailingComma = true' in 'Json {}' builder to support them.");
        throw new b72((byte) 4);
    }

    public static /* synthetic */ Void invalidTrailingComma$default(r1 r1Var, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "object";
        }
        return invalidTrailingComma(r1Var, str);
    }

    public static final CharSequence minify(CharSequence charSequence, int i) {
        charSequence.getClass();
        if (charSequence.length() >= 200) {
            if (i != -1) {
                int i2 = i - 30;
                int i3 = i + 30;
                String str = i2 <= 0 ? "" : ".....";
                String str2 = i3 >= charSequence.length() ? "" : ".....";
                StringBuilder sb = new StringBuilder(str);
                if (i2 < 0) {
                    i2 = 0;
                }
                int length = charSequence.length();
                if (i3 > length) {
                    i3 = length;
                }
                sb.append(charSequence.subSequence(i2, i3).toString());
                sb.append(str2);
                return sb.toString();
            }
            int length2 = charSequence.length() - 60;
            if (length2 > 0) {
                return "....." + charSequence.subSequence(length2, charSequence.length()).toString();
            }
        }
        return charSequence;
    }

    public static /* synthetic */ CharSequence minify$default(CharSequence charSequence, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = -1;
        }
        return minify(charSequence, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String nonFiniteFpMessage(Number number, String str) {
        StringBuilder sb = new StringBuilder("Unexpected special floating-point value ");
        sb.append(number);
        return rz1.o(sb, str != null ? dl4.n(" with key ", str, ". ") : ". ", "By default, non-finite floating point values are prohibited because they do not conform JSON specification.");
    }

    public static final Void throwInvalidFloatingPointDecoded(r1 r1Var, Number number) {
        r1Var.getClass();
        number.getClass();
        r1.fail$default(r1Var, nonFiniteFpMessage(number, null), 0, s1.specialFlowingValuesHint, 2, null);
        throw new b72((byte) 4);
    }

    public static final yg5 decodingExceptionOf(String str, String str2) {
        str.getClass();
        return new yg5(formatDecodingException(-1, str, null, str2, null), str, -1, null, null, str2);
    }

    public static final yg5 decodingExceptionOf(r1 r1Var, String str, int i, String str2, String str3, CharSequence charSequence) {
        r1Var.getClass();
        str.getClass();
        str2.getClass();
        charSequence.getClass();
        String string = r1Var.getConfiguration$org_jetbrains_kotlinx_kotlinx_serialization_json().getExceptionsWithDebugInfo() ? minify(charSequence, i).toString() : null;
        return new yg5(formatDecodingException(i, str, str2, str3, string), str, i, str2, string, str3);
    }

    public static /* synthetic */ yg5 decodingExceptionOf$default(String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        return decodingExceptionOf(str, str2);
    }
}
