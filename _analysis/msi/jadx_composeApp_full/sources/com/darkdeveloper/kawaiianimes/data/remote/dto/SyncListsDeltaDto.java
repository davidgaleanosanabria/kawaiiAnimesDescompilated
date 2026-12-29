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
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: SyncDtos.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/remote/dto/SyncListsDeltaDto.class */
@StabilityInferred(parameters = 1)
@Serializable
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u0000 L2\u00020\u0001:\u0002KLB}\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\b\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013B\u0085\u0001\b\u0010\u0012\u0006\u0010\u0014\u001a\u00020\u000b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\b\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0012\u0010\u0017J\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u00108\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J\u000f\u00109\u001a\b\u0012\u0004\u0012\u00020\u000b0\bHÆ\u0003J\u000f\u0010:\u001a\b\u0012\u0004\u0012\u00020\r0\bHÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\t\u0010<\u001a\u00020\u0011HÆ\u0003J\u007f\u0010=\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u0011HÆ\u0001J\u0014\u0010>\u001a\u00020\u00112\b\u0010?\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010@\u001a\u00020\u000bHÖ\u0081\u0004J\n\u0010A\u001a\u00020\u000fHÖ\u0081\u0004J)\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u00020\u00002\u0006\u0010E\u001a\u00020F2\u0006\u0010G\u001a\u00020HH\u0001b\u0002\bJ¢\u0006\u0002\bIR,\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004r\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(\u001e¢\u0006\u000e\n\u0000\u0012\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR,\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004r\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(!¢\u0006\u000e\n\u0000\u0012\u0004\b\u001f\u0010\u0019\u001a\u0004\b \u0010\u001bR,\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004r\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b($¢\u0006\u000e\n\u0000\u0012\u0004\b\"\u0010\u0019\u001a\u0004\b#\u0010\u001bR,\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004r\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b('¢\u0006\u000e\n\u0000\u0012\u0004\b%\u0010\u0019\u001a\u0004\b&\u0010\u001bR0\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006X\u0087\u0004r\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(+¢\u0006\u000e\n\u0000\u0012\u0004\b(\u0010\u0019\u001a\u0004\b)\u0010*R0\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\b8\u0006X\u0087\u0004r\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(.¢\u0006\u000e\n\u0000\u0012\u0004\b,\u0010\u0019\u001a\u0004\b-\u0010*R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\b¢\u0006\b\n\u0000\u001a\u0004\b/\u0010*R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b2\u00103Ê\u0001\u0002\bNÊ\u0001\f\bO\u0012\b\bP\u0012\u0004\b\u0003\u0010\u0002¨\u0006M"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/SyncListsDeltaDto;", "", "favorites", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ListDeltaDto;", "watching", "views", "watchLater", "progressUpdated", "", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/WatchProgressDto;", "progressDeleted", "", "progressDeletions", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ProgressDeletionDto;", "nextCursor", "", "hasMore", "", "<init>", "(Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ListDeltaDto;Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ListDeltaDto;Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ListDeltaDto;Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ListDeltaDto;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Z)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/darkdeveloper/kawaiianimes/data/remote/dto/ListDeltaDto;Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ListDeltaDto;Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ListDeltaDto;Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ListDeltaDto;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;ZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getFavorites$annotations", "()V", "getFavorites", "()Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ListDeltaDto;", "Lkotlinx/serialization/SerialName;", "value", "f", "getWatching$annotations", "getWatching", "w", "getViews$annotations", "getViews", "v", "getWatchLater$annotations", "getWatchLater", "wl", "getProgressUpdated$annotations", "getProgressUpdated", "()Ljava/util/List;", "pr", "getProgressDeleted$annotations", "getProgressDeleted", "pd", "getProgressDeletions", "getNextCursor", "()Ljava/lang/String;", "getHasMore", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$KawaiiAnimesKMP_composeApp", "Lkotlin/jvm/JvmStatic;", "$serializer", "Companion", "KawaiiAnimesKMP:composeApp", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class SyncListsDeltaDto {
    private final ListDeltaDto favorites;
    private final ListDeltaDto watching;
    private final ListDeltaDto views;
    private final ListDeltaDto watchLater;
    private final List<WatchProgressDto> progressUpdated;
    private final List<Integer> progressDeleted;
    private final List<ProgressDeletionDto> progressDeletions;
    private final String nextCursor;
    private final boolean hasMore;

    @JvmField
    private static int $stable;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);

    @JvmField
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> {
        return new ArrayListSerializer(WatchProgressDto$$serializer.INSTANCE);
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> {
        return new ArrayListSerializer(IntSerializer.INSTANCE);
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> {
        return new ArrayListSerializer(ProgressDeletionDto$$serializer.INSTANCE);
    }), null, null};

    private static /* synthetic */ void getFavorites$annotations() {
    }

    private static /* synthetic */ void getWatching$annotations() {
    }

    private static /* synthetic */ void getViews$annotations() {
    }

    private static /* synthetic */ void getWatchLater$annotations() {
    }

    private static /* synthetic */ void getProgressUpdated$annotations() {
    }

    private static /* synthetic */ void getProgressDeleted$annotations() {
    }

    private ListDeltaDto component1() {
        return this.favorites;
    }

    private ListDeltaDto component2() {
        return this.watching;
    }

    private ListDeltaDto component3() {
        return this.views;
    }

    private ListDeltaDto component4() {
        return this.watchLater;
    }

    private List<WatchProgressDto> component5() {
        return this.progressUpdated;
    }

    private List<Integer> component6() {
        return this.progressDeleted;
    }

    private List<ProgressDeletionDto> component7() {
        return this.progressDeletions;
    }

    private String component8() {
        return this.nextCursor;
    }

    private boolean component9() {
        return this.hasMore;
    }

    private static SyncListsDeltaDto copy(ListDeltaDto favorites, ListDeltaDto watching, ListDeltaDto views, ListDeltaDto watchLater, List<WatchProgressDto> progressUpdated, List<Integer> progressDeleted, List<ProgressDeletionDto> progressDeletions, String nextCursor, boolean hasMore) {
        Intrinsics.checkNotNullParameter(progressUpdated, "progressUpdated");
        Intrinsics.checkNotNullParameter(progressDeleted, "progressDeleted");
        Intrinsics.checkNotNullParameter(progressDeletions, "progressDeletions");
        return new SyncListsDeltaDto(favorites, watching, views, watchLater, progressUpdated, progressDeleted, progressDeletions, nextCursor, hasMore);
    }

    public final String toString() {
        return "SyncListsDeltaDto(favorites=" + this.favorites + ", watching=" + this.watching + ", views=" + this.views + ", watchLater=" + this.watchLater + ", progressUpdated=" + this.progressUpdated + ", progressDeleted=" + this.progressDeleted + ", progressDeletions=" + this.progressDeletions + ", nextCursor=" + this.nextCursor + ", hasMore=" + this.hasMore + ")";
    }

    public final int hashCode() {
        return ((((((((((((((((this.favorites == null ? 0 : this.favorites.hashCode()) * 31) + (this.watching == null ? 0 : this.watching.hashCode())) * 31) + (this.views == null ? 0 : this.views.hashCode())) * 31) + (this.watchLater == null ? 0 : this.watchLater.hashCode())) * 31) + this.progressUpdated.hashCode()) * 31) + this.progressDeleted.hashCode()) * 31) + this.progressDeletions.hashCode()) * 31) + (this.nextCursor == null ? 0 : this.nextCursor.hashCode())) * 31) + Boolean.hashCode(this.hasMore);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SyncListsDeltaDto)) {
            return false;
        }
        SyncListsDeltaDto syncListsDeltaDto = (SyncListsDeltaDto) other;
        return Intrinsics.areEqual(this.favorites, syncListsDeltaDto.favorites) && Intrinsics.areEqual(this.watching, syncListsDeltaDto.watching) && Intrinsics.areEqual(this.views, syncListsDeltaDto.views) && Intrinsics.areEqual(this.watchLater, syncListsDeltaDto.watchLater) && Intrinsics.areEqual(this.progressUpdated, syncListsDeltaDto.progressUpdated) && Intrinsics.areEqual(this.progressDeleted, syncListsDeltaDto.progressDeleted) && Intrinsics.areEqual(this.progressDeletions, syncListsDeltaDto.progressDeletions) && Intrinsics.areEqual(this.nextCursor, syncListsDeltaDto.nextCursor) && this.hasMore == syncListsDeltaDto.hasMore;
    }

    public SyncListsDeltaDto() {
        this((ListDeltaDto) null, (ListDeltaDto) null, (ListDeltaDto) null, (ListDeltaDto) null, (List) null, (List) null, (List) null, (String) null, false, 511);
    }

    /* JADX INFO: compiled from: SyncDtos.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/remote/dto/SyncListsDeltaDto$Companion.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/SyncListsDeltaDto$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/SyncListsDeltaDto;", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        public /* synthetic */ Companion(byte b) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<SyncListsDeltaDto> serializer() {
            return SyncListsDeltaDto$$serializer.INSTANCE;
        }
    }

    public SyncListsDeltaDto(ListDeltaDto favorites, ListDeltaDto watching, ListDeltaDto views, ListDeltaDto watchLater, List<WatchProgressDto> list, List<Integer> list2, List<ProgressDeletionDto> list3, String nextCursor, boolean hasMore) {
        Intrinsics.checkNotNullParameter(list, "progressUpdated");
        Intrinsics.checkNotNullParameter(list2, "progressDeleted");
        Intrinsics.checkNotNullParameter(list3, "progressDeletions");
        this.favorites = favorites;
        this.watching = watching;
        this.views = views;
        this.watchLater = watchLater;
        this.progressUpdated = list;
        this.progressDeleted = list2;
        this.progressDeletions = list3;
        this.nextCursor = nextCursor;
        this.hasMore = hasMore;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$KawaiiAnimesKMP_composeApp(SyncListsDeltaDto self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        boolean z = output.shouldEncodeElementDefault(serialDesc, 0) || self.favorites != null;
        if (z) {
            output.encodeNullableSerializableElement(serialDesc, 0, ListDeltaDto$$serializer.INSTANCE, self.favorites);
        }
        boolean z2 = output.shouldEncodeElementDefault(serialDesc, 1) || self.watching != null;
        if (z2) {
            output.encodeNullableSerializableElement(serialDesc, 1, ListDeltaDto$$serializer.INSTANCE, self.watching);
        }
        boolean z3 = output.shouldEncodeElementDefault(serialDesc, 2) || self.views != null;
        if (z3) {
            output.encodeNullableSerializableElement(serialDesc, 2, ListDeltaDto$$serializer.INSTANCE, self.views);
        }
        boolean z4 = output.shouldEncodeElementDefault(serialDesc, 3) || self.watchLater != null;
        if (z4) {
            output.encodeNullableSerializableElement(serialDesc, 3, ListDeltaDto$$serializer.INSTANCE, self.watchLater);
        }
        boolean z5 = output.shouldEncodeElementDefault(serialDesc, 4) || !Intrinsics.areEqual(self.progressUpdated, CollectionsKt.emptyList());
        if (z5) {
            output.encodeSerializableElement(serialDesc, 4, (SerializationStrategy) lazyArr[4].getValue(), self.progressUpdated);
        }
        boolean z6 = output.shouldEncodeElementDefault(serialDesc, 5) || !Intrinsics.areEqual(self.progressDeleted, CollectionsKt.emptyList());
        if (z6) {
            output.encodeSerializableElement(serialDesc, 5, (SerializationStrategy) lazyArr[5].getValue(), self.progressDeleted);
        }
        boolean z7 = output.shouldEncodeElementDefault(serialDesc, 6) || !Intrinsics.areEqual(self.progressDeletions, CollectionsKt.emptyList());
        if (z7) {
            output.encodeSerializableElement(serialDesc, 6, (SerializationStrategy) lazyArr[6].getValue(), self.progressDeletions);
        }
        boolean z8 = output.shouldEncodeElementDefault(serialDesc, 7) || self.nextCursor != null;
        if (z8) {
            output.encodeNullableSerializableElement(serialDesc, 7, StringSerializer.INSTANCE, self.nextCursor);
        }
        boolean z9 = output.shouldEncodeElementDefault(serialDesc, 8) || self.hasMore;
        if (z9) {
            output.encodeBooleanElement(serialDesc, 8, self.hasMore);
        }
    }

    public /* synthetic */ SyncListsDeltaDto(int seen0, ListDeltaDto favorites, ListDeltaDto watching, ListDeltaDto views, ListDeltaDto watchLater, List progressUpdated, List progressDeleted, List progressDeletions, String nextCursor, boolean hasMore) {
        if ((0 & seen0) != 0) {
            PluginExceptionsKt.throwMissingFieldException(seen0, 0, SyncListsDeltaDto$$serializer.INSTANCE.getDescriptor());
        }
        if ((seen0 & 1) == 0) {
            this.favorites = null;
        } else {
            this.favorites = favorites;
        }
        if ((seen0 & 2) == 0) {
            this.watching = null;
        } else {
            this.watching = watching;
        }
        if ((seen0 & 4) == 0) {
            this.views = null;
        } else {
            this.views = views;
        }
        if ((seen0 & 8) == 0) {
            this.watchLater = null;
        } else {
            this.watchLater = watchLater;
        }
        if ((seen0 & 16) == 0) {
            this.progressUpdated = CollectionsKt.emptyList();
        } else {
            this.progressUpdated = progressUpdated;
        }
        if ((seen0 & 32) == 0) {
            this.progressDeleted = CollectionsKt.emptyList();
        } else {
            this.progressDeleted = progressDeleted;
        }
        if ((seen0 & 64) == 0) {
            this.progressDeletions = CollectionsKt.emptyList();
        } else {
            this.progressDeletions = progressDeletions;
        }
        if ((seen0 & 128) == 0) {
            this.nextCursor = null;
        } else {
            this.nextCursor = nextCursor;
        }
        if ((seen0 & 256) == 0) {
            this.hasMore = false;
        } else {
            this.hasMore = hasMore;
        }
    }

    public final ListDeltaDto getFavorites() {
        return this.favorites;
    }

    public final ListDeltaDto getWatching() {
        return this.watching;
    }

    public final ListDeltaDto getViews() {
        return this.views;
    }

    public final ListDeltaDto getWatchLater() {
        return this.watchLater;
    }

    private /* synthetic */ SyncListsDeltaDto(ListDeltaDto listDeltaDto, ListDeltaDto listDeltaDto2, ListDeltaDto listDeltaDto3, ListDeltaDto listDeltaDto4, List list, List list2, List list3, String str, boolean z, int i) {
        this(null, null, null, null, CollectionsKt.emptyList(), CollectionsKt.emptyList(), CollectionsKt.emptyList(), null, false);
    }

    public final List<WatchProgressDto> getProgressUpdated() {
        return this.progressUpdated;
    }

    public final List<Integer> getProgressDeleted() {
        return this.progressDeleted;
    }

    public final List<ProgressDeletionDto> getProgressDeletions() {
        return this.progressDeletions;
    }

    public final String getNextCursor() {
        return this.nextCursor;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    private static /* synthetic */ SyncListsDeltaDto copy$default$33997ac7(SyncListsDeltaDto syncListsDeltaDto, ListDeltaDto listDeltaDto, ListDeltaDto listDeltaDto2, ListDeltaDto listDeltaDto3, ListDeltaDto listDeltaDto4, List list, List list2, List list3, String str, boolean z, int i) {
        if ((i & 1) != 0) {
            listDeltaDto = syncListsDeltaDto.favorites;
        }
        if ((i & 2) != 0) {
            listDeltaDto2 = syncListsDeltaDto.watching;
        }
        if ((i & 4) != 0) {
            listDeltaDto3 = syncListsDeltaDto.views;
        }
        if ((i & 8) != 0) {
            listDeltaDto4 = syncListsDeltaDto.watchLater;
        }
        if ((i & 16) != 0) {
            list = syncListsDeltaDto.progressUpdated;
        }
        if ((i & 32) != 0) {
            list2 = syncListsDeltaDto.progressDeleted;
        }
        if ((i & 64) != 0) {
            list3 = syncListsDeltaDto.progressDeletions;
        }
        if ((i & 128) != 0) {
            str = syncListsDeltaDto.nextCursor;
        }
        if ((i & 256) != 0) {
            z = syncListsDeltaDto.hasMore;
        }
        List list4 = list;
        List list5 = list2;
        List list6 = list3;
        Intrinsics.checkNotNullParameter(list4, "progressUpdated");
        Intrinsics.checkNotNullParameter(list5, "progressDeleted");
        Intrinsics.checkNotNullParameter(list6, "progressDeletions");
        return new SyncListsDeltaDto(listDeltaDto, listDeltaDto2, listDeltaDto3, listDeltaDto4, list4, list5, list6, str, z);
    }
}
