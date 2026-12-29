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
 *  kotlinx.serialization.SerializationStrategy
 *  kotlinx.serialization.descriptors.SerialDescriptor
 *  kotlinx.serialization.encoding.CompositeEncoder
 *  kotlinx.serialization.internal.PluginExceptionsKt
 *  kotlinx.serialization.internal.StringSerializer
 */
package com.darkdeveloper.kawaiianimes.ui.navigation;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.ui.navigation.AppNavKey;
import com.darkdeveloper.kawaiianimes.ui.navigation.PlayerKey$;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.StringSerializer;

@Serializable
@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u0000 )2\u00020\u0001:\u0002()B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0004\b\b\u0010\tB?\b\u0010\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u00a2\u0006\u0004\b\b\u0010\rJ\t\u0010\u0014\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0006H\u00c6\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J3\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u00c6\u0001J\u0014\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u00d6\u0083\u0004J\n\u0010\u001d\u001a\u00020\u0003H\u00d6\u0081\u0004J\n\u0010\u001e\u001a\u00020\u0006H\u00d6\u0081\u0004J)\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%H\u0001b\u0002\b'\u00a2\u0006\u0002\b&R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012\u00ca\u0001\u0002\b+\u00ca\u0001\f\b,\u0012\b\b-\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006*"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/navigation/PlayerKey;", "Lcom/darkdeveloper/kawaiianimes/ui/navigation/AppNavKey;", "animeId", "", "episodeNumber", "languageCode", "", "offlineLocalPath", "<init>", "(IILjava/lang/String;Ljava/lang/String;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IIILjava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getAnimeId", "()I", "getEpisodeNumber", "getLanguageCode", "()Ljava/lang/String;", "getOfflineLocalPath", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$KawaiiAnimesKMP_composeApp", "Lkotlin/jvm/JvmStatic;", "$serializer", "Companion", "KawaiiAnimesKMP:composeApp", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class PlayerKey
implements AppNavKey {
    public static final Companion Companion = new Companion(0);
    private final int animeId;
    private final int episodeNumber;
    private final String languageCode;
    private final String offlineLocalPath;
    @JvmField
    public static final int $stable;

    /*
     * WARNING - void declaration
     */
    public PlayerKey(int animeId, int episodeNumber, String languageCode, String offlineLocalPath) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)languageCode, (String)"languageCode");
        this.animeId = var1_1;
        this.episodeNumber = var2_2;
        this.languageCode = var3_3;
        this.offlineLocalPath = offlineLocalPath;
    }

    public /* synthetic */ PlayerKey(int n, int n2, String string2, String string3, int n3) {
        this(n, n2, string2, null);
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

    /*
     * WARNING - void declaration
     */
    private static PlayerKey copy(int animeId, int episodeNumber, String languageCode, String offlineLocalPath) {
        void var3_3;
        void var2_2;
        void var1_1;
        int n;
        Intrinsics.checkNotNullParameter((Object)languageCode, (String)"languageCode");
        return new PlayerKey(n, (int)var1_1, (String)var2_2, (String)var3_3);
    }

    private static /* synthetic */ PlayerKey copy$default$72a3a290(PlayerKey playerKey, int n, int n2, String string2, String string3, int n3) {
        if ((n3 & 1) != 0) {
            n = playerKey.animeId;
        }
        if ((n3 & 2) != 0) {
            n2 = playerKey.episodeNumber;
        }
        if ((n3 & 4) != 0) {
            string2 = playerKey.languageCode;
        }
        if ((n3 & 8) != 0) {
            string3 = playerKey.offlineLocalPath;
        }
        int n4 = n;
        String string4 = string2;
        string2 = string3;
        String string5 = string4;
        n = n2;
        int n5 = n4;
        Intrinsics.checkNotNullParameter((Object)string5, (String)"languageCode");
        return new PlayerKey(n5, n, string5, string2);
    }

    public final String toString() {
        return "PlayerKey(animeId=" + this.animeId + ", episodeNumber=" + this.episodeNumber + ", languageCode=" + this.languageCode + ", offlineLocalPath=" + this.offlineLocalPath + ")";
    }

    public final int hashCode() {
        int n = Integer.hashCode(this.animeId);
        n = n * 31 + Integer.hashCode(this.episodeNumber);
        n = n * 31 + this.languageCode.hashCode();
        n = n * 31 + (this.offlineLocalPath == null ? 0 : this.offlineLocalPath.hashCode());
        return n;
    }

    public final boolean equals(Object other) {
        PlayerKey playerKey;
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlayerKey)) {
            return false;
        }
        playerKey = playerKey;
        if (this.animeId != playerKey.animeId) {
            return false;
        }
        if (this.episodeNumber != playerKey.episodeNumber) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.languageCode, (Object)playerKey.languageCode)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.offlineLocalPath, (Object)playerKey.offlineLocalPath);
    }

    /*
     * WARNING - void declaration
     */
    @JvmStatic
    public static final /* synthetic */ void write$Self$KawaiiAnimesKMP_composeApp(PlayerKey self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeIntElement(serialDesc, 0, self.animeId);
        output.encodeIntElement(serialDesc, 1, self.episodeNumber);
        output.encodeStringElement(serialDesc, 2, self.languageCode);
        if (output.shouldEncodeElementDefault(serialDesc, 3) ? true : self.offlineLocalPath != null) {
            PlayerKey playerKey;
            void var2_2;
            void var1_1;
            var1_1.encodeNullableSerializableElement((SerialDescriptor)var2_2, 3, (SerializationStrategy)StringSerializer.INSTANCE, (Object)playerKey.offlineLocalPath);
        }
    }

    /*
     * WARNING - void declaration
     */
    public /* synthetic */ PlayerKey(int seen0, int animeId, int episodeNumber, String languageCode, String offlineLocalPath) {
        void var1_1;
        void var3_3;
        void var2_2;
        if (7 != (7 & seen0)) {
            PluginExceptionsKt.throwMissingFieldException((int)seen0, (int)7, (SerialDescriptor)$serializer.INSTANCE.getDescriptor());
        }
        this.animeId = var2_2;
        this.episodeNumber = var3_3;
        this.languageCode = languageCode;
        if ((var1_1 & 8) == 0) {
            this.offlineLocalPath = null;
            return;
        }
        this.offlineLocalPath = offlineLocalPath;
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a8\u0006\u0007"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/navigation/PlayerKey$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/darkdeveloper/kawaiianimes/ui/navigation/PlayerKey;", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        private Companion() {
        }

        public final KSerializer<PlayerKey> serializer() {
            return (KSerializer)$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(byte by) {
            this();
        }
    }
}

