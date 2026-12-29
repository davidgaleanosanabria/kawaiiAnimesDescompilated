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
import com.darkdeveloper.kawaiianimes.data.remote.dto.CatalogSyncCursorDto$;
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
@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u0000 =2\u00020\u0001:\u0002<=BC\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u00a2\u0006\u0004\b\n\u0010\u000bBQ\b\u0010\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u00a2\u0006\u0004\b\n\u0010\u000fJ\t\u0010'\u001a\u00020\u0003H\u00c6\u0003J\t\u0010(\u001a\u00020\u0005H\u00c6\u0003J\t\u0010)\u001a\u00020\u0003H\u00c6\u0003J\t\u0010*\u001a\u00020\u0005H\u00c6\u0003J\t\u0010+\u001a\u00020\u0003H\u00c6\u0003J\t\u0010,\u001a\u00020\u0005H\u00c6\u0003JE\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0005H\u00c6\u0001J\u0014\u0010.\u001a\u00020/2\b\u00100\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u00101\u001a\u00020\u0003H\u00d6\u0081\u0004J\n\u00102\u001a\u00020\u0005H\u00d6\u0081\u0004J)\u00103\u001a\u0002042\u0006\u00105\u001a\u00020\u00002\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u000209H\u0001b\u0002\b;\u00a2\u0006\u0002\b:R*\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u00a2\u0006\u000e\n\u0000\u0012\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R*\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004r\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u001a\u00a2\u0006\u000e\n\u0000\u0012\u0004\b\u0017\u0010\u0011\u001a\u0004\b\u0018\u0010\u0019R*\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u001d\u00a2\u0006\u000e\n\u0000\u0012\u0004\b\u001b\u0010\u0011\u001a\u0004\b\u001c\u0010\u0013R*\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004r\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b( \u00a2\u0006\u000e\n\u0000\u0012\u0004\b\u001e\u0010\u0011\u001a\u0004\b\u001f\u0010\u0019R*\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(#\u00a2\u0006\u000e\n\u0000\u0012\u0004\b!\u0010\u0011\u001a\u0004\b\"\u0010\u0013R*\u0010\t\u001a\u00020\u00058\u0006X\u0087\u0004r\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(&\u00a2\u0006\u000e\n\u0000\u0012\u0004\b$\u0010\u0011\u001a\u0004\b%\u0010\u0019\u00ca\u0001\u0002\b?\u00ca\u0001\f\b@\u0012\b\bA\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006>"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/CatalogSyncCursorDto;", "", "lastEpisodeId", "", "lastAnimeUpdatedAt", "", "lastAnimeId", "lastPlayerUpdatedAt", "lastPlayerId", "lastEpisodeUpdatedAt", "<init>", "(ILjava/lang/String;ILjava/lang/String;ILjava/lang/String;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IILjava/lang/String;ILjava/lang/String;ILjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getLastEpisodeId$annotations", "()V", "getLastEpisodeId", "()I", "Lkotlinx/serialization/SerialName;", "value", "lei", "getLastAnimeUpdatedAt$annotations", "getLastAnimeUpdatedAt", "()Ljava/lang/String;", "laua", "getLastAnimeId$annotations", "getLastAnimeId", "lai", "getLastPlayerUpdatedAt$annotations", "getLastPlayerUpdatedAt", "lpua", "getLastPlayerId$annotations", "getLastPlayerId", "lpi", "getLastEpisodeUpdatedAt$annotations", "getLastEpisodeUpdatedAt", "leua", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$KawaiiAnimesKMP_composeApp", "Lkotlin/jvm/JvmStatic;", "$serializer", "Companion", "KawaiiAnimesKMP:composeApp", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class CatalogSyncCursorDto {
    public static final Companion Companion = new Companion(0);
    private final int lastEpisodeId;
    private final String lastAnimeUpdatedAt;
    private final int lastAnimeId;
    private final String lastPlayerUpdatedAt;
    private final int lastPlayerId;
    private final String lastEpisodeUpdatedAt;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    private CatalogSyncCursorDto(int lastEpisodeId, String lastAnimeUpdatedAt, int lastAnimeId, String lastPlayerUpdatedAt, int lastPlayerId, String lastEpisodeUpdatedAt) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)lastAnimeUpdatedAt, (String)"lastAnimeUpdatedAt");
        Intrinsics.checkNotNullParameter((Object)lastPlayerUpdatedAt, (String)"lastPlayerUpdatedAt");
        Intrinsics.checkNotNullParameter((Object)lastEpisodeUpdatedAt, (String)"lastEpisodeUpdatedAt");
        this.lastEpisodeId = var1_1;
        this.lastAnimeUpdatedAt = var2_2;
        this.lastAnimeId = var3_3;
        this.lastPlayerUpdatedAt = lastPlayerUpdatedAt;
        this.lastPlayerId = lastPlayerId;
        this.lastEpisodeUpdatedAt = lastEpisodeUpdatedAt;
    }

    private /* synthetic */ CatalogSyncCursorDto(int n, String string2, int n2, String string3, int n3, String string4, int n4) {
        string2 = "1970-01-01";
        string3 = "1970-01-01";
        string4 = "1970-01-01";
        this(0, string2, 0, string3, 0, string4);
    }

    public final int getLastEpisodeId() {
        return this.lastEpisodeId;
    }

    private static /* synthetic */ void getLastEpisodeId$annotations() {
    }

    public final String getLastAnimeUpdatedAt() {
        return this.lastAnimeUpdatedAt;
    }

    private static /* synthetic */ void getLastAnimeUpdatedAt$annotations() {
    }

    public final int getLastAnimeId() {
        return this.lastAnimeId;
    }

    private static /* synthetic */ void getLastAnimeId$annotations() {
    }

    public final String getLastPlayerUpdatedAt() {
        return this.lastPlayerUpdatedAt;
    }

    private static /* synthetic */ void getLastPlayerUpdatedAt$annotations() {
    }

    public final int getLastPlayerId() {
        return this.lastPlayerId;
    }

    private static /* synthetic */ void getLastPlayerId$annotations() {
    }

    public final String getLastEpisodeUpdatedAt() {
        return this.lastEpisodeUpdatedAt;
    }

    private static /* synthetic */ void getLastEpisodeUpdatedAt$annotations() {
    }

    private int component1() {
        return this.lastEpisodeId;
    }

    private String component2() {
        return this.lastAnimeUpdatedAt;
    }

    private int component3() {
        return this.lastAnimeId;
    }

    private String component4() {
        return this.lastPlayerUpdatedAt;
    }

    private int component5() {
        return this.lastPlayerId;
    }

    private String component6() {
        return this.lastEpisodeUpdatedAt;
    }

    /*
     * WARNING - void declaration
     */
    private static CatalogSyncCursorDto copy(int lastEpisodeId, String lastAnimeUpdatedAt, int lastAnimeId, String lastPlayerUpdatedAt, int lastPlayerId, String lastEpisodeUpdatedAt) {
        void var3_3;
        void var2_2;
        void var1_1;
        int n;
        Intrinsics.checkNotNullParameter((Object)lastAnimeUpdatedAt, (String)"lastAnimeUpdatedAt");
        Intrinsics.checkNotNullParameter((Object)lastPlayerUpdatedAt, (String)"lastPlayerUpdatedAt");
        Intrinsics.checkNotNullParameter((Object)lastEpisodeUpdatedAt, (String)"lastEpisodeUpdatedAt");
        return new CatalogSyncCursorDto(n, (String)var1_1, (int)var2_2, (String)var3_3, lastPlayerId, lastEpisodeUpdatedAt);
    }

    private static /* synthetic */ CatalogSyncCursorDto copy$default$41ff724f(CatalogSyncCursorDto catalogSyncCursorDto, int n, String string2, int n2, String string3, int n3, String string4, int n4) {
        if ((n4 & 1) != 0) {
            n = catalogSyncCursorDto.lastEpisodeId;
        }
        if ((n4 & 2) != 0) {
            string2 = catalogSyncCursorDto.lastAnimeUpdatedAt;
        }
        if ((n4 & 4) != 0) {
            n2 = catalogSyncCursorDto.lastAnimeId;
        }
        if ((n4 & 8) != 0) {
            string3 = catalogSyncCursorDto.lastPlayerUpdatedAt;
        }
        if ((n4 & 0x10) != 0) {
            n3 = catalogSyncCursorDto.lastPlayerId;
        }
        if ((n4 & 0x20) != 0) {
            string4 = catalogSyncCursorDto.lastEpisodeUpdatedAt;
        }
        String string5 = string4;
        int n5 = n3;
        String string6 = string3;
        int n6 = n2;
        String string7 = string2;
        int n7 = n;
        Intrinsics.checkNotNullParameter((Object)string7, (String)"lastAnimeUpdatedAt");
        Intrinsics.checkNotNullParameter((Object)string6, (String)"lastPlayerUpdatedAt");
        Intrinsics.checkNotNullParameter((Object)string5, (String)"lastEpisodeUpdatedAt");
        return new CatalogSyncCursorDto(n7, string7, n6, string6, n5, string5);
    }

    public final String toString() {
        return "CatalogSyncCursorDto(lastEpisodeId=" + this.lastEpisodeId + ", lastAnimeUpdatedAt=" + this.lastAnimeUpdatedAt + ", lastAnimeId=" + this.lastAnimeId + ", lastPlayerUpdatedAt=" + this.lastPlayerUpdatedAt + ", lastPlayerId=" + this.lastPlayerId + ", lastEpisodeUpdatedAt=" + this.lastEpisodeUpdatedAt + ")";
    }

    public final int hashCode() {
        int n = Integer.hashCode(this.lastEpisodeId);
        n = n * 31 + this.lastAnimeUpdatedAt.hashCode();
        n = n * 31 + Integer.hashCode(this.lastAnimeId);
        n = n * 31 + this.lastPlayerUpdatedAt.hashCode();
        n = n * 31 + Integer.hashCode(this.lastPlayerId);
        n = n * 31 + this.lastEpisodeUpdatedAt.hashCode();
        return n;
    }

    public final boolean equals(Object other) {
        CatalogSyncCursorDto catalogSyncCursorDto;
        if (this == other) {
            return true;
        }
        if (!(other instanceof CatalogSyncCursorDto)) {
            return false;
        }
        catalogSyncCursorDto = catalogSyncCursorDto;
        if (this.lastEpisodeId != catalogSyncCursorDto.lastEpisodeId) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.lastAnimeUpdatedAt, (Object)catalogSyncCursorDto.lastAnimeUpdatedAt)) {
            return false;
        }
        if (this.lastAnimeId != catalogSyncCursorDto.lastAnimeId) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.lastPlayerUpdatedAt, (Object)catalogSyncCursorDto.lastPlayerUpdatedAt)) {
            return false;
        }
        if (this.lastPlayerId != catalogSyncCursorDto.lastPlayerId) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.lastEpisodeUpdatedAt, (Object)catalogSyncCursorDto.lastEpisodeUpdatedAt);
    }

    /*
     * WARNING - void declaration
     */
    @JvmStatic
    public static final /* synthetic */ void write$Self$KawaiiAnimesKMP_composeApp(CatalogSyncCursorDto self, CompositeEncoder output, SerialDescriptor serialDesc) {
        if (output.shouldEncodeElementDefault(serialDesc, 0) ? true : self.lastEpisodeId != 0) {
            output.encodeIntElement(serialDesc, 0, self.lastEpisodeId);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) ? true : !Intrinsics.areEqual((Object)self.lastAnimeUpdatedAt, (Object)"1970-01-01")) {
            output.encodeStringElement(serialDesc, 1, self.lastAnimeUpdatedAt);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) ? true : self.lastAnimeId != 0) {
            output.encodeIntElement(serialDesc, 2, self.lastAnimeId);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) ? true : !Intrinsics.areEqual((Object)self.lastPlayerUpdatedAt, (Object)"1970-01-01")) {
            output.encodeStringElement(serialDesc, 3, self.lastPlayerUpdatedAt);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) ? true : self.lastPlayerId != 0) {
            output.encodeIntElement(serialDesc, 4, self.lastPlayerId);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) ? true : !Intrinsics.areEqual((Object)self.lastEpisodeUpdatedAt, (Object)"1970-01-01")) {
            CatalogSyncCursorDto catalogSyncCursorDto;
            void var2_2;
            void var1_1;
            var1_1.encodeStringElement((SerialDescriptor)var2_2, 5, catalogSyncCursorDto.lastEpisodeUpdatedAt);
        }
    }

    /*
     * WARNING - void declaration
     */
    public /* synthetic */ CatalogSyncCursorDto(int seen0, int lastEpisodeId, String lastAnimeUpdatedAt, int lastAnimeId, String lastPlayerUpdatedAt, int lastPlayerId, String lastEpisodeUpdatedAt) {
        void var1_1;
        void var3_3;
        void var2_2;
        if ((0 & seen0) != 0) {
            PluginExceptionsKt.throwMissingFieldException((int)seen0, (int)0, (SerialDescriptor)$serializer.INSTANCE.getDescriptor());
        }
        this.lastEpisodeId = (seen0 & 1) == 0 ? 0 : var2_2;
        this.lastAnimeUpdatedAt = (seen0 & 2) == 0 ? "1970-01-01" : var3_3;
        this.lastAnimeId = (seen0 & 4) == 0 ? 0 : lastAnimeId;
        this.lastPlayerUpdatedAt = (seen0 & 8) == 0 ? "1970-01-01" : lastPlayerUpdatedAt;
        this.lastPlayerId = (seen0 & 0x10) == 0 ? 0 : lastPlayerId;
        if ((var1_1 & 0x20) == 0) {
            this.lastEpisodeUpdatedAt = "1970-01-01";
            return;
        }
        this.lastEpisodeUpdatedAt = lastEpisodeUpdatedAt;
    }

    public CatalogSyncCursorDto() {
        this(0, null, 0, null, 0, null, 63);
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a8\u0006\u0007"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/CatalogSyncCursorDto$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/CatalogSyncCursorDto;", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        private Companion() {
        }

        public final KSerializer<CatalogSyncCursorDto> serializer() {
            return (KSerializer)$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(byte by) {
            this();
        }
    }
}

