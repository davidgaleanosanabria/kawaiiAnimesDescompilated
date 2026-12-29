package com.darkdeveloper.kawaiianimes.data.remote.dto;

import androidx.compose.runtime.internal.StabilityInferred;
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

/* JADX INFO: compiled from: SyncDtos.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/remote/dto/SyncResponseDto.class */
@StabilityInferred(parameters = 1)
@Serializable
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b-\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u0000 [2\u00020\u0001:\u0002Z[B\u008b\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0005\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0005\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0014\u0010\u0015B\u008b\u0001\b\u0010\u0012\u0006\u0010\u0016\u001a\u00020\u000f\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0005\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u0014\u0010\u0019J\t\u0010@\u001a\u00020\u0003HÆ\u0003J\u000f\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010B\u001a\b\u0012\u0004\u0012\u00020\b0\u0005HÆ\u0003J\u000f\u0010C\u001a\b\u0012\u0004\u0012\u00020\n0\u0005HÆ\u0003J\u000f\u0010D\u001a\b\u0012\u0004\u0012\u00020\f0\u0005HÆ\u0003J\t\u0010E\u001a\u00020\u0003HÆ\u0003J\u0010\u0010F\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0002\u00103J\u0010\u0010G\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0002\u00103J\u0010\u0010H\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0002\u00103J\u000b\u0010I\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\u0092\u0001\u0010J\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00052\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00052\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u00052\b\b\u0002\u0010\r\u001a\u00020\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÆ\u0001¢\u0006\u0002\u0010KJ\u0014\u0010L\u001a\u00020\u00032\b\u0010M\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010N\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010O\u001a\u00020PHÖ\u0081\u0004J)\u0010Q\u001a\u00020R2\u0006\u0010S\u001a\u00020\u00002\u0006\u0010T\u001a\u00020U2\u0006\u0010V\u001a\u00020WH\u0001b\u0002\bY¢\u0006\u0002\bXR \u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004r\u0002\b\u001e¢\u0006\u000e\n\u0000\u0012\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR0\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004r\f\b\"\u0012\b\b#\u0012\u0004\b\b($¢\u0006\u000e\n\u0000\u0012\u0004\b\u001f\u0010\u001b\u001a\u0004\b \u0010!R0\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00058\u0006X\u0087\u0004r\f\b\"\u0012\b\b#\u0012\u0004\b\b('¢\u0006\u000e\n\u0000\u0012\u0004\b%\u0010\u001b\u001a\u0004\b&\u0010!R0\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00058\u0006X\u0087\u0004r\f\b\"\u0012\b\b#\u0012\u0004\b\b(*¢\u0006\u000e\n\u0000\u0012\u0004\b(\u0010\u001b\u001a\u0004\b)\u0010!R0\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u00058\u0006X\u0087\u0004r\f\b\"\u0012\b\b#\u0012\u0004\b\b(-¢\u0006\u000e\n\u0000\u0012\u0004\b+\u0010\u001b\u001a\u0004\b,\u0010!R*\u0010\r\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b\"\u0012\b\b#\u0012\u0004\b\b(0¢\u0006\u000e\n\u0000\u0012\u0004\b.\u0010\u001b\u001a\u0004\b/\u0010\u001dR.\u0010\u000e\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004r\f\b\"\u0012\b\b#\u0012\u0004\b\b(5¢\u0006\u0010\n\u0002\u00104\u0012\u0004\b1\u0010\u001b\u001a\u0004\b2\u00103R.\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004r\f\b\"\u0012\b\b#\u0012\u0004\b\b(8¢\u0006\u0010\n\u0002\u00104\u0012\u0004\b6\u0010\u001b\u001a\u0004\b7\u00103R.\u0010\u0011\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004r\f\b\"\u0012\b\b#\u0012\u0004\b\b(;¢\u0006\u0010\n\u0002\u00104\u0012\u0004\b9\u0010\u001b\u001a\u0004\b:\u00103R,\u0010\u0012\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004r\f\b\"\u0012\b\b#\u0012\u0004\b\b(?¢\u0006\u000e\n\u0000\u0012\u0004\b<\u0010\u001b\u001a\u0004\b=\u0010>Ê\u0001\u0002\b]Ê\u0001\f\b^\u0012\b\b_\u0012\u0004\b\u0003\u0010\u0002¨\u0006\\"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/SyncResponseDto;", "", "playbackVerified", "", "animes", "", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/AnimeDto;", "episodes", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/EpisodeDto;", "players", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/PlayerDto;", "servers", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ServerDto;", "hasMore", "page", "", "totalPages", "lastId", "cursor", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/CatalogSyncCursorDto;", "<init>", "(ZLjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;ZLjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/darkdeveloper/kawaiianimes/data/remote/dto/CatalogSyncCursorDto;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;ZLjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/darkdeveloper/kawaiianimes/data/remote/dto/CatalogSyncCursorDto;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getPlaybackVerified$annotations", "()V", "getPlaybackVerified", "()Z", "Lkotlinx/serialization/Transient;", "getAnimes$annotations", "getAnimes", "()Ljava/util/List;", "Lkotlinx/serialization/SerialName;", "value", "a", "getEpisodes$annotations", "getEpisodes", "e", "getPlayers$annotations", "getPlayers", "p", "getServers$annotations", "getServers", "s", "getHasMore$annotations", "getHasMore", "hm", "getPage$annotations", "getPage", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "pg", "getTotalPages$annotations", "getTotalPages", "tp", "getLastId$annotations", "getLastId", "li", "getCursor$annotations", "getCursor", "()Lcom/darkdeveloper/kawaiianimes/data/remote/dto/CatalogSyncCursorDto;", "c", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(ZLjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;ZLjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/darkdeveloper/kawaiianimes/data/remote/dto/CatalogSyncCursorDto;)Lcom/darkdeveloper/kawaiianimes/data/remote/dto/SyncResponseDto;", "equals", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$KawaiiAnimesKMP_composeApp", "Lkotlin/jvm/JvmStatic;", "$serializer", "Companion", "KawaiiAnimesKMP:composeApp", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class SyncResponseDto {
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

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);

    @JvmField
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> {
        return new ArrayListSerializer(AnimeDto$$serializer.INSTANCE);
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> {
        return new ArrayListSerializer(EpisodeDto$$serializer.INSTANCE);
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> {
        return new ArrayListSerializer(PlayerDto$$serializer.INSTANCE);
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> {
        return new ArrayListSerializer(ServerDto$$serializer.INSTANCE);
    }), null, null, null, null, null};

    private static /* synthetic */ void getPlaybackVerified$annotations() {
    }

    private static /* synthetic */ void getAnimes$annotations() {
    }

    private static /* synthetic */ void getEpisodes$annotations() {
    }

    private static /* synthetic */ void getPlayers$annotations() {
    }

    private static /* synthetic */ void getServers$annotations() {
    }

    private static /* synthetic */ void getHasMore$annotations() {
    }

    private static /* synthetic */ void getPage$annotations() {
    }

    private static /* synthetic */ void getTotalPages$annotations() {
    }

    private static /* synthetic */ void getLastId$annotations() {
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

    private static SyncResponseDto copy(boolean playbackVerified, List<AnimeDto> animes, List<EpisodeDto> episodes, List<PlayerDto> players, List<ServerDto> servers, boolean hasMore, Integer page, Integer totalPages, Integer lastId, CatalogSyncCursorDto cursor) {
        Intrinsics.checkNotNullParameter(animes, "animes");
        Intrinsics.checkNotNullParameter(episodes, "episodes");
        Intrinsics.checkNotNullParameter(players, "players");
        Intrinsics.checkNotNullParameter(servers, "servers");
        return new SyncResponseDto(playbackVerified, animes, episodes, players, servers, hasMore, page, totalPages, lastId, cursor);
    }

    public final String toString() {
        return "SyncResponseDto(playbackVerified=" + this.playbackVerified + ", animes=" + this.animes + ", episodes=" + this.episodes + ", players=" + this.players + ", servers=" + this.servers + ", hasMore=" + this.hasMore + ", page=" + this.page + ", totalPages=" + this.totalPages + ", lastId=" + this.lastId + ", cursor=" + this.cursor + ")";
    }

    public final int hashCode() {
        return (((((((((((((((((Boolean.hashCode(this.playbackVerified) * 31) + this.animes.hashCode()) * 31) + this.episodes.hashCode()) * 31) + this.players.hashCode()) * 31) + this.servers.hashCode()) * 31) + Boolean.hashCode(this.hasMore)) * 31) + (this.page == null ? 0 : this.page.hashCode())) * 31) + (this.totalPages == null ? 0 : this.totalPages.hashCode())) * 31) + (this.lastId == null ? 0 : this.lastId.hashCode())) * 31) + (this.cursor == null ? 0 : this.cursor.hashCode());
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SyncResponseDto)) {
            return false;
        }
        SyncResponseDto syncResponseDto = (SyncResponseDto) other;
        return this.playbackVerified == syncResponseDto.playbackVerified && Intrinsics.areEqual(this.animes, syncResponseDto.animes) && Intrinsics.areEqual(this.episodes, syncResponseDto.episodes) && Intrinsics.areEqual(this.players, syncResponseDto.players) && Intrinsics.areEqual(this.servers, syncResponseDto.servers) && this.hasMore == syncResponseDto.hasMore && Intrinsics.areEqual(this.page, syncResponseDto.page) && Intrinsics.areEqual(this.totalPages, syncResponseDto.totalPages) && Intrinsics.areEqual(this.lastId, syncResponseDto.lastId) && Intrinsics.areEqual(this.cursor, syncResponseDto.cursor);
    }

    public SyncResponseDto() {
        this(false, null, null, null, null, false, null, null, null, null, 1023);
    }

    /* JADX INFO: compiled from: SyncDtos.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/remote/dto/SyncResponseDto$Companion.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/SyncResponseDto$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/SyncResponseDto;", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        public /* synthetic */ Companion(byte b) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<SyncResponseDto> serializer() {
            return SyncResponseDto$$serializer.INSTANCE;
        }
    }

    private SyncResponseDto(boolean playbackVerified, List<AnimeDto> list, List<EpisodeDto> list2, List<PlayerDto> list3, List<ServerDto> list4, boolean hasMore, Integer page, Integer totalPages, Integer lastId, CatalogSyncCursorDto cursor) {
        Intrinsics.checkNotNullParameter(list, "animes");
        Intrinsics.checkNotNullParameter(list2, "episodes");
        Intrinsics.checkNotNullParameter(list3, "players");
        Intrinsics.checkNotNullParameter(list4, "servers");
        this.playbackVerified = playbackVerified;
        this.animes = list;
        this.episodes = list2;
        this.players = list3;
        this.servers = list4;
        this.hasMore = hasMore;
        this.page = page;
        this.totalPages = totalPages;
        this.lastId = lastId;
        this.cursor = cursor;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$KawaiiAnimesKMP_composeApp(SyncResponseDto self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        boolean z = output.shouldEncodeElementDefault(serialDesc, 0) || !Intrinsics.areEqual(self.animes, CollectionsKt.emptyList());
        if (z) {
            output.encodeSerializableElement(serialDesc, 0, (SerializationStrategy) lazyArr[0].getValue(), self.animes);
        }
        boolean z2 = output.shouldEncodeElementDefault(serialDesc, 1) || !Intrinsics.areEqual(self.episodes, CollectionsKt.emptyList());
        if (z2) {
            output.encodeSerializableElement(serialDesc, 1, (SerializationStrategy) lazyArr[1].getValue(), self.episodes);
        }
        boolean z3 = output.shouldEncodeElementDefault(serialDesc, 2) || !Intrinsics.areEqual(self.players, CollectionsKt.emptyList());
        if (z3) {
            output.encodeSerializableElement(serialDesc, 2, (SerializationStrategy) lazyArr[2].getValue(), self.players);
        }
        boolean z4 = output.shouldEncodeElementDefault(serialDesc, 3) || !Intrinsics.areEqual(self.servers, CollectionsKt.emptyList());
        if (z4) {
            output.encodeSerializableElement(serialDesc, 3, (SerializationStrategy) lazyArr[3].getValue(), self.servers);
        }
        boolean z5 = output.shouldEncodeElementDefault(serialDesc, 4) || self.hasMore;
        if (z5) {
            output.encodeBooleanElement(serialDesc, 4, self.hasMore);
        }
        boolean z6 = output.shouldEncodeElementDefault(serialDesc, 5) || self.page != null;
        if (z6) {
            output.encodeNullableSerializableElement(serialDesc, 5, IntSerializer.INSTANCE, self.page);
        }
        boolean z7 = output.shouldEncodeElementDefault(serialDesc, 6) || self.totalPages != null;
        if (z7) {
            output.encodeNullableSerializableElement(serialDesc, 6, IntSerializer.INSTANCE, self.totalPages);
        }
        boolean z8 = output.shouldEncodeElementDefault(serialDesc, 7) || self.lastId != null;
        if (z8) {
            output.encodeNullableSerializableElement(serialDesc, 7, IntSerializer.INSTANCE, self.lastId);
        }
        boolean z9 = output.shouldEncodeElementDefault(serialDesc, 8) || self.cursor != null;
        if (z9) {
            output.encodeNullableSerializableElement(serialDesc, 8, CatalogSyncCursorDto$$serializer.INSTANCE, self.cursor);
        }
    }

    public /* synthetic */ SyncResponseDto(int seen0, List animes, List episodes, List players, List servers, boolean hasMore, Integer page, Integer totalPages, Integer lastId, CatalogSyncCursorDto cursor) {
        if ((0 & seen0) != 0) {
            PluginExceptionsKt.throwMissingFieldException(seen0, 0, SyncResponseDto$$serializer.INSTANCE.getDescriptor());
        }
        this.playbackVerified = true;
        if ((seen0 & 1) == 0) {
            this.animes = CollectionsKt.emptyList();
        } else {
            this.animes = animes;
        }
        if ((seen0 & 2) == 0) {
            this.episodes = CollectionsKt.emptyList();
        } else {
            this.episodes = episodes;
        }
        if ((seen0 & 4) == 0) {
            this.players = CollectionsKt.emptyList();
        } else {
            this.players = players;
        }
        if ((seen0 & 8) == 0) {
            this.servers = CollectionsKt.emptyList();
        } else {
            this.servers = servers;
        }
        if ((seen0 & 16) == 0) {
            this.hasMore = false;
        } else {
            this.hasMore = hasMore;
        }
        if ((seen0 & 32) == 0) {
            this.page = null;
        } else {
            this.page = page;
        }
        if ((seen0 & 64) == 0) {
            this.totalPages = null;
        } else {
            this.totalPages = totalPages;
        }
        if ((seen0 & 128) == 0) {
            this.lastId = null;
        } else {
            this.lastId = lastId;
        }
        if ((seen0 & 256) == 0) {
            this.cursor = null;
        } else {
            this.cursor = cursor;
        }
    }

    public final boolean getPlaybackVerified() {
        return this.playbackVerified;
    }

    private /* synthetic */ SyncResponseDto(boolean z, List list, List list2, List list3, List list4, boolean z2, Integer num, Integer num2, Integer num3, CatalogSyncCursorDto catalogSyncCursorDto, int i) {
        this(true, (List<AnimeDto>) CollectionsKt.emptyList(), (List<EpisodeDto>) CollectionsKt.emptyList(), (List<PlayerDto>) CollectionsKt.emptyList(), (List<ServerDto>) CollectionsKt.emptyList(), false, (Integer) null, (Integer) null, (Integer) null, (CatalogSyncCursorDto) null);
    }

    public final List<AnimeDto> getAnimes() {
        return this.animes;
    }

    public final List<EpisodeDto> getEpisodes() {
        return this.episodes;
    }

    public final List<PlayerDto> getPlayers() {
        return this.players;
    }

    public final List<ServerDto> getServers() {
        return this.servers;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    private Integer getPage() {
        return this.page;
    }

    private Integer getTotalPages() {
        return this.totalPages;
    }

    public final Integer getLastId() {
        return this.lastId;
    }

    public final CatalogSyncCursorDto getCursor() {
        return this.cursor;
    }

    public static /* synthetic */ SyncResponseDto copy$default$ad1f1b0(SyncResponseDto syncResponseDto, boolean z, List list, List list2, List list3, List list4, boolean z2, Integer num, Integer num2, Integer num3, CatalogSyncCursorDto catalogSyncCursorDto, int i) {
        if ((i & 1) != 0) {
            z = syncResponseDto.playbackVerified;
        }
        if ((i & 2) != 0) {
            list = syncResponseDto.animes;
        }
        if ((i & 4) != 0) {
            list2 = syncResponseDto.episodes;
        }
        if ((i & 8) != 0) {
            list3 = syncResponseDto.players;
        }
        if ((i & 16) != 0) {
            list4 = syncResponseDto.servers;
        }
        if ((i & 32) != 0) {
            z2 = syncResponseDto.hasMore;
        }
        if ((i & 64) != 0) {
            num = syncResponseDto.page;
        }
        if ((i & 128) != 0) {
            num2 = syncResponseDto.totalPages;
        }
        if ((i & 256) != 0) {
            num3 = syncResponseDto.lastId;
        }
        if ((i & 512) != 0) {
            catalogSyncCursorDto = syncResponseDto.cursor;
        }
        List list5 = list;
        List list6 = list2;
        List list7 = list3;
        List list8 = list4;
        Intrinsics.checkNotNullParameter(list5, "animes");
        Intrinsics.checkNotNullParameter(list6, "episodes");
        Intrinsics.checkNotNullParameter(list7, "players");
        Intrinsics.checkNotNullParameter(list8, "servers");
        return new SyncResponseDto(z, (List<AnimeDto>) list5, (List<EpisodeDto>) list6, (List<PlayerDto>) list7, (List<ServerDto>) list8, z2, num, num2, num3, catalogSyncCursorDto);
    }
}
