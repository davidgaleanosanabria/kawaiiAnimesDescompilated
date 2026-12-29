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
 *  kotlinx.serialization.internal.IntSerializer
 *  kotlinx.serialization.internal.PluginExceptionsKt
 *  kotlinx.serialization.internal.StringSerializer
 */
package com.darkdeveloper.kawaiianimes.data.remote.dto;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.data.remote.dto.ServerDto$;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.StringSerializer;

@Serializable
@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u0000 92\u00020\u0001:\u000289B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0004\b\t\u0010\nBI\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u00a2\u0006\u0004\b\t\u0010\u000eJ\t\u0010#\u001a\u00020\u0003H\u00c6\u0003J\t\u0010$\u001a\u00020\u0005H\u00c6\u0003J\t\u0010%\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u0010\u0010'\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010 JD\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001\u00a2\u0006\u0002\u0010)J\u0014\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010-\u001a\u00020\u0003H\u00d6\u0081\u0004J\n\u0010.\u001a\u00020\u0005H\u00d6\u0081\u0004J)\u0010/\u001a\u0002002\u0006\u00101\u001a\u00020\u00002\u0006\u00102\u001a\u0002032\u0006\u00104\u001a\u000205H\u0001b\u0002\b7\u00a2\u0006\u0002\b6R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R*\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004r\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u00a2\u0006\u000e\n\u0000\u0012\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R*\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u001a\u00a2\u0006\u000e\n\u0000\u0012\u0004\b\u0018\u0010\u0012\u001a\u0004\b\u0019\u0010\u0010R,\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004r\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u001d\u00a2\u0006\u000e\n\u0000\u0012\u0004\b\u001b\u0010\u0012\u001a\u0004\b\u001c\u0010\u0014R.\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004r\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\"\u00a2\u0006\u0010\n\u0002\u0010!\u0012\u0004\b\u001e\u0010\u0012\u001a\u0004\b\u001f\u0010 \u00ca\u0001\u0002\b;\u00ca\u0001\f\b<\u0012\b\b=\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006:"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ServerDto;", "", "id", "", "name", "", "position", "embed", "status", "<init>", "(ILjava/lang/String;ILjava/lang/String;Ljava/lang/Integer;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IILjava/lang/String;ILjava/lang/String;Ljava/lang/Integer;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()I", "getName$annotations", "()V", "getName", "()Ljava/lang/String;", "Lkotlinx/serialization/SerialName;", "value", "n", "getPosition$annotations", "getPosition", "po", "getEmbed$annotations", "getEmbed", "em", "getStatus$annotations", "getStatus", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "st", "component1", "component2", "component3", "component4", "component5", "copy", "(ILjava/lang/String;ILjava/lang/String;Ljava/lang/Integer;)Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ServerDto;", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$KawaiiAnimesKMP_composeApp", "Lkotlin/jvm/JvmStatic;", "$serializer", "Companion", "KawaiiAnimesKMP:composeApp", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class ServerDto {
    public static final Companion Companion = new Companion(0);
    private final int id;
    private final String name;
    private final int position;
    private final String embed;
    private final Integer status;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    private ServerDto(int id, String name, int position, String embed, Integer status) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        this.id = var1_1;
        this.name = var2_2;
        this.position = var3_3;
        this.embed = embed;
        this.status = status;
    }

    private /* synthetic */ ServerDto(int n, String string2, int n2, String string3, Integer n3, int n4) {
        if ((n4 & 4) != 0) {
            n2 = 0;
        }
        if ((n4 & 8) != 0) {
            string3 = null;
        }
        if ((n4 & 0x10) != 0) {
            n3 = null;
        }
        this(n, string2, n2, string3, n3);
    }

    public final int getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    private static /* synthetic */ void getName$annotations() {
    }

    public final int getPosition() {
        return this.position;
    }

    private static /* synthetic */ void getPosition$annotations() {
    }

    public final String getEmbed() {
        return this.embed;
    }

    private static /* synthetic */ void getEmbed$annotations() {
    }

    public final Integer getStatus() {
        return this.status;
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

    /*
     * WARNING - void declaration
     */
    private static ServerDto copy(int id, String name, int position, String embed, Integer status) {
        void var3_3;
        void var2_2;
        void var1_1;
        int n;
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        return new ServerDto(n, (String)var1_1, (int)var2_2, (String)var3_3, status);
    }

    public static /* synthetic */ ServerDto copy$default$393f3ea7(ServerDto serverDto, int n, String string2, int n2, String object, Integer n3, int n4) {
        n = serverDto.id;
        string2 = serverDto.name;
        n2 = serverDto.position;
        n3 = serverDto.status;
        String string3 = object;
        object = n3;
        String string4 = string3;
        int n5 = n2;
        String string5 = string2;
        int n6 = n;
        Intrinsics.checkNotNullParameter((Object)string5, (String)"name");
        return new ServerDto(n6, string5, n5, string4, (Integer)object);
    }

    public final String toString() {
        return "ServerDto(id=" + this.id + ", name=" + this.name + ", position=" + this.position + ", embed=" + this.embed + ", status=" + this.status + ")";
    }

    public final int hashCode() {
        int n = Integer.hashCode(this.id);
        n = n * 31 + this.name.hashCode();
        n = n * 31 + Integer.hashCode(this.position);
        n = n * 31 + (this.embed == null ? 0 : this.embed.hashCode());
        n = n * 31 + (this.status == null ? 0 : ((Object)this.status).hashCode());
        return n;
    }

    public final boolean equals(Object other) {
        ServerDto serverDto;
        if (this == other) {
            return true;
        }
        if (!(other instanceof ServerDto)) {
            return false;
        }
        serverDto = serverDto;
        if (this.id != serverDto.id) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.name, (Object)serverDto.name)) {
            return false;
        }
        if (this.position != serverDto.position) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.embed, (Object)serverDto.embed)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.status, (Object)serverDto.status);
    }

    /*
     * WARNING - void declaration
     */
    @JvmStatic
    public static final /* synthetic */ void write$Self$KawaiiAnimesKMP_composeApp(ServerDto self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeIntElement(serialDesc, 0, self.id);
        output.encodeStringElement(serialDesc, 1, self.name);
        if (output.shouldEncodeElementDefault(serialDesc, 2) ? true : self.position != 0) {
            output.encodeIntElement(serialDesc, 2, self.position);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) ? true : self.embed != null) {
            output.encodeNullableSerializableElement(serialDesc, 3, (SerializationStrategy)StringSerializer.INSTANCE, (Object)self.embed);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) ? true : self.status != null) {
            ServerDto serverDto;
            void var2_2;
            void var1_1;
            var1_1.encodeNullableSerializableElement((SerialDescriptor)var2_2, 4, (SerializationStrategy)IntSerializer.INSTANCE, (Object)serverDto.status);
        }
    }

    /*
     * WARNING - void declaration
     */
    public /* synthetic */ ServerDto(int seen0, int id, String name, int position, String embed, Integer status) {
        void var1_1;
        void var3_3;
        void var2_2;
        if (3 != (3 & seen0)) {
            PluginExceptionsKt.throwMissingFieldException((int)seen0, (int)3, (SerialDescriptor)$serializer.INSTANCE.getDescriptor());
        }
        this.id = var2_2;
        this.name = var3_3;
        this.position = (seen0 & 4) == 0 ? 0 : position;
        this.embed = (seen0 & 8) == 0 ? null : embed;
        if ((var1_1 & 0x10) == 0) {
            this.status = null;
            return;
        }
        this.status = status;
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a8\u0006\u0007"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ServerDto$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ServerDto;", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        private Companion() {
        }

        public final KSerializer<ServerDto> serializer() {
            return (KSerializer)$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(byte by) {
            this();
        }
    }
}

