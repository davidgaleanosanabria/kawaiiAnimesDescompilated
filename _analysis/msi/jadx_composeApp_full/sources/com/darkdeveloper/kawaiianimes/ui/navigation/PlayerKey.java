package com.darkdeveloper.kawaiianimes.ui.navigation;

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
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: NavKeys.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/navigation/PlayerKey.class */
@StabilityInferred(parameters = 1)
@Serializable
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u0000 )2\u00020\u0001:\u0002()B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tB?\b\u0010\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\b\u0010\rJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0006HÆ\u0003J3\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0014\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u0006HÖ\u0081\u0004J)\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%H\u0001b\u0002\b'¢\u0006\u0002\b&R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012Ê\u0001\u0002\b+Ê\u0001\f\b,\u0012\b\b-\u0012\u0004\b\u0003\u0010\u0002¨\u0006*"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/navigation/PlayerKey;", "Lcom/darkdeveloper/kawaiianimes/ui/navigation/AppNavKey;", "animeId", "", "episodeNumber", "languageCode", "", "offlineLocalPath", "<init>", "(IILjava/lang/String;Ljava/lang/String;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IIILjava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getAnimeId", "()I", "getEpisodeNumber", "getLanguageCode", "()Ljava/lang/String;", "getOfflineLocalPath", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$KawaiiAnimesKMP_composeApp", "Lkotlin/jvm/JvmStatic;", "$serializer", "Companion", "KawaiiAnimesKMP:composeApp", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class PlayerKey implements AppNavKey {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    private final int animeId;
    private final int episodeNumber;
    private final String languageCode;
    private final String offlineLocalPath;

    @JvmField
    public static final int $stable = 0;

    private int component1() {
        return this.animeId;
    }

    private int component2() {
        return this.episodeNumber;
    }

    private String component3() {
        return this.languageCode;
    }

    private String component4() {
        return this.offlineLocalPath;
    }

    private static PlayerKey copy(int animeId, int episodeNumber, String languageCode, String offlineLocalPath) {
        Intrinsics.checkNotNullParameter(languageCode, "languageCode");
        return new PlayerKey(animeId, episodeNumber, languageCode, offlineLocalPath);
    }

    public final String toString() {
        return "PlayerKey(animeId=" + this.animeId + ", episodeNumber=" + this.episodeNumber + ", languageCode=" + this.languageCode + ", offlineLocalPath=" + this.offlineLocalPath + ")";
    }

    public final int hashCode() {
        return (((((Integer.hashCode(this.animeId) * 31) + Integer.hashCode(this.episodeNumber)) * 31) + this.languageCode.hashCode()) * 31) + (this.offlineLocalPath == null ? 0 : this.offlineLocalPath.hashCode());
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlayerKey)) {
            return false;
        }
        PlayerKey playerKey = (PlayerKey) other;
        return this.animeId == playerKey.animeId && this.episodeNumber == playerKey.episodeNumber && Intrinsics.areEqual(this.languageCode, playerKey.languageCode) && Intrinsics.areEqual(this.offlineLocalPath, playerKey.offlineLocalPath);
    }

    /* JADX INFO: compiled from: NavKeys.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/navigation/PlayerKey$Companion.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/navigation/PlayerKey$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/darkdeveloper/kawaiianimes/ui/navigation/PlayerKey;", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        public /* synthetic */ Companion(byte b) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<PlayerKey> serializer() {
            return PlayerKey$$serializer.INSTANCE;
        }
    }

    public PlayerKey(int animeId, int episodeNumber, String languageCode, String offlineLocalPath) {
        Intrinsics.checkNotNullParameter(languageCode, "languageCode");
        this.animeId = animeId;
        this.episodeNumber = episodeNumber;
        this.languageCode = languageCode;
        this.offlineLocalPath = offlineLocalPath;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$KawaiiAnimesKMP_composeApp(PlayerKey self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeIntElement(serialDesc, 0, self.animeId);
        output.encodeIntElement(serialDesc, 1, self.episodeNumber);
        output.encodeStringElement(serialDesc, 2, self.languageCode);
        boolean z = output.shouldEncodeElementDefault(serialDesc, 3) || self.offlineLocalPath != null;
        if (z) {
            output.encodeNullableSerializableElement(serialDesc, 3, StringSerializer.INSTANCE, self.offlineLocalPath);
        }
    }

    public /* synthetic */ PlayerKey(int seen0, int animeId, int episodeNumber, String languageCode, String offlineLocalPath) {
        if (7 != (7 & seen0)) {
            PluginExceptionsKt.throwMissingFieldException(seen0, 7, PlayerKey$$serializer.INSTANCE.getDescriptor());
        }
        this.animeId = animeId;
        this.episodeNumber = episodeNumber;
        this.languageCode = languageCode;
        if ((seen0 & 8) == 0) {
            this.offlineLocalPath = null;
        } else {
            this.offlineLocalPath = offlineLocalPath;
        }
    }

    public /* synthetic */ PlayerKey(int i, int i2, String str, String str2, int i3) {
        this(i, i2, str, null);
    }

    public final int getAnimeId() {
        return this.animeId;
    }

    public final int getEpisodeNumber() {
        return this.episodeNumber;
    }

    public final String getLanguageCode() {
        return this.languageCode;
    }

    public final String getOfflineLocalPath() {
        return this.offlineLocalPath;
    }

    private static /* synthetic */ PlayerKey copy$default$72a3a290(PlayerKey playerKey, int i, int i2, String str, String str2, int i3) {
        if ((i3 & 1) != 0) {
            i = playerKey.animeId;
        }
        if ((i3 & 2) != 0) {
            i2 = playerKey.episodeNumber;
        }
        if ((i3 & 4) != 0) {
            str = playerKey.languageCode;
        }
        if ((i3 & 8) != 0) {
            str2 = playerKey.offlineLocalPath;
        }
        String str3 = str;
        Intrinsics.checkNotNullParameter(str3, "languageCode");
        return new PlayerKey(i, i2, str3, str2);
    }
}
