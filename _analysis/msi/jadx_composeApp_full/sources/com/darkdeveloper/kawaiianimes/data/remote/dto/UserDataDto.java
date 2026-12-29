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
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/remote/dto/UserDataDto.class */
@StabilityInferred(parameters = 1)
@Serializable
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u0000 H2\u00020\u0001:\u0002GHB\u008d\u0001\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000b\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u0003¢\u0006\u0004\b\u0011\u0010\u0012B\u009f\u0001\b\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0010\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000b\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0003\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0011\u0010\u0016J\u000f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u00101\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u00102\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u00103\u001a\b\u0012\u0004\u0012\u00020\t0\u0003HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000f\u00105\u001a\b\u0012\u0004\u0012\u00020\r0\u0003HÆ\u0003J\t\u00106\u001a\u00020\u000bHÆ\u0003J\u000f\u00107\u001a\b\u0012\u0004\u0012\u00020\u00100\u0003HÆ\u0003J\u008f\u0001\u00108\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u000b2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u0003HÆ\u0001J\u0014\u00109\u001a\u00020:2\b\u0010;\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010<\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010=\u001a\u00020\u000bHÖ\u0081\u0004J)\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u00020\u00002\u0006\u0010A\u001a\u00020B2\u0006\u0010C\u001a\u00020DH\u0001b\u0002\bF¢\u0006\u0002\bER0\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004r\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u001d¢\u0006\u000e\n\u0000\u0012\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR0\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004r\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b( ¢\u0006\u000e\n\u0000\u0012\u0004\b\u001e\u0010\u0018\u001a\u0004\b\u001f\u0010\u001aR0\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004r\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(#¢\u0006\u000e\n\u0000\u0012\u0004\b!\u0010\u0018\u001a\u0004\b\"\u0010\u001aR0\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004r\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(&¢\u0006\u000e\n\u0000\u0012\u0004\b$\u0010\u0018\u001a\u0004\b%\u0010\u001aR0\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u00038\u0006X\u0087\u0004r\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b()¢\u0006\u000e\n\u0000\u0012\u0004\b'\u0010\u0018\u001a\u0004\b(\u0010\u001aR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001aR\u0011\u0010\u000e\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b-\u0010+R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u001aÊ\u0001\u0002\bJÊ\u0001\f\bK\u0012\b\bL\u0012\u0004\b\u0003\u0010\u0002¨\u0006I"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/UserDataDto;", "", "favorites", "", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ListItemDto;", "watching", "views", "watchLater", "progress", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/WatchProgressDto;", "changesCursor", "", "progressDeletions", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ProgressDeletionDto;", "progressGeneration", "progressDeleted", "", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/util/List;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getFavorites$annotations", "()V", "getFavorites", "()Ljava/util/List;", "Lkotlinx/serialization/SerialName;", "value", "f", "getWatching$annotations", "getWatching", "w", "getViews$annotations", "getViews", "v", "getWatchLater$annotations", "getWatchLater", "wl", "getProgress$annotations", "getProgress", "pr", "getChangesCursor", "()Ljava/lang/String;", "getProgressDeletions", "getProgressGeneration", "getProgressDeleted", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$KawaiiAnimesKMP_composeApp", "Lkotlin/jvm/JvmStatic;", "$serializer", "Companion", "KawaiiAnimesKMP:composeApp", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class UserDataDto {
    private final List<ListItemDto> favorites;
    private final List<ListItemDto> watching;
    private final List<ListItemDto> views;
    private final List<ListItemDto> watchLater;
    private final List<WatchProgressDto> progress;
    private final String changesCursor;
    private final List<ProgressDeletionDto> progressDeletions;
    private final String progressGeneration;
    private final List<Integer> progressDeleted;

    @JvmField
    private static int $stable;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);

    @JvmField
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> {
        return new ArrayListSerializer(ListItemDto$$serializer.INSTANCE);
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> {
        return new ArrayListSerializer(ListItemDto$$serializer.INSTANCE);
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> {
        return new ArrayListSerializer(ListItemDto$$serializer.INSTANCE);
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> {
        return new ArrayListSerializer(ListItemDto$$serializer.INSTANCE);
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> {
        return new ArrayListSerializer(WatchProgressDto$$serializer.INSTANCE);
    }), null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> {
        return new ArrayListSerializer(ProgressDeletionDto$$serializer.INSTANCE);
    }), null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> {
        return new ArrayListSerializer(IntSerializer.INSTANCE);
    })};

    private static /* synthetic */ void getFavorites$annotations() {
    }

    private static /* synthetic */ void getWatching$annotations() {
    }

    private static /* synthetic */ void getViews$annotations() {
    }

    private static /* synthetic */ void getWatchLater$annotations() {
    }

    private static /* synthetic */ void getProgress$annotations() {
    }

    private List<ListItemDto> component1() {
        return this.favorites;
    }

    private List<ListItemDto> component2() {
        return this.watching;
    }

    private List<ListItemDto> component3() {
        return this.views;
    }

    private List<ListItemDto> component4() {
        return this.watchLater;
    }

    private List<WatchProgressDto> component5() {
        return this.progress;
    }

    private String component6() {
        return this.changesCursor;
    }

    private List<ProgressDeletionDto> component7() {
        return this.progressDeletions;
    }

    private String component8() {
        return this.progressGeneration;
    }

    private List<Integer> component9() {
        return this.progressDeleted;
    }

    private static UserDataDto copy(List<ListItemDto> favorites, List<ListItemDto> watching, List<ListItemDto> views, List<ListItemDto> watchLater, List<WatchProgressDto> progress, String changesCursor, List<ProgressDeletionDto> progressDeletions, String progressGeneration, List<Integer> progressDeleted) {
        Intrinsics.checkNotNullParameter(favorites, "favorites");
        Intrinsics.checkNotNullParameter(watching, "watching");
        Intrinsics.checkNotNullParameter(views, "views");
        Intrinsics.checkNotNullParameter(watchLater, "watchLater");
        Intrinsics.checkNotNullParameter(progress, "progress");
        Intrinsics.checkNotNullParameter(progressDeletions, "progressDeletions");
        Intrinsics.checkNotNullParameter(progressGeneration, "progressGeneration");
        Intrinsics.checkNotNullParameter(progressDeleted, "progressDeleted");
        return new UserDataDto(favorites, watching, views, watchLater, progress, changesCursor, progressDeletions, progressGeneration, progressDeleted);
    }

    public final String toString() {
        return "UserDataDto(favorites=" + this.favorites + ", watching=" + this.watching + ", views=" + this.views + ", watchLater=" + this.watchLater + ", progress=" + this.progress + ", changesCursor=" + this.changesCursor + ", progressDeletions=" + this.progressDeletions + ", progressGeneration=" + this.progressGeneration + ", progressDeleted=" + this.progressDeleted + ")";
    }

    public final int hashCode() {
        return (((((((((((((((this.favorites.hashCode() * 31) + this.watching.hashCode()) * 31) + this.views.hashCode()) * 31) + this.watchLater.hashCode()) * 31) + this.progress.hashCode()) * 31) + (this.changesCursor == null ? 0 : this.changesCursor.hashCode())) * 31) + this.progressDeletions.hashCode()) * 31) + this.progressGeneration.hashCode()) * 31) + this.progressDeleted.hashCode();
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserDataDto)) {
            return false;
        }
        UserDataDto userDataDto = (UserDataDto) other;
        return Intrinsics.areEqual(this.favorites, userDataDto.favorites) && Intrinsics.areEqual(this.watching, userDataDto.watching) && Intrinsics.areEqual(this.views, userDataDto.views) && Intrinsics.areEqual(this.watchLater, userDataDto.watchLater) && Intrinsics.areEqual(this.progress, userDataDto.progress) && Intrinsics.areEqual(this.changesCursor, userDataDto.changesCursor) && Intrinsics.areEqual(this.progressDeletions, userDataDto.progressDeletions) && Intrinsics.areEqual(this.progressGeneration, userDataDto.progressGeneration) && Intrinsics.areEqual(this.progressDeleted, userDataDto.progressDeleted);
    }

    public UserDataDto() {
        this((List) null, (List) null, (List) null, (List) null, (List) null, (String) null, (List) null, (String) null, (List) null, 511);
    }

    /* JADX INFO: compiled from: SyncDtos.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/remote/dto/UserDataDto$Companion.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/UserDataDto$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/UserDataDto;", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        public /* synthetic */ Companion(byte b) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<UserDataDto> serializer() {
            return UserDataDto$$serializer.INSTANCE;
        }
    }

    public UserDataDto(List<ListItemDto> list, List<ListItemDto> list2, List<ListItemDto> list3, List<ListItemDto> list4, List<WatchProgressDto> list5, String changesCursor, List<ProgressDeletionDto> list6, String progressGeneration, List<Integer> list7) {
        Intrinsics.checkNotNullParameter(list, "favorites");
        Intrinsics.checkNotNullParameter(list2, "watching");
        Intrinsics.checkNotNullParameter(list3, "views");
        Intrinsics.checkNotNullParameter(list4, "watchLater");
        Intrinsics.checkNotNullParameter(list5, "progress");
        Intrinsics.checkNotNullParameter(list6, "progressDeletions");
        Intrinsics.checkNotNullParameter(progressGeneration, "progressGeneration");
        Intrinsics.checkNotNullParameter(list7, "progressDeleted");
        this.favorites = list;
        this.watching = list2;
        this.views = list3;
        this.watchLater = list4;
        this.progress = list5;
        this.changesCursor = changesCursor;
        this.progressDeletions = list6;
        this.progressGeneration = progressGeneration;
        this.progressDeleted = list7;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$KawaiiAnimesKMP_composeApp(UserDataDto self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        boolean z = output.shouldEncodeElementDefault(serialDesc, 0) || !Intrinsics.areEqual(self.favorites, CollectionsKt.emptyList());
        if (z) {
            output.encodeSerializableElement(serialDesc, 0, (SerializationStrategy) lazyArr[0].getValue(), self.favorites);
        }
        boolean z2 = output.shouldEncodeElementDefault(serialDesc, 1) || !Intrinsics.areEqual(self.watching, CollectionsKt.emptyList());
        if (z2) {
            output.encodeSerializableElement(serialDesc, 1, (SerializationStrategy) lazyArr[1].getValue(), self.watching);
        }
        boolean z3 = output.shouldEncodeElementDefault(serialDesc, 2) || !Intrinsics.areEqual(self.views, CollectionsKt.emptyList());
        if (z3) {
            output.encodeSerializableElement(serialDesc, 2, (SerializationStrategy) lazyArr[2].getValue(), self.views);
        }
        boolean z4 = output.shouldEncodeElementDefault(serialDesc, 3) || !Intrinsics.areEqual(self.watchLater, CollectionsKt.emptyList());
        if (z4) {
            output.encodeSerializableElement(serialDesc, 3, (SerializationStrategy) lazyArr[3].getValue(), self.watchLater);
        }
        boolean z5 = output.shouldEncodeElementDefault(serialDesc, 4) || !Intrinsics.areEqual(self.progress, CollectionsKt.emptyList());
        if (z5) {
            output.encodeSerializableElement(serialDesc, 4, (SerializationStrategy) lazyArr[4].getValue(), self.progress);
        }
        boolean z6 = output.shouldEncodeElementDefault(serialDesc, 5) || self.changesCursor != null;
        if (z6) {
            output.encodeNullableSerializableElement(serialDesc, 5, StringSerializer.INSTANCE, self.changesCursor);
        }
        boolean z7 = output.shouldEncodeElementDefault(serialDesc, 6) || !Intrinsics.areEqual(self.progressDeletions, CollectionsKt.emptyList());
        if (z7) {
            output.encodeSerializableElement(serialDesc, 6, (SerializationStrategy) lazyArr[6].getValue(), self.progressDeletions);
        }
        boolean z8 = output.shouldEncodeElementDefault(serialDesc, 7) || !Intrinsics.areEqual(self.progressGeneration, "");
        if (z8) {
            output.encodeStringElement(serialDesc, 7, self.progressGeneration);
        }
        boolean z9 = output.shouldEncodeElementDefault(serialDesc, 8) || !Intrinsics.areEqual(self.progressDeleted, CollectionsKt.emptyList());
        if (z9) {
            output.encodeSerializableElement(serialDesc, 8, (SerializationStrategy) lazyArr[8].getValue(), self.progressDeleted);
        }
    }

    public /* synthetic */ UserDataDto(int seen0, List favorites, List watching, List views, List watchLater, List progress, String changesCursor, List progressDeletions, String progressGeneration, List progressDeleted) {
        if ((0 & seen0) != 0) {
            PluginExceptionsKt.throwMissingFieldException(seen0, 0, UserDataDto$$serializer.INSTANCE.getDescriptor());
        }
        if ((seen0 & 1) == 0) {
            this.favorites = CollectionsKt.emptyList();
        } else {
            this.favorites = favorites;
        }
        if ((seen0 & 2) == 0) {
            this.watching = CollectionsKt.emptyList();
        } else {
            this.watching = watching;
        }
        if ((seen0 & 4) == 0) {
            this.views = CollectionsKt.emptyList();
        } else {
            this.views = views;
        }
        if ((seen0 & 8) == 0) {
            this.watchLater = CollectionsKt.emptyList();
        } else {
            this.watchLater = watchLater;
        }
        if ((seen0 & 16) == 0) {
            this.progress = CollectionsKt.emptyList();
        } else {
            this.progress = progress;
        }
        if ((seen0 & 32) == 0) {
            this.changesCursor = null;
        } else {
            this.changesCursor = changesCursor;
        }
        if ((seen0 & 64) == 0) {
            this.progressDeletions = CollectionsKt.emptyList();
        } else {
            this.progressDeletions = progressDeletions;
        }
        if ((seen0 & 128) == 0) {
            this.progressGeneration = "";
        } else {
            this.progressGeneration = progressGeneration;
        }
        if ((seen0 & 256) == 0) {
            this.progressDeleted = CollectionsKt.emptyList();
        } else {
            this.progressDeleted = progressDeleted;
        }
    }

    private /* synthetic */ UserDataDto(List list, List list2, List list3, List list4, List list5, String str, List list6, String str2, List list7, int i) {
        this(CollectionsKt.emptyList(), CollectionsKt.emptyList(), CollectionsKt.emptyList(), CollectionsKt.emptyList(), CollectionsKt.emptyList(), null, CollectionsKt.emptyList(), "", CollectionsKt.emptyList());
    }

    public final List<ListItemDto> getFavorites() {
        return this.favorites;
    }

    public final List<ListItemDto> getWatching() {
        return this.watching;
    }

    public final List<ListItemDto> getViews() {
        return this.views;
    }

    public final List<ListItemDto> getWatchLater() {
        return this.watchLater;
    }

    public final List<WatchProgressDto> getProgress() {
        return this.progress;
    }

    public final String getChangesCursor() {
        return this.changesCursor;
    }

    public final List<ProgressDeletionDto> getProgressDeletions() {
        return this.progressDeletions;
    }

    private String getProgressGeneration() {
        return this.progressGeneration;
    }

    public final List<Integer> getProgressDeleted() {
        return this.progressDeleted;
    }

    private static /* synthetic */ UserDataDto copy$default$e9f41f7(UserDataDto userDataDto, List list, List list2, List list3, List list4, List list5, String str, List list6, String str2, List list7, int i) {
        if ((i & 1) != 0) {
            list = userDataDto.favorites;
        }
        if ((i & 2) != 0) {
            list2 = userDataDto.watching;
        }
        if ((i & 4) != 0) {
            list3 = userDataDto.views;
        }
        if ((i & 8) != 0) {
            list4 = userDataDto.watchLater;
        }
        if ((i & 16) != 0) {
            list5 = userDataDto.progress;
        }
        if ((i & 32) != 0) {
            str = userDataDto.changesCursor;
        }
        if ((i & 64) != 0) {
            list6 = userDataDto.progressDeletions;
        }
        if ((i & 128) != 0) {
            str2 = userDataDto.progressGeneration;
        }
        if ((i & 256) != 0) {
            list7 = userDataDto.progressDeleted;
        }
        List list8 = list;
        List list9 = list2;
        List list10 = list3;
        List list11 = list4;
        List list12 = list5;
        List list13 = list6;
        String str3 = str2;
        List list14 = list7;
        Intrinsics.checkNotNullParameter(list8, "favorites");
        Intrinsics.checkNotNullParameter(list9, "watching");
        Intrinsics.checkNotNullParameter(list10, "views");
        Intrinsics.checkNotNullParameter(list11, "watchLater");
        Intrinsics.checkNotNullParameter(list12, "progress");
        Intrinsics.checkNotNullParameter(list13, "progressDeletions");
        Intrinsics.checkNotNullParameter(str3, "progressGeneration");
        Intrinsics.checkNotNullParameter(list14, "progressDeleted");
        return new UserDataDto(list8, list9, list10, list11, list12, str, list13, str3, list14);
    }
}
