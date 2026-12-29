package com.darkdeveloper.kawaiianimes.ui.genres;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: GenreCatalog.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/genres/GenreFilter.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\f\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bJ\"\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u000e\u001a\u00020\bR\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u000f"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/genres/GenreFilter;", "", "<init>", "()V", "accents", "", "", "normalize", "", "text", "filter", "", "Lcom/darkdeveloper/kawaiianimes/ui/genres/GenreEntry;", "entries", "query", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nGenreCatalog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GenreCatalog.kt\ncom/darkdeveloper/kawaiianimes/ui/genres/GenreFilter\n+ 2 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,51:1\n994#2:52\n1069#2,3:53\n777#3:56\n873#3,2:57\n*S KotlinDebug\n*F\n+ 1 GenreCatalog.kt\ncom/darkdeveloper/kawaiianimes/ui/genres/GenreFilter\n*L\n35#1:52\n35#1:53,3\n40#1:56\n40#1:57,2\n*E\n"})
public final class GenreFilter {
    public static final GenreFilter INSTANCE = new GenreFilter();
    private static final Map<Character, Character> accents = MapsKt.mapOf(new Pair[]{TuplesKt.to((char) 225, 'a'), TuplesKt.to((char) 233, 'e'), TuplesKt.to((char) 237, 'i'), TuplesKt.to((char) 243, 'o'), TuplesKt.to((char) 250, 'u'), TuplesKt.to((char) 252, 'u'), TuplesKt.to((char) 241, 'n')});

    @JvmField
    private static int $stable;

    private GenreFilter() {
    }

    public final List<GenreEntry> filter(List<GenreEntry> entries, String query) {
        Intrinsics.checkNotNullParameter(entries, "entries");
        Intrinsics.checkNotNullParameter(query, "query");
        String needle = normalize(query);
        if (needle.length() == 0) {
            return entries;
        }
        List<GenreEntry> $this$filterTo$iv$iv = entries;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filterTo$iv$iv) {
            GenreEntry it = (GenreEntry) element$iv$iv;
            if (StringsKt.contains$default(normalize(it.getGenre().getName()), needle, false, 2, (Object) null) || StringsKt.contains$default(it.getGenre().getSlug(), needle, false, 2, (Object) null)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        return (List) destination$iv$iv;
    }

    public static String normalize(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        CharSequence lowerCase = StringsKt.trim(text).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        CharSequence $this$map$iv = lowerCase;
        Collection destination$iv$iv = new ArrayList($this$map$iv.length());
        for (int i = 0; i < $this$map$iv.length(); i++) {
            char item$iv$iv = $this$map$iv.charAt(i);
            Character ch = accents.get(Character.valueOf(item$iv$iv));
            destination$iv$iv.add(Character.valueOf(ch != null ? ch.charValue() : item$iv$iv));
        }
        return CollectionsKt.joinToString$default((List) destination$iv$iv, "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }
}
