/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  kotlin.jvm.JvmField
 */
package com.darkdeveloper.kawaiianimes.ui.player.platform;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmField;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001:\u0001\nB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0003R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00ca\u0001\f\b\f\u0012\b\b\r\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u000b"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/platform/PlaybackRebufferDeadline;", "", "startedNs", "", "<init>", "(J)V", "expired", "Lcom/darkdeveloper/kawaiianimes/ui/player/platform/PlaybackRebufferDeadline$Expiry;", "nowNs", "lastProgressNs", "Expiry", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class PlaybackRebufferDeadline {
    private final long startedNs;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    private PlaybackRebufferDeadline(long startedNs) {
        void var1_1;
        this.startedNs = var1_1;
    }

    /*
     * WARNING - void declaration
     */
    private Expiry expired(long nowNs, long lastProgressNs) {
        void var3_2;
        void var1_1;
        if (nowNs - this.startedNs >= 90000000000L) {
            return Expiry.MAXIMUM;
        }
        if (var1_1 - Math.max(this.startedNs, (long)var3_2) >= 30000000000L) {
            return Expiry.IDLE;
        }
        return null;
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005\u00a8\u0006\u0006"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/platform/PlaybackRebufferDeadline$Expiry;", "", "<init>", "(Ljava/lang/String;I)V", "IDLE", "MAXIMUM", "KawaiiAnimesKMP:composeApp"})
    public static final class Expiry
    extends Enum<Expiry> {
        public static final /* enum */ Expiry IDLE = new Expiry();
        public static final /* enum */ Expiry MAXIMUM = new Expiry();
        private static final /* synthetic */ Expiry[] $VALUES;
        private static final /* synthetic */ EnumEntries $ENTRIES;

        /*
         * WARNING - void declaration
         */
        private Expiry() {
            void var2_2;
            void var1_1;
        }

        public static Expiry[] values() {
            return (Expiry[])$VALUES.clone();
        }

        public static Expiry valueOf(String value) {
            String string2;
            return Enum.valueOf(Expiry.class, string2);
        }

        private static EnumEntries<Expiry> getEntries() {
            return $ENTRIES;
        }

        private static final /* synthetic */ Expiry[] $values() {
            Expiry[] expiryArray = new Expiry[2];
            Expiry[] expiryArray2 = expiryArray;
            expiryArray[0] = IDLE;
            expiryArray2[1] = MAXIMUM;
            return expiryArray2;
        }

        static {
            Expiry[] expiryArray = new Expiry[2];
            Expiry[] expiryArray2 = expiryArray;
            expiryArray[0] = IDLE;
            expiryArray2[1] = MAXIMUM;
            $VALUES = expiryArray2;
            $ENTRIES = EnumEntriesKt.enumEntries((Enum[])expiryArray2);
        }
    }
}

