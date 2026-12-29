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
import com.darkdeveloper.kawaiianimes.data.remote.dto.EpisodeDto$;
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
@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u0000 62\u00020\u0001:\u000256B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u00a2\u0006\u0004\b\t\u0010\nBG\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u00a2\u0006\u0004\b\t\u0010\u000eJ\t\u0010!\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\"\u001a\u00020\u0003H\u00c6\u0003J\t\u0010#\u001a\u00020\u0003H\u00c6\u0003J\t\u0010$\u001a\u00020\u0007H\u00c6\u0003J\t\u0010%\u001a\u00020\u0007H\u00c6\u0003J;\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007H\u00c6\u0001J\u0014\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010*\u001a\u00020\u0003H\u00d6\u0081\u0004J\n\u0010+\u001a\u00020\u0007H\u00d6\u0081\u0004J)\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\u00002\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u000202H\u0001b\u0002\b4\u00a2\u0006\u0002\b3R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R*\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u00a2\u0006\u000e\n\u0000\u0012\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0010R*\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0019\u00a2\u0006\u000e\n\u0000\u0012\u0004\b\u0017\u0010\u0012\u001a\u0004\b\u0018\u0010\u0010R*\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004r\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u001d\u00a2\u0006\u000e\n\u0000\u0012\u0004\b\u001a\u0010\u0012\u001a\u0004\b\u001b\u0010\u001cR*\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004r\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b( \u00a2\u0006\u000e\n\u0000\u0012\u0004\b\u001e\u0010\u0012\u001a\u0004\b\u001f\u0010\u001c\u00ca\u0001\u0002\b8\u00ca\u0001\f\b9\u0012\b\b:\u0012\u0004\b\u0003\u0010\u0002\u00a8\u00067"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/EpisodeDto;", "", "id", "", "number", "animeId", "createdAt", "", "updatedAt", "<init>", "(IIILjava/lang/String;Ljava/lang/String;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IIIILjava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()I", "getNumber$annotations", "()V", "getNumber", "Lkotlinx/serialization/SerialName;", "value", "n", "getAnimeId$annotations", "getAnimeId", "aid", "getCreatedAt$annotations", "getCreatedAt", "()Ljava/lang/String;", "ca", "getUpdatedAt$annotations", "getUpdatedAt", "ua", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$KawaiiAnimesKMP_composeApp", "Lkotlin/jvm/JvmStatic;", "$serializer", "Companion", "KawaiiAnimesKMP:composeApp", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class EpisodeDto {
    public static final Companion Companion = new Companion(0);
    private final int id;
    private final int number;
    private final int animeId;
    private final String createdAt;
    private final String updatedAt;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    private EpisodeDto(int id, int number, int animeId, String createdAt, String updatedAt) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)createdAt, (String)"createdAt");
        Intrinsics.checkNotNullParameter((Object)updatedAt, (String)"updatedAt");
        this.id = var1_1;
        this.number = var2_2;
        this.animeId = var3_3;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    private /* synthetic */ EpisodeDto(int n, int n2, int n3, String string2, String string3, int n4) {
        if ((n4 & 8) != 0) {
            string2 = "";
        }
        if ((n4 & 0x10) != 0) {
            string3 = "";
        }
        this(n, n2, n3, string2, string3);
    }

    public final int getId() {
        return this.id;
    }

    public final int getNumber() {
        return this.number;
    }

    private static /* synthetic */ void getNumber$annotations() {
    }

    public final int getAnimeId() {
        return this.animeId;
    }

    private static /* synthetic */ void getAnimeId$annotations() {
    }

    public final String getCreatedAt() {
        return this.createdAt;
    }

    private static /* synthetic */ void getCreatedAt$annotations() {
    }

    public final String getUpdatedAt() {
        return this.updatedAt;
    }

    private static /* synthetic */ void getUpdatedAt$annotations() {
    }

    private int component1() {
        return this.id;
    }

    private int component2() {
        return this.number;
    }

    private int component3() {
        return this.animeId;
    }

    private String component4() {
        return this.createdAt;
    }

    private String component5() {
        return this.updatedAt;
    }

    /*
     * WARNING - void declaration
     */
    private static EpisodeDto copy(int id, int number, int animeId, String createdAt, String updatedAt) {
        void var3_3;
        void var2_2;
        void var1_1;
        int n;
        Intrinsics.checkNotNullParameter((Object)createdAt, (String)"createdAt");
        Intrinsics.checkNotNullParameter((Object)updatedAt, (String)"updatedAt");
        return new EpisodeDto(n, (int)var1_1, (int)var2_2, (String)var3_3, updatedAt);
    }

    private static /* synthetic */ EpisodeDto copy$default$135d13a7(EpisodeDto episodeDto, int n, int n2, int n3, String string2, String string3, int n4) {
        if ((n4 & 1) != 0) {
            n = episodeDto.id;
        }
        if ((n4 & 2) != 0) {
            n2 = episodeDto.number;
        }
        if ((n4 & 4) != 0) {
            n3 = episodeDto.animeId;
        }
        if ((n4 & 8) != 0) {
            string2 = episodeDto.createdAt;
        }
        if ((n4 & 0x10) != 0) {
            string3 = episodeDto.updatedAt;
        }
        int n5 = n;
        int n6 = n2;
        String string4 = string2;
        string2 = string3;
        String string5 = string4;
        n2 = n3;
        n = n6;
        int n7 = n5;
        Intrinsics.checkNotNullParameter((Object)string5, (String)"createdAt");
        Intrinsics.checkNotNullParameter((Object)string2, (String)"updatedAt");
        return new EpisodeDto(n7, n, n2, string5, string2);
    }

    public final String toString() {
        return "EpisodeDto(id=" + this.id + ", number=" + this.number + ", animeId=" + this.animeId + ", createdAt=" + this.createdAt + ", updatedAt=" + this.updatedAt + ")";
    }

    public final int hashCode() {
        int n = Integer.hashCode(this.id);
        n = n * 31 + Integer.hashCode(this.number);
        n = n * 31 + Integer.hashCode(this.animeId);
        n = n * 31 + this.createdAt.hashCode();
        n = n * 31 + this.updatedAt.hashCode();
        return n;
    }

    public final boolean equals(Object other) {
        EpisodeDto episodeDto;
        if (this == other) {
            return true;
        }
        if (!(other instanceof EpisodeDto)) {
            return false;
        }
        episodeDto = episodeDto;
        if (this.id != episodeDto.id) {
            return false;
        }
        if (this.number != episodeDto.number) {
            return false;
        }
        if (this.animeId != episodeDto.animeId) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.createdAt, (Object)episodeDto.createdAt)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.updatedAt, (Object)episodeDto.updatedAt);
    }

    /*
     * WARNING - void declaration
     */
    @JvmStatic
    public static final /* synthetic */ void write$Self$KawaiiAnimesKMP_composeApp(EpisodeDto self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeIntElement(serialDesc, 0, self.id);
        output.encodeIntElement(serialDesc, 1, self.number);
        output.encodeIntElement(serialDesc, 2, self.animeId);
        if (output.shouldEncodeElementDefault(serialDesc, 3) ? true : !Intrinsics.areEqual((Object)self.createdAt, (Object)"")) {
            output.encodeStringElement(serialDesc, 3, self.createdAt);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) ? true : !Intrinsics.areEqual((Object)self.updatedAt, (Object)"")) {
            EpisodeDto episodeDto;
            void var2_2;
            void var1_1;
            var1_1.encodeStringElement((SerialDescriptor)var2_2, 4, episodeDto.updatedAt);
        }
    }

    /*
     * WARNING - void declaration
     */
    public /* synthetic */ EpisodeDto(int seen0, int id, int number, int animeId, String createdAt, String updatedAt) {
        void var1_1;
        void var3_3;
        void var2_2;
        if (7 != (7 & seen0)) {
            PluginExceptionsKt.throwMissingFieldException((int)seen0, (int)7, (SerialDescriptor)$serializer.INSTANCE.getDescriptor());
        }
        this.id = var2_2;
        this.number = var3_3;
        this.animeId = animeId;
        this.createdAt = (seen0 & 8) == 0 ? "" : createdAt;
        if ((var1_1 & 0x10) == 0) {
            this.updatedAt = "";
            return;
        }
        this.updatedAt = updatedAt;
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a8\u0006\u0007"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/EpisodeDto$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/EpisodeDto;", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        private Companion() {
        }

        public final KSerializer<EpisodeDto> serializer() {
            return (KSerializer)$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(byte by) {
            this();
        }
    }
}

