/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 */
package com.darkdeveloper.kawaiianimes.ui.anime.episodes;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeLanguage;
import com.darkdeveloper.kawaiianimes.domain.model.Episode;
import com.darkdeveloper.kawaiianimes.ui.anime.episodes.DownloadChoice;
import com.darkdeveloper.kawaiianimes.ui.anime.episodes.DownloadSource;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c1\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003JD\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u00052\u0018\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00050\u000eJ>\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u00052\u0018\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00050\u000e\u00ca\u0001\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0011"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/DownloadPlan;", "", "<init>", "()V", "numbersFor", "", "", "source", "Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/DownloadSource;", "language", "Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeLanguage;", "episodes", "Lcom/darkdeveloper/kawaiianimes/domain/model/Episode;", "languages", "", "choices", "Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/DownloadChoice;", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
@SourceDebugExtension(value={"SMAP\nDownloadSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DownloadSource.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/episodes/DownloadPlan\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,41:1\n777#2:42\n873#2,2:43\n1745#2:45\n1820#2,3:46\n777#2:49\n873#2,2:50\n777#2:52\n873#2:53\n2091#2,3:54\n874#2:57\n1745#2:58\n1820#2,2:59\n1822#2:62\n1#3:61\n*S KotlinDebug\n*F\n+ 1 DownloadSource.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/episodes/DownloadPlan\n*L\n23#1:42\n23#1:43,2\n23#1:45\n23#1:46,3\n26#1:49\n26#1:50,2\n35#1:52\n35#1:53\n35#1:54,3\n35#1:57\n36#1:58\n36#1:59,2\n36#1:62\n*E\n"})
public final class DownloadPlan {
    public static final DownloadPlan INSTANCE = new DownloadPlan();
    @JvmField
    private static int $stable;

    private DownloadPlan() {
    }

    /*
     * WARNING - void declaration
     */
    public static List<Integer> numbersFor(DownloadSource source, AnimeLanguage language, List<Episode> episodes, Map<Integer, ? extends List<? extends AnimeLanguage>> languages) {
        void $this$mapTo$iv$iv;
        Episode it;
        Object $this$filterTo$iv$iv;
        Intrinsics.checkNotNullParameter((Object)source, (String)"source");
        Intrinsics.checkNotNullParameter((Object)language, (String)"language");
        Intrinsics.checkNotNullParameter(episodes, (String)"episodes");
        Intrinsics.checkNotNullParameter(languages, (String)"languages");
        episodes = episodes;
        List<Episode> list = episodes;
        Object destination$iv$iv = new ArrayList();
        $this$filterTo$iv$iv = $this$filterTo$iv$iv.iterator();
        while ($this$filterTo$iv$iv.hasNext()) {
            Object element$iv$iv = $this$filterTo$iv$iv.next();
            it = (Episode)element$iv$iv;
            List list2 = languages.get(it.getId());
            if (list2 == null) {
                list2 = CollectionsKt.emptyList();
            }
            if (!list2.contains(language)) continue;
            destination$iv$iv.add(element$iv$iv);
        }
        Iterable $this$map$iv = (List)destination$iv$iv;
        $this$filterTo$iv$iv = $this$map$iv;
        destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            it = (Episode)item$iv$iv;
            language = destination$iv$iv;
            language.add(it.getNumber());
        }
        Iterable offered = (List)destination$iv$iv;
        destination$iv$iv = source;
        if (Intrinsics.areEqual((Object)destination$iv$iv, (Object)DownloadSource.All.INSTANCE)) {
            return CollectionsKt.sorted((Iterable)offered);
        }
        if (destination$iv$iv instanceof DownloadSource.Selected) {
            void var1_1;
            void $this$filterTo$iv$iv2;
            offered = offered;
            destination$iv$iv = offered;
            Collection destination$iv$iv2 = new ArrayList();
            for (Object element$iv$iv : $this$filterTo$iv$iv2) {
                void var2_3;
                int it2 = ((Number)element$iv$iv).intValue();
                if (!((DownloadSource.Selected)source).getNumbers().contains((int)var2_3)) continue;
                destination$iv$iv2.add(element$iv$iv);
            }
            return CollectionsKt.sorted((Iterable)((List)var1_1));
        }
        throw new NoWhenBranchMatchedException();
    }

    /*
     * WARNING - void declaration
     */
    public static List<DownloadChoice> choices(DownloadSource source, List<Episode> episodes, Map<Integer, ? extends List<? extends AnimeLanguage>> languages) {
        void $this$mapTo$iv$iv;
        Object object;
        AnimeLanguage language;
        Object $this$filterTo$iv$iv;
        Intrinsics.checkNotNullParameter(episodes, (String)"episodes");
        Intrinsics.checkNotNullParameter(languages, (String)"languages");
        Iterable iterable = (Iterable)AnimeLanguage.getEntries();
        Iterable iterable2 = iterable;
        Collection destination$iv$iv = new ArrayList();
        $this$filterTo$iv$iv = $this$filterTo$iv$iv.iterator();
        while ($this$filterTo$iv$iv.hasNext()) {
            boolean bl;
            Object element$iv$iv = $this$filterTo$iv$iv.next();
            language = (AnimeLanguage)((Object)element$iv$iv);
            Object $this$any$iv = languages.values();
            if (!($this$any$iv instanceof Collection) || !((Collection)$this$any$iv).isEmpty()) {
                $this$any$iv = $this$any$iv.iterator();
                while ($this$any$iv.hasNext()) {
                    object = $this$any$iv.next();
                    if (!(object = (List)object).contains((Object)language)) continue;
                    bl = true;
                    break;
                }
            } else {
                bl = false;
            }
            if (!bl) continue;
            destination$iv$iv.add(element$iv$iv);
        }
        destination$iv$iv = (List)destination$iv$iv;
        Iterable $this$map$iv = destination$iv$iv;
        $this$filterTo$iv$iv = $this$map$iv;
        destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            int n;
            language = (AnimeLanguage)((Object)item$iv$iv);
            object = destination$iv$iv;
            AnimeLanguage animeLanguage = language;
            if (source != null) {
                void it;
                AnimeLanguage animeLanguage2 = animeLanguage;
                int n2 = DownloadPlan.numbersFor((DownloadSource)it, language, episodes, languages).size();
                animeLanguage = animeLanguage2;
                n = n2;
            } else {
                n = 0;
            }
            int n3 = n;
            AnimeLanguage animeLanguage3 = animeLanguage;
            object.add((DownloadChoice)new DownloadChoice(animeLanguage3, n3));
        }
        return (List)iterable;
    }
}

