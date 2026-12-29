package com.darkdeveloper.kawaiianimes.ui.anime.episodes;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeLanguage;
import com.darkdeveloper.kawaiianimes.domain.model.Episode;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: DownloadSource.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/anime/episodes/DownloadPlan.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JD\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u00052\u0018\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00050\u000eJ>\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u00052\u0018\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00050\u000eÊ\u0001\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0011"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/DownloadPlan;", "", "<init>", "()V", "numbersFor", "", "", "source", "Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/DownloadSource;", "language", "Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeLanguage;", "episodes", "Lcom/darkdeveloper/kawaiianimes/domain/model/Episode;", "languages", "", "choices", "Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/DownloadChoice;", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nDownloadSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DownloadSource.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/episodes/DownloadPlan\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,41:1\n777#2:42\n873#2,2:43\n1745#2:45\n1820#2,3:46\n777#2:49\n873#2,2:50\n777#2:52\n873#2:53\n2091#2,3:54\n874#2:57\n1745#2:58\n1820#2,2:59\n1822#2:62\n1#3:61\n*S KotlinDebug\n*F\n+ 1 DownloadSource.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/episodes/DownloadPlan\n*L\n23#1:42\n23#1:43,2\n23#1:45\n23#1:46,3\n26#1:49\n26#1:50,2\n35#1:52\n35#1:53\n35#1:54,3\n35#1:57\n36#1:58\n36#1:59,2\n36#1:62\n*E\n"})
public final class DownloadPlan {
    public static final DownloadPlan INSTANCE = new DownloadPlan();

    @JvmField
    private static int $stable;

    private DownloadPlan() {
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static List<Integer> numbersFor(DownloadSource source, AnimeLanguage language, List<Episode> episodes, Map<Integer, ? extends List<? extends AnimeLanguage>> languages) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(language, "language");
        Intrinsics.checkNotNullParameter(episodes, "episodes");
        Intrinsics.checkNotNullParameter(languages, "languages");
        List<Episode> $this$filterTo$iv$iv = episodes;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filterTo$iv$iv) {
            Episode it = (Episode) element$iv$iv;
            List<? extends AnimeLanguage> listEmptyList = languages.get(Integer.valueOf(it.getId()));
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            if (listEmptyList.contains(language)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$map$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            Episode it2 = (Episode) item$iv$iv;
            destination$iv$iv2.add(Integer.valueOf(it2.getNumber()));
        }
        Iterable offered = (List) destination$iv$iv2;
        if (Intrinsics.areEqual(source, DownloadSource.All.INSTANCE)) {
            return CollectionsKt.sorted(offered);
        }
        if (!(source instanceof DownloadSource.Selected)) {
            throw new NoWhenBranchMatchedException();
        }
        Iterable $this$filterTo$iv$iv2 = offered;
        Collection destination$iv$iv3 = new ArrayList();
        for (Object element$iv$iv2 : $this$filterTo$iv$iv2) {
            int it3 = ((Number) element$iv$iv2).intValue();
            if (((DownloadSource.Selected) source).getNumbers().contains(Integer.valueOf(it3))) {
                destination$iv$iv3.add(element$iv$iv2);
            }
        }
        return CollectionsKt.sorted((List) destination$iv$iv3);
    }

    public static List<DownloadChoice> choices(DownloadSource source, List<Episode> episodes, Map<Integer, ? extends List<? extends AnimeLanguage>> languages) {
        int size;
        boolean z;
        Intrinsics.checkNotNullParameter(episodes, "episodes");
        Intrinsics.checkNotNullParameter(languages, "languages");
        Iterable $this$filterTo$iv$iv = AnimeLanguage.getEntries();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filterTo$iv$iv) {
            AnimeLanguage language = (AnimeLanguage) element$iv$iv;
            Iterable $this$any$iv = languages.values();
            if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                Iterator it = $this$any$iv.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = false;
                        break;
                    }
                    if (((List) it.next()).contains(language)) {
                        z = true;
                        break;
                    }
                }
            } else {
                z = false;
                break;
            }
            if (z) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$map$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            AnimeLanguage language2 = (AnimeLanguage) item$iv$iv;
            AnimeLanguage animeLanguage = language2;
            if (source != null) {
                animeLanguage = animeLanguage;
                size = numbersFor(source, language2, episodes, languages).size();
            } else {
                size = 0;
            }
            destination$iv$iv2.add(new DownloadChoice(animeLanguage, size));
        }
        return (List) destination$iv$iv2;
    }
}
