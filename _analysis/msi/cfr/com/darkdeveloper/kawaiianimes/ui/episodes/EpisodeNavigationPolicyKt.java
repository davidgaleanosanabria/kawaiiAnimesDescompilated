/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.sequences.Sequence
 *  kotlin.sequences.SequencesKt
 *  kotlin.text.StringsKt
 */
package com.darkdeveloper.kawaiianimes.ui.episodes;

import com.darkdeveloper.kawaiianimes.domain.model.Episode;
import com.darkdeveloper.kawaiianimes.domain.model.WatchProgress;
import com.darkdeveloper.kawaiianimes.ui.episodes.EpisodeResumeAction;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\u001a \u0010\u0000\u001a\u0004\u0018\u00010\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u001a\"\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\b\u001a\u00020\t\u00a8\u0006\n"}, d2={"resolveEpisodeResumeAction", "Lcom/darkdeveloper/kawaiianimes/ui/episodes/EpisodeResumeAction;", "episodes", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/Episode;", "latestProgress", "Lcom/darkdeveloper/kawaiianimes/domain/model/WatchProgress;", "filterEpisodesByNumber", "query", "", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension(value={"SMAP\nEpisodeNavigationPolicy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EpisodeNavigationPolicy.kt\ncom/darkdeveloper/kawaiianimes/ui/episodes/EpisodeNavigationPolicyKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,63:1\n296#2,2:64\n296#2,2:66\n777#2:82\n873#2,2:83\n2246#3,14:68\n*S KotlinDebug\n*F\n+ 1 EpisodeNavigationPolicy.kt\ncom/darkdeveloper/kawaiianimes/ui/episodes/EpisodeNavigationPolicyKt\n*L\n25#1:64,2\n26#1:66,2\n61#1:82\n61#1:83,2\n39#1:68,14\n*E\n"})
public final class EpisodeNavigationPolicyKt {
    /*
     * WARNING - void declaration
     */
    public static final EpisodeResumeAction resolveEpisodeResumeAction(List<Episode> episodes, WatchProgress latestProgress) {
        Object v4;
        void var1_2;
        Iterable iterable;
        Episode episode;
        Object object;
        Object object2;
        block12: {
            Intrinsics.checkNotNullParameter(episodes, (String)"episodes");
            if (latestProgress == null) {
                return null;
            }
            object2 = (Iterable)episodes;
            object2 = object2.iterator();
            while (object2.hasNext()) {
                Object element$iv = object2.next();
                Episode episode2 = (Episode)element$iv;
                if (!(episode2.getId() == latestProgress.getEpisodeId())) continue;
                object = element$iv;
                break block12;
            }
            object = null;
        }
        if ((episode = (Episode)object) == null) {
            Object v2;
            block13: {
                iterable = (Iterable)episodes;
                for (Object element$iv : iterable) {
                    Episode episode3 = (Episode)element$iv;
                    if (!(episode3.getNumber() == latestProgress.getEpisodeNumber())) continue;
                    v2 = element$iv;
                    break block13;
                }
                v2 = null;
            }
            if ((episode = (Episode)v2) == null) {
                return null;
            }
        }
        Episode currentEpisode = episode;
        if (!var1_2.getCompleted()) {
            Episode episode4 = currentEpisode;
            return new EpisodeResumeAction(episode4, "Continuar cap\u00edtulo " + episode4.getNumber());
        }
        object2 = SequencesKt.filter((Sequence)CollectionsKt.asSequence((Iterable)((Iterable)episodes)), arg_0 -> EpisodeNavigationPolicyKt.resolveEpisodeResumeAction$lambda$2(currentEpisode, arg_0));
        Iterator iterator$iv = object2.iterator();
        if (!iterator$iv.hasNext()) {
            v4 = null;
        } else {
            Object minElem$iv = iterator$iv.next();
            if (!iterator$iv.hasNext()) {
                v4 = minElem$iv;
            } else {
                Object element$iv;
                element$iv = (Episode)minElem$iv;
                int minValue$iv = ((Episode)element$iv).getNumber();
                do {
                    Object e$iv;
                    int v$iv;
                    if (minValue$iv <= (v$iv = ((Episode)(episodes = (Episode)(e$iv = iterator$iv.next()))).getNumber())) continue;
                    minElem$iv = e$iv;
                    minValue$iv = v$iv;
                } while (iterator$iv.hasNext());
                v4 = minElem$iv;
            }
        }
        Episode nextEpisode = v4;
        if (nextEpisode != null) {
            Episode episode5;
            Episode episode6 = episode5;
            return new EpisodeResumeAction(episode6, "Ver siguiente cap\u00edtulo " + episode6.getNumber());
        }
        Iterable iterable2 = iterable;
        return new EpisodeResumeAction((Episode)((Object)iterable2), "Cap\u00edtulo " + ((Episode)((Object)iterable2)).getNumber() + " completado");
    }

    /*
     * WARNING - void declaration
     */
    public static final List<Episode> filterEpisodesByNumber(List<Episode> episodes, String query) {
        void var2_3;
        Iterator iterator;
        Intrinsics.checkNotNullParameter(episodes, (String)"episodes");
        Intrinsics.checkNotNullParameter((Object)query, (String)"query");
        if (StringsKt.isBlank((CharSequence)query)) {
            return episodes;
        }
        Integer n = StringsKt.toIntOrNull((String)query);
        if (n == null) {
            return CollectionsKt.emptyList();
        }
        int episodeNumber = n;
        episodes = episodes;
        Collection destination$iv$iv = new ArrayList();
        iterator = iterator.iterator();
        while (iterator.hasNext()) {
            void var3_4;
            Object element$iv$iv = iterator.next();
            Episode episode = (Episode)element$iv$iv;
            if (!(episode.getNumber() == episodeNumber)) continue;
            destination$iv$iv.add(var3_4);
        }
        return (List)var2_3;
    }

    /*
     * WARNING - void declaration
     */
    private static final boolean resolveEpisodeResumeAction$lambda$2(Episode $currentEpisode, Episode it) {
        Episode episode;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        return var1_1.getNumber() > episode.getNumber();
    }
}

