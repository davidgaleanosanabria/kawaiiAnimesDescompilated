package com.darkdeveloper.kawaiianimes.data.remote.dto;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

/* JADX INFO: compiled from: SyncDtos.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/remote/dto/ReverseSyncPayload.class */
@StabilityInferred(parameters = 1)
@Serializable
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u0000 :2\u00020\u0001:\u00029:BM\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0003¢\u0006\u0004\b\n\u0010\u000bBk\b\u0010\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\n\u0010\u0010J\u000f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010(\u001a\b\u0012\u0004\u0012\u00020\t0\u0003HÆ\u0003JY\u0010)\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0003HÆ\u0001J\u0014\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010-\u001a\u00020\rHÖ\u0081\u0004J\n\u0010.\u001a\u00020/HÖ\u0081\u0004J)\u00100\u001a\u0002012\u0006\u00102\u001a\u00020\u00002\u0006\u00103\u001a\u0002042\u0006\u00105\u001a\u000206H\u0001b\u0002\b8¢\u0006\u0002\b7R0\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004r\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017¢\u0006\u000e\n\u0000\u0012\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R0\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004r\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u001a¢\u0006\u000e\n\u0000\u0012\u0004\b\u0018\u0010\u0012\u001a\u0004\b\u0019\u0010\u0014R0\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004r\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u001d¢\u0006\u000e\n\u0000\u0012\u0004\b\u001b\u0010\u0012\u001a\u0004\b\u001c\u0010\u0014R0\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004r\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b( ¢\u0006\u000e\n\u0000\u0012\u0004\b\u001e\u0010\u0012\u001a\u0004\b\u001f\u0010\u0014R0\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u00038\u0006X\u0087\u0004r\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(#¢\u0006\u000e\n\u0000\u0012\u0004\b!\u0010\u0012\u001a\u0004\b\"\u0010\u0014Ê\u0001\u0002\b<Ê\u0001\f\b=\u0012\b\b>\u0012\u0004\b\u0003\u0010\u0002¨\u0006;"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ReverseSyncPayload;", "", "favorites", "", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ReverseSyncListItem;", "views", "watching", "watchlater", "progress", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ReverseSyncProgress;", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getFavorites$annotations", "()V", "getFavorites", "()Ljava/util/List;", "Lkotlinx/serialization/SerialName;", "value", "f", "getViews$annotations", "getViews", "v", "getWatching$annotations", "getWatching", "w", "getWatchlater$annotations", "getWatchlater", "wl", "getProgress$annotations", "getProgress", "pr", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$KawaiiAnimesKMP_composeApp", "Lkotlin/jvm/JvmStatic;", "$serializer", "Companion", "KawaiiAnimesKMP:composeApp", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class ReverseSyncPayload {
    private final List<ReverseSyncListItem> favorites;
    private final List<ReverseSyncListItem> views;
    private final List<ReverseSyncListItem> watching;
    private final List<ReverseSyncListItem> watchlater;
    private final List<ReverseSyncProgress> progress;

    @JvmField
    private static int $stable;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);

    @JvmField
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> {
        return new ArrayListSerializer(ReverseSyncListItem$$serializer.INSTANCE);
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> {
        return new ArrayListSerializer(ReverseSyncListItem$$serializer.INSTANCE);
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> {
        return new ArrayListSerializer(ReverseSyncListItem$$serializer.INSTANCE);
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> {
        return new ArrayListSerializer(ReverseSyncListItem$$serializer.INSTANCE);
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> {
        return new ArrayListSerializer(ReverseSyncProgress$$serializer.INSTANCE);
    })};

    private static /* synthetic */ void getFavorites$annotations() {
    }

    private static /* synthetic */ void getViews$annotations() {
    }

    private static /* synthetic */ void getWatching$annotations() {
    }

    private static /* synthetic */ void getWatchlater$annotations() {
    }

    private static /* synthetic */ void getProgress$annotations() {
    }

    private List<ReverseSyncListItem> component1() {
        return this.favorites;
    }

    private List<ReverseSyncListItem> component2() {
        return this.views;
    }

    private List<ReverseSyncListItem> component3() {
        return this.watching;
    }

    private List<ReverseSyncListItem> component4() {
        return this.watchlater;
    }

    private List<ReverseSyncProgress> component5() {
        return this.progress;
    }

    private static ReverseSyncPayload copy(List<ReverseSyncListItem> favorites, List<ReverseSyncListItem> views, List<ReverseSyncListItem> watching, List<ReverseSyncListItem> watchlater, List<ReverseSyncProgress> progress) {
        Intrinsics.checkNotNullParameter(favorites, "favorites");
        Intrinsics.checkNotNullParameter(views, "views");
        Intrinsics.checkNotNullParameter(watching, "watching");
        Intrinsics.checkNotNullParameter(watchlater, "watchlater");
        Intrinsics.checkNotNullParameter(progress, "progress");
        return new ReverseSyncPayload(favorites, views, watching, watchlater, progress);
    }

    public final String toString() {
        return "ReverseSyncPayload(favorites=" + this.favorites + ", views=" + this.views + ", watching=" + this.watching + ", watchlater=" + this.watchlater + ", progress=" + this.progress + ")";
    }

    public final int hashCode() {
        return (((((((this.favorites.hashCode() * 31) + this.views.hashCode()) * 31) + this.watching.hashCode()) * 31) + this.watchlater.hashCode()) * 31) + this.progress.hashCode();
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReverseSyncPayload)) {
            return false;
        }
        ReverseSyncPayload reverseSyncPayload = (ReverseSyncPayload) other;
        return Intrinsics.areEqual(this.favorites, reverseSyncPayload.favorites) && Intrinsics.areEqual(this.views, reverseSyncPayload.views) && Intrinsics.areEqual(this.watching, reverseSyncPayload.watching) && Intrinsics.areEqual(this.watchlater, reverseSyncPayload.watchlater) && Intrinsics.areEqual(this.progress, reverseSyncPayload.progress);
    }

    /* JADX INFO: compiled from: SyncDtos.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/remote/dto/ReverseSyncPayload$Companion.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ReverseSyncPayload$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ReverseSyncPayload;", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        public /* synthetic */ Companion(byte b) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<ReverseSyncPayload> serializer() {
            return ReverseSyncPayload$$serializer.INSTANCE;
        }
    }

    public ReverseSyncPayload(List<ReverseSyncListItem> list, List<ReverseSyncListItem> list2, List<ReverseSyncListItem> list3, List<ReverseSyncListItem> list4, List<ReverseSyncProgress> list5) {
        Intrinsics.checkNotNullParameter(list, "favorites");
        Intrinsics.checkNotNullParameter(list2, "views");
        Intrinsics.checkNotNullParameter(list3, "watching");
        Intrinsics.checkNotNullParameter(list4, "watchlater");
        Intrinsics.checkNotNullParameter(list5, "progress");
        this.favorites = list;
        this.views = list2;
        this.watching = list3;
        this.watchlater = list4;
        this.progress = list5;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$KawaiiAnimesKMP_composeApp(ReverseSyncPayload self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeSerializableElement(serialDesc, 0, (SerializationStrategy) lazyArr[0].getValue(), self.favorites);
        output.encodeSerializableElement(serialDesc, 1, (SerializationStrategy) lazyArr[1].getValue(), self.views);
        output.encodeSerializableElement(serialDesc, 2, (SerializationStrategy) lazyArr[2].getValue(), self.watching);
        output.encodeSerializableElement(serialDesc, 3, (SerializationStrategy) lazyArr[3].getValue(), self.watchlater);
        output.encodeSerializableElement(serialDesc, 4, (SerializationStrategy) lazyArr[4].getValue(), self.progress);
    }

    public /* synthetic */ ReverseSyncPayload(int seen0, List favorites, List views, List watching, List watchlater, List progress) {
        if (31 != (31 & seen0)) {
            PluginExceptionsKt.throwMissingFieldException(seen0, 31, ReverseSyncPayload$$serializer.INSTANCE.getDescriptor());
        }
        this.favorites = favorites;
        this.views = views;
        this.watching = watching;
        this.watchlater = watchlater;
        this.progress = progress;
    }

    public final List<ReverseSyncListItem> getFavorites() {
        return this.favorites;
    }

    public final List<ReverseSyncListItem> getViews() {
        return this.views;
    }

    public final List<ReverseSyncListItem> getWatching() {
        return this.watching;
    }

    public final List<ReverseSyncListItem> getWatchlater() {
        return this.watchlater;
    }

    public final List<ReverseSyncProgress> getProgress() {
        return this.progress;
    }

    private static /* synthetic */ ReverseSyncPayload copy$default$33d5bf71(ReverseSyncPayload reverseSyncPayload, List list, List list2, List list3, List list4, List list5, int i) {
        if ((i & 1) != 0) {
            list = reverseSyncPayload.favorites;
        }
        if ((i & 2) != 0) {
            list2 = reverseSyncPayload.views;
        }
        if ((i & 4) != 0) {
            list3 = reverseSyncPayload.watching;
        }
        if ((i & 8) != 0) {
            list4 = reverseSyncPayload.watchlater;
        }
        if ((i & 16) != 0) {
            list5 = reverseSyncPayload.progress;
        }
        List list6 = list;
        List list7 = list2;
        List list8 = list3;
        List list9 = list4;
        List list10 = list5;
        Intrinsics.checkNotNullParameter(list6, "favorites");
        Intrinsics.checkNotNullParameter(list7, "views");
        Intrinsics.checkNotNullParameter(list8, "watching");
        Intrinsics.checkNotNullParameter(list9, "watchlater");
        Intrinsics.checkNotNullParameter(list10, "progress");
        return new ReverseSyncPayload(list6, list7, list8, list9, list10);
    }
}
