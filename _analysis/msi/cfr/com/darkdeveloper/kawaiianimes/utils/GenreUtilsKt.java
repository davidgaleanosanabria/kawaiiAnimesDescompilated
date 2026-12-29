/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.TuplesKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 */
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

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u000e\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002\"\u001a\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"genreSlugToName", "", "", "genreDisplayName", "slug", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension(value={"SMAP\nGenreUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GenreUtils.kt\ncom/darkdeveloper/kawaiianimes/utils/GenreUtilsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,64:1\n1#2:65\n*E\n"})
public final class GenreUtilsKt {
    private static final Map<String, String> genreSlugToName;

    public static final String genreDisplayName(String slug) {
        Intrinsics.checkNotNullParameter((Object)slug, (String)"slug");
        String string2 = genreSlugToName.get(slug);
        if (string2 == null) {
            String[] stringArray;
            CharSequence charSequence = (CharSequence)stringArray;
            String[] stringArray2 = new String[1];
            stringArray = stringArray2;
            stringArray2[0] = "-";
            string2 = CollectionsKt.joinToString$default((Iterable)StringsKt.split$default((CharSequence)charSequence, (String[])stringArray, (boolean)false, (int)0, (int)6, null), (CharSequence)" ", null, null, (int)0, null, GenreUtilsKt::genreDisplayName$lambda$0, (int)30, null);
        }
        return string2;
    }

    private static final CharSequence genreDisplayName$lambda$0(String word) {
        String string2;
        String string3;
        Intrinsics.checkNotNullParameter((Object)word, (String)"word");
        if (((CharSequence)string3).length() > 0) {
            char c = string3.charAt(0);
            c = Character.toUpperCase(c);
            String string4 = string3.substring(1);
            Intrinsics.checkNotNullExpressionValue((Object)string4, (String)"substring(...)");
            string3 = string4;
            string2 = c + string3;
        } else {
            string2 = string3;
        }
        return string2;
    }

    static {
        Pair[] pairArray = new Pair[40];
        Pair[] pairArray2 = pairArray;
        pairArray[0] = TuplesKt.to((Object)"accion", (Object)"Acci\u00f3n");
        pairArray2[1] = TuplesKt.to((Object)"artes-marciales", (Object)"Artes Marciales");
        pairArray2[2] = TuplesKt.to((Object)"aventura", (Object)"Aventura");
        pairArray2[3] = TuplesKt.to((Object)"ciencia-ficcion", (Object)"Ciencia Ficci\u00f3n");
        pairArray2[4] = TuplesKt.to((Object)"comedia", (Object)"Comedia");
        pairArray2[5] = TuplesKt.to((Object)"deportes", (Object)"Deportes");
        pairArray2[6] = TuplesKt.to((Object)"detectives", (Object)"Detectives");
        pairArray2[7] = TuplesKt.to((Object)"drama", (Object)"Drama");
        pairArray2[8] = TuplesKt.to((Object)"ecchi", (Object)"Ecchi");
        pairArray2[9] = TuplesKt.to((Object)"escolar", (Object)"Escolar");
        pairArray2[10] = TuplesKt.to((Object)"espacio", (Object)"Espacio");
        pairArray2[11] = TuplesKt.to((Object)"fantasia", (Object)"Fantas\u00eda");
        pairArray2[12] = TuplesKt.to((Object)"gore", (Object)"Gore");
        pairArray2[13] = TuplesKt.to((Object)"harem", (Object)"Harem");
        pairArray2[14] = TuplesKt.to((Object)"historico", (Object)"Hist\u00f3rico");
        pairArray2[15] = TuplesKt.to((Object)"horror", (Object)"Horror");
        pairArray2[16] = TuplesKt.to((Object)"isekai", (Object)"Isekai");
        pairArray2[17] = TuplesKt.to((Object)"josei", (Object)"Josei");
        pairArray2[18] = TuplesKt.to((Object)"juegos", (Object)"Juegos");
        pairArray2[19] = TuplesKt.to((Object)"mahou-shoujo", (Object)"Mahou Shoujo");
        pairArray2[20] = TuplesKt.to((Object)"mecha", (Object)"Mecha");
        pairArray2[21] = TuplesKt.to((Object)"militar", (Object)"Militar");
        pairArray2[22] = TuplesKt.to((Object)"misterio", (Object)"Misterio");
        pairArray2[23] = TuplesKt.to((Object)"mitologico", (Object)"Mitol\u00f3gico");
        pairArray2[24] = TuplesKt.to((Object)"musica", (Object)"Musica");
        pairArray2[25] = TuplesKt.to((Object)"parodia", (Object)"Parodia");
        pairArray2[26] = TuplesKt.to((Object)"psicologico", (Object)"Psicol\u00f3gico");
        pairArray2[27] = TuplesKt.to((Object)"recuentos-de-la-vida", (Object)"Recuentos De La Vida");
        pairArray2[28] = TuplesKt.to((Object)"romance", (Object)"Romance");
        pairArray2[29] = TuplesKt.to((Object)"samurais", (Object)"Samurais");
        pairArray2[30] = TuplesKt.to((Object)"seinen", (Object)"Seinen");
        pairArray2[31] = TuplesKt.to((Object)"shoujo", (Object)"Shoujo");
        pairArray2[32] = TuplesKt.to((Object)"shoujo-ai", (Object)"Shoujo Ai");
        pairArray2[33] = TuplesKt.to((Object)"shounen", (Object)"Shounen");
        pairArray2[34] = TuplesKt.to((Object)"shounen-ai", (Object)"Shounen Ai");
        pairArray2[35] = TuplesKt.to((Object)"sobrenatural", (Object)"Sobrenatural");
        pairArray2[36] = TuplesKt.to((Object)"soft-hentai", (Object)"Soft Hentai");
        pairArray2[37] = TuplesKt.to((Object)"super-poderes", (Object)"Super Poderes");
        pairArray2[38] = TuplesKt.to((Object)"suspenso", (Object)"Suspenso");
        pairArray2[39] = TuplesKt.to((Object)"vampiros", (Object)"Vampiros");
        genreSlugToName = MapsKt.mapOf((Pair[])pairArray2);
    }
}

