/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.CharsKt
 *  kotlin.text.StringsKt
 */
package com.darkdeveloper.kawaiianimes.ui.auth;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u00c1\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\n\u001a\u00020\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00ca\u0001\f\b\f\u0012\b\b\r\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u000b"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/auth/EmailSuggestions;", "", "<init>", "()V", "LIMIT", "", "domains", "", "", "forInput", "input", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
@SourceDebugExtension(value={"SMAP\nEmailSuggestions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EmailSuggestions.kt\ncom/darkdeveloper/kawaiianimes/ui/auth/EmailSuggestions\n+ 2 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,30:1\n1111#2,2:31\n777#3:33\n873#3,2:34\n1745#3:36\n1820#3,3:37\n*S KotlinDebug\n*F\n+ 1 EmailSuggestions.kt\ncom/darkdeveloper/kawaiianimes/ui/auth/EmailSuggestions\n*L\n25#1:31,2\n27#1:33\n27#1:34,2\n27#1:36\n27#1:37,3\n*E\n"})
public final class EmailSuggestions {
    public static final EmailSuggestions INSTANCE = new EmailSuggestions();
    private static int LIMIT = 5;
    private static final List<String> domains;
    @JvmField
    private static int $stable;

    private EmailSuggestions() {
    }

    /*
     * WARNING - void declaration
     */
    public static List<String> forInput(String input) {
        void $this$mapTo$iv$iv;
        Iterator iterator;
        Iterable $this$filterTo$iv$iv;
        boolean bl;
        String local;
        int at;
        block5: {
            Intrinsics.checkNotNullParameter((Object)input, (String)"input");
            at = StringsKt.indexOf$default((CharSequence)((CharSequence)((Object)input)), (char)'@', (int)0, (boolean)false, (int)6, null);
            if (at <= 0 || at != StringsKt.lastIndexOf$default((CharSequence)((CharSequence)((Object)input)), (char)'@', (int)0, (boolean)false, (int)6, null)) {
                return CollectionsKt.emptyList();
            }
            String string2 = ((String)((Object)input)).substring(0, at);
            Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"substring(...)");
            local = string2;
            CharSequence $this$any$iv = string2;
            for (int i = 0; i < $this$any$iv.length(); ++i) {
                char c;
                char c2 = c = $this$any$iv.charAt(i);
                if (!CharsKt.isWhitespace((char)c)) continue;
                bl = true;
                break block5;
            }
            bl = false;
        }
        if (bl) {
            return CollectionsKt.emptyList();
        }
        String string3 = ((String)((Object)input)).substring(at + 1);
        Intrinsics.checkNotNullExpressionValue((Object)string3, (String)"substring(...)");
        String string4 = string3.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue((Object)string4, (String)"toLowerCase(...)");
        String typed = string4;
        input = domains;
        Iterable iterable = input;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filterTo$iv$iv) {
            String it = (String)element$iv$iv;
            if (!(StringsKt.startsWith$default((String)it, (String)typed, (boolean)false, (int)2, null) && !Intrinsics.areEqual((Object)it, (Object)typed))) continue;
            destination$iv$iv.add(element$iv$iv);
        }
        Iterator $this$map$iv = CollectionsKt.take((Iterable)((List)destination$iv$iv), (int)5);
        $this$filterTo$iv$iv = $this$map$iv;
        destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)((Object)iterator), (int)10));
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            Collection collection;
            String it = (String)((Object)collection);
            collection = destination$iv$iv;
            collection.add(local + "@" + it);
        }
        return (List)destination$iv$iv;
    }

    static {
        Object[] objectArray = new String[12];
        Object[] objectArray2 = objectArray;
        objectArray[0] = "gmail.com";
        objectArray2[1] = "hotmail.com";
        objectArray2[2] = "outlook.com";
        objectArray2[3] = "yahoo.com";
        objectArray2[4] = "icloud.com";
        objectArray2[5] = "live.com";
        objectArray2[6] = "outlook.es";
        objectArray2[7] = "hotmail.es";
        objectArray2[8] = "yahoo.es";
        objectArray2[9] = "protonmail.com";
        objectArray2[10] = "proton.me";
        objectArray2[11] = "msn.com";
        domains = CollectionsKt.listOf((Object[])objectArray2);
    }
}

