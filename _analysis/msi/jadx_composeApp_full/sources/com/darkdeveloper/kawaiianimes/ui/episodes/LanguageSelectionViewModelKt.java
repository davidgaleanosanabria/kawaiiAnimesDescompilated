package com.darkdeveloper.kawaiianimes.ui.episodes;

import com.darkdeveloper.kawaiianimes.domain.model.AnimeLanguage;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LanguageSelectionViewModel.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/episodes/LanguageSelectionViewModelKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\u001a,\u0010\u0000\u001a\u0004\u0018\u00010\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u0006H\u0000\u001a&\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u0001H\u0000¨\u0006\n"}, d2 = {"resolvePreferredAnimeLanguage", "Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeLanguage;", "animeLanguageCode", "", "globalLanguageCode", "availableLanguages", "", "orderByPreferredLanguage", "languages", "preferred", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension({"SMAP\nLanguageSelectionViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LanguageSelectionViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/episodes/LanguageSelectionViewModelKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,405:1\n1#2:406\n832#3:407\n862#3,2:408\n*S KotlinDebug\n*F\n+ 1 LanguageSelectionViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/episodes/LanguageSelectionViewModelKt\n*L\n403#1:407\n403#1:408,2\n*E\n"})
public final class LanguageSelectionViewModelKt {
    public static final AnimeLanguage resolvePreferredAnimeLanguage(String animeLanguageCode, String globalLanguageCode, List<? extends AnimeLanguage> list) {
        Intrinsics.checkNotNullParameter(list, "availableLanguages");
        for (String code : CollectionsKt.listOfNotNull(new String[]{animeLanguageCode, globalLanguageCode})) {
            AnimeLanguage.Companion companion = AnimeLanguage.INSTANCE;
            AnimeLanguage it = AnimeLanguage.Companion.fromCode(code);
            AnimeLanguage animeLanguage = (it == null || !list.contains(it)) ? null : it;
            AnimeLanguage animeLanguage2 = animeLanguage;
            if (animeLanguage != null) {
                return animeLanguage2;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final List<AnimeLanguage> orderByPreferredLanguage(List<? extends AnimeLanguage> list, AnimeLanguage preferred) {
        Intrinsics.checkNotNullParameter(list, "languages");
        if (preferred == null || !list.contains(preferred)) {
            return list;
        }
        List listListOf = CollectionsKt.listOf(preferred);
        List<? extends AnimeLanguage> $this$filterNot$iv = list;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filterNot$iv) {
            if (!(((AnimeLanguage) element$iv$iv) == preferred)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        return CollectionsKt.plus(listListOf, (List) destination$iv$iv);
    }
}
