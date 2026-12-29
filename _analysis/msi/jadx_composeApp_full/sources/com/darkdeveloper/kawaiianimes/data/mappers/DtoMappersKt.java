package com.darkdeveloper.kawaiianimes.data.mappers;

import com.darkdeveloper.kawaiianimes.data.remote.dto.AnimeDto;
import com.darkdeveloper.kawaiianimes.data.remote.dto.EpisodeDto;
import com.darkdeveloper.kawaiianimes.data.remote.dto.PlayerDto;
import com.darkdeveloper.kawaiianimes.data.remote.dto.ServerDto;
import com.darkdeveloper.kawaiianimes.data.remote.dto.UserDto;
import com.darkdeveloper.kawaiianimes.data.remote.dto.WatchProgressDto;
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeStatus;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeType;
import com.darkdeveloper.kawaiianimes.domain.model.Episode;
import com.darkdeveloper.kawaiianimes.domain.model.Player;
import com.darkdeveloper.kawaiianimes.domain.model.Server;
import com.darkdeveloper.kawaiianimes.domain.model.User;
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

/* JADX INFO: compiled from: DtoMappers.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/mappers/DtoMappersKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u00004\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0000\u001a\u00020\u0003*\u00020\u0004\u001a\n\u0010\u0000\u001a\u00020\u0005*\u00020\u0006\u001a\n\u0010\u0000\u001a\u00020\u0007*\u00020\b\u001a\n\u0010\u0000\u001a\u00020\t*\u00020\n\u001a\n\u0010\u0000\u001a\u00020\u000b*\u00020\f¨\u0006\r"}, d2 = {"toDomain", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/AnimeDto;", "Lcom/darkdeveloper/kawaiianimes/domain/model/Episode;", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/EpisodeDto;", "Lcom/darkdeveloper/kawaiianimes/domain/model/Player;", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/PlayerDto;", "Lcom/darkdeveloper/kawaiianimes/domain/model/Server;", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ServerDto;", "Lcom/darkdeveloper/kawaiianimes/domain/model/User;", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/UserDto;", "Lcom/darkdeveloper/kawaiianimes/domain/model/WatchProgress;", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/WatchProgressDto;", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension({"SMAP\nDtoMappers.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DtoMappers.kt\ncom/darkdeveloper/kawaiianimes/data/mappers/DtoMappersKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,93:1\n1745#2:94\n1820#2,3:95\n777#2:98\n873#2,2:99\n1801#2,10:101\n2199#2:111\n2200#2:113\n1811#2:114\n1#3:112\n*S KotlinDebug\n*F\n+ 1 DtoMappers.kt\ncom/darkdeveloper/kawaiianimes/data/mappers/DtoMappersKt\n*L\n31#1:94\n31#1:95,3\n31#1:98\n31#1:99,2\n38#1:101,10\n38#1:111\n38#1:113\n38#1:114\n38#1:112\n*E\n"})
public final class DtoMappersKt {
    public static final Anime toDomain(AnimeDto $this$toDomain) {
        List listEmptyList;
        List listEmptyList2;
        Iterable iterableSplit$default;
        Iterable iterableSplit$default2;
        Intrinsics.checkNotNullParameter($this$toDomain, "<this>");
        int id = $this$toDomain.getId();
        String name = $this$toDomain.getName();
        String nameAlternative = $this$toDomain.getNameAlternative();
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
            nameAlternative = nameAlternative;
            banner = banner;
            poster = poster;
            overview = overview;
            aired = aired;
            animeTypeFromString = animeTypeFromString;
            animeStatusFromInt = animeStatusFromInt;
            listEmptyList = arrayList;
        }
        String rating = $this$toDomain.getRating();
        double voteAverage = $this$toDomain.getVoteAverage();
        String season = $this$toDomain.getSeason();
        Integer broadcast = $this$toDomain.getBroadcast();
        int iIntValue = broadcast != null ? broadcast.intValue() : 1;
        Integer prequel = $this$toDomain.getPrequel();
        Integer sequel = $this$toDomain.getSequel();
        String related = $this$toDomain.getRelated();
        if (related == null || (iterableSplit$default = StringsKt.split$default(related, new String[]{","}, false, 0, 6, (Object) null)) == null) {
            listEmptyList2 = CollectionsKt.emptyList();
        } else {
            Iterable $this$mapNotNull$iv = iterableSplit$default;
            int i = iIntValue;
            List list = listEmptyList;
            AnimeStatus animeStatus = animeStatusFromInt;
            AnimeType animeType = animeTypeFromString;
            String str = aired;
            String str2 = overview;
            String str3 = poster;
            String str4 = banner;
            String str5 = nameAlternative;
            String str6 = name;
            int i2 = id;
            Collection destination$iv$iv3 = new ArrayList();
            Iterator it2 = $this$mapNotNull$iv.iterator();
            while (it2.hasNext()) {
                Integer intOrNull = StringsKt.toIntOrNull(StringsKt.trim((String) it2.next()).toString());
                if (intOrNull != null) {
                    destination$iv$iv3.add(intOrNull);
                }
            }
            ArrayList arrayList2 = (List) destination$iv$iv3;
            id = i2;
            name = str6;
            nameAlternative = str5;
            banner = str4;
            poster = str3;
            overview = str2;
            aired = str;
            animeTypeFromString = animeType;
            animeStatusFromInt = animeStatus;
            listEmptyList = list;
            rating = rating;
            voteAverage = voteAverage;
            season = season;
            iIntValue = i;
            prequel = prequel;
            sequel = sequel;
            listEmptyList2 = arrayList2;
        }
        return new Anime(id, name, nameAlternative, banner, poster, overview, aired, animeTypeFromString, animeStatusFromInt, listEmptyList, rating, voteAverage, season, iIntValue, prequel, sequel, listEmptyList2, $this$toDomain.getViews(), $this$toDomain.getUpdatedAt(), 0, 524288);
    }

    public static final Episode toDomain(EpisodeDto $this$toDomain) {
        Intrinsics.checkNotNullParameter($this$toDomain, "<this>");
        return new Episode($this$toDomain.getId(), $this$toDomain.getNumber(), $this$toDomain.getAnimeId(), $this$toDomain.getCreatedAt(), false, $this$toDomain.getUpdatedAt(), 16);
    }

    public static final Player toDomain(PlayerDto $this$toDomain) {
        Intrinsics.checkNotNullParameter($this$toDomain, "<this>");
        return new Player($this$toDomain.getId(), $this$toDomain.getLink(), $this$toDomain.getLanguage(), $this$toDomain.getServerId(), $this$toDomain.getEpisodeId(), $this$toDomain.getUpdatedAt());
    }

    public static final Server toDomain(ServerDto $this$toDomain) {
        Intrinsics.checkNotNullParameter($this$toDomain, "<this>");
        return new Server($this$toDomain.getId(), $this$toDomain.getName(), $this$toDomain.getPosition(), $this$toDomain.getEmbed(), $this$toDomain.getStatus());
    }

    public static final User toDomain(UserDto $this$toDomain) {
        Intrinsics.checkNotNullParameter($this$toDomain, "<this>");
        return new User($this$toDomain.getId(), $this$toDomain.getName(), $this$toDomain.getEmail(), $this$toDomain.getAvatar(), $this$toDomain.isPremium(), $this$toDomain.getPointKawaii(), $this$toDomain.getLastAdAt(), $this$toDomain.getAppearance().normalized());
    }

    private static WatchProgress toDomain(WatchProgressDto $this$toDomain) {
        Intrinsics.checkNotNullParameter($this$toDomain, "<this>");
        return new WatchProgress($this$toDomain.getEpisodeId(), $this$toDomain.getAnimeId(), $this$toDomain.getEpisodeNumber(), $this$toDomain.getPositionMs(), $this$toDomain.getDurationMs(), $this$toDomain.getCompleted(), $this$toDomain.getUpdatedAt());
    }
}
