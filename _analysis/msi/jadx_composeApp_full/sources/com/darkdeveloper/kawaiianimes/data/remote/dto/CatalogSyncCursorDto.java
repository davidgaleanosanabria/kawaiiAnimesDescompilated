package com.darkdeveloper.kawaiianimes.data.remote.dto;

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

/* JADX INFO: compiled from: SyncDtos.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/remote/dto/CatalogSyncCursorDto.class */
@StabilityInferred(parameters = 1)
@Serializable
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u0000 =2\u00020\u0001:\u0002<=BC\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bBQ\b\u0010\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\n\u0010\u000fJ\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0005HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0005HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0005HÆ\u0003JE\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0005HÆ\u0001J\u0014\u0010.\u001a\u00020/2\b\u00100\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00101\u001a\u00020\u0003HÖ\u0081\u0004J\n\u00102\u001a\u00020\u0005HÖ\u0081\u0004J)\u00103\u001a\u0002042\u0006\u00105\u001a\u00020\u00002\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u000209H\u0001b\u0002\b;¢\u0006\u0002\b:R*\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016¢\u0006\u000e\n\u0000\u0012\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R*\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004r\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u001a¢\u0006\u000e\n\u0000\u0012\u0004\b\u0017\u0010\u0011\u001a\u0004\b\u0018\u0010\u0019R*\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u001d¢\u0006\u000e\n\u0000\u0012\u0004\b\u001b\u0010\u0011\u001a\u0004\b\u001c\u0010\u0013R*\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004r\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b( ¢\u0006\u000e\n\u0000\u0012\u0004\b\u001e\u0010\u0011\u001a\u0004\b\u001f\u0010\u0019R*\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(#¢\u0006\u000e\n\u0000\u0012\u0004\b!\u0010\u0011\u001a\u0004\b\"\u0010\u0013R*\u0010\t\u001a\u00020\u00058\u0006X\u0087\u0004r\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(&¢\u0006\u000e\n\u0000\u0012\u0004\b$\u0010\u0011\u001a\u0004\b%\u0010\u0019Ê\u0001\u0002\b?Ê\u0001\f\b@\u0012\b\bA\u0012\u0004\b\u0003\u0010\u0002¨\u0006>"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/CatalogSyncCursorDto;", "", "lastEpisodeId", "", "lastAnimeUpdatedAt", "", "lastAnimeId", "lastPlayerUpdatedAt", "lastPlayerId", "lastEpisodeUpdatedAt", "<init>", "(ILjava/lang/String;ILjava/lang/String;ILjava/lang/String;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IILjava/lang/String;ILjava/lang/String;ILjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getLastEpisodeId$annotations", "()V", "getLastEpisodeId", "()I", "Lkotlinx/serialization/SerialName;", "value", "lei", "getLastAnimeUpdatedAt$annotations", "getLastAnimeUpdatedAt", "()Ljava/lang/String;", "laua", "getLastAnimeId$annotations", "getLastAnimeId", "lai", "getLastPlayerUpdatedAt$annotations", "getLastPlayerUpdatedAt", "lpua", "getLastPlayerId$annotations", "getLastPlayerId", "lpi", "getLastEpisodeUpdatedAt$annotations", "getLastEpisodeUpdatedAt", "leua", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$KawaiiAnimesKMP_composeApp", "Lkotlin/jvm/JvmStatic;", "$serializer", "Companion", "KawaiiAnimesKMP:composeApp", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class CatalogSyncCursorDto {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    private final int lastEpisodeId;
    private final String lastAnimeUpdatedAt;
    private final int lastAnimeId;
    private final String lastPlayerUpdatedAt;
    private final int lastPlayerId;
    private final String lastEpisodeUpdatedAt;

    @JvmField
    private static int $stable;

    private static /* synthetic */ void getLastEpisodeId$annotations() {
    }

    private static /* synthetic */ void getLastAnimeUpdatedAt$annotations() {
    }

    private static /* synthetic */ void getLastAnimeId$annotations() {
    }

    private static /* synthetic */ void getLastPlayerUpdatedAt$annotations() {
    }

    private static /* synthetic */ void getLastPlayerId$annotations() {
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

    private static CatalogSyncCursorDto copy(int lastEpisodeId, String lastAnimeUpdatedAt, int lastAnimeId, String lastPlayerUpdatedAt, int lastPlayerId, String lastEpisodeUpdatedAt) {
        Intrinsics.checkNotNullParameter(lastAnimeUpdatedAt, "lastAnimeUpdatedAt");
        Intrinsics.checkNotNullParameter(lastPlayerUpdatedAt, "lastPlayerUpdatedAt");
        Intrinsics.checkNotNullParameter(lastEpisodeUpdatedAt, "lastEpisodeUpdatedAt");
        return new CatalogSyncCursorDto(lastEpisodeId, lastAnimeUpdatedAt, lastAnimeId, lastPlayerUpdatedAt, lastPlayerId, lastEpisodeUpdatedAt);
    }

    public final String toString() {
        return "CatalogSyncCursorDto(lastEpisodeId=" + this.lastEpisodeId + ", lastAnimeUpdatedAt=" + this.lastAnimeUpdatedAt + ", lastAnimeId=" + this.lastAnimeId + ", lastPlayerUpdatedAt=" + this.lastPlayerUpdatedAt + ", lastPlayerId=" + this.lastPlayerId + ", lastEpisodeUpdatedAt=" + this.lastEpisodeUpdatedAt + ")";
    }

    public final int hashCode() {
        return (((((((((Integer.hashCode(this.lastEpisodeId) * 31) + this.lastAnimeUpdatedAt.hashCode()) * 31) + Integer.hashCode(this.lastAnimeId)) * 31) + this.lastPlayerUpdatedAt.hashCode()) * 31) + Integer.hashCode(this.lastPlayerId)) * 31) + this.lastEpisodeUpdatedAt.hashCode();
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CatalogSyncCursorDto)) {
            return false;
        }
        CatalogSyncCursorDto catalogSyncCursorDto = (CatalogSyncCursorDto) other;
        return this.lastEpisodeId == catalogSyncCursorDto.lastEpisodeId && Intrinsics.areEqual(this.lastAnimeUpdatedAt, catalogSyncCursorDto.lastAnimeUpdatedAt) && this.lastAnimeId == catalogSyncCursorDto.lastAnimeId && Intrinsics.areEqual(this.lastPlayerUpdatedAt, catalogSyncCursorDto.lastPlayerUpdatedAt) && this.lastPlayerId == catalogSyncCursorDto.lastPlayerId && Intrinsics.areEqual(this.lastEpisodeUpdatedAt, catalogSyncCursorDto.lastEpisodeUpdatedAt);
    }

    public CatalogSyncCursorDto() {
        this(0, (String) null, 0, (String) null, 0, (String) null, 63);
    }

    /* JADX INFO: compiled from: SyncDtos.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/remote/dto/CatalogSyncCursorDto$Companion.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/CatalogSyncCursorDto$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/CatalogSyncCursorDto;", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        public /* synthetic */ Companion(byte b) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<CatalogSyncCursorDto> serializer() {
            return CatalogSyncCursorDto$$serializer.INSTANCE;
        }
    }

    private CatalogSyncCursorDto(int lastEpisodeId, String lastAnimeUpdatedAt, int lastAnimeId, String lastPlayerUpdatedAt, int lastPlayerId, String lastEpisodeUpdatedAt) {
        Intrinsics.checkNotNullParameter(lastAnimeUpdatedAt, "lastAnimeUpdatedAt");
        Intrinsics.checkNotNullParameter(lastPlayerUpdatedAt, "lastPlayerUpdatedAt");
        Intrinsics.checkNotNullParameter(lastEpisodeUpdatedAt, "lastEpisodeUpdatedAt");
        this.lastEpisodeId = lastEpisodeId;
        this.lastAnimeUpdatedAt = lastAnimeUpdatedAt;
        this.lastAnimeId = lastAnimeId;
        this.lastPlayerUpdatedAt = lastPlayerUpdatedAt;
        this.lastPlayerId = lastPlayerId;
        this.lastEpisodeUpdatedAt = lastEpisodeUpdatedAt;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$KawaiiAnimesKMP_composeApp(CatalogSyncCursorDto self, CompositeEncoder output, SerialDescriptor serialDesc) {
        boolean z = output.shouldEncodeElementDefault(serialDesc, 0) || self.lastEpisodeId != 0;
        if (z) {
            output.encodeIntElement(serialDesc, 0, self.lastEpisodeId);
        }
        boolean z2 = output.shouldEncodeElementDefault(serialDesc, 1) || !Intrinsics.areEqual(self.lastAnimeUpdatedAt, "1970-01-01");
        if (z2) {
            output.encodeStringElement(serialDesc, 1, self.lastAnimeUpdatedAt);
        }
        boolean z3 = output.shouldEncodeElementDefault(serialDesc, 2) || self.lastAnimeId != 0;
        if (z3) {
            output.encodeIntElement(serialDesc, 2, self.lastAnimeId);
        }
        boolean z4 = output.shouldEncodeElementDefault(serialDesc, 3) || !Intrinsics.areEqual(self.lastPlayerUpdatedAt, "1970-01-01");
        if (z4) {
            output.encodeStringElement(serialDesc, 3, self.lastPlayerUpdatedAt);
        }
        boolean z5 = output.shouldEncodeElementDefault(serialDesc, 4) || self.lastPlayerId != 0;
        if (z5) {
            output.encodeIntElement(serialDesc, 4, self.lastPlayerId);
        }
        boolean z6 = output.shouldEncodeElementDefault(serialDesc, 5) || !Intrinsics.areEqual(self.lastEpisodeUpdatedAt, "1970-01-01");
        if (z6) {
            output.encodeStringElement(serialDesc, 5, self.lastEpisodeUpdatedAt);
        }
    }

    public /* synthetic */ CatalogSyncCursorDto(int seen0, int lastEpisodeId, String lastAnimeUpdatedAt, int lastAnimeId, String lastPlayerUpdatedAt, int lastPlayerId, String lastEpisodeUpdatedAt) {
        if ((0 & seen0) != 0) {
            PluginExceptionsKt.throwMissingFieldException(seen0, 0, CatalogSyncCursorDto$$serializer.INSTANCE.getDescriptor());
        }
        if ((seen0 & 1) == 0) {
            this.lastEpisodeId = 0;
        } else {
            this.lastEpisodeId = lastEpisodeId;
        }
        if ((seen0 & 2) == 0) {
            this.lastAnimeUpdatedAt = "1970-01-01";
        } else {
            this.lastAnimeUpdatedAt = lastAnimeUpdatedAt;
        }
        if ((seen0 & 4) == 0) {
            this.lastAnimeId = 0;
        } else {
            this.lastAnimeId = lastAnimeId;
        }
        if ((seen0 & 8) == 0) {
            this.lastPlayerUpdatedAt = "1970-01-01";
        } else {
            this.lastPlayerUpdatedAt = lastPlayerUpdatedAt;
        }
        if ((seen0 & 16) == 0) {
            this.lastPlayerId = 0;
        } else {
            this.lastPlayerId = lastPlayerId;
        }
        if ((seen0 & 32) == 0) {
            this.lastEpisodeUpdatedAt = "1970-01-01";
        } else {
            this.lastEpisodeUpdatedAt = lastEpisodeUpdatedAt;
        }
    }

    public final int getLastEpisodeId() {
        return this.lastEpisodeId;
    }

    private /* synthetic */ CatalogSyncCursorDto(int i, String str, int i2, String str2, int i3, String str3, int i4) {
        this(0, "1970-01-01", 0, "1970-01-01", 0, "1970-01-01");
    }

    public final String getLastAnimeUpdatedAt() {
        return this.lastAnimeUpdatedAt;
    }

    public final int getLastAnimeId() {
        return this.lastAnimeId;
    }

    public final String getLastPlayerUpdatedAt() {
        return this.lastPlayerUpdatedAt;
    }

    public final int getLastPlayerId() {
        return this.lastPlayerId;
    }

    public final String getLastEpisodeUpdatedAt() {
        return this.lastEpisodeUpdatedAt;
    }

    private static /* synthetic */ CatalogSyncCursorDto copy$default$41ff724f(CatalogSyncCursorDto catalogSyncCursorDto, int i, String str, int i2, String str2, int i3, String str3, int i4) {
        if ((i4 & 1) != 0) {
            i = catalogSyncCursorDto.lastEpisodeId;
        }
        if ((i4 & 2) != 0) {
            str = catalogSyncCursorDto.lastAnimeUpdatedAt;
        }
        if ((i4 & 4) != 0) {
            i2 = catalogSyncCursorDto.lastAnimeId;
        }
        if ((i4 & 8) != 0) {
            str2 = catalogSyncCursorDto.lastPlayerUpdatedAt;
        }
        if ((i4 & 16) != 0) {
            i3 = catalogSyncCursorDto.lastPlayerId;
        }
        if ((i4 & 32) != 0) {
            str3 = catalogSyncCursorDto.lastEpisodeUpdatedAt;
        }
        String str4 = str;
        String str5 = str2;
        String str6 = str3;
        Intrinsics.checkNotNullParameter(str4, "lastAnimeUpdatedAt");
        Intrinsics.checkNotNullParameter(str5, "lastPlayerUpdatedAt");
        Intrinsics.checkNotNullParameter(str6, "lastEpisodeUpdatedAt");
        return new CatalogSyncCursorDto(i, str4, i2, str5, i3, str6);
    }
}
