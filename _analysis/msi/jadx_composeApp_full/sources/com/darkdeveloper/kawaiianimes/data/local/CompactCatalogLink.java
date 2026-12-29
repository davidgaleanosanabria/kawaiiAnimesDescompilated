package com.darkdeveloper.kawaiianimes.data.local;

import androidx.compose.runtime.internal.StabilityInferred;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Iterator;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: CompactCatalogLink.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/local/CompactCatalogLink.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\u0003\u0010\u0002¨\u0006\r"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/local/CompactCatalogLink;", "", "<init>", "()V", "ALPHABET", "", "random", "Ljava/security/SecureRandom;", "encode", "plain", "key", "", "salt", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nCompactCatalogLink.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CompactCatalogLink.kt\ncom/darkdeveloper/kawaiianimes/data/local/CompactCatalogLink\n+ 2 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,48:1\n1092#2,2:49\n1092#2,2:51\n1#3:53\n2133#4,3:54\n*S KotlinDebug\n*F\n+ 1 CompactCatalogLink.kt\ncom/darkdeveloper/kawaiianimes/data/local/CompactCatalogLink\n*L\n16#1:49,2\n17#1:51,2\n22#1:54,3\n*E\n"})
public final class CompactCatalogLink {
    private static final String ALPHABET = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";

    @JvmField
    private static int $stable;
    public static final CompactCatalogLink INSTANCE = new CompactCatalogLink();
    private static final SecureRandom random = new SecureRandom();

    private CompactCatalogLink() {
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00b2  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v76, types: [long] */
    /* JADX WARN: Type inference failed for: r1v38, types: [long] */
    /* JADX WARN: Type inference failed for: r1v42, types: [long] */
    /* JADX WARN: Type inference failed for: r1v47, types: [long] */
    /* JADX WARN: Type inference failed for: r1v52 */
    /* JADX WARN: Type inference failed for: r28v0 */
    /* JADX WARN: Type inference failed for: r28v1 */
    /* JADX WARN: Type inference failed for: r28v4 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    public static /* synthetic */ String encode$default$f079792(CompactCatalogLink compactCatalogLink, String str, byte[] bArr, String str2, int i) throws NoSuchAlgorithmException, InvalidKeyException {
        boolean z;
        boolean z2;
        byte b;
        char cCharAt;
        boolean z3;
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < 3; i2++) {
            sb.append(ALPHABET.charAt(random.nextInt(62)));
        }
        String string = sb.toString();
        Intrinsics.checkNotNullParameter(str, "plain");
        Intrinsics.checkNotNullParameter(bArr, "key");
        Intrinsics.checkNotNullParameter(string, "salt");
        if (!(bArr.length == 32)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (string.length() == 3) {
            String str3 = string;
            int i3 = 0;
            while (true) {
                if (i3 >= str3.length()) {
                    z3 = true;
                    break;
                }
                if (!StringsKt.contains$default(ALPHABET, str3.charAt(i3), false, 2, (Object) null)) {
                    z3 = false;
                    break;
                }
                i3++;
            }
            if (z3) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        if (!z) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        String str4 = str;
        int i4 = 0;
        while (true) {
            if (i4 >= str4.length()) {
                z2 = true;
                break;
            }
            if (!(str4.charAt(i4) < 128)) {
                z2 = false;
                break;
            }
            i4++;
        }
        if (!z2) {
            throw new IllegalArgumentException("El identificador de reproducción debe ser ASCII".toString());
        }
        Mac mac = Mac.getInstance("HmacSHA256");
        mac.init(new SecretKeySpec(bArr, "HmacSHA256"));
        byte[] bytes = ("kawaii-link-v2:" + string).getBytes(Charsets.UTF_8);
        String str5 = "getBytes(...)";
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] bArrDoFinal = mac.doFinal(bytes);
        Intrinsics.checkNotNull(bArrDoFinal);
        long jByteValue = 0;
        Iterator it = ArraysKt.take(bArrDoFinal, 4).iterator();
        while (it.hasNext()) {
            jByteValue = (jByteValue << 8) | (((long) ((Number) it.next()).byteValue()) & 255);
        }
        long j = jByteValue;
        String string2 = StringsKt.reversed(str).toString();
        int i5 = 0;
        int lastIndex = StringsKt.getLastIndex(string2);
        StringBuilder sb2 = new StringBuilder();
        int length = string2.length();
        int i6 = 0;
        ?? r3 = str5;
        while (i6 < length) {
            if ((((long) i6) + j) % 2 == 0) {
                int i7 = i5;
                b = 1;
                i5 = i7 + 1;
                cCharAt = string2.charAt(i7);
            } else {
                int i8 = lastIndex;
                b = -1;
                lastIndex = i8 - 1;
                cCharAt = string2.charAt(i8);
            }
            sb2.append(cCharAt);
            i6++;
            r3 = b;
        }
        String string3 = sb2.toString();
        int length2 = string3.length() == 0 ? 0 : (int) (j % ((long) string3.length()));
        char[] charArray = (StringsKt.drop(string3, length2) + StringsKt.take(string3, length2)).toCharArray();
        Intrinsics.checkNotNullExpressionValue(charArray, "toCharArray(...)");
        ?? r28 = j == 0 ? 2654435769L : j;
        int lastIndex2 = ArraysKt.getLastIndex(charArray);
        ?? r4 = r3;
        while (lastIndex2 > 0) {
            long j2 = (((((r28 ^ (r4 << 13)) & 4294967295L) ^ (r4 >>> 17)) & 4294967295L) ^ (r4 << 5)) & 4294967295L;
            r28 = r4;
            int i9 = (int) (j2 % ((long) (lastIndex2 + 1)));
            char c = charArray[lastIndex2];
            int i10 = i9;
            charArray[lastIndex2] = charArray[i10 == true ? 1 : 0];
            charArray[i9] = c;
            lastIndex2--;
            r4 = i10;
        }
        String strConcatToString = StringsKt.concatToString(charArray);
        int length3 = strConcatToString.length() / 2;
        return "kp2:" + string.charAt(0) + StringsKt.take(strConcatToString, length3) + string.charAt(1) + StringsKt.drop(strConcatToString, length3) + string.charAt(2);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x007c  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v71, types: [long] */
    /* JADX WARN: Type inference failed for: r1v33, types: [long] */
    /* JADX WARN: Type inference failed for: r1v37, types: [long] */
    /* JADX WARN: Type inference failed for: r1v42, types: [long] */
    /* JADX WARN: Type inference failed for: r1v47 */
    /* JADX WARN: Type inference failed for: r20v0 */
    /* JADX WARN: Type inference failed for: r20v1 */
    /* JADX WARN: Type inference failed for: r20v4 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    private static String encode(String plain, byte[] key, String salt) throws NoSuchAlgorithmException, InvalidKeyException {
        boolean z;
        boolean z2;
        byte b;
        char cCharAt;
        boolean z3;
        Intrinsics.checkNotNullParameter(plain, "plain");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(salt, "salt");
        if (!(key.length == 32)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (salt.length() == 3) {
            String str = salt;
            int i = 0;
            while (true) {
                if (i >= str.length()) {
                    z3 = true;
                    break;
                }
                if (!StringsKt.contains$default(ALPHABET, str.charAt(i), false, 2, (Object) null)) {
                    z3 = false;
                    break;
                }
                i++;
            }
            if (z3) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        if (!z) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        String str2 = plain;
        int i2 = 0;
        while (true) {
            if (i2 >= str2.length()) {
                z2 = true;
                break;
            }
            if (!(str2.charAt(i2) < 128)) {
                z2 = false;
                break;
            }
            i2++;
        }
        if (!z2) {
            throw new IllegalArgumentException("El identificador de reproducción debe ser ASCII".toString());
        }
        Mac mac = Mac.getInstance("HmacSHA256");
        mac.init(new SecretKeySpec(key, "HmacSHA256"));
        byte[] bytes = ("kawaii-link-v2:" + salt).getBytes(Charsets.UTF_8);
        String str3 = "getBytes(...)";
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] bArrDoFinal = mac.doFinal(bytes);
        Intrinsics.checkNotNull(bArrDoFinal);
        long jByteValue = 0;
        Iterator it = ArraysKt.take(bArrDoFinal, 4).iterator();
        while (it.hasNext()) {
            jByteValue = (jByteValue << 8) | (((long) ((Number) it.next()).byteValue()) & 255);
        }
        long j = jByteValue;
        String string = StringsKt.reversed(plain).toString();
        int i3 = 0;
        int lastIndex = StringsKt.getLastIndex(string);
        StringBuilder sb = new StringBuilder();
        int length = string.length();
        int i4 = 0;
        ?? r3 = str3;
        while (i4 < length) {
            if ((((long) i4) + j) % 2 == 0) {
                int i5 = i3;
                b = 1;
                i3 = i5 + 1;
                cCharAt = string.charAt(i5);
            } else {
                int i6 = lastIndex;
                b = -1;
                lastIndex = i6 - 1;
                cCharAt = string.charAt(i6);
            }
            sb.append(cCharAt);
            i4++;
            r3 = b;
        }
        String string2 = sb.toString();
        int length2 = string2.length() == 0 ? 0 : (int) (j % ((long) string2.length()));
        char[] charArray = (StringsKt.drop(string2, length2) + StringsKt.take(string2, length2)).toCharArray();
        Intrinsics.checkNotNullExpressionValue(charArray, "toCharArray(...)");
        ?? r20 = j == 0 ? 2654435769L : j;
        int lastIndex2 = ArraysKt.getLastIndex(charArray);
        ?? r4 = r3;
        while (lastIndex2 > 0) {
            long j2 = (((((r20 ^ (r4 << 13)) & 4294967295L) ^ (r4 >>> 17)) & 4294967295L) ^ (r4 << 5)) & 4294967295L;
            r20 = r4;
            int i7 = (int) (j2 % ((long) (lastIndex2 + 1)));
            char c = charArray[lastIndex2];
            int i8 = i7;
            charArray[lastIndex2] = charArray[i8 == true ? 1 : 0];
            charArray[i7] = c;
            lastIndex2--;
            r4 = i8;
        }
        String strConcatToString = StringsKt.concatToString(charArray);
        int length3 = strConcatToString.length() / 2;
        return "kp2:" + salt.charAt(0) + StringsKt.take(strConcatToString, length3) + salt.charAt(1) + StringsKt.drop(strConcatToString, length3) + salt.charAt(2);
    }
}
