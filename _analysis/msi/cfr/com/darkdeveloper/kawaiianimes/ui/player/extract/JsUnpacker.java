/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.collections.MapsKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.MatchResult
 *  kotlin.text.Regex
 *  kotlin.text.StringsKt
 */
package com.darkdeveloper.kawaiianimes.ui.player.extract;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u00c7\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0010\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\n\u001a\u00020\u000bJ\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000eH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000bX\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000bX\u0082T\u00a2\u0006\u0002\n\u0000\u00ca\u0001\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0013"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/extract/JsUnpacker;", "", "<init>", "()V", "PACKED_REGEX", "Lkotlin/text/Regex;", "EXTRACT_REGEX", "WORD_REGEX", "detect", "", "js", "", "unpack", "unbase", "", "str", "radix", "ALPHABET_62", "ALPHABET_95", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
@SourceDebugExtension(value={"SMAP\nJsUnpacker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JsUnpacker.kt\ncom/darkdeveloper/kawaiianimes/ui/player/extract/JsUnpacker\n+ 2 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,97:1\n1211#2,3:98\n1211#2,3:101\n*S KotlinDebug\n*F\n+ 1 JsUnpacker.kt\ncom/darkdeveloper/kawaiianimes/ui/player/extract/JsUnpacker\n*L\n80#1:98,3\n84#1:101,3\n*E\n"})
public final class JsUnpacker {
    public static final JsUnpacker INSTANCE = new JsUnpacker();
    private static final Regex PACKED_REGEX = new Regex("eval\\(function\\(p,a,c,k,e,[rd]");
    private static final Regex EXTRACT_REGEX = new Regex("\\}\\s*\\('([\\s\\S]*)',\\s*(.*?),\\s*(\\d+),\\s*'(.*?)'\\.split\\('\\|'\\)");
    private static final Regex WORD_REGEX = new Regex("\\b\\w+\\b");
    private static final String ALPHABET_62 = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String ALPHABET_95 = " !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~";
    @JvmField
    private static int $stable;

    private JsUnpacker() {
    }

    public static boolean detect(String js) {
        String string2;
        Intrinsics.checkNotNullParameter((Object)js, (String)"js");
        return PACKED_REGEX.containsMatchIn((CharSequence)StringsKt.replace$default((String)string2, (String)" ", (String)"", (boolean)false, (int)4, null));
    }

    /*
     * WARNING - void declaration
     */
    public static String unpack(String js) {
        Object object;
        void var2_2;
        void var1_1;
        void var3_3;
        Intrinsics.checkNotNullParameter((Object)js, (String)"js");
        MatchResult matchResult = Regex.find$default((Regex)EXTRACT_REGEX, (CharSequence)js, (int)0, (int)2, null);
        if (matchResult == null) {
            return null;
        }
        js = matchResult;
        Object groups = matchResult.getGroupValues();
        if (groups.size() < 5) {
            return null;
        }
        String payload = StringsKt.replace$default((String)((String)groups.get(1)), (String)"\\'", (String)"'", (boolean)false, (int)4, null);
        Integer n = StringsKt.toIntOrNull((String)((String)groups.get(2)));
        int radix = n != null ? n : 36;
        Integer n2 = StringsKt.toIntOrNull((String)((String)groups.get(3)));
        if (n2 == null) {
            return null;
        }
        int count = n2;
        CharSequence charSequence = (CharSequence)groups.get(4);
        String[] stringArray = new String[1];
        groups = stringArray;
        stringArray[0] = "|";
        Object symtab = StringsKt.split$default((CharSequence)charSequence, (String[])groups, (boolean)false, (int)0, (int)6, null);
        if (symtab.size() != var3_3) {
            return null;
        }
        return WORD_REGEX.replace((CharSequence)var1_1, arg_0 -> JsUnpacker.unpack$lambda$0((int)var2_2, (List)object, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    private static int unbase(String str, int radix) {
        void var3_6;
        String string2;
        int n;
        Map map2;
        String string3;
        if (radix <= 36) {
            Integer n2 = StringsKt.toIntOrNull((String)str, (int)radix);
            if (n2 != null) {
                return n2;
            }
            return -1;
        }
        if (radix <= 62) {
            String string4 = ALPHABET_62.substring(0, radix);
            string3 = string4;
            Intrinsics.checkNotNullExpressionValue((Object)string4, (String)"substring(...)");
        } else {
            string3 = radix == 95 ? ALPHABET_95 : ALPHABET_62;
        }
        String alphabet2 = string3;
        Map $this$unbase_u24lambda_u240 = map2 = MapsKt.createMapBuilder();
        CharSequence $this$forEachIndexed$iv = alphabet2;
        int index$iv = 0;
        for (n = 0; n < $this$forEachIndexed$iv.length(); ++n) {
            void char_;
            char item$iv = $this$forEachIndexed$iv.charAt(n);
            int n3 = index$iv++;
            char alphabet2 = item$iv;
            int index = n3;
            $this$unbase_u24lambda_u240.put(Character.valueOf((char)char_), index);
        }
        Map dict = MapsKt.build((Map)map2);
        int result2 = 0;
        CharSequence $this$forEachIndexed$iv2 = ((Object)StringsKt.reversed((CharSequence)string2)).toString();
        int index$iv2 = 0;
        for (int i = 0; i < $this$forEachIndexed$iv2.length(); ++i) {
            void char_;
            char item$iv = $this$forEachIndexed$iv2.charAt(i);
            int n4 = index$iv2++;
            n = item$iv;
            int i2 = n4;
            Integer n5 = (Integer)dict.get(Character.valueOf((char)char_));
            if (n5 == null) {
                return -1;
            }
            int charVal = n5;
            result2 += (int)(Math.pow(radix, i2) * (double)charVal);
        }
        return (int)var3_6;
    }

    /*
     * WARNING - void declaration
     */
    private static final CharSequence unpack$lambda$0(int $radix22, List $symtab, MatchResult wordMatch) {
        void var2_4;
        int index;
        block8: {
            Intrinsics.checkNotNullParameter((Object)wordMatch, (String)"wordMatch");
            String word = wordMatch.getValue();
            int n = $radix22;
            String $radix22 = word;
            if (n <= 36) {
                Integer n2 = StringsKt.toIntOrNull((String)$radix22, (int)n);
                v1 = n2 != null ? n2 : -1;
            } else {
                int n3;
                int n4;
                int n5;
                String string2;
                if (n <= 62) {
                    String string3 = ALPHABET_62.substring(0, n);
                    string2 = string3;
                    Intrinsics.checkNotNullExpressionValue((Object)string3, (String)"substring(...)");
                } else {
                    string2 = n == 95 ? ALPHABET_95 : ALPHABET_62;
                }
                Object object = string2;
                Map map2 = MapsKt.createMapBuilder();
                Object object2 = map2;
                CharSequence charSequence = (CharSequence)object;
                int n6 = 0;
                for (n5 = 0; n5 < charSequence.length(); ++n5) {
                    n4 = charSequence.charAt(n5);
                    int n7 = n6++;
                    int n8 = n4;
                    n3 = n7;
                    object2.put(Character.valueOf((char)n8), n3);
                }
                object = MapsKt.build((Map)map2);
                int n9 = 0;
                object2 = ((Object)StringsKt.reversed((CharSequence)$radix22)).toString();
                int n10 = 0;
                for (int $radix22 = 0; $radix22 < object2.length(); ++$radix22) {
                    n6 = object2.charAt($radix22);
                    int n11 = n10++;
                    n5 = n6;
                    n4 = n11;
                    Integer n12 = (Integer)object.get(Character.valueOf((char)n5));
                    if (n12 == null) {
                        v1 = -1;
                        break block8;
                    }
                    n3 = n12;
                    n9 += (int)(Math.pow(n, n4) * (double)n3);
                }
                v1 = index = n9;
            }
        }
        boolean bl = index >= 0 ? index < ((Collection)$symtab).size() : false;
        if (bl && ((CharSequence)$symtab.get(index)).length() > 0) {
            void var0_2;
            void var1_3;
            return (CharSequence)var1_3.get((int)var0_2);
        }
        return (CharSequence)var2_4;
    }
}

