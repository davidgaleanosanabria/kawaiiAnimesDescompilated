package com.darkdeveloper.kawaiianimes.data.mappers;

import com.darkdeveloper.kawaiianimes.db.AnimeEntity;
import com.darkdeveloper.kawaiianimes.db.DownloadedEpisodeEntity;
import com.darkdeveloper.kawaiianimes.db.EpisodeEntity;
import com.darkdeveloper.kawaiianimes.db.PlayerEntity;
import com.darkdeveloper.kawaiianimes.db.ServerEntity;
import com.darkdeveloper.kawaiianimes.db.WatchProgressEntity;
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeStatus;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeType;
import com.darkdeveloper.kawaiianimes.domain.model.DownloadStatus;
import com.darkdeveloper.kawaiianimes.domain.model.DownloadedEpisode;
import com.darkdeveloper.kawaiianimes.domain.model.Episode;
import com.darkdeveloper.kawaiianimes.domain.model.Player;
import com.darkdeveloper.kawaiianimes.domain.model.Server;
import com.darkdeveloper.kawaiianimes.domain.model.WatchProgress;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: EntityMappers.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/mappers/EntityMappersKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u00004\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0000\u001a\u00020\u0003*\u00020\u0004\u001a\n\u0010\u0000\u001a\u00020\u0005*\u00020\u0006\u001a\n\u0010\u0000\u001a\u00020\u0007*\u00020\b\u001a\n\u0010\u0000\u001a\u00020\t*\u00020\n\u001a\n\u0010\u0000\u001a\u00020\u000b*\u00020\f¨\u0006\r"}, d2 = {"toDomain", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "Lcom/darkdeveloper/kawaiianimes/db/AnimeEntity;", "Lcom/darkdeveloper/kawaiianimes/domain/model/Episode;", "Lcom/darkdeveloper/kawaiianimes/db/EpisodeEntity;", "Lcom/darkdeveloper/kawaiianimes/domain/model/Player;", "Lcom/darkdeveloper/kawaiianimes/db/PlayerEntity;", "Lcom/darkdeveloper/kawaiianimes/domain/model/Server;", "Lcom/darkdeveloper/kawaiianimes/db/ServerEntity;", "Lcom/darkdeveloper/kawaiianimes/domain/model/WatchProgress;", "Lcom/darkdeveloper/kawaiianimes/db/WatchProgressEntity;", "Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadedEpisode;", "Lcom/darkdeveloper/kawaiianimes/db/DownloadedEpisodeEntity;", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension({"SMAP\nEntityMappers.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EntityMappers.kt\ncom/darkdeveloper/kawaiianimes/data/mappers/EntityMappersKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,114:1\n1745#2:115\n1820#2,3:116\n777#2:119\n873#2,2:120\n1801#2,10:122\n2199#2:132\n2200#2:134\n1811#2:135\n1#3:133\n*S KotlinDebug\n*F\n+ 1 EntityMappers.kt\ncom/darkdeveloper/kawaiianimes/data/mappers/EntityMappersKt\n*L\n45#1:115\n45#1:116,3\n45#1:119\n45#1:120,2\n52#1:122,10\n52#1:132\n52#1:134\n52#1:135\n52#1:133\n*E\n"})
public final class EntityMappersKt {
    public static final Anime toDomain(AnimeEntity $this$toDomain) {
        List listEmptyList;
        List listEmptyList2;
        Iterable iterableSplit$default;
        Iterable iterableSplit$default2;
        Intrinsics.checkNotNullParameter($this$toDomain, "<this>");
        int id = $this$toDomain.getId();
        String name = $this$toDomain.getName();
        String name_alternative = $this$toDomain.getName_alternative();
        String banner = $this$toDomain.getBanner();
        String poster = $this$toDomain.getPoster();
        String overview = $this$toDomain.getOverview();
        String aired = $this$toDomain.getAired();
        AnimeType.Companion companion = AnimeType.INSTANCE;
        AnimeType animeTypeFromString = AnimeType.Companion.fromString($this$toDomain.getType());
        AnimeStatus.Companion companion2 = AnimeStatus.INSTANCE;
        AnimeStatus animeStatusFromInt = AnimeStatus.Companion.fromInt($this$toDomain.getStatus());
        String genres = $this$toDomain.getGenres();
        if (genres == null || (iterableSplit$default2 = StringsKt.split$default(genres, new String[]{","}, false, 0, 6, (Object) null)) == null) {
            listEmptyList = CollectionsKt.emptyList();
        } else {
            Iterable $this$map$iv = iterableSplit$default2;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                String it = (String) item$iv$iv;
                destination$iv$iv.add(StringsKt.trim(it).toString());
            }
            Iterable $this$filter$iv = (List) destination$iv$iv;
            Collection destination$iv$iv2 = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                if (((String) element$iv$iv).length() > 0) {
                    destination$iv$iv2.add(element$iv$iv);
                }
            }
            ArrayList arrayList = (List) destination$iv$iv2;
            id = id;
            name = name;
            name_alternative = name_alternative;
            banner = banner;
            poster = poster;
            overview = overview;
            aired = aired;
            animeTypeFromString = animeTypeFromString;
            animeStatusFromInt = animeStatusFromInt;
            listEmptyList = arrayList;
        }
        String rating = $this$toDomain.getRating();
        double vote_average = $this$toDomain.getVote_average();
        String season = $this$toDomain.getSeason();
        int broadcast = $this$toDomain.getBroadcast();
        Integer prequel = $this$toDomain.getPrequel();
        Integer sequel = $this$toDomain.getSequel();
        String related = $this$toDomain.getRelated();
        if (related == null || (iterableSplit$default = StringsKt.split$default(related, new String[]{","}, false, 0, 6, (Object) null)) == null) {
            listEmptyList2 = CollectionsKt.emptyList();
        } else {
            Iterable $this$mapNotNull$iv = iterableSplit$default;
            List list = listEmptyList;
            AnimeStatus animeStatus = animeStatusFromInt;
            AnimeType animeType = animeTypeFromString;
            String str = aired;
            String str2 = overview;
            String str3 = poster;
            String str4 = banner;
            String str5 = name_alternative;
            String str6 = name;
            int i = id;
            Collection destination$iv$iv3 = new ArrayList();
            Iterator it2 = $this$mapNotNull$iv.iterator();
            while (it2.hasNext()) {
                Integer intOrNull = StringsKt.toIntOrNull(StringsKt.trim((String) it2.next()).toString());
                if (intOrNull != null) {
                    destination$iv$iv3.add(intOrNull);
                }
            }
            ArrayList arrayList2 = (List) destination$iv$iv3;
            id = i;
            name = str6;
            name_alternative = str5;
            banner = str4;
            poster = str3;
            overview = str2;
            aired = str;
            animeTypeFromString = animeType;
            animeStatusFromInt = animeStatus;
            listEmptyList = list;
            rating = rating;
            vote_average = vote_average;
            season = season;
            broadcast = broadcast;
            prequel = prequel;
            sequel = sequel;
            listEmptyList2 = arrayList2;
        }
        return new Anime(id, name, name_alternative, banner, poster, overview, aired, animeTypeFromString, animeStatusFromInt, listEmptyList, rating, vote_average, season, broadcast, prequel, sequel, listEmptyList2, $this$toDomain.getViews(), $this$toDomain.getUpdated_at(), 0, 524288);
    }

    public static final Episode toDomain(EpisodeEntity $this$toDomain) {
        Intrinsics.checkNotNullParameter($this$toDomain, "<this>");
        return new Episode($this$toDomain.getId(), $this$toDomain.getNumber(), $this$toDomain.getAnime_id(), $this$toDomain.getCreated_at(), $this$toDomain.getAd_rewarded(), $this$toDomain.getUpdated_at());
    }

    public static final Player toDomain(PlayerEntity $this$toDomain) {
        Intrinsics.checkNotNullParameter($this$toDomain, "<this>");
        return new Player($this$toDomain.getId(), $this$toDomain.getLink(), $this$toDomain.getLanguage(), $this$toDomain.getServer_id(), $this$toDomain.getEpisode_id(), $this$toDomain.getUpdated_at());
    }

    public static final Server toDomain(ServerEntity $this$toDomain) {
        Intrinsics.checkNotNullParameter($this$toDomain, "<this>");
        return new Server($this$toDomain.getId(), $this$toDomain.getName(), $this$toDomain.getPosition(), $this$toDomain.getEmbed(), $this$toDomain.getStatus());
    }

    private static WatchProgress toDomain(WatchProgressEntity $this$toDomain) {
        Intrinsics.checkNotNullParameter($this$toDomain, "<this>");
        return new WatchProgress($this$toDomain.getEpisode_id(), $this$toDomain.getAnime_id(), $this$toDomain.getEpisode_number(), $this$toDomain.getPosition_ms(), $this$toDomain.getDuration_ms(), $this$toDomain.getCompleted(), $this$toDomain.getUpdated_at());
    }

    public static final DownloadedEpisode toDomain(DownloadedEpisodeEntity $this$toDomain) {
        Intrinsics.checkNotNullParameter($this$toDomain, "<this>");
        String id = $this$toDomain.getId();
        int owner_user_id = $this$toDomain.getOwner_user_id();
        int anime_id = $this$toDomain.getAnime_id();
        String anime_name = $this$toDomain.getAnime_name();
        String anime_poster = $this$toDomain.getAnime_poster();
        int episode_number = $this$toDomain.getEpisode_number();
        int episode_id = $this$toDomain.getEpisode_id();
        int language = $this$toDomain.getLanguage();
        String server_name = $this$toDomain.getServer_name();
        int player_id = $this$toDomain.getPlayer_id();
        DownloadStatus.Companion companion = DownloadStatus.INSTANCE;
        return new DownloadedEpisode(id, owner_user_id, anime_id, anime_name, anime_poster, episode_number, episode_id, language, server_name, player_id, DownloadStatus.Companion.fromValue($this$toDomain.getDownload_status()), (float) $this$toDomain.getDownload_progress(), $this$toDomain.getTotal_bytes(), $this$toDomain.getDownloaded_bytes(), $this$toDomain.getLocal_path(), $this$toDomain.getStream_url(), $this$toDomain.getCreated_at(), $this$toDomain.getCompleted_at(), $this$toDomain.getLast_error());
    }
}
