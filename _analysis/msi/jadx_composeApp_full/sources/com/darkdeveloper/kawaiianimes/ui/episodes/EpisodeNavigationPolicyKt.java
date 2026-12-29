package com.darkdeveloper.kawaiianimes.ui.episodes;

import com.darkdeveloper.kawaiianimes.domain.model.Episode;
import com.darkdeveloper.kawaiianimes.domain.model.WatchProgress;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: EpisodeNavigationPolicy.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/episodes/EpisodeNavigationPolicyKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\u001a \u0010\u0000\u001a\u0004\u0018\u00010\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u001a\"\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"resolveEpisodeResumeAction", "Lcom/darkdeveloper/kawaiianimes/ui/episodes/EpisodeResumeAction;", "episodes", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/Episode;", "latestProgress", "Lcom/darkdeveloper/kawaiianimes/domain/model/WatchProgress;", "filterEpisodesByNumber", "query", "", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension({"SMAP\nEpisodeNavigationPolicy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EpisodeNavigationPolicy.kt\ncom/darkdeveloper/kawaiianimes/ui/episodes/EpisodeNavigationPolicyKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,63:1\n296#2,2:64\n296#2,2:66\n777#2:82\n873#2,2:83\n2246#3,14:68\n*S KotlinDebug\n*F\n+ 1 EpisodeNavigationPolicy.kt\ncom/darkdeveloper/kawaiianimes/ui/episodes/EpisodeNavigationPolicyKt\n*L\n25#1:64,2\n26#1:66,2\n61#1:82\n61#1:83,2\n39#1:68,14\n*E\n"})
public final class EpisodeNavigationPolicyKt {
    public static final EpisodeResumeAction resolveEpisodeResumeAction(List<Episode> list, WatchProgress latestProgress) {
        Object obj;
        Object obj2;
        Object obj3;
        Intrinsics.checkNotNullParameter(list, "episodes");
        if (latestProgress == null) {
            return null;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            Object element$iv = it.next();
            if (((Episode) element$iv).getId() == latestProgress.getEpisodeId()) {
                obj = element$iv;
                break;
            }
        }
        Episode episode = (Episode) obj;
        if (episode == null) {
            Iterator<T> it2 = list.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    obj3 = null;
                    break;
                }
                Object element$iv2 = it2.next();
                if (((Episode) element$iv2).getNumber() == latestProgress.getEpisodeNumber()) {
                    obj3 = element$iv2;
                    break;
                }
            }
            episode = (Episode) obj3;
            if (episode == null) {
                return null;
            }
        }
        Episode currentEpisode = episode;
        if (!latestProgress.getCompleted()) {
            return new EpisodeResumeAction(currentEpisode, "Continuar capítulo " + currentEpisode.getNumber());
        }
        Iterator iterator$iv = SequencesKt.filter(CollectionsKt.asSequence(list), (v1) -> {
            return resolveEpisodeResumeAction$lambda$2(r1, v1);
        }).iterator();
        if (iterator$iv.hasNext()) {
            Object minElem$iv = iterator$iv.next();
            if (iterator$iv.hasNext()) {
                int minValue$iv = ((Episode) minElem$iv).getNumber();
                do {
                    Object e$iv = iterator$iv.next();
                    int v$iv = ((Episode) e$iv).getNumber();
                    if (minValue$iv > v$iv) {
                        minElem$iv = e$iv;
                        minValue$iv = v$iv;
                    }
                } while (iterator$iv.hasNext());
                obj2 = minElem$iv;
            } else {
                obj2 = minElem$iv;
            }
        } else {
            obj2 = null;
        }
        Episode nextEpisode = (Episode) obj2;
        return nextEpisode != null ? new EpisodeResumeAction(nextEpisode, "Ver siguiente capítulo " + nextEpisode.getNumber()) : new EpisodeResumeAction(currentEpisode, "Capítulo " + currentEpisode.getNumber() + " completado");
    }

    private static final boolean resolveEpisodeResumeAction$lambda$2(Episode $currentEpisode, Episode it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getNumber() > $currentEpisode.getNumber();
    }

    public static final List<Episode> filterEpisodesByNumber(List<Episode> list, String query) {
        Intrinsics.checkNotNullParameter(list, "episodes");
        Intrinsics.checkNotNullParameter(query, "query");
        if (StringsKt.isBlank(query)) {
            return list;
        }
        Integer intOrNull = StringsKt.toIntOrNull(query);
        if (intOrNull == null) {
            return CollectionsKt.emptyList();
        }
        int episodeNumber = intOrNull.intValue();
        List<Episode> $this$filterTo$iv$iv = list;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filterTo$iv$iv) {
            if (((Episode) element$iv$iv).getNumber() == episodeNumber) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        return (List) destination$iv$iv;
    }
}
