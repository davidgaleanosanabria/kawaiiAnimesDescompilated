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
 *  kotlinx.serialization.internal.PluginExceptionsKt
 *  kotlinx.serialization.internal.StringSerializer
 */
package com.darkdeveloper.kawaiianimes.data.remote.dto;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.data.remote.dto.ApiLibraryListItemDto;
import com.darkdeveloper.kawaiianimes.data.remote.dto.ApiLibraryListItemDto$;
import com.darkdeveloper.kawaiianimes.data.remote.dto.ApiLibraryProgressDto;
import com.darkdeveloper.kawaiianimes.data.remote.dto.ApiLibraryProgressDto$;
import com.darkdeveloper.kawaiianimes.data.remote.dto.ApiLibrarySnapshotDto$;
import com.darkdeveloper.kawaiianimes.data.remote.dto.ApiProgressDeletionDto;
import com.darkdeveloper.kawaiianimes.data.remote.dto.ApiProgressDeletionDto$;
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
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.StringSerializer;

@Serializable
@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u0000 >2\u00020\u0001:\u0002=>B_\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0007\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0007\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u00a2\u0006\u0004\b\u000e\u0010\u000fBy\b\u0010\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0007\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u00a2\u0006\u0004\b\u000e\u0010\u0014J\t\u0010'\u001a\u00020\u0003H\u00c6\u0003J\t\u0010(\u001a\u00020\u0003H\u00c6\u0003J\t\u0010)\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010*\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u00c6\u0003J\u000f\u0010+\u001a\b\u0012\u0004\u0012\u00020\n0\u0007H\u00c6\u0003J\u000f\u0010,\u001a\b\u0012\u0004\u0012\u00020\f0\u0007H\u00c6\u0003J\u000f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007H\u00c6\u0003Jg\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00072\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u00072\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007H\u00c6\u0001J\u0014\u0010/\u001a\u0002002\b\u00101\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u00102\u001a\u00020\u0011H\u00d6\u0081\u0004J\n\u00103\u001a\u00020\u0003H\u00d6\u0081\u0004J)\u00104\u001a\u0002052\u0006\u00106\u001a\u00020\u00002\u0006\u00107\u001a\u0002082\u0006\u00109\u001a\u00020:H\u0001b\u0002\b<\u00a2\u0006\u0002\b;R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R*\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u001d\u00a2\u0006\u000e\n\u0000\u0012\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u0016R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010\u001fR0\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u00078\u0006X\u0087\u0004r\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(#\u00a2\u0006\u000e\n\u0000\u0012\u0004\b!\u0010\u0019\u001a\u0004\b\"\u0010\u001fR0\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u00078\u0006X\u0087\u0004r\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(&\u00a2\u0006\u000e\n\u0000\u0012\u0004\b$\u0010\u0019\u001a\u0004\b%\u0010\u001f\u00ca\u0001\u0002\b@\u00ca\u0001\f\bA\u0012\b\bB\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006?"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiLibrarySnapshotDto;", "", "generation", "", "revision", "changesCursor", "lists", "", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiLibraryListItemDto;", "progress", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiLibraryProgressDto;", "progressDeleted", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiProgressDeletionDto;", "progressDeletedEpisodes", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getGeneration", "()Ljava/lang/String;", "getRevision", "getChangesCursor$annotations", "()V", "getChangesCursor", "Lkotlinx/serialization/SerialName;", "value", "changes_cursor", "getLists", "()Ljava/util/List;", "getProgress", "getProgressDeleted$annotations", "getProgressDeleted", "progress_deleted", "getProgressDeletedEpisodes$annotations", "getProgressDeletedEpisodes", "progress_deleted_episodes", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$KawaiiAnimesKMP_composeApp", "Lkotlin/jvm/JvmStatic;", "$serializer", "Companion", "KawaiiAnimesKMP:composeApp", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class ApiLibrarySnapshotDto {
    public static final Companion Companion = new Companion(0);
    private final String generation;
    private final String revision;
    private final String changesCursor;
    private final List<ApiLibraryListItemDto> lists;
    private final List<ApiLibraryProgressDto> progress;
    private final List<ApiProgressDeletionDto> progressDeleted;
    private final List<String> progressDeletedEpisodes;
    @JvmField
    private static int $stable;
    @JvmField
    private static final Lazy<KSerializer<Object>>[] $childSerializers;

    /*
     * WARNING - void declaration
     */
    private ApiLibrarySnapshotDto(String generation, String revision, String changesCursor, List<ApiLibraryListItemDto> lists, List<ApiLibraryProgressDto> progress, List<ApiProgressDeletionDto> progressDeleted, List<String> progressDeletedEpisodes) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)generation, (String)"generation");
        Intrinsics.checkNotNullParameter((Object)revision, (String)"revision");
        Intrinsics.checkNotNullParameter((Object)changesCursor, (String)"changesCursor");
        Intrinsics.checkNotNullParameter(lists, (String)"lists");
        Intrinsics.checkNotNullParameter(progress, (String)"progress");
        Intrinsics.checkNotNullParameter(progressDeleted, (String)"progressDeleted");
        Intrinsics.checkNotNullParameter(progressDeletedEpisodes, (String)"progressDeletedEpisodes");
        this.generation = var1_1;
        this.revision = var2_2;
        this.changesCursor = var3_3;
        this.lists = lists;
        this.progress = progress;
        this.progressDeleted = progressDeleted;
        this.progressDeletedEpisodes = progressDeletedEpisodes;
    }

    private /* synthetic */ ApiLibrarySnapshotDto(String string2, String string3, String string4, List list, List list2, List list3, List list4, int n) {
        if ((n & 8) != 0) {
            list = CollectionsKt.emptyList();
        }
        if ((n & 0x10) != 0) {
            list2 = CollectionsKt.emptyList();
        }
        if ((n & 0x20) != 0) {
            list3 = CollectionsKt.emptyList();
        }
        if ((n & 0x40) != 0) {
            list4 = CollectionsKt.emptyList();
        }
        this(string2, string3, string4, list, list2, list3, list4);
    }

    public final String getGeneration() {
        return this.generation;
    }

    private String getRevision() {
        return this.revision;
    }

    public final String getChangesCursor() {
        return this.changesCursor;
    }

    private static /* synthetic */ void getChangesCursor$annotations() {
    }

    public final List<ApiLibraryListItemDto> getLists() {
        return this.lists;
    }

    public final List<ApiLibraryProgressDto> getProgress() {
        return this.progress;
    }

    public final List<ApiProgressDeletionDto> getProgressDeleted() {
        return this.progressDeleted;
    }

    private static /* synthetic */ void getProgressDeleted$annotations() {
    }

    public final List<String> getProgressDeletedEpisodes() {
        return this.progressDeletedEpisodes;
    }

    private static /* synthetic */ void getProgressDeletedEpisodes$annotations() {
    }

    private String component1() {
        return this.generation;
    }

    private String component2() {
        return this.revision;
    }

    private String component3() {
        return this.changesCursor;
    }

    private List<ApiLibraryListItemDto> component4() {
        return this.lists;
    }

    private List<ApiLibraryProgressDto> component5() {
        return this.progress;
    }

    private List<ApiProgressDeletionDto> component6() {
        return this.progressDeleted;
    }

    private List<String> component7() {
        return this.progressDeletedEpisodes;
    }

    /*
     * WARNING - void declaration
     */
    private static ApiLibrarySnapshotDto copy(String generation, String revision, String changesCursor, List<ApiLibraryListItemDto> lists, List<ApiLibraryProgressDto> progress, List<ApiProgressDeletionDto> progressDeleted, List<String> progressDeletedEpisodes) {
        void var3_3;
        void var2_2;
        void var1_1;
        String string2;
        Intrinsics.checkNotNullParameter((Object)generation, (String)"generation");
        Intrinsics.checkNotNullParameter((Object)revision, (String)"revision");
        Intrinsics.checkNotNullParameter((Object)changesCursor, (String)"changesCursor");
        Intrinsics.checkNotNullParameter(lists, (String)"lists");
        Intrinsics.checkNotNullParameter(progress, (String)"progress");
        Intrinsics.checkNotNullParameter(progressDeleted, (String)"progressDeleted");
        Intrinsics.checkNotNullParameter(progressDeletedEpisodes, (String)"progressDeletedEpisodes");
        return new ApiLibrarySnapshotDto(string2, (String)var1_1, (String)var2_2, (List<ApiLibraryListItemDto>)var3_3, progress, progressDeleted, progressDeletedEpisodes);
    }

    private static /* synthetic */ ApiLibrarySnapshotDto copy$default$5c7827b2(ApiLibrarySnapshotDto object, String string2, String string3, String object2, List list, List list2, List list3, List list4, int n) {
        if ((n & 1) != 0) {
            string2 = ((ApiLibrarySnapshotDto)object).generation;
        }
        if ((n & 2) != 0) {
            string3 = ((ApiLibrarySnapshotDto)object).revision;
        }
        if ((n & 4) != 0) {
            object2 = ((ApiLibrarySnapshotDto)object).changesCursor;
        }
        if ((n & 8) != 0) {
            list = ((ApiLibrarySnapshotDto)object).lists;
        }
        if ((n & 0x10) != 0) {
            list2 = ((ApiLibrarySnapshotDto)object).progress;
        }
        if ((n & 0x20) != 0) {
            list3 = ((ApiLibrarySnapshotDto)object).progressDeleted;
        }
        if ((n & 0x40) != 0) {
            list4 = ((ApiLibrarySnapshotDto)object).progressDeletedEpisodes;
        }
        String string4 = string2;
        String string5 = string3;
        String string6 = object2;
        List<ApiLibraryListItemDto> list5 = list;
        List<ApiLibraryProgressDto> list6 = list2;
        List<ApiProgressDeletionDto> list7 = list3;
        list3 = list4;
        list2 = list7;
        list = list6;
        object2 = list5;
        string3 = string6;
        string2 = string5;
        object = string4;
        Intrinsics.checkNotNullParameter((Object)string4, (String)"generation");
        Intrinsics.checkNotNullParameter((Object)string2, (String)"revision");
        Intrinsics.checkNotNullParameter((Object)string3, (String)"changesCursor");
        Intrinsics.checkNotNullParameter((Object)object2, (String)"lists");
        Intrinsics.checkNotNullParameter(list, (String)"progress");
        Intrinsics.checkNotNullParameter(list2, (String)"progressDeleted");
        Intrinsics.checkNotNullParameter(list3, (String)"progressDeletedEpisodes");
        return new ApiLibrarySnapshotDto((String)object, string2, string3, (List<ApiLibraryListItemDto>)object2, list, list2, list3);
    }

    public final String toString() {
        return "ApiLibrarySnapshotDto(generation=" + this.generation + ", revision=" + this.revision + ", changesCursor=" + this.changesCursor + ", lists=" + this.lists + ", progress=" + this.progress + ", progressDeleted=" + this.progressDeleted + ", progressDeletedEpisodes=" + this.progressDeletedEpisodes + ")";
    }

    public final int hashCode() {
        int n = this.generation.hashCode();
        n = n * 31 + this.revision.hashCode();
        n = n * 31 + this.changesCursor.hashCode();
        n = n * 31 + ((Object)this.lists).hashCode();
        n = n * 31 + ((Object)this.progress).hashCode();
        n = n * 31 + ((Object)this.progressDeleted).hashCode();
        n = n * 31 + ((Object)this.progressDeletedEpisodes).hashCode();
        return n;
    }

    public final boolean equals(Object other) {
        ApiLibrarySnapshotDto apiLibrarySnapshotDto;
        if (this == other) {
            return true;
        }
        if (!(other instanceof ApiLibrarySnapshotDto)) {
            return false;
        }
        apiLibrarySnapshotDto = apiLibrarySnapshotDto;
        if (!Intrinsics.areEqual((Object)this.generation, (Object)apiLibrarySnapshotDto.generation)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.revision, (Object)apiLibrarySnapshotDto.revision)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.changesCursor, (Object)apiLibrarySnapshotDto.changesCursor)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.lists, apiLibrarySnapshotDto.lists)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.progress, apiLibrarySnapshotDto.progress)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.progressDeleted, apiLibrarySnapshotDto.progressDeleted)) {
            return false;
        }
        return Intrinsics.areEqual(this.progressDeletedEpisodes, apiLibrarySnapshotDto.progressDeletedEpisodes);
    }

    /*
     * WARNING - void declaration
     */
    @JvmStatic
    public static final /* synthetic */ void write$Self$KawaiiAnimesKMP_composeApp(ApiLibrarySnapshotDto self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArray = $childSerializers;
        output.encodeStringElement(serialDesc, 0, self.generation);
        output.encodeStringElement(serialDesc, 1, self.revision);
        output.encodeStringElement(serialDesc, 2, self.changesCursor);
        if (output.shouldEncodeElementDefault(serialDesc, 3) ? true : !Intrinsics.areEqual(self.lists, (Object)CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 3, (SerializationStrategy)lazyArray[3].getValue(), self.lists);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) ? true : !Intrinsics.areEqual(self.progress, (Object)CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 4, (SerializationStrategy)lazyArray[4].getValue(), self.progress);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) ? true : !Intrinsics.areEqual(self.progressDeleted, (Object)CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 5, (SerializationStrategy)lazyArray[5].getValue(), self.progressDeleted);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) ? true : !Intrinsics.areEqual(self.progressDeletedEpisodes, (Object)CollectionsKt.emptyList())) {
            ApiLibrarySnapshotDto apiLibrarySnapshotDto;
            void var2_2;
            void var1_1;
            var1_1.encodeSerializableElement((SerialDescriptor)var2_2, 6, (SerializationStrategy)lazyArray[6].getValue(), apiLibrarySnapshotDto.progressDeletedEpisodes);
        }
    }

    /*
     * WARNING - void declaration
     */
    public /* synthetic */ ApiLibrarySnapshotDto(int seen0, String generation, String revision, String changesCursor, List lists, List progress, List progressDeleted, List progressDeletedEpisodes) {
        void var1_1;
        void var3_3;
        void var2_2;
        if (7 != (7 & seen0)) {
            PluginExceptionsKt.throwMissingFieldException((int)seen0, (int)7, (SerialDescriptor)$serializer.INSTANCE.getDescriptor());
        }
        this.generation = var2_2;
        this.revision = var3_3;
        this.changesCursor = changesCursor;
        this.lists = (seen0 & 8) == 0 ? CollectionsKt.emptyList() : lists;
        this.progress = (seen0 & 0x10) == 0 ? CollectionsKt.emptyList() : progress;
        this.progressDeleted = (seen0 & 0x20) == 0 ? CollectionsKt.emptyList() : progressDeleted;
        if ((var1_1 & 0x40) == 0) {
            this.progressDeletedEpisodes = CollectionsKt.emptyList();
            return;
        }
        this.progressDeletedEpisodes = progressDeletedEpisodes;
    }

    public static final /* synthetic */ Lazy[] access$get$childSerializers$cp() {
        return $childSerializers;
    }

    static {
        Lazy[] lazyArray = new Lazy[7];
        Lazy[] lazyArray2 = lazyArray;
        lazyArray[0] = null;
        lazyArray2[1] = null;
        lazyArray2[2] = null;
        lazyArray2[3] = LazyKt.lazy((LazyThreadSafetyMode)LazyThreadSafetyMode.PUBLICATION, () -> (KSerializer)new ArrayListSerializer((KSerializer)ApiLibraryListItemDto$.serializer.INSTANCE));
        lazyArray2[4] = LazyKt.lazy((LazyThreadSafetyMode)LazyThreadSafetyMode.PUBLICATION, () -> (KSerializer)new ArrayListSerializer((KSerializer)ApiLibraryProgressDto$.serializer.INSTANCE));
        lazyArray2[5] = LazyKt.lazy((LazyThreadSafetyMode)LazyThreadSafetyMode.PUBLICATION, () -> (KSerializer)new ArrayListSerializer((KSerializer)ApiProgressDeletionDto$.serializer.INSTANCE));
        lazyArray2[6] = LazyKt.lazy((LazyThreadSafetyMode)LazyThreadSafetyMode.PUBLICATION, () -> (KSerializer)new ArrayListSerializer((KSerializer)StringSerializer.INSTANCE));
        $childSerializers = lazyArray2;
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a8\u0006\u0007"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiLibrarySnapshotDto$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiLibrarySnapshotDto;", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        private Companion() {
        }

        public final KSerializer<ApiLibrarySnapshotDto> serializer() {
            return (KSerializer)$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(byte by) {
            this();
        }
    }
}

