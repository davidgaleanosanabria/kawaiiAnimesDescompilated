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
package com.darkdeveloper.kawaiianimes.data.ads;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.data.ads.ChristmasGiftResponse$;
import com.darkdeveloper.kawaiianimes.data.ads.ChristmasGiftWindow;
import com.darkdeveloper.kawaiianimes.data.ads.ChristmasGiftWindow$;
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
@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u0000 )2\u00020\u0001:\u0002()B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007B-\b\u0010\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\u0004\b\u0006\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u001f\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u00c6\u0001J\u0014\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u001c\u001a\u00020\tH\u00d6\u0081\u0004J\n\u0010\u001d\u001a\u00020\u001eH\u00d6\u0081\u0004J)\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%H\u0001b\u0002\b'\u00a2\u0006\u0002\b&R*\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u00a2\u0006\u000e\n\u0000\u0012\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015\u00ca\u0001\u0002\b+\u00ca\u0001\f\b,\u0012\b\b-\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006*"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/ads/ChristmasGiftResponse;", "", "serverTimeMs", "", "event", "Lcom/darkdeveloper/kawaiianimes/data/ads/ChristmasGiftWindow;", "<init>", "(JLcom/darkdeveloper/kawaiianimes/data/ads/ChristmasGiftWindow;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IJLcom/darkdeveloper/kawaiianimes/data/ads/ChristmasGiftWindow;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getServerTimeMs$annotations", "()V", "getServerTimeMs", "()J", "Lkotlinx/serialization/SerialName;", "value", "server_time_ms", "getEvent", "()Lcom/darkdeveloper/kawaiianimes/data/ads/ChristmasGiftWindow;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$KawaiiAnimesKMP_composeApp", "Lkotlin/jvm/JvmStatic;", "$serializer", "Companion", "KawaiiAnimesKMP:composeApp", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class ChristmasGiftResponse {
    public static final Companion Companion = new Companion(0);
    private final long serverTimeMs;
    private final ChristmasGiftWindow event;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    private ChristmasGiftResponse(long serverTimeMs, ChristmasGiftWindow event) {
        void var3_2;
        void var1_1;
        this.serverTimeMs = var1_1;
        this.event = var3_2;
    }

    private /* synthetic */ ChristmasGiftResponse(long l, ChristmasGiftWindow christmasGiftWindow, int n) {
        if ((n & 2) != 0) {
            christmasGiftWindow = null;
        }
        this(l, christmasGiftWindow);
    }

    public final long getServerTimeMs() {
        return this.serverTimeMs;
    }

    private static /* synthetic */ void getServerTimeMs$annotations() {
    }

    public final ChristmasGiftWindow getEvent() {
        return this.event;
    }

    private long component1() {
        return this.serverTimeMs;
    }

    private ChristmasGiftWindow component2() {
        return this.event;
    }

    /*
     * WARNING - void declaration
     */
    private static ChristmasGiftResponse copy(long serverTimeMs, ChristmasGiftWindow event) {
        void var2_1;
        long l;
        return new ChristmasGiftResponse(l, (ChristmasGiftWindow)var2_1);
    }

    private static /* synthetic */ ChristmasGiftResponse copy$default$208abe74(ChristmasGiftResponse object, long l, ChristmasGiftWindow christmasGiftWindow, int n) {
        if ((n & 1) != 0) {
            l = ((ChristmasGiftResponse)object).serverTimeMs;
        }
        if ((n & 2) != 0) {
            christmasGiftWindow = ((ChristmasGiftResponse)object).event;
        }
        object = christmasGiftWindow;
        long l2 = l;
        return new ChristmasGiftResponse(l2, (ChristmasGiftWindow)object);
    }

    public final String toString() {
        return "ChristmasGiftResponse(serverTimeMs=" + this.serverTimeMs + ", event=" + this.event + ")";
    }

    public final int hashCode() {
        int n = Long.hashCode(this.serverTimeMs);
        n = n * 31 + (this.event == null ? 0 : this.event.hashCode());
        return n;
    }

    public final boolean equals(Object other) {
        ChristmasGiftResponse christmasGiftResponse;
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChristmasGiftResponse)) {
            return false;
        }
        christmasGiftResponse = christmasGiftResponse;
        if (this.serverTimeMs != christmasGiftResponse.serverTimeMs) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.event, (Object)christmasGiftResponse.event);
    }

    /*
     * WARNING - void declaration
     */
    @JvmStatic
    public static final /* synthetic */ void write$Self$KawaiiAnimesKMP_composeApp(ChristmasGiftResponse self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeLongElement(serialDesc, 0, self.serverTimeMs);
        if (output.shouldEncodeElementDefault(serialDesc, 1) ? true : self.event != null) {
            ChristmasGiftResponse christmasGiftResponse;
            void var2_2;
            void var1_1;
            var1_1.encodeNullableSerializableElement((SerialDescriptor)var2_2, 1, (SerializationStrategy)ChristmasGiftWindow$.serializer.INSTANCE, (Object)christmasGiftResponse.event);
        }
    }

    /*
     * WARNING - void declaration
     */
    public /* synthetic */ ChristmasGiftResponse(int seen0, long serverTimeMs, ChristmasGiftWindow event) {
        void var1_1;
        void var2_2;
        if (1 != (1 & seen0)) {
            PluginExceptionsKt.throwMissingFieldException((int)seen0, (int)1, (SerialDescriptor)$serializer.INSTANCE.getDescriptor());
        }
        this.serverTimeMs = var2_2;
        if ((var1_1 & 2) == 0) {
            this.event = null;
            return;
        }
        this.event = event;
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a8\u0006\u0007"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/ads/ChristmasGiftResponse$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/darkdeveloper/kawaiianimes/data/ads/ChristmasGiftResponse;", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        private Companion() {
        }

        public final KSerializer<ChristmasGiftResponse> serializer() {
            return (KSerializer)$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(byte by) {
            this();
        }
    }
}

