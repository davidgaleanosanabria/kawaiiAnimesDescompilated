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
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: ApiV2Dtos.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/remote/dto/ApiLibrarySnapshotDto.class */
@StabilityInferred(parameters = 1)
@Serializable
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u0000 >2\u00020\u0001:\u0002=>B_\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0007\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0007\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\u0004\b\u000e\u0010\u000fBy\b\u0010\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0007\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u000e\u0010\u0014J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\u000f\u0010*\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\u000f\u0010+\u001a\b\u0012\u0004\u0012\u00020\n0\u0007HÆ\u0003J\u000f\u0010,\u001a\b\u0012\u0004\u0012\u00020\f0\u0007HÆ\u0003J\u000f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003Jg\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00072\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u00072\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0001J\u0014\u0010/\u001a\u0002002\b\u00101\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00102\u001a\u00020\u0011HÖ\u0081\u0004J\n\u00103\u001a\u00020\u0003HÖ\u0081\u0004J)\u00104\u001a\u0002052\u0006\u00106\u001a\u00020\u00002\u0006\u00107\u001a\u0002082\u0006\u00109\u001a\u00020:H\u0001b\u0002\b<¢\u0006\u0002\b;R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R*\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u001d¢\u0006\u000e\n\u0000\u0012\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u0016R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0007¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001fR0\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u00078\u0006X\u0087\u0004r\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(#¢\u0006\u000e\n\u0000\u0012\u0004\b!\u0010\u0019\u001a\u0004\b\"\u0010\u001fR0\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u00078\u0006X\u0087\u0004r\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(&¢\u0006\u000e\n\u0000\u0012\u0004\b$\u0010\u0019\u001a\u0004\b%\u0010\u001fÊ\u0001\u0002\b@Ê\u0001\f\bA\u0012\b\bB\u0012\u0004\b\u0003\u0010\u0002¨\u0006?"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiLibrarySnapshotDto;", "", "generation", "", "revision", "changesCursor", "lists", "", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiLibraryListItemDto;", "progress", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiLibraryProgressDto;", "progressDeleted", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiProgressDeletionDto;", "progressDeletedEpisodes", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getGeneration", "()Ljava/lang/String;", "getRevision", "getChangesCursor$annotations", "()V", "getChangesCursor", "Lkotlinx/serialization/SerialName;", "value", "changes_cursor", "getLists", "()Ljava/util/List;", "getProgress", "getProgressDeleted$annotations", "getProgressDeleted", "progress_deleted", "getProgressDeletedEpisodes$annotations", "getProgressDeletedEpisodes", "progress_deleted_episodes", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$KawaiiAnimesKMP_composeApp", "Lkotlin/jvm/JvmStatic;", "$serializer", "Companion", "KawaiiAnimesKMP:composeApp", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class ApiLibrarySnapshotDto {
    private final String generation;
    private final String revision;
    private final String changesCursor;
    private final List<ApiLibraryListItemDto> lists;
    private final List<ApiLibraryProgressDto> progress;
    private final List<ApiProgressDeletionDto> progressDeleted;
    private final List<String> progressDeletedEpisodes;

    @JvmField
    private static int $stable;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);

    @JvmField
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> {
        return new ArrayListSerializer(ApiLibraryListItemDto$$serializer.INSTANCE);
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> {
        return new ArrayListSerializer(ApiLibraryProgressDto$$serializer.INSTANCE);
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> {
        return new ArrayListSerializer(ApiProgressDeletionDto$$serializer.INSTANCE);
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> {
        return new ArrayListSerializer(StringSerializer.INSTANCE);
    })};

    private static /* synthetic */ void getChangesCursor$annotations() {
    }

    private static /* synthetic */ void getProgressDeleted$annotations() {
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

    private static ApiLibrarySnapshotDto copy(String generation, String revision, String changesCursor, List<ApiLibraryListItemDto> lists, List<ApiLibraryProgressDto> progress, List<ApiProgressDeletionDto> progressDeleted, List<String> progressDeletedEpisodes) {
        Intrinsics.checkNotNullParameter(generation, "generation");
        Intrinsics.checkNotNullParameter(revision, "revision");
        Intrinsics.checkNotNullParameter(changesCursor, "changesCursor");
        Intrinsics.checkNotNullParameter(lists, "lists");
        Intrinsics.checkNotNullParameter(progress, "progress");
        Intrinsics.checkNotNullParameter(progressDeleted, "progressDeleted");
        Intrinsics.checkNotNullParameter(progressDeletedEpisodes, "progressDeletedEpisodes");
        return new ApiLibrarySnapshotDto(generation, revision, changesCursor, lists, progress, progressDeleted, progressDeletedEpisodes);
    }

    public final String toString() {
        return "ApiLibrarySnapshotDto(generation=" + this.generation + ", revision=" + this.revision + ", changesCursor=" + this.changesCursor + ", lists=" + this.lists + ", progress=" + this.progress + ", progressDeleted=" + this.progressDeleted + ", progressDeletedEpisodes=" + this.progressDeletedEpisodes + ")";
    }

    public final int hashCode() {
        return (((((((((((this.generation.hashCode() * 31) + this.revision.hashCode()) * 31) + this.changesCursor.hashCode()) * 31) + this.lists.hashCode()) * 31) + this.progress.hashCode()) * 31) + this.progressDeleted.hashCode()) * 31) + this.progressDeletedEpisodes.hashCode();
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ApiLibrarySnapshotDto)) {
            return false;
        }
        ApiLibrarySnapshotDto apiLibrarySnapshotDto = (ApiLibrarySnapshotDto) other;
        return Intrinsics.areEqual(this.generation, apiLibrarySnapshotDto.generation) && Intrinsics.areEqual(this.revision, apiLibrarySnapshotDto.revision) && Intrinsics.areEqual(this.changesCursor, apiLibrarySnapshotDto.changesCursor) && Intrinsics.areEqual(this.lists, apiLibrarySnapshotDto.lists) && Intrinsics.areEqual(this.progress, apiLibrarySnapshotDto.progress) && Intrinsics.areEqual(this.progressDeleted, apiLibrarySnapshotDto.progressDeleted) && Intrinsics.areEqual(this.progressDeletedEpisodes, apiLibrarySnapshotDto.progressDeletedEpisodes);
    }

    /* JADX INFO: compiled from: ApiV2Dtos.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/remote/dto/ApiLibrarySnapshotDto$Companion.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiLibrarySnapshotDto$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiLibrarySnapshotDto;", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        public /* synthetic */ Companion(byte b) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<ApiLibrarySnapshotDto> serializer() {
            return ApiLibrarySnapshotDto$$serializer.INSTANCE;
        }
    }

    private ApiLibrarySnapshotDto(String generation, String revision, String changesCursor, List<ApiLibraryListItemDto> list, List<ApiLibraryProgressDto> list2, List<ApiProgressDeletionDto> list3, List<String> list4) {
        Intrinsics.checkNotNullParameter(generation, "generation");
        Intrinsics.checkNotNullParameter(revision, "revision");
        Intrinsics.checkNotNullParameter(changesCursor, "changesCursor");
        Intrinsics.checkNotNullParameter(list, "lists");
        Intrinsics.checkNotNullParameter(list2, "progress");
        Intrinsics.checkNotNullParameter(list3, "progressDeleted");
        Intrinsics.checkNotNullParameter(list4, "progressDeletedEpisodes");
        this.generation = generation;
        this.revision = revision;
        this.changesCursor = changesCursor;
        this.lists = list;
        this.progress = list2;
        this.progressDeleted = list3;
        this.progressDeletedEpisodes = list4;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$KawaiiAnimesKMP_composeApp(ApiLibrarySnapshotDto self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeStringElement(serialDesc, 0, self.generation);
        output.encodeStringElement(serialDesc, 1, self.revision);
        output.encodeStringElement(serialDesc, 2, self.changesCursor);
        boolean z = output.shouldEncodeElementDefault(serialDesc, 3) || !Intrinsics.areEqual(self.lists, CollectionsKt.emptyList());
        if (z) {
            output.encodeSerializableElement(serialDesc, 3, (SerializationStrategy) lazyArr[3].getValue(), self.lists);
        }
        boolean z2 = output.shouldEncodeElementDefault(serialDesc, 4) || !Intrinsics.areEqual(self.progress, CollectionsKt.emptyList());
        if (z2) {
            output.encodeSerializableElement(serialDesc, 4, (SerializationStrategy) lazyArr[4].getValue(), self.progress);
        }
        boolean z3 = output.shouldEncodeElementDefault(serialDesc, 5) || !Intrinsics.areEqual(self.progressDeleted, CollectionsKt.emptyList());
        if (z3) {
            output.encodeSerializableElement(serialDesc, 5, (SerializationStrategy) lazyArr[5].getValue(), self.progressDeleted);
        }
        boolean z4 = output.shouldEncodeElementDefault(serialDesc, 6) || !Intrinsics.areEqual(self.progressDeletedEpisodes, CollectionsKt.emptyList());
        if (z4) {
            output.encodeSerializableElement(serialDesc, 6, (SerializationStrategy) lazyArr[6].getValue(), self.progressDeletedEpisodes);
        }
    }

    public /* synthetic */ ApiLibrarySnapshotDto(int seen0, String generation, String revision, String changesCursor, List lists, List progress, List progressDeleted, List progressDeletedEpisodes) {
        if (7 != (7 & seen0)) {
            PluginExceptionsKt.throwMissingFieldException(seen0, 7, ApiLibrarySnapshotDto$$serializer.INSTANCE.getDescriptor());
        }
        this.generation = generation;
        this.revision = revision;
        this.changesCursor = changesCursor;
        if ((seen0 & 8) == 0) {
            this.lists = CollectionsKt.emptyList();
        } else {
            this.lists = lists;
        }
        if ((seen0 & 16) == 0) {
            this.progress = CollectionsKt.emptyList();
        } else {
            this.progress = progress;
        }
        if ((seen0 & 32) == 0) {
            this.progressDeleted = CollectionsKt.emptyList();
        } else {
            this.progressDeleted = progressDeleted;
        }
        if ((seen0 & 64) == 0) {
            this.progressDeletedEpisodes = CollectionsKt.emptyList();
        } else {
            this.progressDeletedEpisodes = progressDeletedEpisodes;
        }
    }

    private /* synthetic */ ApiLibrarySnapshotDto(String str, String str2, String str3, List list, List list2, List list3, List list4, int i) {
        this(str, str2, str3, (i & 8) != 0 ? CollectionsKt.emptyList() : list, (i & 16) != 0 ? CollectionsKt.emptyList() : list2, (i & 32) != 0 ? CollectionsKt.emptyList() : list3, (i & 64) != 0 ? CollectionsKt.emptyList() : list4);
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

    public final List<ApiLibraryListItemDto> getLists() {
        return this.lists;
    }

    public final List<ApiLibraryProgressDto> getProgress() {
        return this.progress;
    }

    public final List<ApiProgressDeletionDto> getProgressDeleted() {
        return this.progressDeleted;
    }

    public final List<String> getProgressDeletedEpisodes() {
        return this.progressDeletedEpisodes;
    }

    private static /* synthetic */ ApiLibrarySnapshotDto copy$default$5c7827b2(ApiLibrarySnapshotDto apiLibrarySnapshotDto, String str, String str2, String str3, List list, List list2, List list3, List list4, int i) {
        if ((i & 1) != 0) {
            str = apiLibrarySnapshotDto.generation;
        }
        if ((i & 2) != 0) {
            str2 = apiLibrarySnapshotDto.revision;
        }
        if ((i & 4) != 0) {
            str3 = apiLibrarySnapshotDto.changesCursor;
        }
        if ((i & 8) != 0) {
            list = apiLibrarySnapshotDto.lists;
        }
        if ((i & 16) != 0) {
            list2 = apiLibrarySnapshotDto.progress;
        }
        if ((i & 32) != 0) {
            list3 = apiLibrarySnapshotDto.progressDeleted;
        }
        if ((i & 64) != 0) {
            list4 = apiLibrarySnapshotDto.progressDeletedEpisodes;
        }
        String str4 = str;
        String str5 = str2;
        String str6 = str3;
        List list5 = list;
        List list6 = list2;
        List list7 = list3;
        List list8 = list4;
        Intrinsics.checkNotNullParameter(str4, "generation");
        Intrinsics.checkNotNullParameter(str5, "revision");
        Intrinsics.checkNotNullParameter(str6, "changesCursor");
        Intrinsics.checkNotNullParameter(list5, "lists");
        Intrinsics.checkNotNullParameter(list6, "progress");
        Intrinsics.checkNotNullParameter(list7, "progressDeleted");
        Intrinsics.checkNotNullParameter(list8, "progressDeletedEpisodes");
        return new ApiLibrarySnapshotDto(str4, str5, str6, list5, list6, list7, list8);
    }
}
