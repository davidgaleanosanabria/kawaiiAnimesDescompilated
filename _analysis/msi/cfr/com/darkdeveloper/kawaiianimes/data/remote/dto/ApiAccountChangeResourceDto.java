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
 *  kotlinx.serialization.json.JsonObject
 *  kotlinx.serialization.json.JsonObjectSerializer
 */
package com.darkdeveloper.kawaiianimes.data.remote.dto;

import androidx.compose.runtime.internal.StabilityInferred;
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
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectSerializer;

@Serializable
@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u0000 &2\u00020\u0001:\u0002%&B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0004\b\u0007\u0010\bB9\b\u0010\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u00a2\u0006\u0004\b\u0007\u0010\rJ\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J)\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u00c6\u0001J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u001a\u001a\u00020\nH\u00d6\u0081\u0004J\n\u0010\u001b\u001a\u00020\u0003H\u00d6\u0081\u0004J)\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0001b\u0002\b$\u00a2\u0006\u0002\b#R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012\u00ca\u0001\u0002\b(\u00ca\u0001\f\b)\u0012\b\b*\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006'"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiAccountChangeResourceDto;", "", "type", "", "id", "attributes", "Lkotlinx/serialization/json/JsonObject;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/json/JsonObject;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Lkotlinx/serialization/json/JsonObject;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getType", "()Ljava/lang/String;", "getId", "getAttributes", "()Lkotlinx/serialization/json/JsonObject;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$KawaiiAnimesKMP_composeApp", "Lkotlin/jvm/JvmStatic;", "$serializer", "Companion", "KawaiiAnimesKMP:composeApp", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
public final class ApiAccountChangeResourceDto {
    public static final Companion Companion = new Companion(0);
    private final String type;
    private final String id;
    private final JsonObject attributes;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    private ApiAccountChangeResourceDto(String type, String id, JsonObject attributes) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)type, (String)"type");
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        this.type = var1_1;
        this.id = var2_2;
        this.attributes = var3_3;
    }

    private /* synthetic */ ApiAccountChangeResourceDto(String string2, String string3, JsonObject jsonObject, int n) {
        if ((n & 4) != 0) {
            jsonObject = null;
        }
        this(string2, string3, jsonObject);
    }

    public final String getType() {
        return this.type;
    }

    public final String getId() {
        return this.id;
    }

    public final JsonObject getAttributes() {
        return this.attributes;
    }

    private String component1() {
        return this.type;
    }

    private String component2() {
        return this.id;
    }

    private JsonObject component3() {
        return this.attributes;
    }

    /*
     * WARNING - void declaration
     */
    private static ApiAccountChangeResourceDto copy(String type, String id, JsonObject attributes) {
        void var2_2;
        void var1_1;
        String string2;
        Intrinsics.checkNotNullParameter((Object)type, (String)"type");
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        return new ApiAccountChangeResourceDto(string2, (String)var1_1, (JsonObject)var2_2);
    }

    private static /* synthetic */ ApiAccountChangeResourceDto copy$default$3140e978(ApiAccountChangeResourceDto object, String string2, String string3, JsonObject jsonObject, int n) {
        if ((n & 1) != 0) {
            string2 = ((ApiAccountChangeResourceDto)object).type;
        }
        if ((n & 2) != 0) {
            string3 = ((ApiAccountChangeResourceDto)object).id;
        }
        if ((n & 4) != 0) {
            jsonObject = ((ApiAccountChangeResourceDto)object).attributes;
        }
        String string4 = string2;
        String string5 = string3;
        string3 = jsonObject;
        string2 = string5;
        object = string4;
        Intrinsics.checkNotNullParameter((Object)string4, (String)"type");
        Intrinsics.checkNotNullParameter((Object)string2, (String)"id");
        return new ApiAccountChangeResourceDto((String)object, string2, (JsonObject)string3);
    }

    public final String toString() {
        return "ApiAccountChangeResourceDto(type=" + this.type + ", id=" + this.id + ", attributes=" + this.attributes + ")";
    }

    public final int hashCode() {
        int n = this.type.hashCode();
        n = n * 31 + this.id.hashCode();
        n = n * 31 + (this.attributes == null ? 0 : this.attributes.hashCode());
        return n;
    }

    public final boolean equals(Object other) {
        ApiAccountChangeResourceDto apiAccountChangeResourceDto;
        if (this == other) {
            return true;
        }
        if (!(other instanceof ApiAccountChangeResourceDto)) {
            return false;
        }
        apiAccountChangeResourceDto = apiAccountChangeResourceDto;
        if (!Intrinsics.areEqual((Object)this.type, (Object)apiAccountChangeResourceDto.type)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.id, (Object)apiAccountChangeResourceDto.id)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.attributes, (Object)apiAccountChangeResourceDto.attributes);
    }

    /*
     * WARNING - void declaration
     */
    @JvmStatic
    public static final /* synthetic */ void write$Self$KawaiiAnimesKMP_composeApp(ApiAccountChangeResourceDto self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeStringElement(serialDesc, 0, self.type);
        output.encodeStringElement(serialDesc, 1, self.id);
        if (output.shouldEncodeElementDefault(serialDesc, 2) ? true : self.attributes != null) {
            ApiAccountChangeResourceDto apiAccountChangeResourceDto;
            void var2_2;
            void var1_1;
            var1_1.encodeNullableSerializableElement((SerialDescriptor)var2_2, 2, (SerializationStrategy)JsonObjectSerializer.INSTANCE, (Object)apiAccountChangeResourceDto.attributes);
        }
    }

    /*
     * WARNING - void declaration
     */
    public /* synthetic */ ApiAccountChangeResourceDto(int seen0, String type, String id, JsonObject attributes) {
        void var1_1;
        void var3_3;
        void var2_2;
        if (3 != (3 & seen0)) {
            PluginExceptionsKt.throwMissingFieldException((int)seen0, (int)3, (SerialDescriptor)$serializer.INSTANCE.getDescriptor());
        }
        this.type = var2_2;
        this.id = var3_3;
        if ((var1_1 & 4) == 0) {
            this.attributes = null;
            return;
        }
        this.attributes = attributes;
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a8\u0006\u0007"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiAccountChangeResourceDto$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiAccountChangeResourceDto;", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        private Companion() {
        }

        public final KSerializer<ApiAccountChangeResourceDto> serializer() {
            return (KSerializer)$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(byte by) {
            this();
        }
    }
}

