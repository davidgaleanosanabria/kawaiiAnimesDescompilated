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
import com.darkdeveloper.kawaiianimes.data.remote.dto.ApiLibraryProgressDto$;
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
@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u0000 E2\u00020\u0001:\u0002DEBG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u00a2\u0006\u0004\b\r\u0010\u000eBe\b\u0010\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u00a2\u0006\u0004\b\r\u0010\u0013J\t\u0010.\u001a\u00020\u0003H\u00c6\u0003J\t\u0010/\u001a\u00020\u0003H\u00c6\u0003J\t\u00100\u001a\u00020\u0003H\u00c6\u0003J\t\u00101\u001a\u00020\u0007H\u00c6\u0003J\t\u00102\u001a\u00020\u0007H\u00c6\u0003J\t\u00103\u001a\u00020\nH\u00c6\u0003J\t\u00104\u001a\u00020\u0003H\u00c6\u0003J\t\u00105\u001a\u00020\u0003H\u00c6\u0003JY\u00106\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u0003H\u00c6\u0001J\u0014\u00107\u001a\u00020\n2\b\u00108\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u00109\u001a\u00020\u0010H\u00d6\u0081\u0004J\n\u0010:\u001a\u00020\u0003H\u00d6\u0081\u0004J)\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020\u00002\u0006\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u00020AH\u0001b\u0002\bC\u00a2\u0006\u0002\bBR*\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u001a\u00a2\u0006\u000e\n\u0000\u0012\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R*\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u001d\u00a2\u0006\u000e\n\u0000\u0012\u0004\b\u001b\u0010\u0015\u001a\u0004\b\u001c\u0010\u0017R*\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b( \u00a2\u0006\u000e\n\u0000\u0012\u0004\b\u001e\u0010\u0015\u001a\u0004\b\u001f\u0010\u0017R*\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004r\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b($\u00a2\u0006\u000e\n\u0000\u0012\u0004\b!\u0010\u0015\u001a\u0004\b\"\u0010#R*\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004r\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b('\u00a2\u0006\u000e\n\u0000\u0012\u0004\b%\u0010\u0015\u001a\u0004\b&\u0010#R\u0011\u0010\t\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0011\u0010\u000b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b*\u0010\u0017R*\u0010\f\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(-\u00a2\u0006\u000e\n\u0000\u0012\u0004\b+\u0010\u0015\u001a\u0004\b,\u0010\u0017\u00ca\u0001\u0002\bG\u00ca\u0001\f\bH\u0012\b\bI\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006F"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiLibraryProgressDto;", "", "episodeId", "", "animeId", "episodeNumber", "positionMs", "", "durationMs", "completed", "", "revision", "updatedAt", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJZLjava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;JJZLjava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getEpisodeId$annotations", "()V", "getEpisodeId", "()Ljava/lang/String;", "Lkotlinx/serialization/SerialName;", "value", "episode_id", "getAnimeId$annotations", "getAnimeId", "anime_id", "getEpisodeNumber$annotations", "getEpisodeNumber", "episode_number", "getPositionMs$annotations", "getPositionMs", "()J", "position_ms", "getDurationMs$annotations", "getDurationMs", "duration_ms", "getCompleted", "()Z", "getRevision", "getUpdatedAt$annotations", "getUpdatedAt", "updated_at", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$KawaiiAnimesKMP_composeApp", "Lkotlin/jvm/JvmStatic;", "$serializer", "Companion", "KawaiiAnimesKMP:composeApp", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class ApiLibraryProgressDto {
    public static final Companion Companion = new Companion(0);
    private final String episodeId;
    private final String animeId;
    private final String episodeNumber;
    private final long positionMs;
    private final long durationMs;
    private final boolean completed;
    private final String revision;
    private final String updatedAt;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    private ApiLibraryProgressDto(String episodeId, String animeId, String episodeNumber, long positionMs, long durationMs, boolean completed, String revision, String updatedAt) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)episodeId, (String)"episodeId");
        Intrinsics.checkNotNullParameter((Object)animeId, (String)"animeId");
        Intrinsics.checkNotNullParameter((Object)episodeNumber, (String)"episodeNumber");
        Intrinsics.checkNotNullParameter((Object)revision, (String)"revision");
        Intrinsics.checkNotNullParameter((Object)updatedAt, (String)"updatedAt");
        this.episodeId = var1_1;
        this.animeId = var2_2;
        this.episodeNumber = var3_3;
        this.positionMs = positionMs;
        this.durationMs = durationMs;
        this.completed = completed;
        this.revision = revision;
        this.updatedAt = updatedAt;
    }

    public final String getEpisodeId() {
        return this.episodeId;
    }

    private static /* synthetic */ void getEpisodeId$annotations() {
    }

    public final String getAnimeId() {
        return this.animeId;
    }

    private static /* synthetic */ void getAnimeId$annotations() {
    }

    public final String getEpisodeNumber() {
        return this.episodeNumber;
    }

    private static /* synthetic */ void getEpisodeNumber$annotations() {
    }

    public final long getPositionMs() {
        return this.positionMs;
    }

    private static /* synthetic */ void getPositionMs$annotations() {
    }

    public final long getDurationMs() {
        return this.durationMs;
    }

    private static /* synthetic */ void getDurationMs$annotations() {
    }

    public final boolean getCompleted() {
        return this.completed;
    }

    private String getRevision() {
        return this.revision;
    }

    public final String getUpdatedAt() {
        return this.updatedAt;
    }

    private static /* synthetic */ void getUpdatedAt$annotations() {
    }

    private String component1() {
        return this.episodeId;
    }

    private String component2() {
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

    private String component7() {
        return this.revision;
    }

    private String component8() {
        return this.updatedAt;
    }

    /*
     * WARNING - void declaration
     */
    private static ApiLibraryProgressDto copy(String episodeId, String animeId, String episodeNumber, long positionMs, long durationMs, boolean completed, String revision, String updatedAt) {
        void var3_3;
        void var2_2;
        void var1_1;
        String string2;
        Intrinsics.checkNotNullParameter((Object)episodeId, (String)"episodeId");
        Intrinsics.checkNotNullParameter((Object)animeId, (String)"animeId");
        Intrinsics.checkNotNullParameter((Object)episodeNumber, (String)"episodeNumber");
        Intrinsics.checkNotNullParameter((Object)revision, (String)"revision");
        Intrinsics.checkNotNullParameter((Object)updatedAt, (String)"updatedAt");
        return new ApiLibraryProgressDto(string2, (String)var1_1, (String)var2_2, (long)var3_3, durationMs, completed, revision, updatedAt);
    }

    private static /* synthetic */ ApiLibraryProgressDto copy$default$226b4d4(ApiLibraryProgressDto object, String string2, String string3, String string4, long l, long l2, boolean bl, String string5, String string6, int n) {
        if ((n & 1) != 0) {
            string2 = ((ApiLibraryProgressDto)object).episodeId;
        }
        if ((n & 2) != 0) {
            string3 = ((ApiLibraryProgressDto)object).animeId;
        }
        if ((n & 4) != 0) {
            string4 = ((ApiLibraryProgressDto)object).episodeNumber;
        }
        if ((n & 8) != 0) {
            l = ((ApiLibraryProgressDto)object).positionMs;
        }
        if ((n & 0x10) != 0) {
            l2 = ((ApiLibraryProgressDto)object).durationMs;
        }
        if ((n & 0x20) != 0) {
            bl = ((ApiLibraryProgressDto)object).completed;
        }
        if ((n & 0x40) != 0) {
            string5 = ((ApiLibraryProgressDto)object).revision;
        }
        if ((n & 0x80) != 0) {
            string6 = ((ApiLibraryProgressDto)object).updatedAt;
        }
        String string7 = string2;
        String string8 = string3;
        String string9 = string6;
        String string10 = string5;
        boolean bl2 = bl;
        long l3 = l2;
        long l4 = l;
        string3 = string4;
        string2 = string8;
        object = string7;
        Intrinsics.checkNotNullParameter((Object)string7, (String)"episodeId");
        Intrinsics.checkNotNullParameter((Object)string2, (String)"animeId");
        Intrinsics.checkNotNullParameter((Object)string3, (String)"episodeNumber");
        Intrinsics.checkNotNullParameter((Object)string10, (String)"revision");
        Intrinsics.checkNotNullParameter((Object)string9, (String)"updatedAt");
        return new ApiLibraryProgressDto((String)object, string2, string3, l4, l3, bl2, string10, string9);
    }

    public final String toString() {
        return "ApiLibraryProgressDto(episodeId=" + this.episodeId + ", animeId=" + this.animeId + ", episodeNumber=" + this.episodeNumber + ", positionMs=" + this.positionMs + ", durationMs=" + this.durationMs + ", completed=" + this.completed + ", revision=" + this.revision + ", updatedAt=" + this.updatedAt + ")";
    }

    public final int hashCode() {
        int n = this.episodeId.hashCode();
        n = n * 31 + this.animeId.hashCode();
        n = n * 31 + this.episodeNumber.hashCode();
        n = n * 31 + Long.hashCode(this.positionMs);
        n = n * 31 + Long.hashCode(this.durationMs);
        n = n * 31 + Boolean.hashCode(this.completed);
        n = n * 31 + this.revision.hashCode();
        n = n * 31 + this.updatedAt.hashCode();
        return n;
    }

    public final boolean equals(Object other) {
        ApiLibraryProgressDto apiLibraryProgressDto;
        if (this == other) {
            return true;
        }
        if (!(other instanceof ApiLibraryProgressDto)) {
            return false;
        }
        apiLibraryProgressDto = apiLibraryProgressDto;
        if (!Intrinsics.areEqual((Object)this.episodeId, (Object)apiLibraryProgressDto.episodeId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.animeId, (Object)apiLibraryProgressDto.animeId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.episodeNumber, (Object)apiLibraryProgressDto.episodeNumber)) {
            return false;
        }
        if (this.positionMs != apiLibraryProgressDto.positionMs) {
            return false;
        }
        if (this.durationMs != apiLibraryProgressDto.durationMs) {
            return false;
        }
        if (this.completed != apiLibraryProgressDto.completed) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.revision, (Object)apiLibraryProgressDto.revision)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.updatedAt, (Object)apiLibraryProgressDto.updatedAt);
    }

    /*
     * WARNING - void declaration
     */
    @JvmStatic
    public static final /* synthetic */ void write$Self$KawaiiAnimesKMP_composeApp(ApiLibraryProgressDto self, CompositeEncoder output, SerialDescriptor serialDesc) {
        ApiLibraryProgressDto apiLibraryProgressDto;
        void var2_2;
        void var1_1;
        output.encodeStringElement(serialDesc, 0, self.episodeId);
        output.encodeStringElement(serialDesc, 1, self.animeId);
        output.encodeStringElement(serialDesc, 2, self.episodeNumber);
        output.encodeLongElement(serialDesc, 3, self.positionMs);
        output.encodeLongElement(serialDesc, 4, self.durationMs);
        output.encodeBooleanElement(serialDesc, 5, self.completed);
        output.encodeStringElement(serialDesc, 6, self.revision);
        var1_1.encodeStringElement((SerialDescriptor)var2_2, 7, apiLibraryProgressDto.updatedAt);
    }

    /*
     * WARNING - void declaration
     */
    public /* synthetic */ ApiLibraryProgressDto(int seen0, String episodeId, String animeId, String episodeNumber, long positionMs, long durationMs, boolean completed, String revision, String updatedAt) {
        void var3_3;
        void var2_2;
        if (255 != (0xFF & seen0)) {
            void var1_1;
            PluginExceptionsKt.throwMissingFieldException((int)var1_1, (int)255, (SerialDescriptor)$serializer.INSTANCE.getDescriptor());
        }
        this.episodeId = var2_2;
        this.animeId = var3_3;
        this.episodeNumber = episodeNumber;
        this.positionMs = positionMs;
        this.durationMs = durationMs;
        this.completed = completed;
        this.revision = revision;
        this.updatedAt = updatedAt;
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a8\u0006\u0007"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiLibraryProgressDto$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiLibraryProgressDto;", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        private Companion() {
        }

        public final KSerializer<ApiLibraryProgressDto> serializer() {
            return (KSerializer)$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(byte by) {
            this();
        }
    }
}

