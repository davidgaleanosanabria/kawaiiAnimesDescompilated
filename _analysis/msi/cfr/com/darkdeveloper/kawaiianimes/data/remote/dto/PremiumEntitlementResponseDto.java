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
 *  kotlinx.serialization.internal.StringSerializer
 */
package com.darkdeveloper.kawaiianimes.data.remote.dto;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.data.remote.dto.PremiumEntitlementResponseDto$;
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
import kotlinx.serialization.internal.StringSerializer;

@Serializable
@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u0000 #2\u00020\u0001:\u0002\"#B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u00a2\u0006\u0004\b\u0004\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0015\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0007H\u00d6\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0003H\u00d6\u0081\u0004J)\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0001b\u0002\b!\u00a2\u0006\u0002\b R,\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004r\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u00a2\u0006\u000e\n\u0000\u0012\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\u00ca\u0001\u0002\b%\u00ca\u0001\f\b&\u0012\b\b'\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006$"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/PremiumEntitlementResponseDto;", "", "premiumEntitlement", "", "<init>", "(Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getPremiumEntitlement$annotations", "()V", "getPremiumEntitlement", "()Ljava/lang/String;", "Lkotlinx/serialization/SerialName;", "value", "pe", "component1", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$KawaiiAnimesKMP_composeApp", "Lkotlin/jvm/JvmStatic;", "$serializer", "Companion", "KawaiiAnimesKMP:composeApp", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class PremiumEntitlementResponseDto {
    public static final Companion Companion = new Companion(0);
    private final String premiumEntitlement;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    public PremiumEntitlementResponseDto(String premiumEntitlement) {
        void var1_1;
        this.premiumEntitlement = var1_1;
    }

    private /* synthetic */ PremiumEntitlementResponseDto(String string2, int n) {
        this(null);
    }

    public final String getPremiumEntitlement() {
        return this.premiumEntitlement;
    }

    private static /* synthetic */ void getPremiumEntitlement$annotations() {
    }

    private String component1() {
        return this.premiumEntitlement;
    }

    private static PremiumEntitlementResponseDto copy(String premiumEntitlement) {
        String string2;
        return new PremiumEntitlementResponseDto(string2);
    }

    private static /* synthetic */ PremiumEntitlementResponseDto copy$default$80ef6e6(PremiumEntitlementResponseDto object, String string2, int n) {
        if ((n & 1) != 0) {
            string2 = ((PremiumEntitlementResponseDto)object).premiumEntitlement;
        }
        object = string2;
        return new PremiumEntitlementResponseDto((String)object);
    }

    public final String toString() {
        return "PremiumEntitlementResponseDto(premiumEntitlement=" + this.premiumEntitlement + ")";
    }

    public final int hashCode() {
        if (this.premiumEntitlement == null) {
            return 0;
        }
        return this.premiumEntitlement.hashCode();
    }

    public final boolean equals(Object other) {
        PremiumEntitlementResponseDto premiumEntitlementResponseDto;
        if (this == other) {
            return true;
        }
        if (!(other instanceof PremiumEntitlementResponseDto)) {
            return false;
        }
        premiumEntitlementResponseDto = premiumEntitlementResponseDto;
        return Intrinsics.areEqual((Object)this.premiumEntitlement, (Object)premiumEntitlementResponseDto.premiumEntitlement);
    }

    /*
     * WARNING - void declaration
     */
    @JvmStatic
    public static final /* synthetic */ void write$Self$KawaiiAnimesKMP_composeApp(PremiumEntitlementResponseDto self, CompositeEncoder output, SerialDescriptor serialDesc) {
        if (output.shouldEncodeElementDefault(serialDesc, 0) ? true : self.premiumEntitlement != null) {
            PremiumEntitlementResponseDto premiumEntitlementResponseDto;
            void var2_2;
            void var1_1;
            var1_1.encodeNullableSerializableElement((SerialDescriptor)var2_2, 0, (SerializationStrategy)StringSerializer.INSTANCE, (Object)premiumEntitlementResponseDto.premiumEntitlement);
        }
    }

    /*
     * WARNING - void declaration
     */
    public /* synthetic */ PremiumEntitlementResponseDto(int seen0, String premiumEntitlement) {
        void var2_2;
        void var1_1;
        if ((0 & seen0) != 0) {
            PluginExceptionsKt.throwMissingFieldException((int)seen0, (int)0, (SerialDescriptor)$serializer.INSTANCE.getDescriptor());
        }
        if ((var1_1 & 1) == 0) {
            this.premiumEntitlement = null;
            return;
        }
        this.premiumEntitlement = var2_2;
    }

    public PremiumEntitlementResponseDto() {
        this(null, 1);
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a8\u0006\u0007"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/PremiumEntitlementResponseDto$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/PremiumEntitlementResponseDto;", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        private Companion() {
        }

        public final KSerializer<PremiumEntitlementResponseDto> serializer() {
            return (KSerializer)$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(byte by) {
            this();
        }
    }
}

