/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 */
package com.darkdeveloper.kawaiianimes.data.repository;

import com.darkdeveloper.kawaiianimes.data.remote.dto.ProgressDeletionDto;
import com.darkdeveloper.kawaiianimes.data.remote.dto.WatchProgressDto;
import com.darkdeveloper.kawaiianimes.db.UserDataQueries;
import com.darkdeveloper.kawaiianimes.db.WatchProgressEntity;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000:\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a^\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00072\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\fH\u0000\u001a\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0002\u00a8\u0006\u0013"}, d2={"mergeRemoteWatchProgress", "", "queries", "Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries;", "userId", "", "progress", "", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/WatchProgressDto;", "deletions", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ProgressDeletionDto;", "pendingAnimes", "", "authoritativeSnapshot", "", "pendingEpisodes", "progressTimeKey", "", "value", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension(value={"SMAP\nWatchProgressSync.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatchProgressSync.kt\ncom/darkdeveloper/kawaiianimes/data/repository/WatchProgressSyncKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,38:1\n832#2:39\n862#2,2:40\n2199#2,2:42\n832#2:44\n862#2,2:45\n2199#2,2:47\n1#3:49\n*S KotlinDebug\n*F\n+ 1 WatchProgressSync.kt\ncom/darkdeveloper/kawaiianimes/data/repository/WatchProgressSyncKt\n*L\n18#1:39\n18#1:40,2\n18#1:42,2\n22#1:44\n22#1:45,2\n22#1:47,2\n*E\n"})
public final class WatchProgressSyncKt {
    /*
     * WARNING - void declaration
     */
    public static final void mergeRemoteWatchProgress(UserDataQueries queries, int userId, List<WatchProgressDto> progress, List<ProgressDeletionDto> deletions, Set<Integer> pendingAnimes, boolean authoritativeSnapshot, Set<Integer> pendingEpisodes) {
        Iterator iterator;
        void var2_2;
        Object it;
        Object element$iv$iv;
        Object $this$filterNotTo$iv$iv;
        Intrinsics.checkNotNullParameter((Object)((Object)queries), (String)"queries");
        Intrinsics.checkNotNullParameter(progress, (String)"progress");
        Intrinsics.checkNotNullParameter(deletions, (String)"deletions");
        Intrinsics.checkNotNullParameter(pendingAnimes, (String)"pendingAnimes");
        Intrinsics.checkNotNullParameter(pendingEpisodes, (String)"pendingEpisodes");
        deletions = deletions;
        Collection<Object> destination$iv$iv = new ArrayList();
        $this$filterNotTo$iv$iv = $this$filterNotTo$iv$iv.iterator();
        while ($this$filterNotTo$iv$iv.hasNext()) {
            element$iv$iv = $this$filterNotTo$iv$iv.next();
            it = (ProgressDeletionDto)element$iv$iv;
            if (pendingAnimes.contains(((ProgressDeletionDto)it).getAnimeId())) continue;
            destination$iv$iv.add(element$iv$iv);
        }
        $this$filterNotTo$iv$iv = (List)destination$iv$iv;
        $this$filterNotTo$iv$iv = $this$filterNotTo$iv$iv.iterator();
        while ($this$filterNotTo$iv$iv.hasNext()) {
            destination$iv$iv = $this$filterNotTo$iv$iv.next();
            ProgressDeletionDto it2 = (ProgressDeletionDto)((Object)destination$iv$iv);
            if (authoritativeSnapshot) {
                queries.deleteProgressByAnime(it2.getAnimeId(), userId);
                continue;
            }
            queries.deleteAnimeProgressBefore(it2.getAnimeId(), userId, it2.getDeletedAt());
        }
        $this$filterNotTo$iv$iv = (Iterable)var2_2;
        destination$iv$iv = new ArrayList();
        iterator = iterator.iterator();
        while (iterator.hasNext()) {
            element$iv$iv = iterator.next();
            it = (WatchProgressDto)element$iv$iv;
            if (pendingEpisodes.contains(((WatchProgressDto)it).getEpisodeId())) continue;
            destination$iv$iv.add(element$iv$iv);
        }
        iterator = (List)destination$iv$iv;
        iterator = iterator.iterator();
        while (iterator.hasNext()) {
            Object t = iterator.next();
            WatchProgressDto p = (WatchProgressDto)t;
            WatchProgressEntity local = (WatchProgressEntity)queries.selectProgressByEpisode(p.getEpisodeId(), userId).executeAsOneOrNull();
            if (!authoritativeSnapshot && local != null && WatchProgressSyncKt.progressTimeKey(p.getUpdatedAt()).compareTo(WatchProgressSyncKt.progressTimeKey(local.getUpdated_at())) < 0) continue;
            queries.upsertProgress(p.getEpisodeId(), userId, p.getAnimeId(), p.getEpisodeNumber(), p.getPositionMs(), p.getDurationMs(), p.getCompleted(), p.getUpdatedAt());
        }
    }

    public static /* synthetic */ void mergeRemoteWatchProgress$default$4aa8f955(UserDataQueries userDataQueries, int n, List list, List list2, Set set, boolean bl, Set set2, int n2) {
        WatchProgressSyncKt.mergeRemoteWatchProgress(userDataQueries, n, list, list2, set, false, set2);
    }

    private static final String progressTimeKey(String value) {
        String string2;
        String string3;
        String utc = StringsKt.removeSuffix((String)StringsKt.replace$default((String)((Object)StringsKt.trim((CharSequence)value)).toString(), (char)'T', (char)' ', (boolean)false, (int)4, null), (CharSequence)"Z");
        String it = StringsKt.substringBefore$default((String)utc, (char)'.', null, (int)2, null);
        string3 = it.length() == 10 ? it + " 00:00:00" : string3;
        return string3 + "." + StringsKt.take((String)StringsKt.padEnd((String)StringsKt.substringAfter((String)string2, (char)'.', (String)""), (int)6, (char)'0'), (int)6);
    }
}

