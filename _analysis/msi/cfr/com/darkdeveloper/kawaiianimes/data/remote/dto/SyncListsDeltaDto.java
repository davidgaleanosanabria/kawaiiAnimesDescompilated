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
 *  kotlinx.serialization.internal.StringSerializer
 */
package com.darkdeveloper.kawaiianimes.data.remote.dto;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.data.remote.dto.ListDeltaDto;
import com.darkdeveloper.kawaiianimes.data.remote.dto.ListDeltaDto$;
import com.darkdeveloper.kawaiianimes.data.remote.dto.ProgressDeletionDto;
import com.darkdeveloper.kawaiianimes.data.remote.dto.ProgressDeletionDto$;
import com.darkdeveloper.kawaiianimes.data.remote.dto.SyncListsDeltaDto$;
import com.darkdeveloper.kawaiianimes.data.remote.dto.WatchProgressDto;
import com.darkdeveloper.kawaiianimes.data.remote.dto.WatchProgressDto$;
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

@Serializable
@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u0000 L2\u00020\u0001:\u0002KLB}\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\b\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011\u00a2\u0006\u0004\b\u0012\u0010\u0013B\u0085\u0001\b\u0010\u0012\u0006\u0010\u0014\u001a\u00020\u000b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\b\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u00a2\u0006\u0004\b\u0012\u0010\u0017J\u000b\u00104\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000f\u00108\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u00c6\u0003J\u000f\u00109\u001a\b\u0012\u0004\u0012\u00020\u000b0\bH\u00c6\u0003J\u000f\u0010:\u001a\b\u0012\u0004\u0012\u00020\r0\bH\u00c6\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u000fH\u00c6\u0003J\t\u0010<\u001a\u00020\u0011H\u00c6\u0003J\u007f\u0010=\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u0011H\u00c6\u0001J\u0014\u0010>\u001a\u00020\u00112\b\u0010?\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010@\u001a\u00020\u000bH\u00d6\u0081\u0004J\n\u0010A\u001a\u00020\u000fH\u00d6\u0081\u0004J)\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u00020\u00002\u0006\u0010E\u001a\u00020F2\u0006\u0010G\u001a\u00020HH\u0001b\u0002\bJ\u00a2\u0006\u0002\bIR,\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004r\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(\u001e\u00a2\u0006\u000e\n\u0000\u0012\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR,\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004r\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(!\u00a2\u0006\u000e\n\u0000\u0012\u0004\b\u001f\u0010\u0019\u001a\u0004\b \u0010\u001bR,\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004r\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b($\u00a2\u0006\u000e\n\u0000\u0012\u0004\b\"\u0010\u0019\u001a\u0004\b#\u0010\u001bR,\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004r\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b('\u00a2\u0006\u000e\n\u0000\u0012\u0004\b%\u0010\u0019\u001a\u0004\b&\u0010\u001bR0\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006X\u0087\u0004r\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(+\u00a2\u0006\u000e\n\u0000\u0012\u0004\b(\u0010\u0019\u001a\u0004\b)\u0010*R0\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\b8\u0006X\u0087\u0004r\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(.\u00a2\u0006\u000e\n\u0000\u0012\u0004\b,\u0010\u0019\u001a\u0004\b-\u0010*R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\b\u00a2\u0006\b\n\u0000\u001a\u0004\b/\u0010*R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0011\u0010\u0010\u001a\u00020\u0011\u00a2\u0006\b\n\u0000\u001a\u0004\b2\u00103\u00ca\u0001\u0002\bN\u00ca\u0001\f\bO\u0012\b\bP\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006M"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/SyncListsDeltaDto;", "", "favorites", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ListDeltaDto;", "watching", "views", "watchLater", "progressUpdated", "", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/WatchProgressDto;", "progressDeleted", "", "progressDeletions", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ProgressDeletionDto;", "nextCursor", "", "hasMore", "", "<init>", "(Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ListDeltaDto;Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ListDeltaDto;Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ListDeltaDto;Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ListDeltaDto;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Z)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/darkdeveloper/kawaiianimes/data/remote/dto/ListDeltaDto;Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ListDeltaDto;Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ListDeltaDto;Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ListDeltaDto;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;ZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getFavorites$annotations", "()V", "getFavorites", "()Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ListDeltaDto;", "Lkotlinx/serialization/SerialName;", "value", "f", "getWatching$annotations", "getWatching", "w", "getViews$annotations", "getViews", "v", "getWatchLater$annotations", "getWatchLater", "wl", "getProgressUpdated$annotations", "getProgressUpdated", "()Ljava/util/List;", "pr", "getProgressDeleted$annotations", "getProgressDeleted", "pd", "getProgressDeletions", "getNextCursor", "()Ljava/lang/String;", "getHasMore", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$KawaiiAnimesKMP_composeApp", "Lkotlin/jvm/JvmStatic;", "$serializer", "Companion", "KawaiiAnimesKMP:composeApp", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class SyncListsDeltaDto {
    public static final Companion Companion = new Companion(0);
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
    @JvmField
    private static final Lazy<KSerializer<Object>>[] $childSerializers;

    /*
     * WARNING - void declaration
     */
    public SyncListsDeltaDto(ListDeltaDto favorites, ListDeltaDto watching2, ListDeltaDto views, ListDeltaDto watchLater, List<WatchProgressDto> progressUpdated, List<Integer> progressDeleted, List<ProgressDeletionDto> progressDeletions, String nextCursor, boolean hasMore) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter(progressUpdated, (String)"progressUpdated");
        Intrinsics.checkNotNullParameter(progressDeleted, (String)"progressDeleted");
        Intrinsics.checkNotNullParameter(progressDeletions, (String)"progressDeletions");
        this.favorites = var1_1;
        this.watching = var2_2;
        this.views = var3_3;
        this.watchLater = watchLater;
        this.progressUpdated = progressUpdated;
        this.progressDeleted = progressDeleted;
        this.progressDeletions = progressDeletions;
        this.nextCursor = nextCursor;
        this.hasMore = hasMore;
    }

    private /* synthetic */ SyncListsDeltaDto(ListDeltaDto listDeltaDto, ListDeltaDto listDeltaDto2, ListDeltaDto listDeltaDto3, ListDeltaDto listDeltaDto4, List list, List list2, List list3, String string2, boolean bl, int n) {
        list = CollectionsKt.emptyList();
        list2 = CollectionsKt.emptyList();
        list3 = CollectionsKt.emptyList();
        this(null, null, null, null, list, list2, list3, null, false);
    }

    public final ListDeltaDto getFavorites() {
        return this.favorites;
    }

    private static /* synthetic */ void getFavorites$annotations() {
    }

    public final ListDeltaDto getWatching() {
        return this.watching;
    }

    private static /* synthetic */ void getWatching$annotations() {
    }

    public final ListDeltaDto getViews() {
        return this.views;
    }

    private static /* synthetic */ void getViews$annotations() {
    }

    public final ListDeltaDto getWatchLater() {
        return this.watchLater;
    }

    private static /* synthetic */ void getWatchLater$annotations() {
    }

    public final List<WatchProgressDto> getProgressUpdated() {
        return this.progressUpdated;
    }

    private static /* synthetic */ void getProgressUpdated$annotations() {
    }

    public final List<Integer> getProgressDeleted() {
        return this.progressDeleted;
    }

    private static /* synthetic */ void getProgressDeleted$annotations() {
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

    /*
     * WARNING - void declaration
     */
    private static SyncListsDeltaDto copy(ListDeltaDto favorites, ListDeltaDto watching2, ListDeltaDto views, ListDeltaDto watchLater, List<WatchProgressDto> progressUpdated, List<Integer> progressDeleted, List<ProgressDeletionDto> progressDeletions, String nextCursor, boolean hasMore) {
        void var3_3;
        void var2_2;
        void var1_1;
        ListDeltaDto listDeltaDto;
        Intrinsics.checkNotNullParameter(progressUpdated, (String)"progressUpdated");
        Intrinsics.checkNotNullParameter(progressDeleted, (String)"progressDeleted");
        Intrinsics.checkNotNullParameter(progressDeletions, (String)"progressDeletions");
        return new SyncListsDeltaDto(listDeltaDto, (ListDeltaDto)var1_1, (ListDeltaDto)var2_2, (ListDeltaDto)var3_3, progressUpdated, progressDeleted, progressDeletions, nextCursor, hasMore);
    }

    private static /* synthetic */ SyncListsDeltaDto copy$default$33997ac7(SyncListsDeltaDto object, ListDeltaDto listDeltaDto, ListDeltaDto listDeltaDto2, ListDeltaDto listDeltaDto3, ListDeltaDto object2, List list, List list2, List object3, String string2, boolean bl, int n) {
        if ((n & 1) != 0) {
            listDeltaDto = ((SyncListsDeltaDto)object).favorites;
        }
        if ((n & 2) != 0) {
            listDeltaDto2 = ((SyncListsDeltaDto)object).watching;
        }
        if ((n & 4) != 0) {
            listDeltaDto3 = ((SyncListsDeltaDto)object).views;
        }
        if ((n & 8) != 0) {
            object2 = ((SyncListsDeltaDto)object).watchLater;
        }
        if ((n & 0x10) != 0) {
            list = ((SyncListsDeltaDto)object).progressUpdated;
        }
        if ((n & 0x20) != 0) {
            list2 = ((SyncListsDeltaDto)object).progressDeleted;
        }
        if ((n & 0x40) != 0) {
            object3 = ((SyncListsDeltaDto)object).progressDeletions;
        }
        if ((n & 0x80) != 0) {
            string2 = ((SyncListsDeltaDto)object).nextCursor;
        }
        if ((n & 0x100) != 0) {
            bl = ((SyncListsDeltaDto)object).hasMore;
        }
        ListDeltaDto listDeltaDto4 = listDeltaDto;
        ListDeltaDto listDeltaDto5 = listDeltaDto2;
        ListDeltaDto listDeltaDto6 = listDeltaDto3;
        ListDeltaDto listDeltaDto7 = object2;
        List<WatchProgressDto> list3 = list;
        List<Integer> list4 = list2;
        List<ProgressDeletionDto> list5 = object3;
        boolean bl2 = bl;
        object3 = string2;
        list2 = list5;
        list = list4;
        object2 = list3;
        listDeltaDto3 = listDeltaDto7;
        listDeltaDto2 = listDeltaDto6;
        listDeltaDto = listDeltaDto5;
        object = listDeltaDto4;
        Intrinsics.checkNotNullParameter((Object)object2, (String)"progressUpdated");
        Intrinsics.checkNotNullParameter(list, (String)"progressDeleted");
        Intrinsics.checkNotNullParameter(list2, (String)"progressDeletions");
        return new SyncListsDeltaDto((ListDeltaDto)object, listDeltaDto, listDeltaDto2, listDeltaDto3, (List<WatchProgressDto>)object2, list, list2, (String)object3, bl2);
    }

    public final String toString() {
        return "SyncListsDeltaDto(favorites=" + this.favorites + ", watching=" + this.watching + ", views=" + this.views + ", watchLater=" + this.watchLater + ", progressUpdated=" + this.progressUpdated + ", progressDeleted=" + this.progressDeleted + ", progressDeletions=" + this.progressDeletions + ", nextCursor=" + this.nextCursor + ", hasMore=" + this.hasMore + ")";
    }

    public final int hashCode() {
        int n = this.favorites == null ? 0 : this.favorites.hashCode();
        n = n * 31 + (this.watching == null ? 0 : this.watching.hashCode());
        n = n * 31 + (this.views == null ? 0 : this.views.hashCode());
        n = n * 31 + (this.watchLater == null ? 0 : this.watchLater.hashCode());
        n = n * 31 + ((Object)this.progressUpdated).hashCode();
        n = n * 31 + ((Object)this.progressDeleted).hashCode();
        n = n * 31 + ((Object)this.progressDeletions).hashCode();
        n = n * 31 + (this.nextCursor == null ? 0 : this.nextCursor.hashCode());
        n = n * 31 + Boolean.hashCode(this.hasMore);
        return n;
    }

    public final boolean equals(Object other) {
        SyncListsDeltaDto syncListsDeltaDto;
        if (this == other) {
            return true;
        }
        if (!(other instanceof SyncListsDeltaDto)) {
            return false;
        }
        syncListsDeltaDto = syncListsDeltaDto;
        if (!Intrinsics.areEqual((Object)this.favorites, (Object)syncListsDeltaDto.favorites)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.watching, (Object)syncListsDeltaDto.watching)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.views, (Object)syncListsDeltaDto.views)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.watchLater, (Object)syncListsDeltaDto.watchLater)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.progressUpdated, syncListsDeltaDto.progressUpdated)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.progressDeleted, syncListsDeltaDto.progressDeleted)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.progressDeletions, syncListsDeltaDto.progressDeletions)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.nextCursor, (Object)syncListsDeltaDto.nextCursor)) {
            return false;
        }
        return this.hasMore == syncListsDeltaDto.hasMore;
    }

    /*
     * WARNING - void declaration
     */
    @JvmStatic
    public static final /* synthetic */ void write$Self$KawaiiAnimesKMP_composeApp(SyncListsDeltaDto self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArray = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) ? true : self.favorites != null) {
            output.encodeNullableSerializableElement(serialDesc, 0, (SerializationStrategy)ListDeltaDto$.serializer.INSTANCE, (Object)self.favorites);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) ? true : self.watching != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, (SerializationStrategy)ListDeltaDto$.serializer.INSTANCE, (Object)self.watching);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) ? true : self.views != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, (SerializationStrategy)ListDeltaDto$.serializer.INSTANCE, (Object)self.views);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) ? true : self.watchLater != null) {
            output.encodeNullableSerializableElement(serialDesc, 3, (SerializationStrategy)ListDeltaDto$.serializer.INSTANCE, (Object)self.watchLater);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) ? true : !Intrinsics.areEqual(self.progressUpdated, (Object)CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 4, (SerializationStrategy)lazyArray[4].getValue(), self.progressUpdated);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) ? true : !Intrinsics.areEqual(self.progressDeleted, (Object)CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 5, (SerializationStrategy)lazyArray[5].getValue(), self.progressDeleted);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) ? true : !Intrinsics.areEqual(self.progressDeletions, (Object)CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 6, (SerializationStrategy)lazyArray[6].getValue(), self.progressDeletions);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) ? true : self.nextCursor != null) {
            output.encodeNullableSerializableElement(serialDesc, 7, (SerializationStrategy)StringSerializer.INSTANCE, (Object)self.nextCursor);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) ? true : self.hasMore) {
            SyncListsDeltaDto syncListsDeltaDto;
            void var2_2;
            void var1_1;
            var1_1.encodeBooleanElement((SerialDescriptor)var2_2, 8, syncListsDeltaDto.hasMore);
        }
    }

    /*
     * WARNING - void declaration
     */
    public /* synthetic */ SyncListsDeltaDto(int seen0, ListDeltaDto favorites, ListDeltaDto watching2, ListDeltaDto views, ListDeltaDto watchLater, List progressUpdated, List progressDeleted, List progressDeletions, String nextCursor, boolean hasMore) {
        void var1_1;
        void var3_3;
        void var2_2;
        if ((0 & seen0) != 0) {
            PluginExceptionsKt.throwMissingFieldException((int)seen0, (int)0, (SerialDescriptor)$serializer.INSTANCE.getDescriptor());
        }
        this.favorites = (seen0 & 1) == 0 ? null : var2_2;
        this.watching = (seen0 & 2) == 0 ? null : var3_3;
        this.views = (seen0 & 4) == 0 ? null : views;
        this.watchLater = (seen0 & 8) == 0 ? null : watchLater;
        this.progressUpdated = (seen0 & 0x10) == 0 ? CollectionsKt.emptyList() : progressUpdated;
        this.progressDeleted = (seen0 & 0x20) == 0 ? CollectionsKt.emptyList() : progressDeleted;
        this.progressDeletions = (seen0 & 0x40) == 0 ? CollectionsKt.emptyList() : progressDeletions;
        this.nextCursor = (seen0 & 0x80) == 0 ? null : nextCursor;
        if ((var1_1 & 0x100) == 0) {
            this.hasMore = false;
            return;
        }
        this.hasMore = hasMore;
    }

    public SyncListsDeltaDto() {
        this(null, null, null, null, null, null, null, null, false, 511);
    }

    public static final /* synthetic */ Lazy[] access$get$childSerializers$cp() {
        return $childSerializers;
    }

    static {
        Lazy[] lazyArray = new Lazy[9];
        Lazy[] lazyArray2 = lazyArray;
        lazyArray[0] = null;
        lazyArray2[1] = null;
        lazyArray2[2] = null;
        lazyArray2[3] = null;
        lazyArray2[4] = LazyKt.lazy((LazyThreadSafetyMode)LazyThreadSafetyMode.PUBLICATION, () -> (KSerializer)new ArrayListSerializer((KSerializer)WatchProgressDto$.serializer.INSTANCE));
        lazyArray2[5] = LazyKt.lazy((LazyThreadSafetyMode)LazyThreadSafetyMode.PUBLICATION, () -> (KSerializer)new ArrayListSerializer((KSerializer)IntSerializer.INSTANCE));
        lazyArray2[6] = LazyKt.lazy((LazyThreadSafetyMode)LazyThreadSafetyMode.PUBLICATION, () -> (KSerializer)new ArrayListSerializer((KSerializer)ProgressDeletionDto$.serializer.INSTANCE));
        lazyArray2[7] = null;
        lazyArray2[8] = null;
        $childSerializers = lazyArray2;
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a8\u0006\u0007"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/SyncListsDeltaDto$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/SyncListsDeltaDto;", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        private Companion() {
        }

        public final KSerializer<SyncListsDeltaDto> serializer() {
            return (KSerializer)$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(byte by) {
            this();
        }
    }
}

