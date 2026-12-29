/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.TuplesKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 */
package com.darkdeveloper.kawaiianimes.ui.genres;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.ui.genres.GenreEntry;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\f\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u00c7\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bJ\"\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u000e\u001a\u00020\bR\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00ca\u0001\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u000f"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/genres/GenreFilter;", "", "<init>", "()V", "accents", "", "", "normalize", "", "text", "filter", "", "Lcom/darkdeveloper/kawaiianimes/ui/genres/GenreEntry;", "entries", "query", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
@SourceDebugExtension(value={"SMAP\nGenreCatalog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GenreCatalog.kt\ncom/darkdeveloper/kawaiianimes/ui/genres/GenreFilter\n+ 2 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,51:1\n994#2:52\n1069#2,3:53\n777#3:56\n873#3,2:57\n*S KotlinDebug\n*F\n+ 1 GenreCatalog.kt\ncom/darkdeveloper/kawaiianimes/ui/genres/GenreFilter\n*L\n35#1:52\n35#1:53,3\n40#1:56\n40#1:57,2\n*E\n"})
public final class GenreFilter {
    public static final GenreFilter INSTANCE = new GenreFilter();
    private static final Map<Character, Character> accents;
    @JvmField
    private static int $stable;

    private GenreFilter() {
    }

    /*
     * WARNING - void declaration
     */
    public static String normalize(String text) {
        Collection collection;
        void $this$mapTo$iv$iv;
        Intrinsics.checkNotNullParameter((Object)text, (String)"text");
        String string2 = ((Object)StringsKt.trim((CharSequence)text)).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"toLowerCase(...)");
        Collection $this$map$iv = string2;
        CharSequence charSequence = $this$map$iv;
        Collection destination$iv$iv = new ArrayList($this$map$iv.length());
        for (int i = 0; i < $this$mapTo$iv$iv.length(); ++i) {
            void var3_3;
            void it;
            char item$iv$iv = $this$mapTo$iv$iv.charAt(i);
            Collection collection2 = destination$iv$iv;
            Character c = accents.get(Character.valueOf((char)it));
            collection2.add(Character.valueOf(c != null ? c.charValue() : var3_3));
        }
        return CollectionsKt.joinToString$default((Iterable)((List)collection), (CharSequence)"", null, null, (int)0, null, null, (int)62, null);
    }

    /*
     * WARNING - void declaration
     */
    public final List<GenreEntry> filter(List<GenreEntry> entries2, String query) {
        void var3_3;
        Iterator iterator;
        Intrinsics.checkNotNullParameter(entries2, (String)"entries");
        Intrinsics.checkNotNullParameter((Object)query, (String)"query");
        String needle = GenreFilter.normalize(query);
        if (((CharSequence)needle).length() == 0) {
            return entries2;
        }
        entries2 = entries2;
        Collection destination$iv$iv = new ArrayList();
        iterator = iterator.iterator();
        while (iterator.hasNext()) {
            Object element$iv$iv = iterator.next();
            GenreEntry it = (GenreEntry)element$iv$iv;
            if (!(StringsKt.contains$default((CharSequence)GenreFilter.normalize(it.getGenre().getName()), (CharSequence)needle, (boolean)false, (int)2, null) || StringsKt.contains$default((CharSequence)it.getGenre().getSlug(), (CharSequence)needle, (boolean)false, (int)2, null))) continue;
            destination$iv$iv.add(element$iv$iv);
        }
        return (List)var3_3;
    }

    static {
        Pair[] pairArray = new Pair[7];
        Pair[] pairArray2 = pairArray;
        pairArray[0] = TuplesKt.to((Object)Character.valueOf('\u00e1'), (Object)Character.valueOf('a'));
        pairArray2[1] = TuplesKt.to((Object)Character.valueOf('\u00e9'), (Object)Character.valueOf('e'));
        pairArray2[2] = TuplesKt.to((Object)Character.valueOf('\u00ed'), (Object)Character.valueOf('i'));
        pairArray2[3] = TuplesKt.to((Object)Character.valueOf('\u00f3'), (Object)Character.valueOf('o'));
        pairArray2[4] = TuplesKt.to((Object)Character.valueOf('\u00fa'), (Object)Character.valueOf('u'));
        pairArray2[5] = TuplesKt.to((Object)Character.valueOf('\u00fc'), (Object)Character.valueOf('u'));
        pairArray2[6] = TuplesKt.to((Object)Character.valueOf('\u00f1'), (Object)Character.valueOf('n'));
        accents = MapsKt.mapOf((Pair[])pairArray2);
    }
}

