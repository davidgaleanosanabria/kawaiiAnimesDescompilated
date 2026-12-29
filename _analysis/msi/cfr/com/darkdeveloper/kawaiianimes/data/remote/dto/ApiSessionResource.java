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
import com.darkdeveloper.kawaiianimes.data.remote.dto.ApiSessionAttributes;
import com.darkdeveloper.kawaiianimes.data.remote.dto.ApiSessionAttributes$;
import com.darkdeveloper.kawaiianimes.data.remote.dto.ApiSessionResource$;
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
@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u0000 &2\u00020\u0001:\u0002%&B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0004\b\u0007\u0010\bB9\b\u0010\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u00a2\u0006\u0004\b\u0007\u0010\rJ\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u0006H\u00c6\u0003J'\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006H\u00c6\u0001J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u001a\u001a\u00020\nH\u00d6\u0081\u0004J\n\u0010\u001b\u001a\u00020\u0003H\u00d6\u0081\u0004J)\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0001b\u0002\b$\u00a2\u0006\u0002\b#R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012\u00ca\u0001\u0002\b(\u00ca\u0001\f\b)\u0012\b\b*\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006'"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiSessionResource;", "", "type", "", "id", "attributes", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiSessionAttributes;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiSessionAttributes;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiSessionAttributes;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getType", "()Ljava/lang/String;", "getId", "getAttributes", "()Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiSessionAttributes;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$KawaiiAnimesKMP_composeApp", "Lkotlin/jvm/JvmStatic;", "$serializer", "Companion", "KawaiiAnimesKMP:composeApp", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
public final class ApiSessionResource {
    public static final Companion Companion = new Companion(0);
    private final String type;
    private final String id;
    private final ApiSessionAttributes attributes;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    private ApiSessionResource(String type, String id, ApiSessionAttributes attributes) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)type, (String)"type");
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)attributes, (String)"attributes");
        this.type = var1_1;
        this.id = var2_2;
        this.attributes = var3_3;
    }

    private String getType() {
        return this.type;
    }

    private String getId() {
        return this.id;
    }

    public final ApiSessionAttributes getAttributes() {
        return this.attributes;
    }

    private String component1() {
        return this.type;
    }

    private String component2() {
        return this.id;
    }

    private ApiSessionAttributes component3() {
        return this.attributes;
    }

    /*
     * WARNING - void declaration
     */
    private static ApiSessionResource copy(String type, String id, ApiSessionAttributes attributes) {
        void var2_2;
        void var1_1;
        String string2;
        Intrinsics.checkNotNullParameter((Object)type, (String)"type");
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)attributes, (String)"attributes");
        return new ApiSessionResource(string2, (String)var1_1, (ApiSessionAttributes)var2_2);
    }

    private static /* synthetic */ ApiSessionResource copy$default$7e35d593(ApiSessionResource object, String string2, String object2, ApiSessionAttributes apiSessionAttributes, int n) {
        if ((n & 1) != 0) {
            string2 = ((ApiSessionResource)object).type;
        }
        if ((n & 2) != 0) {
            object2 = ((ApiSessionResource)object).id;
        }
        if ((n & 4) != 0) {
            apiSessionAttributes = ((ApiSessionResource)object).attributes;
        }
        String string3 = string2;
        String string4 = object2;
        object2 = apiSessionAttributes;
        string2 = string4;
        object = string3;
        Intrinsics.checkNotNullParameter((Object)string3, (String)"type");
        Intrinsics.checkNotNullParameter((Object)string2, (String)"id");
        Intrinsics.checkNotNullParameter((Object)object2, (String)"attributes");
        return new ApiSessionResource((String)object, string2, (ApiSessionAttributes)object2);
    }

    public final String toString() {
        return "ApiSessionResource(type=" + this.type + ", id=" + this.id + ", attributes=" + this.attributes + ")";
    }

    public final int hashCode() {
        int n = this.type.hashCode();
        n = n * 31 + this.id.hashCode();
        n = n * 31 + this.attributes.hashCode();
        return n;
    }

    public final boolean equals(Object other) {
        ApiSessionResource apiSessionResource;
        if (this == other) {
            return true;
        }
        if (!(other instanceof ApiSessionResource)) {
            return false;
        }
        apiSessionResource = apiSessionResource;
        if (!Intrinsics.areEqual((Object)this.type, (Object)apiSessionResource.type)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.id, (Object)apiSessionResource.id)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.attributes, (Object)apiSessionResource.attributes);
    }

    /*
     * WARNING - void declaration
     */
    @JvmStatic
    public static final /* synthetic */ void write$Self$KawaiiAnimesKMP_composeApp(ApiSessionResource self, CompositeEncoder output, SerialDescriptor serialDesc) {
        ApiSessionResource apiSessionResource;
        void var2_2;
        void var1_1;
        output.encodeStringElement(serialDesc, 0, self.type);
        output.encodeStringElement(serialDesc, 1, self.id);
        var1_1.encodeSerializableElement((SerialDescriptor)var2_2, 2, (SerializationStrategy)ApiSessionAttributes$.serializer.INSTANCE, (Object)apiSessionResource.attributes);
    }

    /*
     * WARNING - void declaration
     */
    public /* synthetic */ ApiSessionResource(int seen0, String type, String id, ApiSessionAttributes attributes) {
        void var3_3;
        void var2_2;
        if (7 != (7 & seen0)) {
            void var1_1;
            PluginExceptionsKt.throwMissingFieldException((int)var1_1, (int)7, (SerialDescriptor)$serializer.INSTANCE.getDescriptor());
        }
        this.type = var2_2;
        this.id = var3_3;
        this.attributes = attributes;
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a8\u0006\u0007"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiSessionResource$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiSessionResource;", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        private Companion() {
        }

        public final KSerializer<ApiSessionResource> serializer() {
            return (KSerializer)$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(byte by) {
            this();
        }
    }
}

