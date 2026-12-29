/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.JvmStatic
 *  kotlin.jvm.internal.Intrinsics
 *  kotlinx.serialization.KSerializer
 *  kotlinx.serialization.Serializable
 *  kotlinx.serialization.SerializationStrategy
 *  kotlinx.serialization.descriptors.SerialDescriptor
 *  kotlinx.serialization.encoding.CompositeEncoder
 *  kotlinx.serialization.internal.PluginExceptionsKt
 */
package com.darkdeveloper.kawaiianimes.data.remote.dto;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.data.remote.dto.ApiAccountChangeAttributesDto$;
import com.darkdeveloper.kawaiianimes.data.remote.dto.ApiAccountChangeResourceDto;
import com.darkdeveloper.kawaiianimes.data.remote.dto.ApiAccountChangeResourceDto$;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u0000 +2\u00020\u0001:\u0002*+B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0007\u0010\bB9\b\u0010\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u00a2\u0006\u0004\b\u0007\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0019\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u001a\u001a\u00020\u0003H\u00c6\u0003J'\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003H\u00c6\u0001J\u0014\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u001f\u001a\u00020\nH\u00d6\u0081\u0004J\n\u0010 \u001a\u00020\u0003H\u00d6\u0081\u0004J)\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u00002\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'H\u0001b\u0002\b)\u00a2\u0006\u0002\b(R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R*\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u00a2\u0006\u000e\n\u0000\u0012\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u000f\u00ca\u0001\u0002\b-\u00ca\u0001\f\b.\u0012\b\b/\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006,"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiAccountChangeAttributesDto;", "", "operation", "", "resource", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiAccountChangeResourceDto;", "recordedAt", "<init>", "(Ljava/lang/String;Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiAccountChangeResourceDto;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiAccountChangeResourceDto;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getOperation", "()Ljava/lang/String;", "getResource", "()Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiAccountChangeResourceDto;", "getRecordedAt$annotations", "()V", "getRecordedAt", "Lkotlinx/serialization/SerialName;", "value", "recorded_at", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$KawaiiAnimesKMP_composeApp", "Lkotlin/jvm/JvmStatic;", "$serializer", "Companion", "KawaiiAnimesKMP:composeApp", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
public final class ApiAccountChangeAttributesDto {
    public static final Companion Companion = new Companion(0);
    private final String operation;
    private final ApiAccountChangeResourceDto resource;
    private final String recordedAt;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    private ApiAccountChangeAttributesDto(String operation, ApiAccountChangeResourceDto resource, String recordedAt) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)operation, (String)"operation");
        Intrinsics.checkNotNullParameter((Object)resource, (String)"resource");
        Intrinsics.checkNotNullParameter((Object)recordedAt, (String)"recordedAt");
        this.operation = var1_1;
        this.resource = var2_2;
        this.recordedAt = var3_3;
    }

    public final String getOperation() {
        return this.operation;
    }

    public final ApiAccountChangeResourceDto getResource() {
        return this.resource;
    }

    public final String getRecordedAt() {
        return this.recordedAt;
    }

    private static /* synthetic */ void getRecordedAt$annotations() {
    }

    private String component1() {
        return this.operation;
    }

    private ApiAccountChangeResourceDto component2() {
        return this.resource;
    }

    private String component3() {
        return this.recordedAt;
    }

    /*
     * WARNING - void declaration
     */
    private static ApiAccountChangeAttributesDto copy(String operation, ApiAccountChangeResourceDto resource, String recordedAt) {
        void var2_2;
        void var1_1;
        String string2;
        Intrinsics.checkNotNullParameter((Object)operation, (String)"operation");
        Intrinsics.checkNotNullParameter((Object)resource, (String)"resource");
        Intrinsics.checkNotNullParameter((Object)recordedAt, (String)"recordedAt");
        return new ApiAccountChangeAttributesDto(string2, (ApiAccountChangeResourceDto)var1_1, (String)var2_2);
    }

    private static /* synthetic */ ApiAccountChangeAttributesDto copy$default$2279537a(ApiAccountChangeAttributesDto object, String object2, ApiAccountChangeResourceDto object3, String string2, int n) {
        if ((n & 1) != 0) {
            object2 = ((ApiAccountChangeAttributesDto)object).operation;
        }
        if ((n & 2) != 0) {
            object3 = ((ApiAccountChangeAttributesDto)object).resource;
        }
        if ((n & 4) != 0) {
            string2 = ((ApiAccountChangeAttributesDto)object).recordedAt;
        }
        String string3 = object2;
        ApiAccountChangeResourceDto apiAccountChangeResourceDto = object3;
        object3 = string2;
        object2 = apiAccountChangeResourceDto;
        object = string3;
        Intrinsics.checkNotNullParameter((Object)string3, (String)"operation");
        Intrinsics.checkNotNullParameter((Object)object2, (String)"resource");
        Intrinsics.checkNotNullParameter((Object)object3, (String)"recordedAt");
        return new ApiAccountChangeAttributesDto((String)object, (ApiAccountChangeResourceDto)object2, (String)object3);
    }

    public final String toString() {
        return "ApiAccountChangeAttributesDto(operation=" + this.operation + ", resource=" + this.resource + ", recordedAt=" + this.recordedAt + ")";
    }

    public final int hashCode() {
        int n = this.operation.hashCode();
        n = n * 31 + this.resource.hashCode();
        n = n * 31 + this.recordedAt.hashCode();
        return n;
    }

    public final boolean equals(Object other) {
        ApiAccountChangeAttributesDto apiAccountChangeAttributesDto;
        if (this == other) {
            return true;
        }
        if (!(other instanceof ApiAccountChangeAttributesDto)) {
            return false;
        }
        apiAccountChangeAttributesDto = apiAccountChangeAttributesDto;
        if (!Intrinsics.areEqual((Object)this.operation, (Object)apiAccountChangeAttributesDto.operation)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.resource, (Object)apiAccountChangeAttributesDto.resource)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.recordedAt, (Object)apiAccountChangeAttributesDto.recordedAt);
    }

    /*
     * WARNING - void declaration
     */
    @JvmStatic
    public static final /* synthetic */ void write$Self$KawaiiAnimesKMP_composeApp(ApiAccountChangeAttributesDto self, CompositeEncoder output, SerialDescriptor serialDesc) {
        ApiAccountChangeAttributesDto apiAccountChangeAttributesDto;
        void var2_2;
        void var1_1;
        output.encodeStringElement(serialDesc, 0, self.operation);
        output.encodeSerializableElement(serialDesc, 1, (SerializationStrategy)ApiAccountChangeResourceDto$.serializer.INSTANCE, (Object)self.resource);
        var1_1.encodeStringElement((SerialDescriptor)var2_2, 2, apiAccountChangeAttributesDto.recordedAt);
    }

    /*
     * WARNING - void declaration
     */
    public /* synthetic */ ApiAccountChangeAttributesDto(int seen0, String operation, ApiAccountChangeResourceDto resource, String recordedAt) {
        void var3_3;
        void var2_2;
        if (7 != (7 & seen0)) {
            void var1_1;
            PluginExceptionsKt.throwMissingFieldException((int)var1_1, (int)7, (SerialDescriptor)$serializer.INSTANCE.getDescriptor());
        }
        this.operation = var2_2;
        this.resource = var3_3;
        this.recordedAt = recordedAt;
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a8\u0006\u0007"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiAccountChangeAttributesDto$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiAccountChangeAttributesDto;", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        private Companion() {
        }

        public final KSerializer<ApiAccountChangeAttributesDto> serializer() {
            return (KSerializer)$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(byte by) {
            this();
        }
    }
}

