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
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/ads/ChristmasGiftWindow.class */
@StabilityInferred(parameters = 1)
@Serializable
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u0000 52\u00020\u0001:\u000245B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tB=\b\u0010\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\b\u0010\u000eJ\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J1\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0014\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010)\u001a\u00020\u000bHÖ\u0081\u0004J\n\u0010*\u001a\u00020\u0003HÖ\u0081\u0004J)\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\u00002\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u000201H\u0001b\u0002\b3¢\u0006\u0002\b2R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R*\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004r\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017¢\u0006\u000e\n\u0000\u0012\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R*\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004r\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u001a¢\u0006\u000e\n\u0000\u0012\u0004\b\u0018\u0010\u0012\u001a\u0004\b\u0019\u0010\u0014R*\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004r\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u001d¢\u0006\u000e\n\u0000\u0012\u0004\b\u001b\u0010\u0012\u001a\u0004\b\u001c\u0010\u0014R\u0011\u0010\u001e\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u001f\u0010 Ê\u0001\u0002\b7Ê\u0001\f\b8\u0012\b\b9\u0012\u0004\b\u0003\u0010\u0002¨\u00066"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/ads/ChristmasGiftWindow;", "", "id", "", "reminderAtMs", "", "startsAtMs", "endsAtMs", "<init>", "(Ljava/lang/String;JJJ)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;JJJLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()Ljava/lang/String;", "getReminderAtMs$annotations", "()V", "getReminderAtMs", "()J", "Lkotlinx/serialization/SerialName;", "value", "reminder_at_ms", "getStartsAtMs$annotations", "getStartsAtMs", "starts_at_ms", "getEndsAtMs$annotations", "getEndsAtMs", "ends_at_ms", "durationHours", "getDurationHours", "()I", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$KawaiiAnimesKMP_composeApp", "Lkotlin/jvm/JvmStatic;", "$serializer", "Companion", "KawaiiAnimesKMP:composeApp", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class ChristmasGiftWindow {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    private final String id;
    private final long reminderAtMs;
    private final long startsAtMs;
    private final long endsAtMs;

    @JvmField
    public static final int $stable = 0;

    private static /* synthetic */ void getReminderAtMs$annotations() {
    }

    private static /* synthetic */ void getStartsAtMs$annotations() {
    }

    private static /* synthetic */ void getEndsAtMs$annotations() {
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

    private static ChristmasGiftWindow copy(String id, long reminderAtMs, long startsAtMs, long endsAtMs) {
        Intrinsics.checkNotNullParameter(id, "id");
        return new ChristmasGiftWindow(id, reminderAtMs, startsAtMs, endsAtMs);
    }

    public final String toString() {
        String str = this.id;
        long j = this.reminderAtMs;
        long j2 = this.startsAtMs;
        long j3 = this.endsAtMs;
        return "ChristmasGiftWindow(id=" + str + ", reminderAtMs=" + j + ", startsAtMs=" + str + ", endsAtMs=" + j2 + ")";
    }

    public final int hashCode() {
        return (((((this.id.hashCode() * 31) + Long.hashCode(this.reminderAtMs)) * 31) + Long.hashCode(this.startsAtMs)) * 31) + Long.hashCode(this.endsAtMs);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChristmasGiftWindow)) {
            return false;
        }
        ChristmasGiftWindow christmasGiftWindow = (ChristmasGiftWindow) other;
        return Intrinsics.areEqual(this.id, christmasGiftWindow.id) && this.reminderAtMs == christmasGiftWindow.reminderAtMs && this.startsAtMs == christmasGiftWindow.startsAtMs && this.endsAtMs == christmasGiftWindow.endsAtMs;
    }

    /* JADX INFO: compiled from: ChristmasGiftGate.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/ads/ChristmasGiftWindow$Companion.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/ads/ChristmasGiftWindow$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/darkdeveloper/kawaiianimes/data/ads/ChristmasGiftWindow;", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        public /* synthetic */ Companion(byte b) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<ChristmasGiftWindow> serializer() {
            return ChristmasGiftWindow$$serializer.INSTANCE;
        }
    }

    private ChristmasGiftWindow(String id, long reminderAtMs, long startsAtMs, long endsAtMs) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.id = id;
        this.reminderAtMs = reminderAtMs;
        this.startsAtMs = startsAtMs;
        this.endsAtMs = endsAtMs;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$KawaiiAnimesKMP_composeApp(ChristmasGiftWindow self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeStringElement(serialDesc, 0, self.id);
        output.encodeLongElement(serialDesc, 1, self.reminderAtMs);
        output.encodeLongElement(serialDesc, 2, self.startsAtMs);
        output.encodeLongElement(serialDesc, 3, self.endsAtMs);
    }

    public /* synthetic */ ChristmasGiftWindow(int seen0, String id, long reminderAtMs, long startsAtMs, long endsAtMs) {
        if (15 != (15 & seen0)) {
            PluginExceptionsKt.throwMissingFieldException(seen0, 15, ChristmasGiftWindow$$serializer.INSTANCE.getDescriptor());
        }
        this.id = id;
        this.reminderAtMs = reminderAtMs;
        this.startsAtMs = startsAtMs;
        this.endsAtMs = endsAtMs;
    }

    public final String getId() {
        return this.id;
    }

    public final long getReminderAtMs() {
        return this.reminderAtMs;
    }

    public final long getStartsAtMs() {
        return this.startsAtMs;
    }

    public final long getEndsAtMs() {
        return this.endsAtMs;
    }

    public final int getDurationHours() {
        return (int) ((this.endsAtMs - this.startsAtMs) / 3600000);
    }

    private static /* synthetic */ ChristmasGiftWindow copy$default$2ed406c8(ChristmasGiftWindow christmasGiftWindow, String str, long j, long j2, long j3, int i) {
        if ((i & 1) != 0) {
            str = christmasGiftWindow.id;
        }
        if ((i & 2) != 0) {
            j = christmasGiftWindow.reminderAtMs;
        }
        if ((i & 4) != 0) {
            j2 = christmasGiftWindow.startsAtMs;
        }
        if ((i & 8) != 0) {
            j3 = christmasGiftWindow.endsAtMs;
        }
        String str2 = str;
        Intrinsics.checkNotNullParameter(str2, "id");
        return new ChristmasGiftWindow(str2, j, j2, j3);
    }
}
