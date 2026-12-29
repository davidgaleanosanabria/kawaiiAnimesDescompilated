/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.JvmStatic
 *  kotlin.jvm.internal.Intrinsics
 *  kotlinx.serialization.KSerializer
 *  kotlinx.serialization.Serializable
 *  kotlinx.serialization.SerializationStrategy
 *  kotlinx.serialization.descriptors.SerialDescriptor
 *  kotlinx.serialization.encoding.CompositeEncoder
 *  kotlinx.serialization.internal.PluginExceptionsKt
 */
package com.darkdeveloper.kawaiianimes.data.remote.api;

import com.darkdeveloper.kawaiianimes.data.remote.api.ApiLibraryMutationDto$;
import com.darkdeveloper.kawaiianimes.data.remote.dto.ApiLibraryProgressDto;
import com.darkdeveloper.kawaiianimes.data.remote.dto.ApiLibraryProgressDto$;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\b\u0083\b\u0018\u0000 #2\u00020\u0001:\u0002\"#B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007B/\b\u0010\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\u0004\b\u0006\u0010\fJ\t\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u001f\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u00c6\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0017\u001a\u00020\tH\u00d6\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0003H\u00d6\u0081\u0004J)\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0001b\u0002\b!\u00a2\u0006\u0002\b R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010\u00ca\u0001\u0002\b%\u00a8\u0006$"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/remote/api/ApiLibraryMutationDto;", "", "revision", "", "progress", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiLibraryProgressDto;", "<init>", "(Ljava/lang/String;Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiLibraryProgressDto;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiLibraryProgressDto;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getRevision", "()Ljava/lang/String;", "getProgress", "()Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiLibraryProgressDto;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$KawaiiAnimesKMP_composeApp", "Lkotlin/jvm/JvmStatic;", "$serializer", "Companion", "KawaiiAnimesKMP:composeApp", "Lkotlinx/serialization/Serializable;"})
final class ApiLibraryMutationDto {
    public static final Companion Companion = new Companion(0);
    private final String revision;
    private final ApiLibraryProgressDto progress;

    /*
     * WARNING - void declaration
     */
    private ApiLibraryMutationDto(String revision, ApiLibraryProgressDto progress) {
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)revision, (String)"revision");
        this.revision = var1_1;
        this.progress = var2_2;
    }

    private /* synthetic */ ApiLibraryMutationDto(String string2, ApiLibraryProgressDto apiLibraryProgressDto, int n) {
        if ((n & 2) != 0) {
            apiLibraryProgressDto = null;
        }
        this(string2, apiLibraryProgressDto);
    }

    public final String getRevision() {
        return this.revision;
    }

    public final ApiLibraryProgressDto getProgress() {
        return this.progress;
    }

    private String component1() {
        return this.revision;
    }

    private ApiLibraryProgressDto component2() {
        return this.progress;
    }

    /*
     * WARNING - void declaration
     */
    private static ApiLibraryMutationDto copy(String revision, ApiLibraryProgressDto progress) {
        void var1_1;
        String string2;
        Intrinsics.checkNotNullParameter((Object)revision, (String)"revision");
        return new ApiLibraryMutationDto(string2, (ApiLibraryProgressDto)var1_1);
    }

    private static /* synthetic */ ApiLibraryMutationDto copy$default$63de2643(ApiLibraryMutationDto object, String object2, ApiLibraryProgressDto apiLibraryProgressDto, int n) {
        if ((n & 1) != 0) {
            object2 = ((ApiLibraryMutationDto)object).revision;
        }
        if ((n & 2) != 0) {
            apiLibraryProgressDto = ((ApiLibraryMutationDto)object).progress;
        }
        String string2 = object2;
        object2 = apiLibraryProgressDto;
        object = string2;
        Intrinsics.checkNotNullParameter((Object)string2, (String)"revision");
        return new ApiLibraryMutationDto((String)object, (ApiLibraryProgressDto)object2);
    }

    public final String toString() {
        return "ApiLibraryMutationDto(revision=" + this.revision + ", progress=" + this.progress + ")";
    }

    public final int hashCode() {
        int n = this.revision.hashCode();
        n = n * 31 + (this.progress == null ? 0 : this.progress.hashCode());
        return n;
    }

    public final boolean equals(Object other) {
        ApiLibraryMutationDto apiLibraryMutationDto;
        if (this == other) {
            return true;
        }
        if (!(other instanceof ApiLibraryMutationDto)) {
            return false;
        }
        apiLibraryMutationDto = apiLibraryMutationDto;
        if (!Intrinsics.areEqual((Object)this.revision, (Object)apiLibraryMutationDto.revision)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.progress, (Object)apiLibraryMutationDto.progress);
    }

    /*
     * WARNING - void declaration
     */
    @JvmStatic
    public static final /* synthetic */ void write$Self$KawaiiAnimesKMP_composeApp(ApiLibraryMutationDto self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeStringElement(serialDesc, 0, self.revision);
        if (output.shouldEncodeElementDefault(serialDesc, 1) ? true : self.progress != null) {
            ApiLibraryMutationDto apiLibraryMutationDto;
            void var2_2;
            void var1_1;
            var1_1.encodeNullableSerializableElement((SerialDescriptor)var2_2, 1, (SerializationStrategy)ApiLibraryProgressDto$.serializer.INSTANCE, (Object)apiLibraryMutationDto.progress);
        }
    }

    /*
     * WARNING - void declaration
     */
    public /* synthetic */ ApiLibraryMutationDto(int seen0, String revision, ApiLibraryProgressDto progress) {
        void var3_3;
        void var1_1;
        void var2_2;
        if (1 != (1 & seen0)) {
            PluginExceptionsKt.throwMissingFieldException((int)seen0, (int)1, (SerialDescriptor)$serializer.INSTANCE.getDescriptor());
        }
        this.revision = var2_2;
        if ((var1_1 & 2) == 0) {
            this.progress = null;
            return;
        }
        this.progress = var3_3;
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a8\u0006\u0007"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/remote/api/ApiLibraryMutationDto$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/darkdeveloper/kawaiianimes/data/remote/api/ApiLibraryMutationDto;", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        private Companion() {
        }

        public final KSerializer<ApiLibraryMutationDto> serializer() {
            return (KSerializer)$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(byte by) {
            this();
        }
    }
}

