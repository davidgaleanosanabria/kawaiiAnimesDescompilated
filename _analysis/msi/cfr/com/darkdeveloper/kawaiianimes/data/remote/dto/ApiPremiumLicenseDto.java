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
 *  kotlinx.serialization.descriptors.SerialDescriptor
 *  kotlinx.serialization.encoding.CompositeEncoder
 *  kotlinx.serialization.internal.PluginExceptionsKt
 */
package com.darkdeveloper.kawaiianimes.data.remote.dto;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.data.remote.dto.ApiPremiumLicenseDto$;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u0000 &2\u00020\u0001:\u0002%&B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0005\u0010\u0006B/\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u00a2\u0006\u0004\b\u0005\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u0003H\u00c6\u0003J\u001d\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u00c6\u0001J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u001a\u001a\u00020\bH\u00d6\u0081\u0004J\n\u0010\u001b\u001a\u00020\u0003H\u00d6\u0081\u0004J)\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0001b\u0002\b$\u00a2\u0006\u0002\b#R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR*\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u00a2\u0006\u000e\n\u0000\u0012\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\r\u00ca\u0001\u0002\b(\u00ca\u0001\f\b)\u0012\b\b*\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006'"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiPremiumLicenseDto;", "", "license", "", "expiresAt", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getLicense", "()Ljava/lang/String;", "getExpiresAt$annotations", "()V", "getExpiresAt", "Lkotlinx/serialization/SerialName;", "value", "expires_at", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$KawaiiAnimesKMP_composeApp", "Lkotlin/jvm/JvmStatic;", "$serializer", "Companion", "KawaiiAnimesKMP:composeApp", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class ApiPremiumLicenseDto {
    public static final Companion Companion = new Companion(0);
    private final String license;
    private final String expiresAt;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    private ApiPremiumLicenseDto(String license, String expiresAt) {
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)license, (String)"license");
        Intrinsics.checkNotNullParameter((Object)expiresAt, (String)"expiresAt");
        this.license = var1_1;
        this.expiresAt = var2_2;
    }

    public final String getLicense() {
        return this.license;
    }

    private String getExpiresAt() {
        return this.expiresAt;
    }

    private static /* synthetic */ void getExpiresAt$annotations() {
    }

    private String component1() {
        return this.license;
    }

    private String component2() {
        return this.expiresAt;
    }

    /*
     * WARNING - void declaration
     */
    private static ApiPremiumLicenseDto copy(String license, String expiresAt) {
        void var1_1;
        String string2;
        Intrinsics.checkNotNullParameter((Object)license, (String)"license");
        Intrinsics.checkNotNullParameter((Object)expiresAt, (String)"expiresAt");
        return new ApiPremiumLicenseDto(string2, (String)var1_1);
    }

    private static /* synthetic */ ApiPremiumLicenseDto copy$default$2b75de10(ApiPremiumLicenseDto object, String string2, String string3, int n) {
        if ((n & 1) != 0) {
            string2 = ((ApiPremiumLicenseDto)object).license;
        }
        if ((n & 2) != 0) {
            string3 = ((ApiPremiumLicenseDto)object).expiresAt;
        }
        String string4 = string2;
        string2 = string3;
        object = string4;
        Intrinsics.checkNotNullParameter((Object)string4, (String)"license");
        Intrinsics.checkNotNullParameter((Object)string2, (String)"expiresAt");
        return new ApiPremiumLicenseDto((String)object, string2);
    }

    public final String toString() {
        return "ApiPremiumLicenseDto(license=" + this.license + ", expiresAt=" + this.expiresAt + ")";
    }

    public final int hashCode() {
        int n = this.license.hashCode();
        n = n * 31 + this.expiresAt.hashCode();
        return n;
    }

    public final boolean equals(Object other) {
        ApiPremiumLicenseDto apiPremiumLicenseDto;
        if (this == other) {
            return true;
        }
        if (!(other instanceof ApiPremiumLicenseDto)) {
            return false;
        }
        apiPremiumLicenseDto = apiPremiumLicenseDto;
        if (!Intrinsics.areEqual((Object)this.license, (Object)apiPremiumLicenseDto.license)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.expiresAt, (Object)apiPremiumLicenseDto.expiresAt);
    }

    /*
     * WARNING - void declaration
     */
    @JvmStatic
    public static final /* synthetic */ void write$Self$KawaiiAnimesKMP_composeApp(ApiPremiumLicenseDto self, CompositeEncoder output, SerialDescriptor serialDesc) {
        ApiPremiumLicenseDto apiPremiumLicenseDto;
        void var2_2;
        void var1_1;
        output.encodeStringElement(serialDesc, 0, self.license);
        var1_1.encodeStringElement((SerialDescriptor)var2_2, 1, apiPremiumLicenseDto.expiresAt);
    }

    /*
     * WARNING - void declaration
     */
    public /* synthetic */ ApiPremiumLicenseDto(int seen0, String license, String expiresAt) {
        void var3_3;
        void var2_2;
        if (3 != (3 & seen0)) {
            void var1_1;
            PluginExceptionsKt.throwMissingFieldException((int)var1_1, (int)3, (SerialDescriptor)$serializer.INSTANCE.getDescriptor());
        }
        this.license = var2_2;
        this.expiresAt = var3_3;
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a8\u0006\u0007"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiPremiumLicenseDto$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiPremiumLicenseDto;", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        private Companion() {
        }

        public final KSerializer<ApiPremiumLicenseDto> serializer() {
            return (KSerializer)$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(byte by) {
            this();
        }
    }
}

