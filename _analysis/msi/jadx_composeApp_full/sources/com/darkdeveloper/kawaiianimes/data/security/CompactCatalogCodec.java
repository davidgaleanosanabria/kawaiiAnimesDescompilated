package com.darkdeveloper.kawaiianimes.data.security;

import androidx.compose.runtime.internal.StabilityInferred;
import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.io.encoding.Base64;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: CompactCatalogCodec.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/security/CompactCatalogCodec.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001:\u0001\u0011B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\bJ\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0005J\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\tJ\u000e\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005Ê\u0001\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0012"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/security/CompactCatalogCodec;", "", "<init>", "()V", "decodeId", "", "value", "hmac", "Lkotlin/Function1;", "", "parseEmbed", "Lcom/darkdeveloper/kawaiianimes/data/security/CompactCatalogCodec$Embed;", "equal", "", "left", "right", "decoy", "Embed", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nCompactCatalogCodec.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CompactCatalogCodec.kt\ncom/darkdeveloper/kawaiianimes/data/security/CompactCatalogCodec\n+ 2 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,63:1\n1092#2,2:64\n441#2:74\n517#2,5:75\n2133#3,3:66\n2208#3,3:69\n2199#3,2:72\n*S KotlinDebug\n*F\n+ 1 CompactCatalogCodec.kt\ncom/darkdeveloper/kawaiianimes/data/security/CompactCatalogCodec\n*L\n13#1:64,2\n61#1:74\n61#1:75,5\n16#1:66,3\n36#1:69,3\n57#1:72,2\n*E\n"})
public final class CompactCatalogCodec {
    public static final CompactCatalogCodec INSTANCE = new CompactCatalogCodec();

    @JvmField
    private static int $stable;

    private CompactCatalogCodec() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v9 */
    public static String decodeId(String value, Function1<? super byte[], byte[]> hmac) {
        boolean z;
        int i;
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(hmac, "hmac");
        if (!(StringsKt.startsWith$default(value, "kp2:", false, 2, (Object) null) && value.length() >= 7)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        String strDrop = StringsKt.drop(value, 4);
        int length = strDrop.length() - 3;
        int i2 = length / 2;
        String str = strDrop.charAt(0) + strDrop.charAt(i2 + 1) + StringsKt.last(strDrop);
        String str2 = str;
        int i3 = 0;
        while (true) {
            if (i3 < str2.length()) {
                char cCharAt = str2.charAt(i3);
                if (!(Character.isLetterOrDigit(cCharAt) && cCharAt < 128)) {
                    z = false;
                    break;
                }
                i3++;
            } else {
                z = true;
                break;
            }
        }
        if (!z) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        String strSubstring = strDrop.substring(1, i2 + 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        String strSubstring2 = strDrop.substring(i2 + 2, StringsKt.getLastIndex(strDrop));
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        char[] charArray = (strSubstring + strSubstring2).toCharArray();
        Intrinsics.checkNotNullExpressionValue(charArray, "toCharArray(...)");
        long jByteValue = 0;
        Iterator it = ArraysKt.take((byte[]) hmac.invoke(StringsKt.encodeToByteArray("kawaii-link-v2:" + str)), 4).iterator();
        String str3 = "substring(...)";
        while (it.hasNext()) {
            str3 = str3;
            jByteValue = (jByteValue << 8) | (((long) ((Number) it.next()).byteValue()) & 255);
        }
        long j = jByteValue;
        int[] iArr = new int[length];
        long j2 = j == 0 ? 2654435769L : j;
        int i4 = length - 1;
        long j3 = str3;
        while (i4 > 0) {
            j2 = (((((j2 ^ (j3 << 13)) & 4294967295L) ^ (j3 >>> 17)) & 4294967295L) ^ (j3 << 5)) & 4294967295L;
            long j4 = i4 + 1;
            iArr[i4] = (int) (j2 % j4);
            i4--;
            j3 = j4;
        }
        for (int i5 = 1; i5 < length; i5++) {
            char c = charArray[i5];
            charArray[i5] = charArray[iArr[i5]];
            charArray[iArr[i5]] = c;
        }
        if (length == 0) {
            return "";
        }
        int i6 = (int) (j % ((long) length));
        List listPlus = CollectionsKt.plus(ArraysKt.takeLast(charArray, i6), ArraysKt.dropLast(charArray, i6));
        char[] cArr = new char[length];
        int i7 = 0;
        int i8 = length - 1;
        int i9 = 0;
        for (Object obj : listPlus) {
            int i10 = i9;
            i9++;
            if (i10 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            char cCharValue = ((Character) obj).charValue();
            if ((((long) i10) + j) % 2 == 0) {
                int i11 = i7;
                i = i11;
                i7 = i11 + 1;
            } else {
                int i12 = i8;
                i = i12;
                i8 = i12 - 1;
            }
            cArr[i] = cCharValue;
        }
        return StringsKt.reversed(StringsKt.concatToString(cArr)).toString();
    }

    /* JADX INFO: compiled from: CompactCatalogCodec.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/security/CompactCatalogCodec$Embed.class */
    @StabilityInferred(parameters = 0)
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rÊ\u0001\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u001b"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/security/CompactCatalogCodec$Embed;", "", "keyId", "", "nonce", "", "ciphertext", "aad", "<init>", "(Ljava/lang/String;[B[B[B)V", "getKeyId", "()Ljava/lang/String;", "getNonce", "()[B", "getCiphertext", "getAad", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    public static final /* data */ class Embed {
        private final String keyId;
        private final byte[] nonce;
        private final byte[] ciphertext;
        private final byte[] aad;

        @JvmField
        private static int $stable;

        private String component1() {
            return this.keyId;
        }

        private byte[] component2() {
            return this.nonce;
        }

        private byte[] component3() {
            return this.ciphertext;
        }

        private byte[] component4() {
            return this.aad;
        }

        private static Embed copy(String keyId, byte[] nonce, byte[] ciphertext, byte[] aad) {
            Intrinsics.checkNotNullParameter(keyId, "keyId");
            Intrinsics.checkNotNullParameter(nonce, "nonce");
            Intrinsics.checkNotNullParameter(ciphertext, "ciphertext");
            Intrinsics.checkNotNullParameter(aad, "aad");
            return new Embed(keyId, nonce, ciphertext, aad);
        }

        public final String toString() {
            return "Embed(keyId=" + this.keyId + ", nonce=" + Arrays.toString(this.nonce) + ", ciphertext=" + Arrays.toString(this.ciphertext) + ", aad=" + Arrays.toString(this.aad) + ")";
        }

        public final int hashCode() {
            return (((((this.keyId.hashCode() * 31) + Arrays.hashCode(this.nonce)) * 31) + Arrays.hashCode(this.ciphertext)) * 31) + Arrays.hashCode(this.aad);
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Embed)) {
                return false;
            }
            Embed embed = (Embed) other;
            return Intrinsics.areEqual(this.keyId, embed.keyId) && Intrinsics.areEqual(this.nonce, embed.nonce) && Intrinsics.areEqual(this.ciphertext, embed.ciphertext) && Intrinsics.areEqual(this.aad, embed.aad);
        }

        public Embed(String keyId, byte[] nonce, byte[] ciphertext, byte[] aad) {
            Intrinsics.checkNotNullParameter(keyId, "keyId");
            Intrinsics.checkNotNullParameter(nonce, "nonce");
            Intrinsics.checkNotNullParameter(ciphertext, "ciphertext");
            Intrinsics.checkNotNullParameter(aad, "aad");
            this.keyId = keyId;
            this.nonce = nonce;
            this.ciphertext = ciphertext;
            this.aad = aad;
        }

        public final String getKeyId() {
            return this.keyId;
        }

        public final byte[] getNonce() {
            return this.nonce;
        }

        public final byte[] getCiphertext() {
            return this.ciphertext;
        }

        public final byte[] getAad() {
            return this.aad;
        }

        private static /* synthetic */ Embed copy$default$227646c1(Embed embed, String str, byte[] bArr, byte[] bArr2, byte[] bArr3, int i) {
            if ((i & 1) != 0) {
                str = embed.keyId;
            }
            if ((i & 2) != 0) {
                bArr = embed.nonce;
            }
            if ((i & 4) != 0) {
                bArr2 = embed.ciphertext;
            }
            if ((i & 8) != 0) {
                bArr3 = embed.aad;
            }
            String str2 = str;
            byte[] bArr4 = bArr;
            byte[] bArr5 = bArr2;
            byte[] bArr6 = bArr3;
            Intrinsics.checkNotNullParameter(str2, "keyId");
            Intrinsics.checkNotNullParameter(bArr4, "nonce");
            Intrinsics.checkNotNullParameter(bArr5, "ciphertext");
            Intrinsics.checkNotNullParameter(bArr6, "aad");
            return new Embed(str2, bArr4, bArr5, bArr6);
        }
    }

    public static Embed parseEmbed(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        List parts = StringsKt.split$default(value, new char[]{'.'}, false, 0, 6, (Object) null);
        if (!(parts.size() == 7 && Intrinsics.areEqual(parts.get(0), "kce1") && Intrinsics.areEqual(parts.get(2), "server") && Intrinsics.areEqual(parts.get(4), "embed"))) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (!(StringsKt.toLongOrNull((String) parts.get(3)) != null)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        byte[] nonce = Base64.decode$default(Base64.Default.getUrlSafe().withPadding(Base64.PaddingOption.ABSENT_OPTIONAL), (CharSequence) parts.get(5), 0, 0, 6, (Object) null);
        byte[] ciphertext = Base64.decode$default(Base64.Default.getUrlSafe().withPadding(Base64.PaddingOption.ABSENT_OPTIONAL), (CharSequence) parts.get(6), 0, 0, 6, (Object) null);
        if (nonce.length == 12 && ciphertext.length >= 16) {
            return new Embed((String) parts.get(1), nonce, ciphertext, StringsKt.encodeToByteArray("server:" + parts.get(3) + ":embed:v1"));
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }

    private static boolean equal(byte[] left, byte[] right) {
        Intrinsics.checkNotNullParameter(left, "left");
        Intrinsics.checkNotNullParameter(right, "right");
        if (left.length != right.length) {
            return false;
        }
        int difference = 0;
        IntIterator it = ArraysKt.getIndices(left).iterator();
        while (it.hasNext()) {
            int it2 = it.nextInt();
            difference |= left[it2] ^ right[it2];
        }
        return difference == 0;
    }

    public static String decoy(String value) throws IOException {
        Intrinsics.checkNotNullParameter(value, "value");
        String $this$filterTo$iv$iv = value;
        Appendable destination$iv$iv = new StringBuilder();
        int length = $this$filterTo$iv$iv.length();
        for (int index$iv$iv = 0; index$iv$iv < length; index$iv$iv++) {
            char element$iv$iv = $this$filterTo$iv$iv.charAt(index$iv$iv);
            if (Character.isLetterOrDigit(element$iv$iv)) {
                destination$iv$iv.append(element$iv$iv);
            }
        }
        return "https://playback.invalid/e/" + StringsKt.takeLast(((StringBuilder) destination$iv$iv).toString(), 24);
    }
}
