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
import com.darkdeveloper.kawaiianimes.data.remote.dto.ListItemDto;
import com.darkdeveloper.kawaiianimes.data.remote.dto.ListItemDto$;
import com.darkdeveloper.kawaiianimes.data.remote.dto.ProgressDeletionDto;
import com.darkdeveloper.kawaiianimes.data.remote.dto.ProgressDeletionDto$;
import com.darkdeveloper.kawaiianimes.data.remote.dto.UserDataDto$;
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
@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u0000 H2\u00020\u0001:\u0002GHB\u008d\u0001\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000b\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u0003\u00a2\u0006\u0004\b\u0011\u0010\u0012B\u009f\u0001\b\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0010\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000b\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0003\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u00a2\u0006\u0004\b\u0011\u0010\u0016J\u000f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u000f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u000f\u00101\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u000f\u00102\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u000f\u00103\u001a\b\u0012\u0004\u0012\u00020\t0\u0003H\u00c6\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u000bH\u00c6\u0003J\u000f\u00105\u001a\b\u0012\u0004\u0012\u00020\r0\u0003H\u00c6\u0003J\t\u00106\u001a\u00020\u000bH\u00c6\u0003J\u000f\u00107\u001a\b\u0012\u0004\u0012\u00020\u00100\u0003H\u00c6\u0003J\u008f\u0001\u00108\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u000b2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u0003H\u00c6\u0001J\u0014\u00109\u001a\u00020:2\b\u0010;\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010<\u001a\u00020\u0010H\u00d6\u0081\u0004J\n\u0010=\u001a\u00020\u000bH\u00d6\u0081\u0004J)\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u00020\u00002\u0006\u0010A\u001a\u00020B2\u0006\u0010C\u001a\u00020DH\u0001b\u0002\bF\u00a2\u0006\u0002\bER0\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004r\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u001d\u00a2\u0006\u000e\n\u0000\u0012\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR0\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004r\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b( \u00a2\u0006\u000e\n\u0000\u0012\u0004\b\u001e\u0010\u0018\u001a\u0004\b\u001f\u0010\u001aR0\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004r\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(#\u00a2\u0006\u000e\n\u0000\u0012\u0004\b!\u0010\u0018\u001a\u0004\b\"\u0010\u001aR0\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004r\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(&\u00a2\u0006\u000e\n\u0000\u0012\u0004\b$\u0010\u0018\u001a\u0004\b%\u0010\u001aR0\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u00038\u0006X\u0087\u0004r\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b()\u00a2\u0006\u000e\n\u0000\u0012\u0004\b'\u0010\u0018\u001a\u0004\b(\u0010\u001aR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001aR\u0011\u0010\u000e\u001a\u00020\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b-\u0010+R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b.\u0010\u001a\u00ca\u0001\u0002\bJ\u00ca\u0001\f\bK\u0012\b\bL\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006I"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/UserDataDto;", "", "favorites", "", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ListItemDto;", "watching", "views", "watchLater", "progress", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/WatchProgressDto;", "changesCursor", "", "progressDeletions", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ProgressDeletionDto;", "progressGeneration", "progressDeleted", "", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/util/List;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getFavorites$annotations", "()V", "getFavorites", "()Ljava/util/List;", "Lkotlinx/serialization/SerialName;", "value", "f", "getWatching$annotations", "getWatching", "w", "getViews$annotations", "getViews", "v", "getWatchLater$annotations", "getWatchLater", "wl", "getProgress$annotations", "getProgress", "pr", "getChangesCursor", "()Ljava/lang/String;", "getProgressDeletions", "getProgressGeneration", "getProgressDeleted", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$KawaiiAnimesKMP_composeApp", "Lkotlin/jvm/JvmStatic;", "$serializer", "Companion", "KawaiiAnimesKMP:composeApp", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class UserDataDto {
    public static final Companion Companion = new Companion(0);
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
    @JvmField
    private static final Lazy<KSerializer<Object>>[] $childSerializers;

    /*
     * WARNING - void declaration
     */
    public UserDataDto(List<ListItemDto> favorites, List<ListItemDto> watching2, List<ListItemDto> views, List<ListItemDto> watchLater, List<WatchProgressDto> progress, String changesCursor, List<ProgressDeletionDto> progressDeletions, String progressGeneration, List<Integer> progressDeleted) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter(favorites, (String)"favorites");
        Intrinsics.checkNotNullParameter(watching2, (String)"watching");
        Intrinsics.checkNotNullParameter(views, (String)"views");
        Intrinsics.checkNotNullParameter(watchLater, (String)"watchLater");
        Intrinsics.checkNotNullParameter(progress, (String)"progress");
        Intrinsics.checkNotNullParameter(progressDeletions, (String)"progressDeletions");
        Intrinsics.checkNotNullParameter((Object)progressGeneration, (String)"progressGeneration");
        Intrinsics.checkNotNullParameter(progressDeleted, (String)"progressDeleted");
        this.favorites = var1_1;
        this.watching = var2_2;
        this.views = var3_3;
        this.watchLater = watchLater;
        this.progress = progress;
        this.changesCursor = changesCursor;
        this.progressDeletions = progressDeletions;
        this.progressGeneration = progressGeneration;
        this.progressDeleted = progressDeleted;
    }

    private /* synthetic */ UserDataDto(List list, List list2, List list3, List list4, List list5, String string2, List list6, String string3, List list7, int n) {
        list = CollectionsKt.emptyList();
        list2 = CollectionsKt.emptyList();
        list3 = CollectionsKt.emptyList();
        list4 = CollectionsKt.emptyList();
        list5 = CollectionsKt.emptyList();
        list6 = CollectionsKt.emptyList();
        string3 = "";
        list7 = CollectionsKt.emptyList();
        this(list, list2, list3, list4, list5, null, list6, string3, list7);
    }

    public final List<ListItemDto> getFavorites() {
        return this.favorites;
    }

    private static /* synthetic */ void getFavorites$annotations() {
    }

    public final List<ListItemDto> getWatching() {
        return this.watching;
    }

    private static /* synthetic */ void getWatching$annotations() {
    }

    public final List<ListItemDto> getViews() {
        return this.views;
    }

    private static /* synthetic */ void getViews$annotations() {
    }

    public final List<ListItemDto> getWatchLater() {
        return this.watchLater;
    }

    private static /* synthetic */ void getWatchLater$annotations() {
    }

    public final List<WatchProgressDto> getProgress() {
        return this.progress;
    }

    private static /* synthetic */ void getProgress$annotations() {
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

    /*
     * WARNING - void declaration
     */
    private static UserDataDto copy(List<ListItemDto> favorites, List<ListItemDto> watching2, List<ListItemDto> views, List<ListItemDto> watchLater, List<WatchProgressDto> progress, String changesCursor, List<ProgressDeletionDto> progressDeletions, String progressGeneration, List<Integer> progressDeleted) {
        void var3_3;
        void var2_2;
        void var1_1;
        List<ListItemDto> list;
        Intrinsics.checkNotNullParameter(favorites, (String)"favorites");
        Intrinsics.checkNotNullParameter(watching2, (String)"watching");
        Intrinsics.checkNotNullParameter(views, (String)"views");
        Intrinsics.checkNotNullParameter(watchLater, (String)"watchLater");
        Intrinsics.checkNotNullParameter(progress, (String)"progress");
        Intrinsics.checkNotNullParameter(progressDeletions, (String)"progressDeletions");
        Intrinsics.checkNotNullParameter((Object)progressGeneration, (String)"progressGeneration");
        Intrinsics.checkNotNullParameter(progressDeleted, (String)"progressDeleted");
        return new UserDataDto(list, (List<ListItemDto>)var1_1, (List<ListItemDto>)var2_2, (List<ListItemDto>)var3_3, progress, changesCursor, progressDeletions, progressGeneration, progressDeleted);
    }

    private static /* synthetic */ UserDataDto copy$default$e9f41f7(UserDataDto object, List list, List list2, List list3, List list4, List object2, String object3, List object4, String object5, List list5, int n) {
        if ((n & 1) != 0) {
            list = ((UserDataDto)object).favorites;
        }
        if ((n & 2) != 0) {
            list2 = ((UserDataDto)object).watching;
        }
        if ((n & 4) != 0) {
            list3 = ((UserDataDto)object).views;
        }
        if ((n & 8) != 0) {
            list4 = ((UserDataDto)object).watchLater;
        }
        if ((n & 0x10) != 0) {
            object2 = ((UserDataDto)object).progress;
        }
        if ((n & 0x20) != 0) {
            object3 = ((UserDataDto)object).changesCursor;
        }
        if ((n & 0x40) != 0) {
            object4 = ((UserDataDto)object).progressDeletions;
        }
        if ((n & 0x80) != 0) {
            object5 = ((UserDataDto)object).progressGeneration;
        }
        if ((n & 0x100) != 0) {
            list5 = ((UserDataDto)object).progressDeleted;
        }
        List<ListItemDto> list6 = list;
        List<ListItemDto> list7 = list2;
        List<ListItemDto> list8 = list3;
        List<ListItemDto> list9 = list4;
        List<WatchProgressDto> list10 = object2;
        String string2 = object3;
        List<ProgressDeletionDto> list11 = object4;
        String string3 = object5;
        object5 = list5;
        object4 = string3;
        object3 = list11;
        object2 = string2;
        list4 = list10;
        list3 = list9;
        list2 = list8;
        list = list7;
        object = list6;
        Intrinsics.checkNotNullParameter(list6, (String)"favorites");
        Intrinsics.checkNotNullParameter(list, (String)"watching");
        Intrinsics.checkNotNullParameter(list2, (String)"views");
        Intrinsics.checkNotNullParameter(list3, (String)"watchLater");
        Intrinsics.checkNotNullParameter(list4, (String)"progress");
        Intrinsics.checkNotNullParameter((Object)object3, (String)"progressDeletions");
        Intrinsics.checkNotNullParameter((Object)object4, (String)"progressGeneration");
        Intrinsics.checkNotNullParameter((Object)object5, (String)"progressDeleted");
        return new UserDataDto((List<ListItemDto>)object, list, list2, list3, list4, (String)object2, (List<ProgressDeletionDto>)object3, (String)object4, (List<Integer>)object5);
    }

    public final String toString() {
        return "UserDataDto(favorites=" + this.favorites + ", watching=" + this.watching + ", views=" + this.views + ", watchLater=" + this.watchLater + ", progress=" + this.progress + ", changesCursor=" + this.changesCursor + ", progressDeletions=" + this.progressDeletions + ", progressGeneration=" + this.progressGeneration + ", progressDeleted=" + this.progressDeleted + ")";
    }

    public final int hashCode() {
        int n = ((Object)this.favorites).hashCode();
        n = n * 31 + ((Object)this.watching).hashCode();
        n = n * 31 + ((Object)this.views).hashCode();
        n = n * 31 + ((Object)this.watchLater).hashCode();
        n = n * 31 + ((Object)this.progress).hashCode();
        n = n * 31 + (this.changesCursor == null ? 0 : this.changesCursor.hashCode());
        n = n * 31 + ((Object)this.progressDeletions).hashCode();
        n = n * 31 + this.progressGeneration.hashCode();
        n = n * 31 + ((Object)this.progressDeleted).hashCode();
        return n;
    }

    public final boolean equals(Object other) {
        UserDataDto userDataDto;
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserDataDto)) {
            return false;
        }
        userDataDto = userDataDto;
        if (!Intrinsics.areEqual(this.favorites, userDataDto.favorites)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.watching, userDataDto.watching)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.views, userDataDto.views)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.watchLater, userDataDto.watchLater)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.progress, userDataDto.progress)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.changesCursor, (Object)userDataDto.changesCursor)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.progressDeletions, userDataDto.progressDeletions)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.progressGeneration, (Object)userDataDto.progressGeneration)) {
            return false;
        }
        return Intrinsics.areEqual(this.progressDeleted, userDataDto.progressDeleted);
    }

    /*
     * WARNING - void declaration
     */
    @JvmStatic
    public static final /* synthetic */ void write$Self$KawaiiAnimesKMP_composeApp(UserDataDto self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArray = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) ? true : !Intrinsics.areEqual(self.favorites, (Object)CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 0, (SerializationStrategy)lazyArray[0].getValue(), self.favorites);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) ? true : !Intrinsics.areEqual(self.watching, (Object)CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 1, (SerializationStrategy)lazyArray[1].getValue(), self.watching);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) ? true : !Intrinsics.areEqual(self.views, (Object)CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 2, (SerializationStrategy)lazyArray[2].getValue(), self.views);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) ? true : !Intrinsics.areEqual(self.watchLater, (Object)CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 3, (SerializationStrategy)lazyArray[3].getValue(), self.watchLater);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) ? true : !Intrinsics.areEqual(self.progress, (Object)CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 4, (SerializationStrategy)lazyArray[4].getValue(), self.progress);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) ? true : self.changesCursor != null) {
            output.encodeNullableSerializableElement(serialDesc, 5, (SerializationStrategy)StringSerializer.INSTANCE, (Object)self.changesCursor);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) ? true : !Intrinsics.areEqual(self.progressDeletions, (Object)CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 6, (SerializationStrategy)lazyArray[6].getValue(), self.progressDeletions);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) ? true : !Intrinsics.areEqual((Object)self.progressGeneration, (Object)"")) {
            output.encodeStringElement(serialDesc, 7, self.progressGeneration);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) ? true : !Intrinsics.areEqual(self.progressDeleted, (Object)CollectionsKt.emptyList())) {
            UserDataDto userDataDto;
            void var2_2;
            void var1_1;
            var1_1.encodeSerializableElement((SerialDescriptor)var2_2, 8, (SerializationStrategy)lazyArray[8].getValue(), userDataDto.progressDeleted);
        }
    }

    /*
     * WARNING - void declaration
     */
    public /* synthetic */ UserDataDto(int seen0, List favorites, List watching2, List views, List watchLater, List progress, String changesCursor, List progressDeletions, String progressGeneration, List progressDeleted) {
        void var1_1;
        void var3_3;
        void var2_2;
        if ((0 & seen0) != 0) {
            PluginExceptionsKt.throwMissingFieldException((int)seen0, (int)0, (SerialDescriptor)$serializer.INSTANCE.getDescriptor());
        }
        this.favorites = (seen0 & 1) == 0 ? CollectionsKt.emptyList() : var2_2;
        this.watching = (seen0 & 2) == 0 ? CollectionsKt.emptyList() : var3_3;
        this.views = (seen0 & 4) == 0 ? CollectionsKt.emptyList() : views;
        this.watchLater = (seen0 & 8) == 0 ? CollectionsKt.emptyList() : watchLater;
        this.progress = (seen0 & 0x10) == 0 ? CollectionsKt.emptyList() : progress;
        this.changesCursor = (seen0 & 0x20) == 0 ? null : changesCursor;
        this.progressDeletions = (seen0 & 0x40) == 0 ? CollectionsKt.emptyList() : progressDeletions;
        this.progressGeneration = (seen0 & 0x80) == 0 ? "" : progressGeneration;
        if ((var1_1 & 0x100) == 0) {
            this.progressDeleted = CollectionsKt.emptyList();
            return;
        }
        this.progressDeleted = progressDeleted;
    }

    public UserDataDto() {
        this(null, null, null, null, null, null, null, null, null, 511);
    }

    public static final /* synthetic */ Lazy[] access$get$childSerializers$cp() {
        return $childSerializers;
    }

    static {
        Lazy[] lazyArray = new Lazy[9];
        Lazy[] lazyArray2 = lazyArray;
        lazyArray[0] = LazyKt.lazy((LazyThreadSafetyMode)LazyThreadSafetyMode.PUBLICATION, () -> (KSerializer)new ArrayListSerializer((KSerializer)ListItemDto$.serializer.INSTANCE));
        lazyArray2[1] = LazyKt.lazy((LazyThreadSafetyMode)LazyThreadSafetyMode.PUBLICATION, () -> (KSerializer)new ArrayListSerializer((KSerializer)ListItemDto$.serializer.INSTANCE));
        lazyArray2[2] = LazyKt.lazy((LazyThreadSafetyMode)LazyThreadSafetyMode.PUBLICATION, () -> (KSerializer)new ArrayListSerializer((KSerializer)ListItemDto$.serializer.INSTANCE));
        lazyArray2[3] = LazyKt.lazy((LazyThreadSafetyMode)LazyThreadSafetyMode.PUBLICATION, () -> (KSerializer)new ArrayListSerializer((KSerializer)ListItemDto$.serializer.INSTANCE));
        lazyArray2[4] = LazyKt.lazy((LazyThreadSafetyMode)LazyThreadSafetyMode.PUBLICATION, () -> (KSerializer)new ArrayListSerializer((KSerializer)WatchProgressDto$.serializer.INSTANCE));
        lazyArray2[5] = null;
        lazyArray2[6] = LazyKt.lazy((LazyThreadSafetyMode)LazyThreadSafetyMode.PUBLICATION, () -> (KSerializer)new ArrayListSerializer((KSerializer)ProgressDeletionDto$.serializer.INSTANCE));
        lazyArray2[7] = null;
        lazyArray2[8] = LazyKt.lazy((LazyThreadSafetyMode)LazyThreadSafetyMode.PUBLICATION, () -> (KSerializer)new ArrayListSerializer((KSerializer)IntSerializer.INSTANCE));
        $childSerializers = lazyArray2;
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a8\u0006\u0007"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/UserDataDto$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/UserDataDto;", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        private Companion() {
        }

        public final KSerializer<UserDataDto> serializer() {
            return (KSerializer)$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(byte by) {
            this();
        }
    }
}

