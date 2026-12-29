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
package com.darkdeveloper.kawaiianimes.domain.model;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.model.WatchProgress$;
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
@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0007\n\u0002\b\u000f\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u0000 82\u00020\u0001:\u000278BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u00a2\u0006\u0004\b\r\u0010\u000eBU\b\u0010\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u00a2\u0006\u0004\b\r\u0010\u0012J\t\u0010\"\u001a\u00020\u0003H\u00c6\u0003J\t\u0010#\u001a\u00020\u0003H\u00c6\u0003J\t\u0010$\u001a\u00020\u0003H\u00c6\u0003J\t\u0010%\u001a\u00020\u0007H\u00c6\u0003J\t\u0010&\u001a\u00020\u0007H\u00c6\u0003J\t\u0010'\u001a\u00020\nH\u00c6\u0003J\t\u0010(\u001a\u00020\fH\u00c6\u0003JO\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\fH\u00c6\u0001J\u0014\u0010*\u001a\u00020\n2\b\u0010+\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010,\u001a\u00020\u0003H\u00d6\u0081\u0004J\n\u0010-\u001a\u00020\fH\u00d6\u0081\u0004J)\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020\u00002\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u000204H\u0001b\u0002\b6\u00a2\u0006\u0002\b5R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\b\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0011\u0010\t\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u000b\u001a\u00020\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u001e\u001a\u00020\u001f8F\u00a2\u0006\u0006\u001a\u0004\b \u0010!\u00ca\u0001\u0002\b:\u00ca\u0001\f\b;\u0012\b\b<\u0012\u0004\b\u0003\u0010\u0002\u00a8\u00069"}, d2={"Lcom/darkdeveloper/kawaiianimes/domain/model/WatchProgress;", "", "episodeId", "", "animeId", "episodeNumber", "positionMs", "", "durationMs", "completed", "", "updatedAt", "", "<init>", "(IIIJJZLjava/lang/String;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IIIIJJZLjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getEpisodeId", "()I", "getAnimeId", "getEpisodeNumber", "getPositionMs", "()J", "getDurationMs", "getCompleted", "()Z", "getUpdatedAt", "()Ljava/lang/String;", "progressPercent", "", "getProgressPercent", "()F", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$KawaiiAnimesKMP_composeApp", "Lkotlin/jvm/JvmStatic;", "$serializer", "Companion", "KawaiiAnimesKMP:composeApp", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class WatchProgress {
    public static final Companion Companion = new Companion(0);
    private final int episodeId;
    private final int animeId;
    private final int episodeNumber;
    private final long positionMs;
    private final long durationMs;
    private final boolean completed;
    private final String updatedAt;
    @JvmField
    public static final int $stable;

    /*
     * WARNING - void declaration
     */
    public WatchProgress(int episodeId, int animeId, int episodeNumber, long positionMs, long durationMs, boolean completed, String updatedAt) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)updatedAt, (String)"updatedAt");
        this.episodeId = var1_1;
        this.animeId = var2_2;
        this.episodeNumber = var3_3;
        this.positionMs = positionMs;
        this.durationMs = durationMs;
        this.completed = completed;
        this.updatedAt = updatedAt;
    }

    private /* synthetic */ WatchProgress(int n, int n2, int n3, long l, long l2, boolean bl, String string2, int n4) {
        if ((n4 & 0x20) != 0) {
            bl = false;
        }
        this(n, n2, n3, l, l2, bl, string2);
    }

    public final int getEpisodeId() {
        return this.episodeId;
    }

    public final int getAnimeId() {
        return this.animeId;
    }

    public final int getEpisodeNumber() {
        return this.episodeNumber;
    }

    public final long getPositionMs() {
        return this.positionMs;
    }

    public final long getDurationMs() {
        return this.durationMs;
    }

    public final boolean getCompleted() {
        return this.completed;
    }

    public final String getUpdatedAt() {
        return this.updatedAt;
    }

    public final float getProgressPercent() {
        if (this.durationMs > 0L) {
            return (float)this.positionMs / (float)this.durationMs;
        }
        return 0.0f;
    }

    private int component1() {
        return this.episodeId;
    }

    private int component2() {
        return this.animeId;
    }

    private int component3() {
        return this.episodeNumber;
    }

    private long component4() {
        return this.positionMs;
    }

    private long component5() {
        return this.durationMs;
    }

    private boolean component6() {
        return this.completed;
    }

    private String component7() {
        return this.updatedAt;
    }

    /*
     * WARNING - void declaration
     */
    private static WatchProgress copy(int episodeId, int animeId, int episodeNumber, long positionMs, long durationMs, boolean completed, String updatedAt) {
        void var3_3;
        void var2_2;
        void var1_1;
        int n;
        Intrinsics.checkNotNullParameter((Object)updatedAt, (String)"updatedAt");
        return new WatchProgress(n, (int)var1_1, (int)var2_2, (long)var3_3, durationMs, completed, updatedAt);
    }

    public static /* synthetic */ WatchProgress copy$default$39deb297(WatchProgress watchProgress, int n, int n2, int n3, long l, long l2, boolean bl, String string2, int n4) {
        if ((n4 & 1) != 0) {
            n = watchProgress.episodeId;
        }
        if ((n4 & 2) != 0) {
            n2 = watchProgress.animeId;
        }
        if ((n4 & 4) != 0) {
            n3 = watchProgress.episodeNumber;
        }
        if ((n4 & 8) != 0) {
            l = watchProgress.positionMs;
        }
        if ((n4 & 0x10) != 0) {
            l2 = watchProgress.durationMs;
        }
        if ((n4 & 0x20) != 0) {
            bl = watchProgress.completed;
        }
        if ((n4 & 0x40) != 0) {
            string2 = watchProgress.updatedAt;
        }
        int n5 = n;
        int n6 = n2;
        int n7 = n3;
        String string3 = string2;
        n3 = bl ? 1 : 0;
        long l3 = l2;
        long l4 = l;
        n2 = n7;
        n = n6;
        int n8 = n5;
        Intrinsics.checkNotNullParameter((Object)string3, (String)"updatedAt");
        return new WatchProgress(n8, n, n2, l4, l3, n3 != 0, string3);
    }

    public final String toString() {
        return "WatchProgress(episodeId=" + this.episodeId + ", animeId=" + this.animeId + ", episodeNumber=" + this.episodeNumber + ", positionMs=" + this.positionMs + ", durationMs=" + this.durationMs + ", completed=" + this.completed + ", updatedAt=" + this.updatedAt + ")";
    }

    public final int hashCode() {
        int n = Integer.hashCode(this.episodeId);
        n = n * 31 + Integer.hashCode(this.animeId);
        n = n * 31 + Integer.hashCode(this.episodeNumber);
        n = n * 31 + Long.hashCode(this.positionMs);
        n = n * 31 + Long.hashCode(this.durationMs);
        n = n * 31 + Boolean.hashCode(this.completed);
        n = n * 31 + this.updatedAt.hashCode();
        return n;
    }

    public final boolean equals(Object other) {
        WatchProgress watchProgress;
        if (this == other) {
            return true;
        }
        if (!(other instanceof WatchProgress)) {
            return false;
        }
        watchProgress = watchProgress;
        if (this.episodeId != watchProgress.episodeId) {
            return false;
        }
        if (this.animeId != watchProgress.animeId) {
            return false;
        }
        if (this.episodeNumber != watchProgress.episodeNumber) {
            return false;
        }
        if (this.positionMs != watchProgress.positionMs) {
            return false;
        }
        if (this.durationMs != watchProgress.durationMs) {
            return false;
        }
        if (this.completed != watchProgress.completed) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.updatedAt, (Object)watchProgress.updatedAt);
    }

    /*
     * WARNING - void declaration
     */
    @JvmStatic
    public static final /* synthetic */ void write$Self$KawaiiAnimesKMP_composeApp(WatchProgress self, CompositeEncoder output, SerialDescriptor serialDesc) {
        WatchProgress watchProgress;
        void var2_2;
        void var1_1;
        output.encodeIntElement(serialDesc, 0, self.episodeId);
        output.encodeIntElement(serialDesc, 1, self.animeId);
        output.encodeIntElement(serialDesc, 2, self.episodeNumber);
        output.encodeLongElement(serialDesc, 3, self.positionMs);
        output.encodeLongElement(serialDesc, 4, self.durationMs);
        if (output.shouldEncodeElementDefault(serialDesc, 5) ? true : self.completed) {
            output.encodeBooleanElement(serialDesc, 5, self.completed);
        }
        var1_1.encodeStringElement((SerialDescriptor)var2_2, 6, watchProgress.updatedAt);
    }

    /*
     * WARNING - void declaration
     */
    public /* synthetic */ WatchProgress(int seen0, int episodeId, int animeId, int episodeNumber, long positionMs, long durationMs, boolean completed, String updatedAt) {
        void var1_1;
        void var3_3;
        void var2_2;
        if (95 != (0x5F & seen0)) {
            PluginExceptionsKt.throwMissingFieldException((int)seen0, (int)95, (SerialDescriptor)$serializer.INSTANCE.getDescriptor());
        }
        this.episodeId = var2_2;
        this.animeId = var3_3;
        this.episodeNumber = episodeNumber;
        this.positionMs = positionMs;
        this.durationMs = durationMs;
        this.completed = (var1_1 & 0x20) == 0 ? false : completed;
        this.updatedAt = updatedAt;
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a8\u0006\u0007"}, d2={"Lcom/darkdeveloper/kawaiianimes/domain/model/WatchProgress$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/darkdeveloper/kawaiianimes/domain/model/WatchProgress;", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        private Companion() {
        }

        public final KSerializer<WatchProgress> serializer() {
            return (KSerializer)$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(byte by) {
            this();
        }
    }
}

