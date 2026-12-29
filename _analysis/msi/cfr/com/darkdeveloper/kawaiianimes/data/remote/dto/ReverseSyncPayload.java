/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Lazy
 *  kotlin.LazyKt
 *  kotlin.LazyThreadSafetyMode
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.JvmStatic
 *  kotlin.jvm.internal.Intrinsics
 *  kotlinx.serialization.KSerializer
 *  kotlinx.serialization.Serializable
 *  kotlinx.serialization.SerializationStrategy
 *  kotlinx.serialization.descriptors.SerialDescriptor
 *  kotlinx.serialization.encoding.CompositeEncoder
 *  kotlinx.serialization.internal.ArrayListSerializer
 *  kotlinx.serialization.internal.PluginExceptionsKt
 */
package com.darkdeveloper.kawaiianimes.data.remote.dto;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.data.remote.dto.ReverseSyncListItem;
import com.darkdeveloper.kawaiianimes.data.remote.dto.ReverseSyncListItem$;
import com.darkdeveloper.kawaiianimes.data.remote.dto.ReverseSyncPayload$;
import com.darkdeveloper.kawaiianimes.data.remote.dto.ReverseSyncProgress;
import com.darkdeveloper.kawaiianimes.data.remote.dto.ReverseSyncProgress$;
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

@Serializable
@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u0000 :2\u00020\u0001:\u00029:BM\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0003\u00a2\u0006\u0004\b\n\u0010\u000bBk\b\u0010\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u00a2\u0006\u0004\b\n\u0010\u0010J\u000f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u000f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u000f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u000f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u000f\u0010(\u001a\b\u0012\u0004\u0012\u00020\t0\u0003H\u00c6\u0003JY\u0010)\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0003H\u00c6\u0001J\u0014\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010-\u001a\u00020\rH\u00d6\u0081\u0004J\n\u0010.\u001a\u00020/H\u00d6\u0081\u0004J)\u00100\u001a\u0002012\u0006\u00102\u001a\u00020\u00002\u0006\u00103\u001a\u0002042\u0006\u00105\u001a\u000206H\u0001b\u0002\b8\u00a2\u0006\u0002\b7R0\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004r\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u00a2\u0006\u000e\n\u0000\u0012\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R0\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004r\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u001a\u00a2\u0006\u000e\n\u0000\u0012\u0004\b\u0018\u0010\u0012\u001a\u0004\b\u0019\u0010\u0014R0\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004r\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u001d\u00a2\u0006\u000e\n\u0000\u0012\u0004\b\u001b\u0010\u0012\u001a\u0004\b\u001c\u0010\u0014R0\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004r\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b( \u00a2\u0006\u000e\n\u0000\u0012\u0004\b\u001e\u0010\u0012\u001a\u0004\b\u001f\u0010\u0014R0\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u00038\u0006X\u0087\u0004r\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(#\u00a2\u0006\u000e\n\u0000\u0012\u0004\b!\u0010\u0012\u001a\u0004\b\"\u0010\u0014\u00ca\u0001\u0002\b<\u00ca\u0001\f\b=\u0012\b\b>\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006;"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ReverseSyncPayload;", "", "favorites", "", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ReverseSyncListItem;", "views", "watching", "watchlater", "progress", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ReverseSyncProgress;", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getFavorites$annotations", "()V", "getFavorites", "()Ljava/util/List;", "Lkotlinx/serialization/SerialName;", "value", "f", "getViews$annotations", "getViews", "v", "getWatching$annotations", "getWatching", "w", "getWatchlater$annotations", "getWatchlater", "wl", "getProgress$annotations", "getProgress", "pr", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$KawaiiAnimesKMP_composeApp", "Lkotlin/jvm/JvmStatic;", "$serializer", "Companion", "KawaiiAnimesKMP:composeApp", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class ReverseSyncPayload {
    public static final Companion Companion = new Companion(0);
    private final List<ReverseSyncListItem> favorites;
    private final List<ReverseSyncListItem> views;
    private final List<ReverseSyncListItem> watching;
    private final List<ReverseSyncListItem> watchlater;
    private final List<ReverseSyncProgress> progress;
    @JvmField
    private static int $stable;
    @JvmField
    private static final Lazy<KSerializer<Object>>[] $childSerializers;

    /*
     * WARNING - void declaration
     */
    public ReverseSyncPayload(List<ReverseSyncListItem> favorites, List<ReverseSyncListItem> views, List<ReverseSyncListItem> watching2, List<ReverseSyncListItem> watchlater, List<ReverseSyncProgress> progress) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter(favorites, (String)"favorites");
        Intrinsics.checkNotNullParameter(views, (String)"views");
        Intrinsics.checkNotNullParameter(watching2, (String)"watching");
        Intrinsics.checkNotNullParameter(watchlater, (String)"watchlater");
        Intrinsics.checkNotNullParameter(progress, (String)"progress");
        this.favorites = var1_1;
        this.views = var2_2;
        this.watching = var3_3;
        this.watchlater = watchlater;
        this.progress = progress;
    }

    public final List<ReverseSyncListItem> getFavorites() {
        return this.favorites;
    }

    private static /* synthetic */ void getFavorites$annotations() {
    }

    public final List<ReverseSyncListItem> getViews() {
        return this.views;
    }

    private static /* synthetic */ void getViews$annotations() {
    }

    public final List<ReverseSyncListItem> getWatching() {
        return this.watching;
    }

    private static /* synthetic */ void getWatching$annotations() {
    }

    public final List<ReverseSyncListItem> getWatchlater() {
        return this.watchlater;
    }

    private static /* synthetic */ void getWatchlater$annotations() {
    }

    public final List<ReverseSyncProgress> getProgress() {
        return this.progress;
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

    /*
     * WARNING - void declaration
     */
    private static ReverseSyncPayload copy(List<ReverseSyncListItem> favorites, List<ReverseSyncListItem> views, List<ReverseSyncListItem> watching2, List<ReverseSyncListItem> watchlater, List<ReverseSyncProgress> progress) {
        void var3_3;
        void var2_2;
        void var1_1;
        List<ReverseSyncListItem> list;
        Intrinsics.checkNotNullParameter(favorites, (String)"favorites");
        Intrinsics.checkNotNullParameter(views, (String)"views");
        Intrinsics.checkNotNullParameter(watching2, (String)"watching");
        Intrinsics.checkNotNullParameter(watchlater, (String)"watchlater");
        Intrinsics.checkNotNullParameter(progress, (String)"progress");
        return new ReverseSyncPayload(list, (List<ReverseSyncListItem>)var1_1, (List<ReverseSyncListItem>)var2_2, (List<ReverseSyncListItem>)var3_3, progress);
    }

    private static /* synthetic */ ReverseSyncPayload copy$default$33d5bf71(ReverseSyncPayload object, List list, List list2, List list3, List list4, List list5, int n) {
        if ((n & 1) != 0) {
            list = ((ReverseSyncPayload)object).favorites;
        }
        if ((n & 2) != 0) {
            list2 = ((ReverseSyncPayload)object).views;
        }
        if ((n & 4) != 0) {
            list3 = ((ReverseSyncPayload)object).watching;
        }
        if ((n & 8) != 0) {
            list4 = ((ReverseSyncPayload)object).watchlater;
        }
        if ((n & 0x10) != 0) {
            list5 = ((ReverseSyncPayload)object).progress;
        }
        List<ReverseSyncListItem> list6 = list;
        List<ReverseSyncListItem> list7 = list2;
        List<ReverseSyncListItem> list8 = list3;
        List<ReverseSyncListItem> list9 = list4;
        list4 = list5;
        list3 = list9;
        list2 = list8;
        list = list7;
        object = list6;
        Intrinsics.checkNotNullParameter(list6, (String)"favorites");
        Intrinsics.checkNotNullParameter(list, (String)"views");
        Intrinsics.checkNotNullParameter(list2, (String)"watching");
        Intrinsics.checkNotNullParameter(list3, (String)"watchlater");
        Intrinsics.checkNotNullParameter(list4, (String)"progress");
        return new ReverseSyncPayload((List<ReverseSyncListItem>)object, list, list2, list3, list4);
    }

    public final String toString() {
        return "ReverseSyncPayload(favorites=" + this.favorites + ", views=" + this.views + ", watching=" + this.watching + ", watchlater=" + this.watchlater + ", progress=" + this.progress + ")";
    }

    public final int hashCode() {
        int n = ((Object)this.favorites).hashCode();
        n = n * 31 + ((Object)this.views).hashCode();
        n = n * 31 + ((Object)this.watching).hashCode();
        n = n * 31 + ((Object)this.watchlater).hashCode();
        n = n * 31 + ((Object)this.progress).hashCode();
        return n;
    }

    public final boolean equals(Object other) {
        ReverseSyncPayload reverseSyncPayload;
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReverseSyncPayload)) {
            return false;
        }
        reverseSyncPayload = reverseSyncPayload;
        if (!Intrinsics.areEqual(this.favorites, reverseSyncPayload.favorites)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.views, reverseSyncPayload.views)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.watching, reverseSyncPayload.watching)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.watchlater, reverseSyncPayload.watchlater)) {
            return false;
        }
        return Intrinsics.areEqual(this.progress, reverseSyncPayload.progress);
    }

    /*
     * WARNING - void declaration
     */
    @JvmStatic
    public static final /* synthetic */ void write$Self$KawaiiAnimesKMP_composeApp(ReverseSyncPayload self, CompositeEncoder output, SerialDescriptor serialDesc) {
        ReverseSyncPayload reverseSyncPayload;
        void var2_2;
        void var1_1;
        Lazy<KSerializer<Object>>[] lazyArray = $childSerializers;
        output.encodeSerializableElement(serialDesc, 0, (SerializationStrategy)lazyArray[0].getValue(), self.favorites);
        output.encodeSerializableElement(serialDesc, 1, (SerializationStrategy)lazyArray[1].getValue(), self.views);
        output.encodeSerializableElement(serialDesc, 2, (SerializationStrategy)lazyArray[2].getValue(), self.watching);
        output.encodeSerializableElement(serialDesc, 3, (SerializationStrategy)lazyArray[3].getValue(), self.watchlater);
        var1_1.encodeSerializableElement((SerialDescriptor)var2_2, 4, (SerializationStrategy)lazyArray[4].getValue(), reverseSyncPayload.progress);
    }

    /*
     * WARNING - void declaration
     */
    public /* synthetic */ ReverseSyncPayload(int seen0, List favorites, List views, List watching2, List watchlater, List progress) {
        void var3_3;
        void var2_2;
        if (31 != (0x1F & seen0)) {
            void var1_1;
            PluginExceptionsKt.throwMissingFieldException((int)var1_1, (int)31, (SerialDescriptor)$serializer.INSTANCE.getDescriptor());
        }
        this.favorites = var2_2;
        this.views = var3_3;
        this.watching = watching2;
        this.watchlater = watchlater;
        this.progress = progress;
    }

    public static final /* synthetic */ Lazy[] access$get$childSerializers$cp() {
        return $childSerializers;
    }

    static {
        Lazy[] lazyArray = new Lazy[5];
        Lazy[] lazyArray2 = lazyArray;
        lazyArray[0] = LazyKt.lazy((LazyThreadSafetyMode)LazyThreadSafetyMode.PUBLICATION, () -> (KSerializer)new ArrayListSerializer((KSerializer)ReverseSyncListItem$.serializer.INSTANCE));
        lazyArray2[1] = LazyKt.lazy((LazyThreadSafetyMode)LazyThreadSafetyMode.PUBLICATION, () -> (KSerializer)new ArrayListSerializer((KSerializer)ReverseSyncListItem$.serializer.INSTANCE));
        lazyArray2[2] = LazyKt.lazy((LazyThreadSafetyMode)LazyThreadSafetyMode.PUBLICATION, () -> (KSerializer)new ArrayListSerializer((KSerializer)ReverseSyncListItem$.serializer.INSTANCE));
        lazyArray2[3] = LazyKt.lazy((LazyThreadSafetyMode)LazyThreadSafetyMode.PUBLICATION, () -> (KSerializer)new ArrayListSerializer((KSerializer)ReverseSyncListItem$.serializer.INSTANCE));
        lazyArray2[4] = LazyKt.lazy((LazyThreadSafetyMode)LazyThreadSafetyMode.PUBLICATION, () -> (KSerializer)new ArrayListSerializer((KSerializer)ReverseSyncProgress$.serializer.INSTANCE));
        $childSerializers = lazyArray2;
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a8\u0006\u0007"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ReverseSyncPayload$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ReverseSyncPayload;", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        private Companion() {
        }

        public final KSerializer<ReverseSyncPayload> serializer() {
            return (KSerializer)$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(byte by) {
            this();
        }
    }
}

