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
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: ServerDto.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/remote/dto/ServerDto.class */
@StabilityInferred(parameters = 1)
@Serializable
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u0000 92\u00020\u0001:\u000289B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nBI\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\t\u0010\u000eJ\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010 JD\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010)J\u0014\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010-\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010.\u001a\u00020\u0005HÖ\u0081\u0004J)\u0010/\u001a\u0002002\u0006\u00101\u001a\u00020\u00002\u0006\u00102\u001a\u0002032\u0006\u00104\u001a\u000205H\u0001b\u0002\b7¢\u0006\u0002\b6R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R*\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004r\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017¢\u0006\u000e\n\u0000\u0012\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R*\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u001a¢\u0006\u000e\n\u0000\u0012\u0004\b\u0018\u0010\u0012\u001a\u0004\b\u0019\u0010\u0010R,\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004r\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u001d¢\u0006\u000e\n\u0000\u0012\u0004\b\u001b\u0010\u0012\u001a\u0004\b\u001c\u0010\u0014R.\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004r\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\"¢\u0006\u0010\n\u0002\u0010!\u0012\u0004\b\u001e\u0010\u0012\u001a\u0004\b\u001f\u0010 Ê\u0001\u0002\b;Ê\u0001\f\b<\u0012\b\b=\u0012\u0004\b\u0003\u0010\u0002¨\u0006:"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ServerDto;", "", "id", "", "name", "", "position", "embed", "status", "<init>", "(ILjava/lang/String;ILjava/lang/String;Ljava/lang/Integer;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IILjava/lang/String;ILjava/lang/String;Ljava/lang/Integer;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()I", "getName$annotations", "()V", "getName", "()Ljava/lang/String;", "Lkotlinx/serialization/SerialName;", "value", "n", "getPosition$annotations", "getPosition", "po", "getEmbed$annotations", "getEmbed", "em", "getStatus$annotations", "getStatus", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "st", "component1", "component2", "component3", "component4", "component5", "copy", "(ILjava/lang/String;ILjava/lang/String;Ljava/lang/Integer;)Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ServerDto;", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$KawaiiAnimesKMP_composeApp", "Lkotlin/jvm/JvmStatic;", "$serializer", "Companion", "KawaiiAnimesKMP:composeApp", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class ServerDto {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    private final int id;
    private final String name;
    private final int position;
    private final String embed;
    private final Integer status;

    @JvmField
    private static int $stable;

    private static /* synthetic */ void getName$annotations() {
    }

    private static /* synthetic */ void getPosition$annotations() {
    }

    private static /* synthetic */ void getEmbed$annotations() {
    }

    private static /* synthetic */ void getStatus$annotations() {
    }

    private int component1() {
        return this.id;
    }

    private String component2() {
        return this.name;
    }

    private int component3() {
        return this.position;
    }

    private String component4() {
        return this.embed;
    }

    private Integer component5() {
        return this.status;
    }

    private static ServerDto copy(int id, String name, int position, String embed, Integer status) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new ServerDto(id, name, position, embed, status);
    }

    public final String toString() {
        return "ServerDto(id=" + this.id + ", name=" + this.name + ", position=" + this.position + ", embed=" + this.embed + ", status=" + this.status + ")";
    }

    public final int hashCode() {
        return (((((((Integer.hashCode(this.id) * 31) + this.name.hashCode()) * 31) + Integer.hashCode(this.position)) * 31) + (this.embed == null ? 0 : this.embed.hashCode())) * 31) + (this.status == null ? 0 : this.status.hashCode());
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ServerDto)) {
            return false;
        }
        ServerDto serverDto = (ServerDto) other;
        return this.id == serverDto.id && Intrinsics.areEqual(this.name, serverDto.name) && this.position == serverDto.position && Intrinsics.areEqual(this.embed, serverDto.embed) && Intrinsics.areEqual(this.status, serverDto.status);
    }

    /* JADX INFO: compiled from: ServerDto.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/remote/dto/ServerDto$Companion.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ServerDto$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ServerDto;", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        public /* synthetic */ Companion(byte b) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<ServerDto> serializer() {
            return ServerDto$$serializer.INSTANCE;
        }
    }

    private ServerDto(int id, String name, int position, String embed, Integer status) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.id = id;
        this.name = name;
        this.position = position;
        this.embed = embed;
        this.status = status;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$KawaiiAnimesKMP_composeApp(ServerDto self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeIntElement(serialDesc, 0, self.id);
        output.encodeStringElement(serialDesc, 1, self.name);
        boolean z = output.shouldEncodeElementDefault(serialDesc, 2) || self.position != 0;
        if (z) {
            output.encodeIntElement(serialDesc, 2, self.position);
        }
        boolean z2 = output.shouldEncodeElementDefault(serialDesc, 3) || self.embed != null;
        if (z2) {
            output.encodeNullableSerializableElement(serialDesc, 3, StringSerializer.INSTANCE, self.embed);
        }
        boolean z3 = output.shouldEncodeElementDefault(serialDesc, 4) || self.status != null;
        if (z3) {
            output.encodeNullableSerializableElement(serialDesc, 4, IntSerializer.INSTANCE, self.status);
        }
    }

    public /* synthetic */ ServerDto(int seen0, int id, String name, int position, String embed, Integer status) {
        if (3 != (3 & seen0)) {
            PluginExceptionsKt.throwMissingFieldException(seen0, 3, ServerDto$$serializer.INSTANCE.getDescriptor());
        }
        this.id = id;
        this.name = name;
        if ((seen0 & 4) == 0) {
            this.position = 0;
        } else {
            this.position = position;
        }
        if ((seen0 & 8) == 0) {
            this.embed = null;
        } else {
            this.embed = embed;
        }
        if ((seen0 & 16) == 0) {
            this.status = null;
        } else {
            this.status = status;
        }
    }

    private /* synthetic */ ServerDto(int i, String str, int i2, String str2, Integer num, int i3) {
        this(i, str, (i3 & 4) != 0 ? 0 : i2, (i3 & 8) != 0 ? null : str2, (i3 & 16) != 0 ? null : num);
    }

    public final int getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final int getPosition() {
        return this.position;
    }

    public final String getEmbed() {
        return this.embed;
    }

    public final Integer getStatus() {
        return this.status;
    }

    public static /* synthetic */ ServerDto copy$default$393f3ea7(ServerDto serverDto, int i, String str, int i2, String str2, Integer num, int i3) {
        int i4 = serverDto.id;
        String str3 = serverDto.name;
        int i5 = serverDto.position;
        Integer num2 = serverDto.status;
        Intrinsics.checkNotNullParameter(str3, "name");
        return new ServerDto(i4, str3, i5, str2, num2);
    }
}
