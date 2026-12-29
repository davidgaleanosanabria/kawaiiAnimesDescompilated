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

/* JADX INFO: compiled from: EpisodeDto.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/remote/dto/EpisodeDto.class */
@StabilityInferred(parameters = 1)
@Serializable
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u0000 62\u00020\u0001:\u000256B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nBG\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\t\u0010\u000eJ\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0007HÆ\u0003J\t\u0010%\u001a\u00020\u0007HÆ\u0003J;\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001J\u0014\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010*\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010+\u001a\u00020\u0007HÖ\u0081\u0004J)\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\u00002\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u000202H\u0001b\u0002\b4¢\u0006\u0002\b3R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R*\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016¢\u0006\u000e\n\u0000\u0012\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0010R*\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0019¢\u0006\u000e\n\u0000\u0012\u0004\b\u0017\u0010\u0012\u001a\u0004\b\u0018\u0010\u0010R*\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004r\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u001d¢\u0006\u000e\n\u0000\u0012\u0004\b\u001a\u0010\u0012\u001a\u0004\b\u001b\u0010\u001cR*\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004r\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b( ¢\u0006\u000e\n\u0000\u0012\u0004\b\u001e\u0010\u0012\u001a\u0004\b\u001f\u0010\u001cÊ\u0001\u0002\b8Ê\u0001\f\b9\u0012\b\b:\u0012\u0004\b\u0003\u0010\u0002¨\u00067"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/EpisodeDto;", "", "id", "", "number", "animeId", "createdAt", "", "updatedAt", "<init>", "(IIILjava/lang/String;Ljava/lang/String;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IIIILjava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()I", "getNumber$annotations", "()V", "getNumber", "Lkotlinx/serialization/SerialName;", "value", "n", "getAnimeId$annotations", "getAnimeId", "aid", "getCreatedAt$annotations", "getCreatedAt", "()Ljava/lang/String;", "ca", "getUpdatedAt$annotations", "getUpdatedAt", "ua", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$KawaiiAnimesKMP_composeApp", "Lkotlin/jvm/JvmStatic;", "$serializer", "Companion", "KawaiiAnimesKMP:composeApp", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class EpisodeDto {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    private final int id;
    private final int number;
    private final int animeId;
    private final String createdAt;
    private final String updatedAt;

    @JvmField
    private static int $stable;

    private static /* synthetic */ void getNumber$annotations() {
    }

    private static /* synthetic */ void getAnimeId$annotations() {
    }

    private static /* synthetic */ void getCreatedAt$annotations() {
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

    private static EpisodeDto copy(int id, int number, int animeId, String createdAt, String updatedAt) {
        Intrinsics.checkNotNullParameter(createdAt, "createdAt");
        Intrinsics.checkNotNullParameter(updatedAt, "updatedAt");
        return new EpisodeDto(id, number, animeId, createdAt, updatedAt);
    }

    public final String toString() {
        return "EpisodeDto(id=" + this.id + ", number=" + this.number + ", animeId=" + this.animeId + ", createdAt=" + this.createdAt + ", updatedAt=" + this.updatedAt + ")";
    }

    public final int hashCode() {
        return (((((((Integer.hashCode(this.id) * 31) + Integer.hashCode(this.number)) * 31) + Integer.hashCode(this.animeId)) * 31) + this.createdAt.hashCode()) * 31) + this.updatedAt.hashCode();
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EpisodeDto)) {
            return false;
        }
        EpisodeDto episodeDto = (EpisodeDto) other;
        return this.id == episodeDto.id && this.number == episodeDto.number && this.animeId == episodeDto.animeId && Intrinsics.areEqual(this.createdAt, episodeDto.createdAt) && Intrinsics.areEqual(this.updatedAt, episodeDto.updatedAt);
    }

    /* JADX INFO: compiled from: EpisodeDto.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/remote/dto/EpisodeDto$Companion.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/EpisodeDto$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/EpisodeDto;", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        public /* synthetic */ Companion(byte b) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<EpisodeDto> serializer() {
            return EpisodeDto$$serializer.INSTANCE;
        }
    }

    private EpisodeDto(int id, int number, int animeId, String createdAt, String updatedAt) {
        Intrinsics.checkNotNullParameter(createdAt, "createdAt");
        Intrinsics.checkNotNullParameter(updatedAt, "updatedAt");
        this.id = id;
        this.number = number;
        this.animeId = animeId;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$KawaiiAnimesKMP_composeApp(EpisodeDto self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeIntElement(serialDesc, 0, self.id);
        output.encodeIntElement(serialDesc, 1, self.number);
        output.encodeIntElement(serialDesc, 2, self.animeId);
        boolean z = output.shouldEncodeElementDefault(serialDesc, 3) || !Intrinsics.areEqual(self.createdAt, "");
        if (z) {
            output.encodeStringElement(serialDesc, 3, self.createdAt);
        }
        boolean z2 = output.shouldEncodeElementDefault(serialDesc, 4) || !Intrinsics.areEqual(self.updatedAt, "");
        if (z2) {
            output.encodeStringElement(serialDesc, 4, self.updatedAt);
        }
    }

    public /* synthetic */ EpisodeDto(int seen0, int id, int number, int animeId, String createdAt, String updatedAt) {
        if (7 != (7 & seen0)) {
            PluginExceptionsKt.throwMissingFieldException(seen0, 7, EpisodeDto$$serializer.INSTANCE.getDescriptor());
        }
        this.id = id;
        this.number = number;
        this.animeId = animeId;
        if ((seen0 & 8) == 0) {
            this.createdAt = "";
        } else {
            this.createdAt = createdAt;
        }
        if ((seen0 & 16) == 0) {
            this.updatedAt = "";
        } else {
            this.updatedAt = updatedAt;
        }
    }

    private /* synthetic */ EpisodeDto(int i, int i2, int i3, String str, String str2, int i4) {
        this(i, i2, i3, (i4 & 8) != 0 ? "" : str, (i4 & 16) != 0 ? "" : str2);
    }

    public final int getId() {
        return this.id;
    }

    public final int getNumber() {
        return this.number;
    }

    public final int getAnimeId() {
        return this.animeId;
    }

    public final String getCreatedAt() {
        return this.createdAt;
    }

    public final String getUpdatedAt() {
        return this.updatedAt;
    }

    private static /* synthetic */ EpisodeDto copy$default$135d13a7(EpisodeDto episodeDto, int i, int i2, int i3, String str, String str2, int i4) {
        if ((i4 & 1) != 0) {
            i = episodeDto.id;
        }
        if ((i4 & 2) != 0) {
            i2 = episodeDto.number;
        }
        if ((i4 & 4) != 0) {
            i3 = episodeDto.animeId;
        }
        if ((i4 & 8) != 0) {
            str = episodeDto.createdAt;
        }
        if ((i4 & 16) != 0) {
            str2 = episodeDto.updatedAt;
        }
        String str3 = str;
        String str4 = str2;
        Intrinsics.checkNotNullParameter(str3, "createdAt");
        Intrinsics.checkNotNullParameter(str4, "updatedAt");
        return new EpisodeDto(i, i2, i3, str3, str4);
    }
}
