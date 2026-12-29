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

/* JADX INFO: compiled from: PlayerDto.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/remote/dto/PlayerDto.class */
@StabilityInferred(parameters = 1)
@Serializable
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u0000 ;2\u00020\u0001:\u0002:;B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bBQ\b\u0010\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\n\u0010\u000fJ\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003J\t\u0010'\u001a\u00020\u0005HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0005HÆ\u0003JE\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0005HÆ\u0001J\u0014\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010/\u001a\u00020\u0003HÖ\u0081\u0004J\n\u00100\u001a\u00020\u0005HÖ\u0081\u0004J)\u00101\u001a\u0002022\u0006\u00103\u001a\u00020\u00002\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u000207H\u0001b\u0002\b9¢\u0006\u0002\b8R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R*\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004r\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018¢\u0006\u000e\n\u0000\u0012\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R*\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004r\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u001b¢\u0006\u000e\n\u0000\u0012\u0004\b\u0019\u0010\u0013\u001a\u0004\b\u001a\u0010\u0015R*\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u001e¢\u0006\u000e\n\u0000\u0012\u0004\b\u001c\u0010\u0013\u001a\u0004\b\u001d\u0010\u0011R*\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(!¢\u0006\u000e\n\u0000\u0012\u0004\b\u001f\u0010\u0013\u001a\u0004\b \u0010\u0011R*\u0010\t\u001a\u00020\u00058\u0006X\u0087\u0004r\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b($¢\u0006\u000e\n\u0000\u0012\u0004\b\"\u0010\u0013\u001a\u0004\b#\u0010\u0015Ê\u0001\u0002\b=Ê\u0001\f\b>\u0012\b\b?\u0012\u0004\b\u0003\u0010\u0002¨\u0006<"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/PlayerDto;", "", "id", "", "link", "", "language", "serverId", "episodeId", "updatedAt", "<init>", "(ILjava/lang/String;Ljava/lang/String;IILjava/lang/String;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IILjava/lang/String;Ljava/lang/String;IILjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()I", "getLink$annotations", "()V", "getLink", "()Ljava/lang/String;", "Lkotlinx/serialization/SerialName;", "value", "lk", "getLanguage$annotations", "getLanguage", "lg", "getServerId$annotations", "getServerId", "sid", "getEpisodeId$annotations", "getEpisodeId", "eid", "getUpdatedAt$annotations", "getUpdatedAt", "ua", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$KawaiiAnimesKMP_composeApp", "Lkotlin/jvm/JvmStatic;", "$serializer", "Companion", "KawaiiAnimesKMP:composeApp", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class PlayerDto {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    private final int id;
    private final String link;
    private final String language;
    private final int serverId;
    private final int episodeId;
    private final String updatedAt;

    @JvmField
    private static int $stable;

    private static /* synthetic */ void getLink$annotations() {
    }

    private static /* synthetic */ void getLanguage$annotations() {
    }

    private static /* synthetic */ void getServerId$annotations() {
    }

    private static /* synthetic */ void getEpisodeId$annotations() {
    }

    private static /* synthetic */ void getUpdatedAt$annotations() {
    }

    private int component1() {
        return this.id;
    }

    private String component2() {
        return this.link;
    }

    private String component3() {
        return this.language;
    }

    private int component4() {
        return this.serverId;
    }

    private int component5() {
        return this.episodeId;
    }

    private String component6() {
        return this.updatedAt;
    }

    private static PlayerDto copy(int id, String link, String language, int serverId, int episodeId, String updatedAt) {
        Intrinsics.checkNotNullParameter(link, "link");
        Intrinsics.checkNotNullParameter(language, "language");
        Intrinsics.checkNotNullParameter(updatedAt, "updatedAt");
        return new PlayerDto(id, link, language, serverId, episodeId, updatedAt);
    }

    public final String toString() {
        return "PlayerDto(id=" + this.id + ", link=" + this.link + ", language=" + this.language + ", serverId=" + this.serverId + ", episodeId=" + this.episodeId + ", updatedAt=" + this.updatedAt + ")";
    }

    public final int hashCode() {
        return (((((((((Integer.hashCode(this.id) * 31) + this.link.hashCode()) * 31) + this.language.hashCode()) * 31) + Integer.hashCode(this.serverId)) * 31) + Integer.hashCode(this.episodeId)) * 31) + this.updatedAt.hashCode();
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlayerDto)) {
            return false;
        }
        PlayerDto playerDto = (PlayerDto) other;
        return this.id == playerDto.id && Intrinsics.areEqual(this.link, playerDto.link) && Intrinsics.areEqual(this.language, playerDto.language) && this.serverId == playerDto.serverId && this.episodeId == playerDto.episodeId && Intrinsics.areEqual(this.updatedAt, playerDto.updatedAt);
    }

    /* JADX INFO: compiled from: PlayerDto.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/remote/dto/PlayerDto$Companion.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/PlayerDto$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/PlayerDto;", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        public /* synthetic */ Companion(byte b) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<PlayerDto> serializer() {
            return PlayerDto$$serializer.INSTANCE;
        }
    }

    private PlayerDto(int id, String link, String language, int serverId, int episodeId, String updatedAt) {
        Intrinsics.checkNotNullParameter(link, "link");
        Intrinsics.checkNotNullParameter(language, "language");
        Intrinsics.checkNotNullParameter(updatedAt, "updatedAt");
        this.id = id;
        this.link = link;
        this.language = language;
        this.serverId = serverId;
        this.episodeId = episodeId;
        this.updatedAt = updatedAt;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$KawaiiAnimesKMP_composeApp(PlayerDto self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeIntElement(serialDesc, 0, self.id);
        output.encodeStringElement(serialDesc, 1, self.link);
        output.encodeStringElement(serialDesc, 2, self.language);
        output.encodeIntElement(serialDesc, 3, self.serverId);
        output.encodeIntElement(serialDesc, 4, self.episodeId);
        boolean z = output.shouldEncodeElementDefault(serialDesc, 5) || !Intrinsics.areEqual(self.updatedAt, "");
        if (z) {
            output.encodeStringElement(serialDesc, 5, self.updatedAt);
        }
    }

    public /* synthetic */ PlayerDto(int seen0, int id, String link, String language, int serverId, int episodeId, String updatedAt) {
        if (31 != (31 & seen0)) {
            PluginExceptionsKt.throwMissingFieldException(seen0, 31, PlayerDto$$serializer.INSTANCE.getDescriptor());
        }
        this.id = id;
        this.link = link;
        this.language = language;
        this.serverId = serverId;
        this.episodeId = episodeId;
        if ((seen0 & 32) == 0) {
            this.updatedAt = "";
        } else {
            this.updatedAt = updatedAt;
        }
    }

    private /* synthetic */ PlayerDto(int i, String str, String str2, int i2, int i3, String str3, int i4) {
        this(i, str, str2, i2, i3, (i4 & 32) != 0 ? "" : str3);
    }

    public final int getId() {
        return this.id;
    }

    public final String getLink() {
        return this.link;
    }

    public final String getLanguage() {
        return this.language;
    }

    public final int getServerId() {
        return this.serverId;
    }

    public final int getEpisodeId() {
        return this.episodeId;
    }

    public final String getUpdatedAt() {
        return this.updatedAt;
    }

    public static /* synthetic */ PlayerDto copy$default$4fbf53bd(PlayerDto playerDto, int i, String str, String str2, int i2, int i3, String str3, int i4) {
        if ((i4 & 1) != 0) {
            i = playerDto.id;
        }
        if ((i4 & 2) != 0) {
            str = playerDto.link;
        }
        if ((i4 & 4) != 0) {
            str2 = playerDto.language;
        }
        if ((i4 & 8) != 0) {
            i2 = playerDto.serverId;
        }
        if ((i4 & 16) != 0) {
            i3 = playerDto.episodeId;
        }
        if ((i4 & 32) != 0) {
            str3 = playerDto.updatedAt;
        }
        String str4 = str;
        String str5 = str2;
        String str6 = str3;
        Intrinsics.checkNotNullParameter(str4, "link");
        Intrinsics.checkNotNullParameter(str5, "language");
        Intrinsics.checkNotNullParameter(str6, "updatedAt");
        return new PlayerDto(i, str4, str5, i2, i3, str6);
    }
}
