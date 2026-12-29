package com.darkdeveloper.kawaiianimes.data.repository;

import com.darkdeveloper.kawaiianimes.data.remote.dto.ProgressDeletionDto;
import com.darkdeveloper.kawaiianimes.data.remote.dto.WatchProgressDto;
import com.darkdeveloper.kawaiianimes.db.UserDataQueries;
import com.darkdeveloper.kawaiianimes.db.WatchProgressEntity;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: WatchProgressSync.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/WatchProgressSyncKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000:\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a^\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00072\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\fH\u0000\u001a\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¨\u0006\u0013"}, d2 = {"mergeRemoteWatchProgress", "", "queries", "Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries;", "userId", "", "progress", "", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/WatchProgressDto;", "deletions", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ProgressDeletionDto;", "pendingAnimes", "", "authoritativeSnapshot", "", "pendingEpisodes", "progressTimeKey", "", "value", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension({"SMAP\nWatchProgressSync.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatchProgressSync.kt\ncom/darkdeveloper/kawaiianimes/data/repository/WatchProgressSyncKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,38:1\n832#2:39\n862#2,2:40\n2199#2,2:42\n832#2:44\n862#2,2:45\n2199#2,2:47\n1#3:49\n*S KotlinDebug\n*F\n+ 1 WatchProgressSync.kt\ncom/darkdeveloper/kawaiianimes/data/repository/WatchProgressSyncKt\n*L\n18#1:39\n18#1:40,2\n18#1:42,2\n22#1:44\n22#1:45,2\n22#1:47,2\n*E\n"})
public final class WatchProgressSyncKt {
    public static final void mergeRemoteWatchProgress(UserDataQueries queries, int userId, List<WatchProgressDto> list, List<ProgressDeletionDto> list2, Set<Integer> set, boolean authoritativeSnapshot, Set<Integer> set2) {
        Intrinsics.checkNotNullParameter(queries, "queries");
        Intrinsics.checkNotNullParameter(list, "progress");
        Intrinsics.checkNotNullParameter(list2, "deletions");
        Intrinsics.checkNotNullParameter(set, "pendingAnimes");
        Intrinsics.checkNotNullParameter(set2, "pendingEpisodes");
        List<ProgressDeletionDto> $this$filterNotTo$iv$iv = list2;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filterNotTo$iv$iv) {
            if (!set.contains(Integer.valueOf(((ProgressDeletionDto) element$iv$iv).getAnimeId()))) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        for (ProgressDeletionDto it : (List) destination$iv$iv) {
            if (authoritativeSnapshot) {
                queries.deleteProgressByAnime(it.getAnimeId(), userId);
            } else {
                queries.deleteAnimeProgressBefore(it.getAnimeId(), userId, it.getDeletedAt());
            }
        }
        List<WatchProgressDto> $this$filterNotTo$iv$iv2 = list;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv2 : $this$filterNotTo$iv$iv2) {
            if (!set2.contains(Integer.valueOf(((WatchProgressDto) element$iv$iv2).getEpisodeId()))) {
                destination$iv$iv2.add(element$iv$iv2);
            }
        }
        for (WatchProgressDto p : (List) destination$iv$iv2) {
            WatchProgressEntity local = (WatchProgressEntity) queries.selectProgressByEpisode(p.getEpisodeId(), userId).executeAsOneOrNull();
            if (authoritativeSnapshot || local == null || progressTimeKey(p.getUpdatedAt()).compareTo(progressTimeKey(local.getUpdated_at())) >= 0) {
                queries.upsertProgress(p.getEpisodeId(), userId, p.getAnimeId(), p.getEpisodeNumber(), p.getPositionMs(), p.getDurationMs(), p.getCompleted(), p.getUpdatedAt());
            }
        }
    }

    private static final String progressTimeKey(String value) {
        String utc = StringsKt.removeSuffix(StringsKt.replace$default(StringsKt.trim(value).toString(), 'T', ' ', false, 4, (Object) null), "Z");
        String it = StringsKt.substringBefore$default(utc, '.', (String) null, 2, (Object) null);
        return (it.length() == 10 ? it + " 00:00:00" : it) + "." + StringsKt.take(StringsKt.padEnd(StringsKt.substringAfter(utc, '.', ""), 6, '0'), 6);
    }
}
