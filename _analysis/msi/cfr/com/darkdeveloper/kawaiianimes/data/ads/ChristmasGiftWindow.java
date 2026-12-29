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
package com.darkdeveloper.kawaiianimes.data.ads;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.data.ads.ChristmasGiftWindow$;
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
@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u0000 52\u00020\u0001:\u000245B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u00a2\u0006\u0004\b\b\u0010\tB=\b\u0010\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u00a2\u0006\u0004\b\b\u0010\u000eJ\t\u0010!\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\"\u001a\u00020\u0005H\u00c6\u0003J\t\u0010#\u001a\u00020\u0005H\u00c6\u0003J\t\u0010$\u001a\u00020\u0005H\u00c6\u0003J1\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005H\u00c6\u0001J\u0014\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010)\u001a\u00020\u000bH\u00d6\u0081\u0004J\n\u0010*\u001a\u00020\u0003H\u00d6\u0081\u0004J)\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\u00002\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u000201H\u0001b\u0002\b3\u00a2\u0006\u0002\b2R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R*\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004r\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u00a2\u0006\u000e\n\u0000\u0012\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R*\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004r\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u001a\u00a2\u0006\u000e\n\u0000\u0012\u0004\b\u0018\u0010\u0012\u001a\u0004\b\u0019\u0010\u0014R*\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004r\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u001d\u00a2\u0006\u000e\n\u0000\u0012\u0004\b\u001b\u0010\u0012\u001a\u0004\b\u001c\u0010\u0014R\u0011\u0010\u001e\u001a\u00020\u000b8F\u00a2\u0006\u0006\u001a\u0004\b\u001f\u0010 \u00ca\u0001\u0002\b7\u00ca\u0001\f\b8\u0012\b\b9\u0012\u0004\b\u0003\u0010\u0002\u00a8\u00066"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/ads/ChristmasGiftWindow;", "", "id", "", "reminderAtMs", "", "startsAtMs", "endsAtMs", "<init>", "(Ljava/lang/String;JJJ)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;JJJLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()Ljava/lang/String;", "getReminderAtMs$annotations", "()V", "getReminderAtMs", "()J", "Lkotlinx/serialization/SerialName;", "value", "reminder_at_ms", "getStartsAtMs$annotations", "getStartsAtMs", "starts_at_ms", "getEndsAtMs$annotations", "getEndsAtMs", "ends_at_ms", "durationHours", "getDurationHours", "()I", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$KawaiiAnimesKMP_composeApp", "Lkotlin/jvm/JvmStatic;", "$serializer", "Companion", "KawaiiAnimesKMP:composeApp", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class ChristmasGiftWindow {
    public static final Companion Companion = new Companion(0);
    private final String id;
    private final long reminderAtMs;
    private final long startsAtMs;
    private final long endsAtMs;
    @JvmField
    public static final int $stable;

    /*
     * WARNING - void declaration
     */
    private ChristmasGiftWindow(String id, long reminderAtMs, long startsAtMs, long endsAtMs) {
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        this.id = var1_1;
        this.reminderAtMs = var2_2;
        this.startsAtMs = startsAtMs;
        this.endsAtMs = endsAtMs;
    }

    public final String getId() {
        return this.id;
    }

    public final long getReminderAtMs() {
        return this.reminderAtMs;
    }

    private static /* synthetic */ void getReminderAtMs$annotations() {
    }

    public final long getStartsAtMs() {
        return this.startsAtMs;
    }

    private static /* synthetic */ void getStartsAtMs$annotations() {
    }

    public final long getEndsAtMs() {
        return this.endsAtMs;
    }

    private static /* synthetic */ void getEndsAtMs$annotations() {
    }

    public final int getDurationHours() {
        return (int)((this.endsAtMs - this.startsAtMs) / 3600000L);
    }

    private String component1() {
        return this.id;
    }

    private long component2() {
        return this.reminderAtMs;
    }

    private long component3() {
        return this.startsAtMs;
    }

    private long component4() {
        return this.endsAtMs;
    }

    /*
     * WARNING - void declaration
     */
    private static ChristmasGiftWindow copy(String id, long reminderAtMs, long startsAtMs, long endsAtMs) {
        void var3_2;
        void var1_1;
        String string2;
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        return new ChristmasGiftWindow(string2, (long)var1_1, (long)var3_2, endsAtMs);
    }

    private static /* synthetic */ ChristmasGiftWindow copy$default$2ed406c8(ChristmasGiftWindow object, String string2, long l, long l2, long l3, int n) {
        if ((n & 1) != 0) {
            string2 = ((ChristmasGiftWindow)object).id;
        }
        if ((n & 2) != 0) {
            l = ((ChristmasGiftWindow)object).reminderAtMs;
        }
        if ((n & 4) != 0) {
            l2 = ((ChristmasGiftWindow)object).startsAtMs;
        }
        if ((n & 8) != 0) {
            l3 = ((ChristmasGiftWindow)object).endsAtMs;
        }
        long l4 = l3;
        long l5 = l2;
        long l6 = l;
        object = string2;
        Intrinsics.checkNotNullParameter((Object)object, (String)"id");
        return new ChristmasGiftWindow((String)object, l6, l5, l4);
    }

    public final String toString() {
        return "ChristmasGiftWindow(id=" + this.id + ", reminderAtMs=" + this.reminderAtMs + ", startsAtMs=" + this.startsAtMs + ", endsAtMs=" + this.endsAtMs + ")";
    }

    public final int hashCode() {
        int n = this.id.hashCode();
        n = n * 31 + Long.hashCode(this.reminderAtMs);
        n = n * 31 + Long.hashCode(this.startsAtMs);
        n = n * 31 + Long.hashCode(this.endsAtMs);
        return n;
    }

    public final boolean equals(Object other) {
        ChristmasGiftWindow christmasGiftWindow;
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChristmasGiftWindow)) {
            return false;
        }
        christmasGiftWindow = christmasGiftWindow;
        if (!Intrinsics.areEqual((Object)this.id, (Object)christmasGiftWindow.id)) {
            return false;
        }
        if (this.reminderAtMs != christmasGiftWindow.reminderAtMs) {
            return false;
        }
        if (this.startsAtMs != christmasGiftWindow.startsAtMs) {
            return false;
        }
        return this.endsAtMs == christmasGiftWindow.endsAtMs;
    }

    /*
     * WARNING - void declaration
     */
    @JvmStatic
    public static final /* synthetic */ void write$Self$KawaiiAnimesKMP_composeApp(ChristmasGiftWindow self, CompositeEncoder output, SerialDescriptor serialDesc) {
        ChristmasGiftWindow christmasGiftWindow;
        void var2_2;
        void var1_1;
        output.encodeStringElement(serialDesc, 0, self.id);
        output.encodeLongElement(serialDesc, 1, self.reminderAtMs);
        output.encodeLongElement(serialDesc, 2, self.startsAtMs);
        var1_1.encodeLongElement((SerialDescriptor)var2_2, 3, christmasGiftWindow.endsAtMs);
    }

    /*
     * WARNING - void declaration
     */
    public /* synthetic */ ChristmasGiftWindow(int seen0, String id, long reminderAtMs, long startsAtMs, long endsAtMs) {
        void var3_3;
        void var2_2;
        if (15 != (0xF & seen0)) {
            void var1_1;
            PluginExceptionsKt.throwMissingFieldException((int)var1_1, (int)15, (SerialDescriptor)$serializer.INSTANCE.getDescriptor());
        }
        this.id = var2_2;
        this.reminderAtMs = var3_3;
        this.startsAtMs = startsAtMs;
        this.endsAtMs = endsAtMs;
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a8\u0006\u0007"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/ads/ChristmasGiftWindow$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/darkdeveloper/kawaiianimes/data/ads/ChristmasGiftWindow;", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        private Companion() {
        }

        public final KSerializer<ChristmasGiftWindow> serializer() {
            return (KSerializer)$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(byte by) {
            this();
        }
    }
}

