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
package com.darkdeveloper.kawaiianimes.data.remote.dto;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.data.remote.dto.ApiRestoreProgressDto$;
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
@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u0000 >2\u00020\u0001:\u0002=>B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0004\b\f\u0010\rBM\b\u0010\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u00a2\u0006\u0004\b\f\u0010\u0011J\t\u0010)\u001a\u00020\u0003H\u00c6\u0003J\t\u0010*\u001a\u00020\u0003H\u00c6\u0003J\t\u0010+\u001a\u00020\u0006H\u00c6\u0003J\t\u0010,\u001a\u00020\bH\u00c6\u0003J\t\u0010-\u001a\u00020\bH\u00c6\u0003J\t\u0010.\u001a\u00020\u000bH\u00c6\u0003JE\u0010/\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u000bH\u00c6\u0001J\u0014\u00100\u001a\u00020\u000b2\b\u00101\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u00102\u001a\u00020\u0003H\u00d6\u0081\u0004J\n\u00103\u001a\u00020\u0006H\u00d6\u0081\u0004J)\u00104\u001a\u0002052\u0006\u00106\u001a\u00020\u00002\u0006\u00107\u001a\u0002082\u0006\u00109\u001a\u00020:H\u0001b\u0002\b<\u00a2\u0006\u0002\b;R*\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018\u00a2\u0006\u000e\n\u0000\u0012\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R*\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u001b\u00a2\u0006\u000e\n\u0000\u0012\u0004\b\u0019\u0010\u0013\u001a\u0004\b\u001a\u0010\u0015R*\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004r\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u001f\u00a2\u0006\u000e\n\u0000\u0012\u0004\b\u001c\u0010\u0013\u001a\u0004\b\u001d\u0010\u001eR*\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004r\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(#\u00a2\u0006\u000e\n\u0000\u0012\u0004\b \u0010\u0013\u001a\u0004\b!\u0010\"R*\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004r\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(&\u00a2\u0006\u000e\n\u0000\u0012\u0004\b$\u0010\u0013\u001a\u0004\b%\u0010\"R\u0011\u0010\n\u001a\u00020\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b'\u0010(\u00ca\u0001\u0002\b@\u00ca\u0001\f\bA\u0012\b\bB\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006?"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiRestoreProgressDto;", "", "episodeId", "", "animeId", "episodeNumber", "", "positionMs", "", "durationMs", "completed", "", "<init>", "(IILjava/lang/String;JJZ)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IIILjava/lang/String;JJZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getEpisodeId$annotations", "()V", "getEpisodeId", "()I", "Lkotlinx/serialization/SerialName;", "value", "episode_id", "getAnimeId$annotations", "getAnimeId", "anime_id", "getEpisodeNumber$annotations", "getEpisodeNumber", "()Ljava/lang/String;", "episode_number", "getPositionMs$annotations", "getPositionMs", "()J", "position_ms", "getDurationMs$annotations", "getDurationMs", "duration_ms", "getCompleted", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$KawaiiAnimesKMP_composeApp", "Lkotlin/jvm/JvmStatic;", "$serializer", "Companion", "KawaiiAnimesKMP:composeApp", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class ApiRestoreProgressDto {
    public static final Companion Companion = new Companion(0);
    private final int episodeId;
    private final int animeId;
    private final String episodeNumber;
    private final long positionMs;
    private final long durationMs;
    private final boolean completed;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    public ApiRestoreProgressDto(int episodeId, int animeId, String episodeNumber, long positionMs, long durationMs, boolean completed) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)episodeNumber, (String)"episodeNumber");
        this.episodeId = var1_1;
        this.animeId = var2_2;
        this.episodeNumber = var3_3;
        this.positionMs = positionMs;
        this.durationMs = durationMs;
        this.completed = completed;
    }

    private int getEpisodeId() {
        return this.episodeId;
    }

    private static /* synthetic */ void getEpisodeId$annotations() {
    }

    private int getAnimeId() {
        return this.animeId;
    }

    private static /* synthetic */ void getAnimeId$annotations() {
    }

    private String getEpisodeNumber() {
        return this.episodeNumber;
    }

    private static /* synthetic */ void getEpisodeNumber$annotations() {
    }

    private long getPositionMs() {
        return this.positionMs;
    }

    private static /* synthetic */ void getPositionMs$annotations() {
    }

    private long getDurationMs() {
        return this.durationMs;
    }

    private static /* synthetic */ void getDurationMs$annotations() {
    }

    private boolean getCompleted() {
        return this.completed;
    }

    private int component1() {
        return this.episodeId;
    }

    private int component2() {
        return this.animeId;
    }

    private String component3() {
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

    /*
     * WARNING - void declaration
     */
    private static ApiRestoreProgressDto copy(int episodeId, int animeId, String episodeNumber, long positionMs, long durationMs, boolean completed) {
        void var3_3;
        void var2_2;
        void var1_1;
        int n;
        Intrinsics.checkNotNullParameter((Object)episodeNumber, (String)"episodeNumber");
        return new ApiRestoreProgressDto(n, (int)var1_1, (String)var2_2, (long)var3_3, durationMs, completed);
    }

    private static /* synthetic */ ApiRestoreProgressDto copy$default$72dbef2c(ApiRestoreProgressDto apiRestoreProgressDto, int n, int n2, String string2, long l, long l2, boolean bl, int n3) {
        if ((n3 & 1) != 0) {
            n = apiRestoreProgressDto.episodeId;
        }
        if ((n3 & 2) != 0) {
            n2 = apiRestoreProgressDto.animeId;
        }
        if ((n3 & 4) != 0) {
            string2 = apiRestoreProgressDto.episodeNumber;
        }
        if ((n3 & 8) != 0) {
            l = apiRestoreProgressDto.positionMs;
        }
        if ((n3 & 0x10) != 0) {
            l2 = apiRestoreProgressDto.durationMs;
        }
        if ((n3 & 0x20) != 0) {
            bl = apiRestoreProgressDto.completed;
        }
        int n4 = n;
        boolean bl2 = bl;
        long l3 = l2;
        long l4 = l;
        String string3 = string2;
        n = n2;
        int n5 = n4;
        Intrinsics.checkNotNullParameter((Object)string3, (String)"episodeNumber");
        return new ApiRestoreProgressDto(n5, n, string3, l4, l3, bl2);
    }

    public final String toString() {
        return "ApiRestoreProgressDto(episodeId=" + this.episodeId + ", animeId=" + this.animeId + ", episodeNumber=" + this.episodeNumber + ", positionMs=" + this.positionMs + ", durationMs=" + this.durationMs + ", completed=" + this.completed + ")";
    }

    public final int hashCode() {
        int n = Integer.hashCode(this.episodeId);
        n = n * 31 + Integer.hashCode(this.animeId);
        n = n * 31 + this.episodeNumber.hashCode();
        n = n * 31 + Long.hashCode(this.positionMs);
        n = n * 31 + Long.hashCode(this.durationMs);
        n = n * 31 + Boolean.hashCode(this.completed);
        return n;
    }

    public final boolean equals(Object other) {
        ApiRestoreProgressDto apiRestoreProgressDto;
        if (this == other) {
            return true;
        }
        if (!(other instanceof ApiRestoreProgressDto)) {
            return false;
        }
        apiRestoreProgressDto = apiRestoreProgressDto;
        if (this.episodeId != apiRestoreProgressDto.episodeId) {
            return false;
        }
        if (this.animeId != apiRestoreProgressDto.animeId) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.episodeNumber, (Object)apiRestoreProgressDto.episodeNumber)) {
            return false;
        }
        if (this.positionMs != apiRestoreProgressDto.positionMs) {
            return false;
        }
        if (this.durationMs != apiRestoreProgressDto.durationMs) {
            return false;
        }
        return this.completed == apiRestoreProgressDto.completed;
    }

    /*
     * WARNING - void declaration
     */
    @JvmStatic
    public static final /* synthetic */ void write$Self$KawaiiAnimesKMP_composeApp(ApiRestoreProgressDto self, CompositeEncoder output, SerialDescriptor serialDesc) {
        ApiRestoreProgressDto apiRestoreProgressDto;
        void var2_2;
        void var1_1;
        output.encodeIntElement(serialDesc, 0, self.episodeId);
        output.encodeIntElement(serialDesc, 1, self.animeId);
        output.encodeStringElement(serialDesc, 2, self.episodeNumber);
        output.encodeLongElement(serialDesc, 3, self.positionMs);
        output.encodeLongElement(serialDesc, 4, self.durationMs);
        var1_1.encodeBooleanElement((SerialDescriptor)var2_2, 5, apiRestoreProgressDto.completed);
    }

    /*
     * WARNING - void declaration
     */
    public /* synthetic */ ApiRestoreProgressDto(int seen0, int episodeId, int animeId, String episodeNumber, long positionMs, long durationMs, boolean completed) {
        void var3_3;
        void var2_2;
        if (63 != (0x3F & seen0)) {
            void var1_1;
            PluginExceptionsKt.throwMissingFieldException((int)var1_1, (int)63, (SerialDescriptor)$serializer.INSTANCE.getDescriptor());
        }
        this.episodeId = var2_2;
        this.animeId = var3_3;
        this.episodeNumber = episodeNumber;
        this.positionMs = positionMs;
        this.durationMs = durationMs;
        this.completed = completed;
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a8\u0006\u0007"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiRestoreProgressDto$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiRestoreProgressDto;", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        private Companion() {
        }

        public final KSerializer<ApiRestoreProgressDto> serializer() {
            return (KSerializer)$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(byte by) {
            this();
        }
    }
}

