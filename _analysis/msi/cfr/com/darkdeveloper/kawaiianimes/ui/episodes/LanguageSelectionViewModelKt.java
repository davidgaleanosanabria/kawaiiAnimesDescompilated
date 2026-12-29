/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 */
package com.darkdeveloper.kawaiianimes.ui.episodes;

import com.darkdeveloper.kawaiianimes.domain.model.AnimeLanguage;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\u001a,\u0010\u0000\u001a\u0004\u0018\u00010\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u0006H\u0000\u001a&\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u0001H\u0000\u00a8\u0006\n"}, d2={"resolvePreferredAnimeLanguage", "Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeLanguage;", "animeLanguageCode", "", "globalLanguageCode", "availableLanguages", "", "orderByPreferredLanguage", "languages", "preferred", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension(value={"SMAP\nLanguageSelectionViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LanguageSelectionViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/episodes/LanguageSelectionViewModelKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,405:1\n1#2:406\n832#3:407\n862#3,2:408\n*S KotlinDebug\n*F\n+ 1 LanguageSelectionViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/episodes/LanguageSelectionViewModelKt\n*L\n403#1:407\n403#1:408,2\n*E\n"})
public final class LanguageSelectionViewModelKt {
    public static final AnimeLanguage resolvePreferredAnimeLanguage(String animeLanguageCode, String globalLanguageCode, List<? extends AnimeLanguage> availableLanguages) {
        Object object;
        Intrinsics.checkNotNullParameter(availableLanguages, (String)"availableLanguages");
        Object[] objectArray = new String[2];
        Object[] objectArray2 = objectArray;
        objectArray[0] = object;
        objectArray2[1] = globalLanguageCode;
        for (String code : (Iterable)CollectionsKt.listOfNotNull((Object[])objectArray2)) {
            AnimeLanguage animeLanguage;
            AnimeLanguage animeLanguage2;
            AnimeLanguage animeLanguage3 = AnimeLanguage.Companion.fromCode((String)((Object)animeLanguage2));
            if (animeLanguage3 != null) {
                animeLanguage2 = animeLanguage3;
                AnimeLanguage it = animeLanguage3;
                animeLanguage = availableLanguages.contains(objectArray2) ? animeLanguage2 : null;
            } else {
                animeLanguage = animeLanguage2 = null;
            }
            if (animeLanguage == null) continue;
            return animeLanguage2;
        }
        return null;
    }

    /*
     * WARNING - void declaration
     */
    public static final List<AnimeLanguage> orderByPreferredLanguage(List<? extends AnimeLanguage> languages, AnimeLanguage preferred) {
        void var2_3;
        Iterator iterator;
        Intrinsics.checkNotNullParameter(languages, (String)"languages");
        if (preferred == null || !languages.contains((Object)preferred)) {
            return languages;
        }
        languages = languages;
        Collection collection = CollectionsKt.listOf((Object)((Object)preferred));
        Collection destination$iv$iv = new ArrayList();
        iterator = iterator.iterator();
        while (iterator.hasNext()) {
            void var3_4;
            Object element$iv$iv = iterator.next();
            AnimeLanguage animeLanguage = (AnimeLanguage)((Object)element$iv$iv);
            if (animeLanguage == preferred) continue;
            destination$iv$iv.add(var3_4);
        }
        return CollectionsKt.plus((Collection)collection, (Iterable)((List)var2_3));
    }
}

