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
 */
package com.darkdeveloper.kawaiianimes.data.remote.dto;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.data.remote.dto.ApiPremiumSessionDto$;
import com.darkdeveloper.kawaiianimes.domain.model.PremiumDevice;
import com.darkdeveloper.kawaiianimes.domain.model.PremiumDevice$;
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

@Serializable
@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u0000 52\u00020\u0001:\u000245B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u00a2\u0006\u0004\b\u000b\u0010\fBK\b\u0010\u0012\u0006\u0010\r\u001a\u00020\n\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u00a2\u0006\u0004\b\u000b\u0010\u0010J\t\u0010 \u001a\u00020\u0003H\u00c6\u0003J\t\u0010!\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\"\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010#\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u00c6\u0003J\t\u0010$\u001a\u00020\nH\u00c6\u0003JA\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\t\u001a\u00020\nH\u00c6\u0001J\u0014\u0010&\u001a\u00020\u00032\b\u0010'\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010(\u001a\u00020\nH\u00d6\u0081\u0004J\n\u0010)\u001a\u00020*H\u00d6\u0081\u0004J)\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\u00002\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u000201H\u0001b\u0002\b3\u00a2\u0006\u0002\b2R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R*\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018\u00a2\u0006\u000e\n\u0000\u0012\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0012R*\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u001b\u00a2\u0006\u000e\n\u0000\u0012\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u001a\u0010\u0012R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\t\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f\u00ca\u0001\u0002\b7\u00ca\u0001\f\b8\u0012\b\b9\u0012\u0004\b\u0003\u0010\u0000\u00a8\u00066"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiPremiumSessionDto;", "", "eligible", "", "activeHere", "activeElsewhere", "devices", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/PremiumDevice;", "limit", "", "<init>", "(ZZZLjava/util/List;I)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IZZZLjava/util/List;ILkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getEligible", "()Z", "getActiveHere$annotations", "()V", "getActiveHere", "Lkotlinx/serialization/SerialName;", "value", "active_here", "getActiveElsewhere$annotations", "getActiveElsewhere", "active_elsewhere", "getDevices", "()Ljava/util/List;", "getLimit", "()I", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$KawaiiAnimesKMP_composeApp", "Lkotlin/jvm/JvmStatic;", "$serializer", "Companion", "KawaiiAnimesKMP:composeApp", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
public final class ApiPremiumSessionDto {
    public static final Companion Companion = new Companion(0);
    private final boolean eligible;
    private final boolean activeHere;
    private final boolean activeElsewhere;
    private final List<PremiumDevice> devices;
    private final int limit;
    @JvmField
    private static int $stable;
    @JvmField
    private static final Lazy<KSerializer<Object>>[] $childSerializers;

    /*
     * WARNING - void declaration
     */
    private ApiPremiumSessionDto(boolean eligible, boolean activeHere, boolean activeElsewhere, List<PremiumDevice> devices, int limit) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter(devices, (String)"devices");
        this.eligible = var1_1;
        this.activeHere = var2_2;
        this.activeElsewhere = var3_3;
        this.devices = devices;
        this.limit = limit;
    }

    private /* synthetic */ ApiPremiumSessionDto(boolean bl, boolean bl2, boolean bl3, List list, int n, int n2) {
        if ((n2 & 8) != 0) {
            list = CollectionsKt.emptyList();
        }
        if ((n2 & 0x10) != 0) {
            n = 2;
        }
        this(bl, bl2, bl3, list, n);
    }

    public final boolean getEligible() {
        return this.eligible;
    }

    public final boolean getActiveHere() {
        return this.activeHere;
    }

    private static /* synthetic */ void getActiveHere$annotations() {
    }

    public final boolean getActiveElsewhere() {
        return this.activeElsewhere;
    }

    private static /* synthetic */ void getActiveElsewhere$annotations() {
    }

    public final List<PremiumDevice> getDevices() {
        return this.devices;
    }

    public final int getLimit() {
        return this.limit;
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

    /*
     * WARNING - void declaration
     */
    private static ApiPremiumSessionDto copy(boolean eligible, boolean activeHere, boolean activeElsewhere, List<PremiumDevice> devices, int limit) {
        void var3_3;
        void var2_2;
        void var1_1;
        boolean bl;
        Intrinsics.checkNotNullParameter(devices, (String)"devices");
        return new ApiPremiumSessionDto(bl, (boolean)var1_1, (boolean)var2_2, (List<PremiumDevice>)var3_3, limit);
    }

    private static /* synthetic */ ApiPremiumSessionDto copy$default$5d0d33a6(ApiPremiumSessionDto apiPremiumSessionDto, boolean bl, boolean bl2, boolean bl3, List list, int n, int n2) {
        if ((n2 & 1) != 0) {
            bl = apiPremiumSessionDto.eligible;
        }
        if ((n2 & 2) != 0) {
            bl2 = apiPremiumSessionDto.activeHere;
        }
        if ((n2 & 4) != 0) {
            bl3 = apiPremiumSessionDto.activeElsewhere;
        }
        if ((n2 & 8) != 0) {
            list = apiPremiumSessionDto.devices;
        }
        if ((n2 & 0x10) != 0) {
            n = apiPremiumSessionDto.limit;
        }
        boolean bl4 = bl;
        boolean bl5 = bl2;
        int n3 = n;
        List<PremiumDevice> list2 = list;
        bl2 = bl3;
        bl = bl5;
        boolean bl6 = bl4;
        Intrinsics.checkNotNullParameter(list2, (String)"devices");
        return new ApiPremiumSessionDto(bl6, bl, bl2, list2, n3);
    }

    public final String toString() {
        return "ApiPremiumSessionDto(eligible=" + this.eligible + ", activeHere=" + this.activeHere + ", activeElsewhere=" + this.activeElsewhere + ", devices=" + this.devices + ", limit=" + this.limit + ")";
    }

    public final int hashCode() {
        int n = Boolean.hashCode(this.eligible);
        n = n * 31 + Boolean.hashCode(this.activeHere);
        n = n * 31 + Boolean.hashCode(this.activeElsewhere);
        n = n * 31 + ((Object)this.devices).hashCode();
        n = n * 31 + Integer.hashCode(this.limit);
        return n;
    }

    public final boolean equals(Object other) {
        ApiPremiumSessionDto apiPremiumSessionDto;
        if (this == other) {
            return true;
        }
        if (!(other instanceof ApiPremiumSessionDto)) {
            return false;
        }
        apiPremiumSessionDto = apiPremiumSessionDto;
        if (this.eligible != apiPremiumSessionDto.eligible) {
            return false;
        }
        if (this.activeHere != apiPremiumSessionDto.activeHere) {
            return false;
        }
        if (this.activeElsewhere != apiPremiumSessionDto.activeElsewhere) {
            return false;
        }
        if (!Intrinsics.areEqual(this.devices, apiPremiumSessionDto.devices)) {
            return false;
        }
        return this.limit == apiPremiumSessionDto.limit;
    }

    /*
     * WARNING - void declaration
     */
    @JvmStatic
    public static final /* synthetic */ void write$Self$KawaiiAnimesKMP_composeApp(ApiPremiumSessionDto self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArray = $childSerializers;
        output.encodeBooleanElement(serialDesc, 0, self.eligible);
        output.encodeBooleanElement(serialDesc, 1, self.activeHere);
        output.encodeBooleanElement(serialDesc, 2, self.activeElsewhere);
        if (output.shouldEncodeElementDefault(serialDesc, 3) ? true : !Intrinsics.areEqual(self.devices, (Object)CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 3, (SerializationStrategy)lazyArray[3].getValue(), self.devices);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) ? true : self.limit != 2) {
            ApiPremiumSessionDto apiPremiumSessionDto;
            void var2_2;
            void var1_1;
            var1_1.encodeIntElement((SerialDescriptor)var2_2, 4, apiPremiumSessionDto.limit);
        }
    }

    /*
     * WARNING - void declaration
     */
    public /* synthetic */ ApiPremiumSessionDto(int seen0, boolean eligible, boolean activeHere, boolean activeElsewhere, List devices, int limit) {
        void var1_1;
        void var3_3;
        void var2_2;
        if (7 != (7 & seen0)) {
            PluginExceptionsKt.throwMissingFieldException((int)seen0, (int)7, (SerialDescriptor)$serializer.INSTANCE.getDescriptor());
        }
        this.eligible = var2_2;
        this.activeHere = var3_3;
        this.activeElsewhere = activeElsewhere;
        this.devices = (seen0 & 8) == 0 ? CollectionsKt.emptyList() : devices;
        if ((var1_1 & 0x10) == 0) {
            this.limit = 2;
            return;
        }
        this.limit = limit;
    }

    public static final /* synthetic */ Lazy[] access$get$childSerializers$cp() {
        return $childSerializers;
    }

    static {
        Lazy[] lazyArray = new Lazy[5];
        Lazy[] lazyArray2 = lazyArray;
        lazyArray[0] = null;
        lazyArray2[1] = null;
        lazyArray2[2] = null;
        lazyArray2[3] = LazyKt.lazy((LazyThreadSafetyMode)LazyThreadSafetyMode.PUBLICATION, () -> (KSerializer)new ArrayListSerializer((KSerializer)PremiumDevice$.serializer.INSTANCE));
        lazyArray2[4] = null;
        $childSerializers = lazyArray2;
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a8\u0006\u0007"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiPremiumSessionDto$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiPremiumSessionDto;", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        private Companion() {
        }

        public final KSerializer<ApiPremiumSessionDto> serializer() {
            return (KSerializer)$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(byte by) {
            this();
        }
    }
}

