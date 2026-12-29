package com.darkdeveloper.kawaiianimes.data.remote.dto;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.model.PremiumDevice;
import com.darkdeveloper.kawaiianimes.domain.model.PremiumDevice$$serializer;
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

/* JADX INFO: compiled from: ApiV2Dtos.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/remote/dto/ApiPremiumSessionDto.class */
@StabilityInferred(parameters = 0)
@Serializable
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u0000 52\u00020\u0001:\u000245B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fBK\b\u0010\u0012\u0006\u0010\r\u001a\u00020\n\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u000b\u0010\u0010J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\u000f\u0010#\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\t\u0010$\u001a\u00020\nHÆ\u0003JA\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0014\u0010&\u001a\u00020\u00032\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010(\u001a\u00020\nHÖ\u0081\u0004J\n\u0010)\u001a\u00020*HÖ\u0081\u0004J)\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\u00002\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u000201H\u0001b\u0002\b3¢\u0006\u0002\b2R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R*\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018¢\u0006\u000e\n\u0000\u0012\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0012R*\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u001b¢\u0006\u000e\n\u0000\u0012\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u001a\u0010\u0012R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fÊ\u0001\u0002\b7Ê\u0001\f\b8\u0012\b\b9\u0012\u0004\b\u0003\u0010\u0000¨\u00066"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiPremiumSessionDto;", "", "eligible", "", "activeHere", "activeElsewhere", "devices", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/PremiumDevice;", "limit", "", "<init>", "(ZZZLjava/util/List;I)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IZZZLjava/util/List;ILkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getEligible", "()Z", "getActiveHere$annotations", "()V", "getActiveHere", "Lkotlinx/serialization/SerialName;", "value", "active_here", "getActiveElsewhere$annotations", "getActiveElsewhere", "active_elsewhere", "getDevices", "()Ljava/util/List;", "getLimit", "()I", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$KawaiiAnimesKMP_composeApp", "Lkotlin/jvm/JvmStatic;", "$serializer", "Companion", "KawaiiAnimesKMP:composeApp", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class ApiPremiumSessionDto {
    private final boolean eligible;
    private final boolean activeHere;
    private final boolean activeElsewhere;
    private final List<PremiumDevice> devices;
    private final int limit;

    @JvmField
    private static int $stable;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);

    @JvmField
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> {
        return new ArrayListSerializer(PremiumDevice$$serializer.INSTANCE);
    }), null};

    private static /* synthetic */ void getActiveHere$annotations() {
    }

    private static /* synthetic */ void getActiveElsewhere$annotations() {
    }

    private boolean component1() {
        return this.eligible;
    }

    private boolean component2() {
        return this.activeHere;
    }

    private boolean component3() {
        return this.activeElsewhere;
    }

    private List<PremiumDevice> component4() {
        return this.devices;
    }

    private int component5() {
        return this.limit;
    }

    private static ApiPremiumSessionDto copy(boolean eligible, boolean activeHere, boolean activeElsewhere, List<PremiumDevice> devices, int limit) {
        Intrinsics.checkNotNullParameter(devices, "devices");
        return new ApiPremiumSessionDto(eligible, activeHere, activeElsewhere, devices, limit);
    }

    public final String toString() {
        return "ApiPremiumSessionDto(eligible=" + this.eligible + ", activeHere=" + this.activeHere + ", activeElsewhere=" + this.activeElsewhere + ", devices=" + this.devices + ", limit=" + this.limit + ")";
    }

    public final int hashCode() {
        return (((((((Boolean.hashCode(this.eligible) * 31) + Boolean.hashCode(this.activeHere)) * 31) + Boolean.hashCode(this.activeElsewhere)) * 31) + this.devices.hashCode()) * 31) + Integer.hashCode(this.limit);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ApiPremiumSessionDto)) {
            return false;
        }
        ApiPremiumSessionDto apiPremiumSessionDto = (ApiPremiumSessionDto) other;
        return this.eligible == apiPremiumSessionDto.eligible && this.activeHere == apiPremiumSessionDto.activeHere && this.activeElsewhere == apiPremiumSessionDto.activeElsewhere && Intrinsics.areEqual(this.devices, apiPremiumSessionDto.devices) && this.limit == apiPremiumSessionDto.limit;
    }

    /* JADX INFO: compiled from: ApiV2Dtos.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/remote/dto/ApiPremiumSessionDto$Companion.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiPremiumSessionDto$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiPremiumSessionDto;", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        public /* synthetic */ Companion(byte b) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<ApiPremiumSessionDto> serializer() {
            return ApiPremiumSessionDto$$serializer.INSTANCE;
        }
    }

    private ApiPremiumSessionDto(boolean eligible, boolean activeHere, boolean activeElsewhere, List<PremiumDevice> list, int limit) {
        Intrinsics.checkNotNullParameter(list, "devices");
        this.eligible = eligible;
        this.activeHere = activeHere;
        this.activeElsewhere = activeElsewhere;
        this.devices = list;
        this.limit = limit;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$KawaiiAnimesKMP_composeApp(ApiPremiumSessionDto self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeBooleanElement(serialDesc, 0, self.eligible);
        output.encodeBooleanElement(serialDesc, 1, self.activeHere);
        output.encodeBooleanElement(serialDesc, 2, self.activeElsewhere);
        boolean z = output.shouldEncodeElementDefault(serialDesc, 3) || !Intrinsics.areEqual(self.devices, CollectionsKt.emptyList());
        if (z) {
            output.encodeSerializableElement(serialDesc, 3, (SerializationStrategy) lazyArr[3].getValue(), self.devices);
        }
        boolean z2 = output.shouldEncodeElementDefault(serialDesc, 4) || self.limit != 2;
        if (z2) {
            output.encodeIntElement(serialDesc, 4, self.limit);
        }
    }

    public /* synthetic */ ApiPremiumSessionDto(int seen0, boolean eligible, boolean activeHere, boolean activeElsewhere, List devices, int limit) {
        if (7 != (7 & seen0)) {
            PluginExceptionsKt.throwMissingFieldException(seen0, 7, ApiPremiumSessionDto$$serializer.INSTANCE.getDescriptor());
        }
        this.eligible = eligible;
        this.activeHere = activeHere;
        this.activeElsewhere = activeElsewhere;
        if ((seen0 & 8) == 0) {
            this.devices = CollectionsKt.emptyList();
        } else {
            this.devices = devices;
        }
        if ((seen0 & 16) == 0) {
            this.limit = 2;
        } else {
            this.limit = limit;
        }
    }

    private /* synthetic */ ApiPremiumSessionDto(boolean z, boolean z2, boolean z3, List list, int i, int i2) {
        this(z, z2, z3, (i2 & 8) != 0 ? CollectionsKt.emptyList() : list, (i2 & 16) != 0 ? 2 : i);
    }

    public final boolean getEligible() {
        return this.eligible;
    }

    public final boolean getActiveHere() {
        return this.activeHere;
    }

    public final boolean getActiveElsewhere() {
        return this.activeElsewhere;
    }

    public final List<PremiumDevice> getDevices() {
        return this.devices;
    }

    public final int getLimit() {
        return this.limit;
    }

    private static /* synthetic */ ApiPremiumSessionDto copy$default$5d0d33a6(ApiPremiumSessionDto apiPremiumSessionDto, boolean z, boolean z2, boolean z3, List list, int i, int i2) {
        if ((i2 & 1) != 0) {
            z = apiPremiumSessionDto.eligible;
        }
        if ((i2 & 2) != 0) {
            z2 = apiPremiumSessionDto.activeHere;
        }
        if ((i2 & 4) != 0) {
            z3 = apiPremiumSessionDto.activeElsewhere;
        }
        if ((i2 & 8) != 0) {
            list = apiPremiumSessionDto.devices;
        }
        if ((i2 & 16) != 0) {
            i = apiPremiumSessionDto.limit;
        }
        List list2 = list;
        Intrinsics.checkNotNullParameter(list2, "devices");
        return new ApiPremiumSessionDto(z, z2, z3, list2, i);
    }
}
