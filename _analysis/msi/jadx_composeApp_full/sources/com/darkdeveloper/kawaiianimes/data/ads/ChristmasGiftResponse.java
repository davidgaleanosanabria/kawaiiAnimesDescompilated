package com.darkdeveloper.kawaiianimes.data.ads;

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

/* JADX INFO: compiled from: ChristmasGiftGate.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/ads/ChristmasGiftResponse.class */
@StabilityInferred(parameters = 1)
@Serializable
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u0000 )2\u00020\u0001:\u0002()B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007B-\b\u0010\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0006\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u001eHÖ\u0081\u0004J)\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%H\u0001b\u0002\b'¢\u0006\u0002\b&R*\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013¢\u0006\u000e\n\u0000\u0012\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015Ê\u0001\u0002\b+Ê\u0001\f\b,\u0012\b\b-\u0012\u0004\b\u0003\u0010\u0002¨\u0006*"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/ads/ChristmasGiftResponse;", "", "serverTimeMs", "", "event", "Lcom/darkdeveloper/kawaiianimes/data/ads/ChristmasGiftWindow;", "<init>", "(JLcom/darkdeveloper/kawaiianimes/data/ads/ChristmasGiftWindow;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IJLcom/darkdeveloper/kawaiianimes/data/ads/ChristmasGiftWindow;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getServerTimeMs$annotations", "()V", "getServerTimeMs", "()J", "Lkotlinx/serialization/SerialName;", "value", "server_time_ms", "getEvent", "()Lcom/darkdeveloper/kawaiianimes/data/ads/ChristmasGiftWindow;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$KawaiiAnimesKMP_composeApp", "Lkotlin/jvm/JvmStatic;", "$serializer", "Companion", "KawaiiAnimesKMP:composeApp", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class ChristmasGiftResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    private final long serverTimeMs;
    private final ChristmasGiftWindow event;

    @JvmField
    private static int $stable;

    private static /* synthetic */ void getServerTimeMs$annotations() {
    }

    private long component1() {
        return this.serverTimeMs;
    }

    private ChristmasGiftWindow component2() {
        return this.event;
    }

    private static ChristmasGiftResponse copy(long serverTimeMs, ChristmasGiftWindow event) {
        return new ChristmasGiftResponse(serverTimeMs, event);
    }

    public final String toString() {
        long j = this.serverTimeMs;
        ChristmasGiftWindow christmasGiftWindow = this.event;
        return "ChristmasGiftResponse(serverTimeMs=" + j + ", event=" + j + ")";
    }

    public final int hashCode() {
        return (Long.hashCode(this.serverTimeMs) * 31) + (this.event == null ? 0 : this.event.hashCode());
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChristmasGiftResponse)) {
            return false;
        }
        ChristmasGiftResponse christmasGiftResponse = (ChristmasGiftResponse) other;
        return this.serverTimeMs == christmasGiftResponse.serverTimeMs && Intrinsics.areEqual(this.event, christmasGiftResponse.event);
    }

    /* JADX INFO: compiled from: ChristmasGiftGate.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/ads/ChristmasGiftResponse$Companion.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/ads/ChristmasGiftResponse$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/darkdeveloper/kawaiianimes/data/ads/ChristmasGiftResponse;", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        public /* synthetic */ Companion(byte b) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<ChristmasGiftResponse> serializer() {
            return ChristmasGiftResponse$$serializer.INSTANCE;
        }
    }

    private ChristmasGiftResponse(long serverTimeMs, ChristmasGiftWindow event) {
        this.serverTimeMs = serverTimeMs;
        this.event = event;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$KawaiiAnimesKMP_composeApp(ChristmasGiftResponse self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeLongElement(serialDesc, 0, self.serverTimeMs);
        boolean z = output.shouldEncodeElementDefault(serialDesc, 1) || self.event != null;
        if (z) {
            output.encodeNullableSerializableElement(serialDesc, 1, ChristmasGiftWindow$$serializer.INSTANCE, self.event);
        }
    }

    public /* synthetic */ ChristmasGiftResponse(int seen0, long serverTimeMs, ChristmasGiftWindow event) {
        if (1 != (1 & seen0)) {
            PluginExceptionsKt.throwMissingFieldException(seen0, 1, ChristmasGiftResponse$$serializer.INSTANCE.getDescriptor());
        }
        this.serverTimeMs = serverTimeMs;
        if ((seen0 & 2) == 0) {
            this.event = null;
        } else {
            this.event = event;
        }
    }

    private /* synthetic */ ChristmasGiftResponse(long j, ChristmasGiftWindow christmasGiftWindow, int i) {
        this(j, (i & 2) != 0 ? null : christmasGiftWindow);
    }

    public final long getServerTimeMs() {
        return this.serverTimeMs;
    }

    public final ChristmasGiftWindow getEvent() {
        return this.event;
    }

    private static /* synthetic */ ChristmasGiftResponse copy$default$208abe74(ChristmasGiftResponse christmasGiftResponse, long j, ChristmasGiftWindow christmasGiftWindow, int i) {
        if ((i & 1) != 0) {
            j = christmasGiftResponse.serverTimeMs;
        }
        if ((i & 2) != 0) {
            christmasGiftWindow = christmasGiftResponse.event;
        }
        return new ChristmasGiftResponse(j, christmasGiftWindow);
    }
}
