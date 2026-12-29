package com.darkdeveloper.kawaiianimes.data.remote.dto;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;

/* JADX INFO: compiled from: ApiV2Dtos.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/remote/dto/ApiAccountChangesMetaDto.class */
@StabilityInferred(parameters = 1)
@Serializable
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u0000 ,2\u00020\u0001:\u0002+,B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bB7\b\u0010\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0007\u0010\rJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J'\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u001e\u001a\u00020\u00052\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010 \u001a\u00020\nHÖ\u0081\u0004J\n\u0010!\u001a\u00020\u0003HÖ\u0081\u0004J)\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u00002\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(H\u0001b\u0002\b*¢\u0006\u0002\b)R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR*\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004r\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016¢\u0006\u000e\n\u0000\u0012\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R*\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0019¢\u0006\u000e\n\u0000\u0012\u0004\b\u0017\u0010\u0011\u001a\u0004\b\u0018\u0010\u000fÊ\u0001\u0002\b.Ê\u0001\f\b/\u0012\b\b0\u0012\u0004\b\u0003\u0010\u0002¨\u0006-"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiAccountChangesMetaDto;", "", "revision", "", "hasMore", "", "nextCursor", "<init>", "(Ljava/lang/String;ZLjava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;ZLjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getRevision", "()Ljava/lang/String;", "getHasMore$annotations", "()V", "getHasMore", "()Z", "Lkotlinx/serialization/SerialName;", "value", "has_more", "getNextCursor$annotations", "getNextCursor", "next_cursor", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$KawaiiAnimesKMP_composeApp", "Lkotlin/jvm/JvmStatic;", "$serializer", "Companion", "KawaiiAnimesKMP:composeApp", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class ApiAccountChangesMetaDto {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    private final String revision;
    private final boolean hasMore;
    private final String nextCursor;

    @JvmField
    private static int $stable;

    private static /* synthetic */ void getHasMore$annotations() {
    }

    private static /* synthetic */ void getNextCursor$annotations() {
    }

    private String component1() {
        return this.revision;
    }

    private boolean component2() {
        return this.hasMore;
    }

    private String component3() {
        return this.nextCursor;
    }

    private static ApiAccountChangesMetaDto copy(String revision, boolean hasMore, String nextCursor) {
        Intrinsics.checkNotNullParameter(revision, "revision");
        Intrinsics.checkNotNullParameter(nextCursor, "nextCursor");
        return new ApiAccountChangesMetaDto(revision, hasMore, nextCursor);
    }

    public final String toString() {
        return "ApiAccountChangesMetaDto(revision=" + this.revision + ", hasMore=" + this.hasMore + ", nextCursor=" + this.nextCursor + ")";
    }

    public final int hashCode() {
        return (((this.revision.hashCode() * 31) + Boolean.hashCode(this.hasMore)) * 31) + this.nextCursor.hashCode();
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ApiAccountChangesMetaDto)) {
            return false;
        }
        ApiAccountChangesMetaDto apiAccountChangesMetaDto = (ApiAccountChangesMetaDto) other;
        return Intrinsics.areEqual(this.revision, apiAccountChangesMetaDto.revision) && this.hasMore == apiAccountChangesMetaDto.hasMore && Intrinsics.areEqual(this.nextCursor, apiAccountChangesMetaDto.nextCursor);
    }

    /* JADX INFO: compiled from: ApiV2Dtos.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/remote/dto/ApiAccountChangesMetaDto$Companion.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiAccountChangesMetaDto$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiAccountChangesMetaDto;", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        public /* synthetic */ Companion(byte b) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<ApiAccountChangesMetaDto> serializer() {
            return ApiAccountChangesMetaDto$$serializer.INSTANCE;
        }
    }

    private ApiAccountChangesMetaDto(String revision, boolean hasMore, String nextCursor) {
        Intrinsics.checkNotNullParameter(revision, "revision");
        Intrinsics.checkNotNullParameter(nextCursor, "nextCursor");
        this.revision = revision;
        this.hasMore = hasMore;
        this.nextCursor = nextCursor;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$KawaiiAnimesKMP_composeApp(ApiAccountChangesMetaDto self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeStringElement(serialDesc, 0, self.revision);
        output.encodeBooleanElement(serialDesc, 1, self.hasMore);
        output.encodeStringElement(serialDesc, 2, self.nextCursor);
    }

    public /* synthetic */ ApiAccountChangesMetaDto(int seen0, String revision, boolean hasMore, String nextCursor) {
        if (7 != (7 & seen0)) {
            PluginExceptionsKt.throwMissingFieldException(seen0, 7, ApiAccountChangesMetaDto$$serializer.INSTANCE.getDescriptor());
        }
        this.revision = revision;
        this.hasMore = hasMore;
        this.nextCursor = nextCursor;
    }

    private String getRevision() {
        return this.revision;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final String getNextCursor() {
        return this.nextCursor;
    }

    private static /* synthetic */ ApiAccountChangesMetaDto copy$default$72556d62(ApiAccountChangesMetaDto apiAccountChangesMetaDto, String str, boolean z, String str2, int i) {
        if ((i & 1) != 0) {
            str = apiAccountChangesMetaDto.revision;
        }
        if ((i & 2) != 0) {
            z = apiAccountChangesMetaDto.hasMore;
        }
        if ((i & 4) != 0) {
            str2 = apiAccountChangesMetaDto.nextCursor;
        }
        String str3 = str;
        String str4 = str2;
        Intrinsics.checkNotNullParameter(str3, "revision");
        Intrinsics.checkNotNullParameter(str4, "nextCursor");
        return new ApiAccountChangesMetaDto(str3, z, str4);
    }
}
