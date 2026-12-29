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
import com.darkdeveloper.kawaiianimes.data.remote.dto.PlayerDto$;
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
@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u0000 ;2\u00020\u0001:\u0002:;B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u00a2\u0006\u0004\b\n\u0010\u000bBQ\b\u0010\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u00a2\u0006\u0004\b\n\u0010\u000fJ\t\u0010%\u001a\u00020\u0003H\u00c6\u0003J\t\u0010&\u001a\u00020\u0005H\u00c6\u0003J\t\u0010'\u001a\u00020\u0005H\u00c6\u0003J\t\u0010(\u001a\u00020\u0003H\u00c6\u0003J\t\u0010)\u001a\u00020\u0003H\u00c6\u0003J\t\u0010*\u001a\u00020\u0005H\u00c6\u0003JE\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0005H\u00c6\u0001J\u0014\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010/\u001a\u00020\u0003H\u00d6\u0081\u0004J\n\u00100\u001a\u00020\u0005H\u00d6\u0081\u0004J)\u00101\u001a\u0002022\u0006\u00103\u001a\u00020\u00002\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u000207H\u0001b\u0002\b9\u00a2\u0006\u0002\b8R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R*\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004r\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018\u00a2\u0006\u000e\n\u0000\u0012\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R*\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004r\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u001b\u00a2\u0006\u000e\n\u0000\u0012\u0004\b\u0019\u0010\u0013\u001a\u0004\b\u001a\u0010\u0015R*\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u001e\u00a2\u0006\u000e\n\u0000\u0012\u0004\b\u001c\u0010\u0013\u001a\u0004\b\u001d\u0010\u0011R*\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(!\u00a2\u0006\u000e\n\u0000\u0012\u0004\b\u001f\u0010\u0013\u001a\u0004\b \u0010\u0011R*\u0010\t\u001a\u00020\u00058\u0006X\u0087\u0004r\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b($\u00a2\u0006\u000e\n\u0000\u0012\u0004\b\"\u0010\u0013\u001a\u0004\b#\u0010\u0015\u00ca\u0001\u0002\b=\u00ca\u0001\f\b>\u0012\b\b?\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006<"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/PlayerDto;", "", "id", "", "link", "", "language", "serverId", "episodeId", "updatedAt", "<init>", "(ILjava/lang/String;Ljava/lang/String;IILjava/lang/String;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IILjava/lang/String;Ljava/lang/String;IILjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()I", "getLink$annotations", "()V", "getLink", "()Ljava/lang/String;", "Lkotlinx/serialization/SerialName;", "value", "lk", "getLanguage$annotations", "getLanguage", "lg", "getServerId$annotations", "getServerId", "sid", "getEpisodeId$annotations", "getEpisodeId", "eid", "getUpdatedAt$annotations", "getUpdatedAt", "ua", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$KawaiiAnimesKMP_composeApp", "Lkotlin/jvm/JvmStatic;", "$serializer", "Companion", "KawaiiAnimesKMP:composeApp", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class PlayerDto {
    public static final Companion Companion = new Companion(0);
    private final int id;
    private final String link;
    private final String language;
    private final int serverId;
    private final int episodeId;
    private final String updatedAt;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    private PlayerDto(int id, String link, String language, int serverId, int episodeId, String updatedAt) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)link, (String)"link");
        Intrinsics.checkNotNullParameter((Object)language, (String)"language");
        Intrinsics.checkNotNullParameter((Object)updatedAt, (String)"updatedAt");
        this.id = var1_1;
        this.link = var2_2;
        this.language = var3_3;
        this.serverId = serverId;
        this.episodeId = episodeId;
        this.updatedAt = updatedAt;
    }

    private /* synthetic */ PlayerDto(int n, String string2, String string3, int n2, int n3, String string4, int n4) {
        if ((n4 & 0x20) != 0) {
            string4 = "";
        }
        this(n, string2, string3, n2, n3, string4);
    }

    public final int getId() {
        return this.id;
    }

    public final String getLink() {
        return this.link;
    }

    private static /* synthetic */ void getLink$annotations() {
    }

    public final String getLanguage() {
        return this.language;
    }

    private static /* synthetic */ void getLanguage$annotations() {
    }

    public final int getServerId() {
        return this.serverId;
    }

    private static /* synthetic */ void getServerId$annotations() {
    }

    public final int getEpisodeId() {
        return this.episodeId;
    }

    private static /* synthetic */ void getEpisodeId$annotations() {
    }

    public final String getUpdatedAt() {
        return this.updatedAt;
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

    /*
     * WARNING - void declaration
     */
    private static PlayerDto copy(int id, String link, String language, int serverId, int episodeId, String updatedAt) {
        void var3_3;
        void var2_2;
        void var1_1;
        int n;
        Intrinsics.checkNotNullParameter((Object)link, (String)"link");
        Intrinsics.checkNotNullParameter((Object)language, (String)"language");
        Intrinsics.checkNotNullParameter((Object)updatedAt, (String)"updatedAt");
        return new PlayerDto(n, (String)var1_1, (String)var2_2, (int)var3_3, episodeId, updatedAt);
    }

    public static /* synthetic */ PlayerDto copy$default$4fbf53bd(PlayerDto playerDto, int n, String string2, String string3, int n2, int n3, String string4, int n4) {
        if ((n4 & 1) != 0) {
            n = playerDto.id;
        }
        if ((n4 & 2) != 0) {
            string2 = playerDto.link;
        }
        if ((n4 & 4) != 0) {
            string3 = playerDto.language;
        }
        if ((n4 & 8) != 0) {
            n2 = playerDto.serverId;
        }
        if ((n4 & 0x10) != 0) {
            n3 = playerDto.episodeId;
        }
        if ((n4 & 0x20) != 0) {
            string4 = playerDto.updatedAt;
        }
        String string5 = string2;
        int n5 = n2;
        String string6 = string4;
        n2 = n3;
        int n6 = n5;
        string2 = string3;
        String string7 = string5;
        int n7 = n;
        Intrinsics.checkNotNullParameter((Object)string7, (String)"link");
        Intrinsics.checkNotNullParameter((Object)string2, (String)"language");
        Intrinsics.checkNotNullParameter((Object)string6, (String)"updatedAt");
        return new PlayerDto(n7, string7, string2, n6, n2, string6);
    }

    public final String toString() {
        return "PlayerDto(id=" + this.id + ", link=" + this.link + ", language=" + this.language + ", serverId=" + this.serverId + ", episodeId=" + this.episodeId + ", updatedAt=" + this.updatedAt + ")";
    }

    public final int hashCode() {
        int n = Integer.hashCode(this.id);
        n = n * 31 + this.link.hashCode();
        n = n * 31 + this.language.hashCode();
        n = n * 31 + Integer.hashCode(this.serverId);
        n = n * 31 + Integer.hashCode(this.episodeId);
        n = n * 31 + this.updatedAt.hashCode();
        return n;
    }

    public final boolean equals(Object other) {
        PlayerDto playerDto;
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlayerDto)) {
            return false;
        }
        playerDto = playerDto;
        if (this.id != playerDto.id) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.link, (Object)playerDto.link)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.language, (Object)playerDto.language)) {
            return false;
        }
        if (this.serverId != playerDto.serverId) {
            return false;
        }
        if (this.episodeId != playerDto.episodeId) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.updatedAt, (Object)playerDto.updatedAt);
    }

    /*
     * WARNING - void declaration
     */
    @JvmStatic
    public static final /* synthetic */ void write$Self$KawaiiAnimesKMP_composeApp(PlayerDto self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeIntElement(serialDesc, 0, self.id);
        output.encodeStringElement(serialDesc, 1, self.link);
        output.encodeStringElement(serialDesc, 2, self.language);
        output.encodeIntElement(serialDesc, 3, self.serverId);
        output.encodeIntElement(serialDesc, 4, self.episodeId);
        if (output.shouldEncodeElementDefault(serialDesc, 5) ? true : !Intrinsics.areEqual((Object)self.updatedAt, (Object)"")) {
            PlayerDto playerDto;
            void var2_2;
            void var1_1;
            var1_1.encodeStringElement((SerialDescriptor)var2_2, 5, playerDto.updatedAt);
        }
    }

    /*
     * WARNING - void declaration
     */
    public /* synthetic */ PlayerDto(int seen0, int id, String link, String language, int serverId, int episodeId, String updatedAt) {
        void var1_1;
        void var3_3;
        void var2_2;
        if (31 != (0x1F & seen0)) {
            PluginExceptionsKt.throwMissingFieldException((int)seen0, (int)31, (SerialDescriptor)$serializer.INSTANCE.getDescriptor());
        }
        this.id = var2_2;
        this.link = var3_3;
        this.language = language;
        this.serverId = serverId;
        this.episodeId = episodeId;
        if ((var1_1 & 0x20) == 0) {
            this.updatedAt = "";
            return;
        }
        this.updatedAt = updatedAt;
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a8\u0006\u0007"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/PlayerDto$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/PlayerDto;", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        private Companion() {
        }

        public final KSerializer<PlayerDto> serializer() {
            return (KSerializer)$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(byte by) {
            this();
        }
    }
}

