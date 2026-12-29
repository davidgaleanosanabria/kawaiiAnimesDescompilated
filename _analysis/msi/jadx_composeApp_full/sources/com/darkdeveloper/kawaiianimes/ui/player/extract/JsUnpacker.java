package com.darkdeveloper.kawaiianimes.ui.player.extract;

import androidx.compose.runtime.internal.StabilityInferred;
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

/* JADX INFO: compiled from: JsUnpacker.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/extract/JsUnpacker.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0010\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\n\u001a\u00020\u000bJ\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000eH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000Ê\u0001\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0013"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/player/extract/JsUnpacker;", "", "<init>", "()V", "PACKED_REGEX", "Lkotlin/text/Regex;", "EXTRACT_REGEX", "WORD_REGEX", "detect", "", "js", "", "unpack", "unbase", "", "str", "radix", "ALPHABET_62", "ALPHABET_95", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nJsUnpacker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JsUnpacker.kt\ncom/darkdeveloper/kawaiianimes/ui/player/extract/JsUnpacker\n+ 2 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,97:1\n1211#2,3:98\n1211#2,3:101\n*S KotlinDebug\n*F\n+ 1 JsUnpacker.kt\ncom/darkdeveloper/kawaiianimes/ui/player/extract/JsUnpacker\n*L\n80#1:98,3\n84#1:101,3\n*E\n"})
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
        Intrinsics.checkNotNullParameter(js, "js");
        return PACKED_REGEX.containsMatchIn(StringsKt.replace$default(js, " ", "", false, 4, (Object) null));
    }

    public static String unpack(String js) {
        Intrinsics.checkNotNullParameter(js, "js");
        MatchResult matchResultFind$default = Regex.find$default(EXTRACT_REGEX, js, 0, 2, (Object) null);
        if (matchResultFind$default == null) {
            return null;
        }
        List groups = matchResultFind$default.getGroupValues();
        if (groups.size() < 5) {
            return null;
        }
        String payload = StringsKt.replace$default((String) groups.get(1), "\\'", "'", false, 4, (Object) null);
        Integer intOrNull = StringsKt.toIntOrNull((String) groups.get(2));
        int radix = intOrNull != null ? intOrNull.intValue() : 36;
        Integer intOrNull2 = StringsKt.toIntOrNull((String) groups.get(3));
        if (intOrNull2 == null) {
            return null;
        }
        int count = intOrNull2.intValue();
        List symtab = StringsKt.split$default((CharSequence) groups.get(4), new String[]{"|"}, false, 0, 6, (Object) null);
        if (symtab.size() != count) {
            return null;
        }
        return WORD_REGEX.replace(payload, (v2) -> {
            return unpack$lambda$0(r2, r3, v2);
        });
    }

    private static int unbase(String str, int radix) {
        CharSequence charSequenceSubstring;
        if (radix <= 36) {
            Integer intOrNull = StringsKt.toIntOrNull(str, radix);
            if (intOrNull != null) {
                return intOrNull.intValue();
            }
            return -1;
        }
        if (radix <= 62) {
            charSequenceSubstring = ALPHABET_62.substring(0, radix);
            Intrinsics.checkNotNullExpressionValue(charSequenceSubstring, "substring(...)");
        } else {
            charSequenceSubstring = radix == 95 ? ALPHABET_95 : ALPHABET_62;
        }
        CharSequence alphabet = charSequenceSubstring;
        Map $this$unbase_u24lambda_u240 = MapsKt.createMapBuilder();
        CharSequence $this$forEachIndexed$iv = alphabet;
        int index$iv = 0;
        for (int i = 0; i < $this$forEachIndexed$iv.length(); i++) {
            char item$iv = $this$forEachIndexed$iv.charAt(i);
            int index = index$iv;
            index$iv++;
            $this$unbase_u24lambda_u240.put(Character.valueOf(item$iv), Integer.valueOf(index));
        }
        Map dict = MapsKt.build($this$unbase_u24lambda_u240);
        int result = 0;
        CharSequence $this$forEachIndexed$iv2 = StringsKt.reversed(str).toString();
        int index$iv2 = 0;
        for (int i2 = 0; i2 < $this$forEachIndexed$iv2.length(); i2++) {
            char item$iv2 = $this$forEachIndexed$iv2.charAt(i2);
            int i3 = index$iv2;
            index$iv2++;
            Integer num = (Integer) dict.get(Character.valueOf(item$iv2));
            if (num == null) {
                return -1;
            }
            int charVal = num.intValue();
            result += (int) (Math.pow(radix, i3) * ((double) charVal));
        }
        return result;
    }

    private static final CharSequence unpack$lambda$0(int $radix, List $symtab, MatchResult wordMatch) {
        String strSubstring;
        int iIntValue;
        Intrinsics.checkNotNullParameter(wordMatch, "wordMatch");
        String word = wordMatch.getValue();
        if ($radix <= 36) {
            Integer intOrNull = StringsKt.toIntOrNull(word, $radix);
            iIntValue = intOrNull != null ? intOrNull.intValue() : -1;
        } else {
            if ($radix <= 62) {
                strSubstring = ALPHABET_62.substring(0, $radix);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            } else {
                strSubstring = $radix == 95 ? ALPHABET_95 : ALPHABET_62;
            }
            String str = strSubstring;
            Map mapCreateMapBuilder = MapsKt.createMapBuilder();
            String str2 = str;
            int i = 0;
            for (int i2 = 0; i2 < str2.length(); i2++) {
                char cCharAt = str2.charAt(i2);
                int i3 = i;
                i++;
                mapCreateMapBuilder.put(Character.valueOf(cCharAt), Integer.valueOf(i3));
            }
            Map mapBuild = MapsKt.build(mapCreateMapBuilder);
            int iPow = 0;
            String string = StringsKt.reversed(word).toString();
            int i4 = 0;
            int i5 = 0;
            while (true) {
                if (i5 < string.length()) {
                    char cCharAt2 = string.charAt(i5);
                    int i6 = i4;
                    i4++;
                    Integer num = (Integer) mapBuild.get(Character.valueOf(cCharAt2));
                    if (num == null) {
                        iIntValue = -1;
                        break;
                    }
                    iPow += (int) (Math.pow($radix, i6) * ((double) num.intValue()));
                    i5++;
                } else {
                    iIntValue = iPow;
                    break;
                }
            }
        }
        int index = iIntValue;
        boolean z = index >= 0 && index < $symtab.size();
        if (z) {
            if (((CharSequence) $symtab.get(index)).length() > 0) {
                return (CharSequence) $symtab.get(index);
            }
        }
        return word;
    }
}
