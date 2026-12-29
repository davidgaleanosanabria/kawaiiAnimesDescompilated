/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.collections.ArraysKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.IntIterator
 *  kotlin.io.encoding.Base64
 *  kotlin.io.encoding.Base64$PaddingOption
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 */
package com.darkdeveloper.kawaiianimes.data.security;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.Arrays;
import java.util.Collection;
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

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u00c1\u0002\u0018\u00002\u00020\u0001:\u0001\u0011B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\bJ\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0005J\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\tJ\u000e\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005\u00ca\u0001\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0012"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/security/CompactCatalogCodec;", "", "<init>", "()V", "decodeId", "", "value", "hmac", "Lkotlin/Function1;", "", "parseEmbed", "Lcom/darkdeveloper/kawaiianimes/data/security/CompactCatalogCodec$Embed;", "equal", "", "left", "right", "decoy", "Embed", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
@SourceDebugExtension(value={"SMAP\nCompactCatalogCodec.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CompactCatalogCodec.kt\ncom/darkdeveloper/kawaiianimes/data/security/CompactCatalogCodec\n+ 2 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,63:1\n1092#2,2:64\n441#2:74\n517#2,5:75\n2133#3,3:66\n2208#3,3:69\n2199#3,2:72\n*S KotlinDebug\n*F\n+ 1 CompactCatalogCodec.kt\ncom/darkdeveloper/kawaiianimes/data/security/CompactCatalogCodec\n*L\n13#1:64,2\n61#1:74\n61#1:75,5\n16#1:66,3\n36#1:69,3\n57#1:72,2\n*E\n"})
public final class CompactCatalogCodec {
    public static final CompactCatalogCodec INSTANCE = new CompactCatalogCodec();
    @JvmField
    private static int $stable;

    private CompactCatalogCodec() {
    }

    /*
     * WARNING - void declaration
     */
    public static String decodeId(String value, Function1<? super byte[], byte[]> hmac) {
        void var1_3;
        void var2_5;
        int index;
        boolean bl;
        String salt;
        int middle;
        int size;
        List payload;
        block11: {
            Intrinsics.checkNotNullParameter((Object)value, (String)"value");
            Intrinsics.checkNotNullParameter(hmac, (String)"hmac");
            if (!(StringsKt.startsWith$default((String)value, (String)"kp2:", (boolean)false, (int)2, null) && value.length() >= 7)) {
                String string2 = "Failed requirement.";
                throw new IllegalArgumentException(string2.toString());
            }
            payload = StringsKt.drop((String)value, (int)4);
            size = ((String)((Object)payload)).length() - 3;
            middle = size / 2;
            salt = "" + ((String)((Object)payload)).charAt(0) + ((String)((Object)payload)).charAt(middle + 1) + StringsKt.last((CharSequence)((CharSequence)((Object)payload)));
            CharSequence $this$all$iv = salt;
            for (int i = 0; i < $this$all$iv.length(); ++i) {
                char c;
                char it = c = $this$all$iv.charAt(i);
                if (Character.isLetterOrDigit(c) && it < '\u0080') continue;
                bl = false;
                break block11;
            }
            bl = true;
        }
        if (!bl) {
            payload = "Failed requirement.";
            throw new IllegalArgumentException(payload.toString());
        }
        String string3 = ((String)((Object)payload)).substring(1, middle + 1);
        Intrinsics.checkNotNullExpressionValue((Object)string3, (String)"substring(...)");
        String string4 = ((String)((Object)payload)).substring(middle + 2, StringsKt.getLastIndex((CharSequence)((CharSequence)((Object)payload))));
        Intrinsics.checkNotNullExpressionValue((Object)string4, (String)"substring(...)");
        char[] cArray = (string3 + string4).toCharArray();
        Intrinsics.checkNotNullExpressionValue((Object)cArray, (String)"toCharArray(...)");
        char[] mixed = cArray;
        byte[] byArray = (byte[])hmac.invoke((Object)StringsKt.encodeToByteArray((String)("kawaii-link-v2:" + salt)));
        payload = (List)byArray;
        Iterable $this$fold$iv = ArraysKt.take((byte[])byArray, (int)4);
        long accumulator$iv = 0L;
        for (Object element$iv : $this$fold$iv) {
            byte by = ((Number)element$iv).byteValue();
            long l = accumulator$iv;
            accumulator$iv = l << 8 | (long)by & 0xFFL;
        }
        long seed = accumulator$iv;
        int[] swaps = new int[size];
        long state2 = seed == 0L ? 2654435769L : seed;
        for (index = size - 1; index > 0; --index) {
            long l = state2;
            state2 = (l ^ l << 13) & 0xFFFFFFFFL;
            state2 = (state2 ^ state2 >>> 17) & 0xFFFFFFFFL;
            state2 = (state2 ^ state2 << 5) & 0xFFFFFFFFL;
            swaps[index] = (int)(state2 % (long)(index + 1));
        }
        for (index = 1; index < size; ++index) {
            char temporary = mixed[index];
            mixed[index] = mixed[swaps[index]];
            mixed[swaps[index]] = temporary;
        }
        if (size == 0) {
            return "";
        }
        int rotation = (int)(seed % (long)size);
        List woven = CollectionsKt.plus((Collection)ArraysKt.takeLast((char[])mixed, (int)rotation), (Iterable)ArraysKt.dropLast((char[])mixed, (int)rotation));
        char[] reversed = new char[size];
        int left = 0;
        void right = var2_5 - true;
        Iterable $this$forEachIndexed$iv = woven;
        int index$iv = 0;
        for (Object item$iv2 : $this$forEachIndexed$iv) {
            void character;
            if ((mixed = index$iv++) < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            char item$iv2 = ((Character)item$iv2).charValue();
            int index2 = mixed;
            if (((long)index2 + seed) % 2L == 0L) {
                var5_11 = left;
                left = var5_11 + 1;
                v6 = var5_11;
            } else {
                var5_11 = right;
                right = var5_11 + -1;
                v6 = var5_11;
            }
            reversed[v6] = character;
        }
        return ((Object)StringsKt.reversed((CharSequence)StringsKt.concatToString((char[])var1_3))).toString();
    }

    /*
     * WARNING - void declaration
     */
    public static Embed parseEmbed(String value) {
        Object object;
        void var2_4;
        Intrinsics.checkNotNullParameter((Object)value, (String)"value");
        char[] cArray = new char[1];
        char[] cArray2 = cArray;
        cArray[0] = 46;
        Object parts = StringsKt.split$default((CharSequence)value, (char[])cArray2, (boolean)false, (int)0, (int)6, null);
        if (!(parts.size() == 7 && Intrinsics.areEqual(parts.get(0), (Object)"kce1") && Intrinsics.areEqual(parts.get(2), (Object)"server") && Intrinsics.areEqual(parts.get(4), (Object)"embed"))) {
            String string2 = "Failed requirement.";
            throw new IllegalArgumentException(string2.toString());
        }
        if (!(StringsKt.toLongOrNull((String)((String)parts.get(3))) != null)) {
            String string3 = "Failed requirement.";
            throw new IllegalArgumentException(string3.toString());
        }
        byte[] nonce = Base64.decode$default((Base64)Base64.Default.getUrlSafe().withPadding(Base64.PaddingOption.ABSENT_OPTIONAL), (CharSequence)((CharSequence)parts.get(5)), (int)0, (int)0, (int)6, null);
        byte[] ciphertext = Base64.decode$default((Base64)Base64.Default.getUrlSafe().withPadding(Base64.PaddingOption.ABSENT_OPTIONAL), (CharSequence)((CharSequence)parts.get(6)), (int)0, (int)0, (int)6, null);
        if (!(nonce.length == 12 && ciphertext.length >= 16)) {
            parts = "Failed requirement.";
            throw new IllegalArgumentException(parts.toString());
        }
        return new Embed((String)parts.get(1), (byte[])cArray2, (byte[])var2_4, StringsKt.encodeToByteArray((String)("server:" + object.get(3) + ":embed:v1")));
    }

    /*
     * WARNING - void declaration
     */
    private static boolean equal(byte[] left, byte[] right) {
        void var2_2;
        Intrinsics.checkNotNullParameter((Object)left, (String)"left");
        Intrinsics.checkNotNullParameter((Object)right, (String)"right");
        if (left.length != right.length) {
            return false;
        }
        int difference = 0;
        Object object = (Iterable)ArraysKt.getIndices((byte[])left);
        object = object.iterator();
        while (object.hasNext()) {
            int n;
            int it = n = ((IntIterator)object).nextInt();
            difference |= left[it] ^ right[it];
        }
        return var2_2 == false;
    }

    /*
     * WARNING - void declaration
     */
    public static String decoy(String value) {
        void var1_1;
        String $this$filterTo$iv$iv;
        Intrinsics.checkNotNullParameter((Object)value, (String)"value");
        value = value;
        Appendable destination$iv$iv = new StringBuilder();
        int n = $this$filterTo$iv$iv.length();
        for (int index$iv$iv = 0; index$iv$iv < n; ++index$iv$iv) {
            char element$iv$iv;
            char c = element$iv$iv = $this$filterTo$iv$iv.charAt(index$iv$iv);
            if (!Character.isLetterOrDigit(element$iv$iv)) continue;
            destination$iv$iv.append(element$iv$iv);
        }
        return "https://playback.invalid/e/" + StringsKt.takeLast((String)((StringBuilder)var1_1).toString(), (int)24);
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u00a2\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0013\u001a\u00020\u0005H\u00c6\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005H\u00c6\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019H\u00d6\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0003H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r\u00ca\u0001\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006\u001b"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/security/CompactCatalogCodec$Embed;", "", "keyId", "", "nonce", "", "ciphertext", "aad", "<init>", "(Ljava/lang/String;[B[B[B)V", "getKeyId", "()Ljava/lang/String;", "getNonce", "()[B", "getCiphertext", "getAad", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @StabilityInferred(parameters=0)
    public static final class Embed {
        private final String keyId;
        private final byte[] nonce;
        private final byte[] ciphertext;
        private final byte[] aad;
        @JvmField
        private static int $stable;

        /*
         * WARNING - void declaration
         */
        public Embed(String keyId, byte[] nonce, byte[] ciphertext, byte[] aad) {
            void var3_3;
            void var2_2;
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)keyId, (String)"keyId");
            Intrinsics.checkNotNullParameter((Object)nonce, (String)"nonce");
            Intrinsics.checkNotNullParameter((Object)ciphertext, (String)"ciphertext");
            Intrinsics.checkNotNullParameter((Object)aad, (String)"aad");
            this.keyId = var1_1;
            this.nonce = var2_2;
            this.ciphertext = var3_3;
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

        /*
         * WARNING - void declaration
         */
        private static Embed copy(String keyId, byte[] nonce, byte[] ciphertext, byte[] aad) {
            void var3_3;
            void var2_2;
            void var1_1;
            String string2;
            Intrinsics.checkNotNullParameter((Object)keyId, (String)"keyId");
            Intrinsics.checkNotNullParameter((Object)nonce, (String)"nonce");
            Intrinsics.checkNotNullParameter((Object)ciphertext, (String)"ciphertext");
            Intrinsics.checkNotNullParameter((Object)aad, (String)"aad");
            return new Embed(string2, (byte[])var1_1, (byte[])var2_2, (byte[])var3_3);
        }

        private static /* synthetic */ Embed copy$default$227646c1(Embed object, String object2, byte[] byArray, byte[] byArray2, byte[] byArray3, int n) {
            if ((n & 1) != 0) {
                object2 = ((Embed)object).keyId;
            }
            if ((n & 2) != 0) {
                byArray = ((Embed)object).nonce;
            }
            if ((n & 4) != 0) {
                byArray2 = ((Embed)object).ciphertext;
            }
            if ((n & 8) != 0) {
                byArray3 = ((Embed)object).aad;
            }
            String string2 = object2;
            byte[] byArray4 = byArray;
            byte[] byArray5 = byArray2;
            byArray2 = byArray3;
            byArray = byArray5;
            object2 = byArray4;
            object = string2;
            Intrinsics.checkNotNullParameter((Object)string2, (String)"keyId");
            Intrinsics.checkNotNullParameter((Object)object2, (String)"nonce");
            Intrinsics.checkNotNullParameter((Object)byArray, (String)"ciphertext");
            Intrinsics.checkNotNullParameter((Object)byArray2, (String)"aad");
            return new Embed((String)object, (byte[])object2, byArray, byArray2);
        }

        public final String toString() {
            return "Embed(keyId=" + this.keyId + ", nonce=" + Arrays.toString(this.nonce) + ", ciphertext=" + Arrays.toString(this.ciphertext) + ", aad=" + Arrays.toString(this.aad) + ")";
        }

        public final int hashCode() {
            int n = this.keyId.hashCode();
            n = n * 31 + Arrays.hashCode(this.nonce);
            n = n * 31 + Arrays.hashCode(this.ciphertext);
            n = n * 31 + Arrays.hashCode(this.aad);
            return n;
        }

        public final boolean equals(Object other) {
            Embed embed;
            if (this == other) {
                return true;
            }
            if (!(other instanceof Embed)) {
                return false;
            }
            embed = embed;
            if (!Intrinsics.areEqual((Object)this.keyId, (Object)embed.keyId)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.nonce, (Object)embed.nonce)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.ciphertext, (Object)embed.ciphertext)) {
                return false;
            }
            return Intrinsics.areEqual((Object)this.aad, (Object)embed.aad);
        }
    }
}

