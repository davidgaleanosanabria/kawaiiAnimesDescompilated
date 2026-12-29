/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Lazy
 *  kotlin.LazyKt
 *  kotlin.LazyThreadSafetyMode
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.JvmStatic
 *  kotlin.jvm.internal.Intrinsics
 *  kotlinx.serialization.KSerializer
 *  kotlinx.serialization.Serializable
 *  kotlinx.serialization.SerializationStrategy
 *  kotlinx.serialization.descriptors.SerialDescriptor
 *  kotlinx.serialization.encoding.CompositeEncoder
 *  kotlinx.serialization.internal.ArrayListSerializer
 *  kotlinx.serialization.internal.IntSerializer
 *  kotlinx.serialization.internal.PluginExceptionsKt
 */
package com.darkdeveloper.kawaiianimes.data.remote.dto;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.data.remote.dto.AnimeDto;
import com.darkdeveloper.kawaiianimes.data.remote.dto.AnimeDto$;
import com.darkdeveloper.kawaiianimes.data.remote.dto.CatalogSyncCursorDto;
import com.darkdeveloper.kawaiianimes.data.remote.dto.CatalogSyncCursorDto$;
import com.darkdeveloper.kawaiianimes.data.remote.dto.EpisodeDto;
import com.darkdeveloper.kawaiianimes.data.remote.dto.EpisodeDto$;
import com.darkdeveloper.kawaiianimes.data.remote.dto.PlayerDto;
import com.darkdeveloper.kawaiianimes.data.remote.dto.PlayerDto$;
import com.darkdeveloper.kawaiianimes.data.remote.dto.ServerDto;
import com.darkdeveloper.kawaiianimes.data.remote.dto.ServerDto$;
import com.darkdeveloper.kawaiianimes.data.remote.dto.SyncResponseDto$;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b-\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u0000 [2\u00020\u0001:\u0002Z[B\u008b\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0005\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0005\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u00a2\u0006\u0004\b\u0014\u0010\u0015B\u008b\u0001\b\u0010\u0012\u0006\u0010\u0016\u001a\u00020\u000f\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0005\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018\u00a2\u0006\u0004\b\u0014\u0010\u0019J\t\u0010@\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0003J\u000f\u0010B\u001a\b\u0012\u0004\u0012\u00020\b0\u0005H\u00c6\u0003J\u000f\u0010C\u001a\b\u0012\u0004\u0012\u00020\n0\u0005H\u00c6\u0003J\u000f\u0010D\u001a\b\u0012\u0004\u0012\u00020\f0\u0005H\u00c6\u0003J\t\u0010E\u001a\u00020\u0003H\u00c6\u0003J\u0010\u0010F\u001a\u0004\u0018\u00010\u000fH\u00c6\u0003\u00a2\u0006\u0002\u00103J\u0010\u0010G\u001a\u0004\u0018\u00010\u000fH\u00c6\u0003\u00a2\u0006\u0002\u00103J\u0010\u0010H\u001a\u0004\u0018\u00010\u000fH\u00c6\u0003\u00a2\u0006\u0002\u00103J\u000b\u0010I\u001a\u0004\u0018\u00010\u0013H\u00c6\u0003J\u0092\u0001\u0010J\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00052\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00052\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u00052\b\b\u0002\u0010\r\u001a\u00020\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u00c6\u0001\u00a2\u0006\u0002\u0010KJ\u0014\u0010L\u001a\u00020\u00032\b\u0010M\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010N\u001a\u00020\u000fH\u00d6\u0081\u0004J\n\u0010O\u001a\u00020PH\u00d6\u0081\u0004J)\u0010Q\u001a\u00020R2\u0006\u0010S\u001a\u00020\u00002\u0006\u0010T\u001a\u00020U2\u0006\u0010V\u001a\u00020WH\u0001b\u0002\bY\u00a2\u0006\u0002\bXR \u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004r\u0002\b\u001e\u00a2\u0006\u000e\n\u0000\u0012\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR0\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004r\f\b\"\u0012\b\b#\u0012\u0004\b\b($\u00a2\u0006\u000e\n\u0000\u0012\u0004\b\u001f\u0010\u001b\u001a\u0004\b \u0010!R0\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00058\u0006X\u0087\u0004r\f\b\"\u0012\b\b#\u0012\u0004\b\b('\u00a2\u0006\u000e\n\u0000\u0012\u0004\b%\u0010\u001b\u001a\u0004\b&\u0010!R0\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00058\u0006X\u0087\u0004r\f\b\"\u0012\b\b#\u0012\u0004\b\b(*\u00a2\u0006\u000e\n\u0000\u0012\u0004\b(\u0010\u001b\u001a\u0004\b)\u0010!R0\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u00058\u0006X\u0087\u0004r\f\b\"\u0012\b\b#\u0012\u0004\b\b(-\u00a2\u0006\u000e\n\u0000\u0012\u0004\b+\u0010\u001b\u001a\u0004\b,\u0010!R*\u0010\r\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b\"\u0012\b\b#\u0012\u0004\b\b(0\u00a2\u0006\u000e\n\u0000\u0012\u0004\b.\u0010\u001b\u001a\u0004\b/\u0010\u001dR.\u0010\u000e\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004r\f\b\"\u0012\b\b#\u0012\u0004\b\b(5\u00a2\u0006\u0010\n\u0002\u00104\u0012\u0004\b1\u0010\u001b\u001a\u0004\b2\u00103R.\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004r\f\b\"\u0012\b\b#\u0012\u0004\b\b(8\u00a2\u0006\u0010\n\u0002\u00104\u0012\u0004\b6\u0010\u001b\u001a\u0004\b7\u00103R.\u0010\u0011\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004r\f\b\"\u0012\b\b#\u0012\u0004\b\b(;\u00a2\u0006\u0010\n\u0002\u00104\u0012\u0004\b9\u0010\u001b\u001a\u0004\b:\u00103R,\u0010\u0012\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004r\f\b\"\u0012\b\b#\u0012\u0004\b\b(?\u00a2\u0006\u000e\n\u0000\u0012\u0004\b<\u0010\u001b\u001a\u0004\b=\u0010>\u00ca\u0001\u0002\b]\u00ca\u0001\f\b^\u0012\b\b_\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\\"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/SyncResponseDto;", "", "playbackVerified", "", "animes", "", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/AnimeDto;", "episodes", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/EpisodeDto;", "players", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/PlayerDto;", "servers", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ServerDto;", "hasMore", "page", "", "totalPages", "lastId", "cursor", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/CatalogSyncCursorDto;", "<init>", "(ZLjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;ZLjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/darkdeveloper/kawaiianimes/data/remote/dto/CatalogSyncCursorDto;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;ZLjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/darkdeveloper/kawaiianimes/data/remote/dto/CatalogSyncCursorDto;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getPlaybackVerified$annotations", "()V", "getPlaybackVerified", "()Z", "Lkotlinx/serialization/Transient;", "getAnimes$annotations", "getAnimes", "()Ljava/util/List;", "Lkotlinx/serialization/SerialName;", "value", "a", "getEpisodes$annotations", "getEpisodes", "e", "getPlayers$annotations", "getPlayers", "p", "getServers$annotations", "getServers", "s", "getHasMore$annotations", "getHasMore", "hm", "getPage$annotations", "getPage", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "pg", "getTotalPages$annotations", "getTotalPages", "tp", "getLastId$annotations", "getLastId", "li", "getCursor$annotations", "getCursor", "()Lcom/darkdeveloper/kawaiianimes/data/remote/dto/CatalogSyncCursorDto;", "c", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(ZLjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;ZLjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/darkdeveloper/kawaiianimes/data/remote/dto/CatalogSyncCursorDto;)Lcom/darkdeveloper/kawaiianimes/data/remote/dto/SyncResponseDto;", "equals", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$KawaiiAnimesKMP_composeApp", "Lkotlin/jvm/JvmStatic;", "$serializer", "Companion", "KawaiiAnimesKMP:composeApp", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class SyncResponseDto {
    public static final Companion Companion = new Companion(0);
    private final boolean playbackVerified;
    private final List<AnimeDto> animes;
    private final List<EpisodeDto> episodes;
    private final List<PlayerDto> players;
    private final List<ServerDto> servers;
    private final boolean hasMore;
    private final Integer page;
    private final Integer totalPages;
    private final Integer lastId;
    private final CatalogSyncCursorDto cursor;
    @JvmField
    private static int $stable;
    @JvmField
    private static final Lazy<KSerializer<Object>>[] $childSerializers;

    /*
     * WARNING - void declaration
     */
    private SyncResponseDto(boolean playbackVerified, List<AnimeDto> animes, List<EpisodeDto> episodes, List<PlayerDto> players, List<ServerDto> servers, boolean hasMore, Integer page, Integer totalPages, Integer lastId, CatalogSyncCursorDto cursor) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter(animes, (String)"animes");
        Intrinsics.checkNotNullParameter(episodes, (String)"episodes");
        Intrinsics.checkNotNullParameter(players, (String)"players");
        Intrinsics.checkNotNullParameter(servers, (String)"servers");
        this.playbackVerified = var1_1;
        this.animes = var2_2;
        this.episodes = var3_3;
        this.players = players;
        this.servers = servers;
        this.hasMore = hasMore;
        this.page = page;
        this.totalPages = totalPages;
        this.lastId = lastId;
        this.cursor = cursor;
    }

    private /* synthetic */ SyncResponseDto(boolean bl, List list, List list2, List list3, List list4, boolean bl2, Integer n, Integer n2, Integer n3, CatalogSyncCursorDto catalogSyncCursorDto, int n4) {
        list = CollectionsKt.emptyList();
        list2 = CollectionsKt.emptyList();
        list3 = CollectionsKt.emptyList();
        list4 = CollectionsKt.emptyList();
        this(true, (List<AnimeDto>)list, (List<EpisodeDto>)list2, (List<PlayerDto>)list3, (List<ServerDto>)list4, false, null, null, null, null);
    }

    public final boolean getPlaybackVerified() {
        return this.playbackVerified;
    }

    private static /* synthetic */ void getPlaybackVerified$annotations() {
    }

    public final List<AnimeDto> getAnimes() {
        return this.animes;
    }

    private static /* synthetic */ void getAnimes$annotations() {
    }

    public final List<EpisodeDto> getEpisodes() {
        return this.episodes;
    }

    private static /* synthetic */ void getEpisodes$annotations() {
    }

    public final List<PlayerDto> getPlayers() {
        return this.players;
    }

    private static /* synthetic */ void getPlayers$annotations() {
    }

    public final List<ServerDto> getServers() {
        return this.servers;
    }

    private static /* synthetic */ void getServers$annotations() {
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    private static /* synthetic */ void getHasMore$annotations() {
    }

    private Integer getPage() {
        return this.page;
    }

    private static /* synthetic */ void getPage$annotations() {
    }

    private Integer getTotalPages() {
        return this.totalPages;
    }

    private static /* synthetic */ void getTotalPages$annotations() {
    }

    public final Integer getLastId() {
        return this.lastId;
    }

    private static /* synthetic */ void getLastId$annotations() {
    }

    public final CatalogSyncCursorDto getCursor() {
        return this.cursor;
    }

    private static /* synthetic */ void getCursor$annotations() {
    }

    private boolean component1() {
        return this.playbackVerified;
    }

    private List<AnimeDto> component2() {
        return this.animes;
    }

    private List<EpisodeDto> component3() {
        return this.episodes;
    }

    private List<PlayerDto> component4() {
        return this.players;
    }

    private List<ServerDto> component5() {
        return this.servers;
    }

    private boolean component6() {
        return this.hasMore;
    }

    private Integer component7() {
        return this.page;
    }

    private Integer component8() {
        return this.totalPages;
    }

    private Integer component9() {
        return this.lastId;
    }

    private CatalogSyncCursorDto component10() {
        return this.cursor;
    }

    /*
     * WARNING - void declaration
     */
    private static SyncResponseDto copy(boolean playbackVerified, List<AnimeDto> animes, List<EpisodeDto> episodes, List<PlayerDto> players, List<ServerDto> servers, boolean hasMore, Integer page, Integer totalPages, Integer lastId, CatalogSyncCursorDto cursor) {
        void var3_3;
        void var2_2;
        void var1_1;
        boolean bl;
        Intrinsics.checkNotNullParameter(animes, (String)"animes");
        Intrinsics.checkNotNullParameter(episodes, (String)"episodes");
        Intrinsics.checkNotNullParameter(players, (String)"players");
        Intrinsics.checkNotNullParameter(servers, (String)"servers");
        return new SyncResponseDto(bl, (List<AnimeDto>)var1_1, (List<EpisodeDto>)var2_2, (List<PlayerDto>)var3_3, servers, hasMore, page, totalPages, lastId, cursor);
    }

    public static /* synthetic */ SyncResponseDto copy$default$ad1f1b0(SyncResponseDto syncResponseDto, boolean bl, List list, List list2, List list3, List list4, boolean bl2, Integer n, Integer n2, Integer object, CatalogSyncCursorDto catalogSyncCursorDto, int n3) {
        if ((n3 & 1) != 0) {
            bl = syncResponseDto.playbackVerified;
        }
        if ((n3 & 2) != 0) {
            list = syncResponseDto.animes;
        }
        if ((n3 & 4) != 0) {
            list2 = syncResponseDto.episodes;
        }
        if ((n3 & 8) != 0) {
            list3 = syncResponseDto.players;
        }
        if ((n3 & 0x10) != 0) {
            list4 = syncResponseDto.servers;
        }
        if ((n3 & 0x20) != 0) {
            bl2 = syncResponseDto.hasMore;
        }
        if ((n3 & 0x40) != 0) {
            n = syncResponseDto.page;
        }
        if ((n3 & 0x80) != 0) {
            n2 = syncResponseDto.totalPages;
        }
        if ((n3 & 0x100) != 0) {
            object = syncResponseDto.lastId;
        }
        if ((n3 & 0x200) != 0) {
            catalogSyncCursorDto = syncResponseDto.cursor;
        }
        List<AnimeDto> list5 = list;
        List<EpisodeDto> list6 = list2;
        List<PlayerDto> list7 = list3;
        Integer n4 = n;
        Integer n5 = n2;
        Integer n6 = object;
        object = catalogSyncCursorDto;
        n2 = n6;
        n = n5;
        Integer n7 = n4;
        boolean bl3 = bl2;
        list3 = list4;
        list2 = list7;
        list = list6;
        List<AnimeDto> list8 = list5;
        boolean bl4 = bl;
        Intrinsics.checkNotNullParameter(list8, (String)"animes");
        Intrinsics.checkNotNullParameter(list, (String)"episodes");
        Intrinsics.checkNotNullParameter(list2, (String)"players");
        Intrinsics.checkNotNullParameter(list3, (String)"servers");
        return new SyncResponseDto(bl4, list8, list, list2, list3, bl3, n7, n, n2, (CatalogSyncCursorDto)object);
    }

    public final String toString() {
        return "SyncResponseDto(playbackVerified=" + this.playbackVerified + ", animes=" + this.animes + ", episodes=" + this.episodes + ", players=" + this.players + ", servers=" + this.servers + ", hasMore=" + this.hasMore + ", page=" + this.page + ", totalPages=" + this.totalPages + ", lastId=" + this.lastId + ", cursor=" + this.cursor + ")";
    }

    public final int hashCode() {
        int n = Boolean.hashCode(this.playbackVerified);
        n = n * 31 + ((Object)this.animes).hashCode();
        n = n * 31 + ((Object)this.episodes).hashCode();
        n = n * 31 + ((Object)this.players).hashCode();
        n = n * 31 + ((Object)this.servers).hashCode();
        n = n * 31 + Boolean.hashCode(this.hasMore);
        n = n * 31 + (this.page == null ? 0 : ((Object)this.page).hashCode());
        n = n * 31 + (this.totalPages == null ? 0 : ((Object)this.totalPages).hashCode());
        n = n * 31 + (this.lastId == null ? 0 : ((Object)this.lastId).hashCode());
        n = n * 31 + (this.cursor == null ? 0 : this.cursor.hashCode());
        return n;
    }

    public final boolean equals(Object other) {
        SyncResponseDto syncResponseDto;
        if (this == other) {
            return true;
        }
        if (!(other instanceof SyncResponseDto)) {
            return false;
        }
        syncResponseDto = syncResponseDto;
        if (this.playbackVerified != syncResponseDto.playbackVerified) {
            return false;
        }
        if (!Intrinsics.areEqual(this.animes, syncResponseDto.animes)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.episodes, syncResponseDto.episodes)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.players, syncResponseDto.players)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.servers, syncResponseDto.servers)) {
            return false;
        }
        if (this.hasMore != syncResponseDto.hasMore) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.page, (Object)syncResponseDto.page)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.totalPages, (Object)syncResponseDto.totalPages)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.lastId, (Object)syncResponseDto.lastId)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.cursor, (Object)syncResponseDto.cursor);
    }

    /*
     * WARNING - void declaration
     */
    @JvmStatic
    public static final /* synthetic */ void write$Self$KawaiiAnimesKMP_composeApp(SyncResponseDto self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArray = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) ? true : !Intrinsics.areEqual(self.animes, (Object)CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 0, (SerializationStrategy)lazyArray[0].getValue(), self.animes);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) ? true : !Intrinsics.areEqual(self.episodes, (Object)CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 1, (SerializationStrategy)lazyArray[1].getValue(), self.episodes);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) ? true : !Intrinsics.areEqual(self.players, (Object)CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 2, (SerializationStrategy)lazyArray[2].getValue(), self.players);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) ? true : !Intrinsics.areEqual(self.servers, (Object)CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 3, (SerializationStrategy)lazyArray[3].getValue(), self.servers);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) ? true : self.hasMore) {
            output.encodeBooleanElement(serialDesc, 4, self.hasMore);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) ? true : self.page != null) {
            output.encodeNullableSerializableElement(serialDesc, 5, (SerializationStrategy)IntSerializer.INSTANCE, (Object)self.page);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) ? true : self.totalPages != null) {
            output.encodeNullableSerializableElement(serialDesc, 6, (SerializationStrategy)IntSerializer.INSTANCE, (Object)self.totalPages);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) ? true : self.lastId != null) {
            output.encodeNullableSerializableElement(serialDesc, 7, (SerializationStrategy)IntSerializer.INSTANCE, (Object)self.lastId);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) ? true : self.cursor != null) {
            SyncResponseDto syncResponseDto;
            void var2_2;
            void var1_1;
            var1_1.encodeNullableSerializableElement((SerialDescriptor)var2_2, 8, (SerializationStrategy)CatalogSyncCursorDto$.serializer.INSTANCE, (Object)syncResponseDto.cursor);
        }
    }

    /*
     * WARNING - void declaration
     */
    public /* synthetic */ SyncResponseDto(int seen0, List animes, List episodes, List players, List servers, boolean hasMore, Integer page, Integer totalPages, Integer lastId, CatalogSyncCursorDto cursor) {
        void var1_1;
        void var3_3;
        void var2_2;
        if ((0 & seen0) != 0) {
            PluginExceptionsKt.throwMissingFieldException((int)seen0, (int)0, (SerialDescriptor)$serializer.INSTANCE.getDescriptor());
        }
        this.playbackVerified = true;
        this.animes = (seen0 & 1) == 0 ? CollectionsKt.emptyList() : var2_2;
        this.episodes = (seen0 & 2) == 0 ? CollectionsKt.emptyList() : var3_3;
        this.players = (seen0 & 4) == 0 ? CollectionsKt.emptyList() : players;
        this.servers = (seen0 & 8) == 0 ? CollectionsKt.emptyList() : servers;
        this.hasMore = (seen0 & 0x10) == 0 ? false : hasMore;
        this.page = (seen0 & 0x20) == 0 ? null : page;
        this.totalPages = (seen0 & 0x40) == 0 ? null : totalPages;
        this.lastId = (seen0 & 0x80) == 0 ? null : lastId;
        if ((var1_1 & 0x100) == 0) {
            this.cursor = null;
            return;
        }
        this.cursor = cursor;
    }

    public SyncResponseDto() {
        this(false, null, null, null, null, false, null, null, null, null, 1023);
    }

    public static final /* synthetic */ Lazy[] access$get$childSerializers$cp() {
        return $childSerializers;
    }

    static {
        Lazy[] lazyArray = new Lazy[9];
        Lazy[] lazyArray2 = lazyArray;
        lazyArray[0] = LazyKt.lazy((LazyThreadSafetyMode)LazyThreadSafetyMode.PUBLICATION, () -> (KSerializer)new ArrayListSerializer((KSerializer)AnimeDto$.serializer.INSTANCE));
        lazyArray2[1] = LazyKt.lazy((LazyThreadSafetyMode)LazyThreadSafetyMode.PUBLICATION, () -> (KSerializer)new ArrayListSerializer((KSerializer)EpisodeDto$.serializer.INSTANCE));
        lazyArray2[2] = LazyKt.lazy((LazyThreadSafetyMode)LazyThreadSafetyMode.PUBLICATION, () -> (KSerializer)new ArrayListSerializer((KSerializer)PlayerDto$.serializer.INSTANCE));
        lazyArray2[3] = LazyKt.lazy((LazyThreadSafetyMode)LazyThreadSafetyMode.PUBLICATION, () -> (KSerializer)new ArrayListSerializer((KSerializer)ServerDto$.serializer.INSTANCE));
        lazyArray2[4] = null;
        lazyArray2[5] = null;
        lazyArray2[6] = null;
        lazyArray2[7] = null;
        lazyArray2[8] = null;
        $childSerializers = lazyArray2;
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a8\u0006\u0007"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/SyncResponseDto$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/SyncResponseDto;", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        private Companion() {
        }

        public final KSerializer<SyncResponseDto> serializer() {
            return (KSerializer)$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(byte by) {
            this();
        }
    }
}

