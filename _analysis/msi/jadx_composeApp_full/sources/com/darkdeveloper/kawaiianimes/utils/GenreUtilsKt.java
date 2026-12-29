package com.darkdeveloper.kawaiianimes.utils;

import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: GenreUtils.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/utils/GenreUtilsKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u000e\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002\"\u001a\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"genreSlugToName", "", "", "genreDisplayName", "slug", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension({"SMAP\nGenreUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GenreUtils.kt\ncom/darkdeveloper/kawaiianimes/utils/GenreUtilsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,64:1\n1#2:65\n*E\n"})
public final class GenreUtilsKt {
    private static final Map<String, String> genreSlugToName = MapsKt.mapOf(new Pair[]{TuplesKt.to("accion", "Acción"), TuplesKt.to("artes-marciales", "Artes Marciales"), TuplesKt.to("aventura", "Aventura"), TuplesKt.to("ciencia-ficcion", "Ciencia Ficción"), TuplesKt.to("comedia", "Comedia"), TuplesKt.to("deportes", "Deportes"), TuplesKt.to("detectives", "Detectives"), TuplesKt.to("drama", "Drama"), TuplesKt.to("ecchi", "Ecchi"), TuplesKt.to("escolar", "Escolar"), TuplesKt.to("espacio", "Espacio"), TuplesKt.to("fantasia", "Fantasía"), TuplesKt.to("gore", "Gore"), TuplesKt.to("harem", "Harem"), TuplesKt.to("historico", "Histórico"), TuplesKt.to("horror", "Horror"), TuplesKt.to("isekai", "Isekai"), TuplesKt.to("josei", "Josei"), TuplesKt.to("juegos", "Juegos"), TuplesKt.to("mahou-shoujo", "Mahou Shoujo"), TuplesKt.to("mecha", "Mecha"), TuplesKt.to("militar", "Militar"), TuplesKt.to("misterio", "Misterio"), TuplesKt.to("mitologico", "Mitológico"), TuplesKt.to("musica", "Musica"), TuplesKt.to("parodia", "Parodia"), TuplesKt.to("psicologico", "Psicológico"), TuplesKt.to("recuentos-de-la-vida", "Recuentos De La Vida"), TuplesKt.to("romance", "Romance"), TuplesKt.to("samurais", "Samurais"), TuplesKt.to("seinen", "Seinen"), TuplesKt.to("shoujo", "Shoujo"), TuplesKt.to("shoujo-ai", "Shoujo Ai"), TuplesKt.to("shounen", "Shounen"), TuplesKt.to("shounen-ai", "Shounen Ai"), TuplesKt.to("sobrenatural", "Sobrenatural"), TuplesKt.to("soft-hentai", "Soft Hentai"), TuplesKt.to("super-poderes", "Super Poderes"), TuplesKt.to("suspenso", "Suspenso"), TuplesKt.to("vampiros", "Vampiros")});

    public static final String genreDisplayName(String slug) {
        Intrinsics.checkNotNullParameter(slug, "slug");
        String str = genreSlugToName.get(slug);
        if (str != null) {
            return str;
        }
        return CollectionsKt.joinToString$default(StringsKt.split$default(slug, new String[]{"-"}, false, 0, 6, (Object) null), " ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, GenreUtilsKt::genreDisplayName$lambda$0, 30, (Object) null);
    }

    private static final CharSequence genreDisplayName$lambda$0(String word) {
        String str;
        Intrinsics.checkNotNullParameter(word, "word");
        if (word.length() > 0) {
            char upperCase = Character.toUpperCase(word.charAt(0));
            String strSubstring = word.substring(1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            str = upperCase + strSubstring;
        } else {
            str = word;
        }
        return str;
    }
}
