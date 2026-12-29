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
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/remote/dto/ApiPremiumLicenseDto.class */
@StabilityInferred(parameters = 1)
@Serializable
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u0000 &2\u00020\u0001:\u0002%&B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B/\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0005\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\bHÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u0003HÖ\u0081\u0004J)\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0001b\u0002\b$¢\u0006\u0002\b#R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR*\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013¢\u0006\u000e\n\u0000\u0012\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\rÊ\u0001\u0002\b(Ê\u0001\f\b)\u0012\b\b*\u0012\u0004\b\u0003\u0010\u0002¨\u0006'"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiPremiumLicenseDto;", "", "license", "", "expiresAt", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getLicense", "()Ljava/lang/String;", "getExpiresAt$annotations", "()V", "getExpiresAt", "Lkotlinx/serialization/SerialName;", "value", "expires_at", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$KawaiiAnimesKMP_composeApp", "Lkotlin/jvm/JvmStatic;", "$serializer", "Companion", "KawaiiAnimesKMP:composeApp", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class ApiPremiumLicenseDto {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    private final String license;
    private final String expiresAt;

    @JvmField
    private static int $stable;

    private static /* synthetic */ void getExpiresAt$annotations() {
    }

    private String component1() {
        return this.license;
    }

    private String component2() {
        return this.expiresAt;
    }

    private static ApiPremiumLicenseDto copy(String license, String expiresAt) {
        Intrinsics.checkNotNullParameter(license, "license");
        Intrinsics.checkNotNullParameter(expiresAt, "expiresAt");
        return new ApiPremiumLicenseDto(license, expiresAt);
    }

    public final String toString() {
        return "ApiPremiumLicenseDto(license=" + this.license + ", expiresAt=" + this.expiresAt + ")";
    }

    public final int hashCode() {
        return (this.license.hashCode() * 31) + this.expiresAt.hashCode();
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ApiPremiumLicenseDto)) {
            return false;
        }
        ApiPremiumLicenseDto apiPremiumLicenseDto = (ApiPremiumLicenseDto) other;
        return Intrinsics.areEqual(this.license, apiPremiumLicenseDto.license) && Intrinsics.areEqual(this.expiresAt, apiPremiumLicenseDto.expiresAt);
    }

    /* JADX INFO: compiled from: ApiV2Dtos.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/remote/dto/ApiPremiumLicenseDto$Companion.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiPremiumLicenseDto$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiPremiumLicenseDto;", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        public /* synthetic */ Companion(byte b) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<ApiPremiumLicenseDto> serializer() {
            return ApiPremiumLicenseDto$$serializer.INSTANCE;
        }
    }

    private ApiPremiumLicenseDto(String license, String expiresAt) {
        Intrinsics.checkNotNullParameter(license, "license");
        Intrinsics.checkNotNullParameter(expiresAt, "expiresAt");
        this.license = license;
        this.expiresAt = expiresAt;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$KawaiiAnimesKMP_composeApp(ApiPremiumLicenseDto self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeStringElement(serialDesc, 0, self.license);
        output.encodeStringElement(serialDesc, 1, self.expiresAt);
    }

    public /* synthetic */ ApiPremiumLicenseDto(int seen0, String license, String expiresAt) {
        if (3 != (3 & seen0)) {
            PluginExceptionsKt.throwMissingFieldException(seen0, 3, ApiPremiumLicenseDto$$serializer.INSTANCE.getDescriptor());
        }
        this.license = license;
        this.expiresAt = expiresAt;
    }

    public final String getLicense() {
        return this.license;
    }

    private String getExpiresAt() {
        return this.expiresAt;
    }

    private static /* synthetic */ ApiPremiumLicenseDto copy$default$2b75de10(ApiPremiumLicenseDto apiPremiumLicenseDto, String str, String str2, int i) {
        if ((i & 1) != 0) {
            str = apiPremiumLicenseDto.license;
        }
        if ((i & 2) != 0) {
            str2 = apiPremiumLicenseDto.expiresAt;
        }
        String str3 = str;
        String str4 = str2;
        Intrinsics.checkNotNullParameter(str3, "license");
        Intrinsics.checkNotNullParameter(str4, "expiresAt");
        return new ApiPremiumLicenseDto(str3, str4);
    }
}
