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
import com.darkdeveloper.kawaiianimes.data.remote.dto.ApiRestoreListItemDto$;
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
@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u0000 '2\u00020\u0001:\u0002&'B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007B-\b\u0010\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u00a2\u0006\u0004\b\u0006\u0010\u000bJ\t\u0010\u0015\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u001b\u001a\u00020\u0005H\u00d6\u0081\u0004J\n\u0010\u001c\u001a\u00020\u0003H\u00d6\u0081\u0004J)\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00002\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0001b\u0002\b%\u00a2\u0006\u0002\b$R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR*\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004r\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u00a2\u0006\u000e\n\u0000\u0012\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\u00ca\u0001\u0002\b)\u00ca\u0001\f\b*\u0012\b\b+\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006("}, d2={"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiRestoreListItemDto;", "", "list", "", "animeId", "", "<init>", "(Ljava/lang/String;I)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;ILkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getList", "()Ljava/lang/String;", "getAnimeId$annotations", "()V", "getAnimeId", "()I", "Lkotlinx/serialization/SerialName;", "value", "anime_id", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$KawaiiAnimesKMP_composeApp", "Lkotlin/jvm/JvmStatic;", "$serializer", "Companion", "KawaiiAnimesKMP:composeApp", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class ApiRestoreListItemDto {
    public static final Companion Companion = new Companion(0);
    private final String list;
    private final int animeId;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    public ApiRestoreListItemDto(String list, int animeId) {
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)list, (String)"list");
        this.list = var1_1;
        this.animeId = var2_2;
    }

    private String getList() {
        return this.list;
    }

    private int getAnimeId() {
        return this.animeId;
    }

    private static /* synthetic */ void getAnimeId$annotations() {
    }

    private String component1() {
        return this.list;
    }

    private int component2() {
        return this.animeId;
    }

    /*
     * WARNING - void declaration
     */
    private static ApiRestoreListItemDto copy(String list, int animeId) {
        void var1_1;
        String string2;
        Intrinsics.checkNotNullParameter((Object)list, (String)"list");
        return new ApiRestoreListItemDto(string2, (int)var1_1);
    }

    private static /* synthetic */ ApiRestoreListItemDto copy$default$227c5145(ApiRestoreListItemDto object, String string2, int n, int n2) {
        if ((n2 & 1) != 0) {
            string2 = ((ApiRestoreListItemDto)object).list;
        }
        if ((n2 & 2) != 0) {
            n = ((ApiRestoreListItemDto)object).animeId;
        }
        int n3 = n;
        object = string2;
        Intrinsics.checkNotNullParameter((Object)object, (String)"list");
        return new ApiRestoreListItemDto((String)object, n3);
    }

    public final String toString() {
        return "ApiRestoreListItemDto(list=" + this.list + ", animeId=" + this.animeId + ")";
    }

    public final int hashCode() {
        int n = this.list.hashCode();
        n = n * 31 + Integer.hashCode(this.animeId);
        return n;
    }

    public final boolean equals(Object other) {
        ApiRestoreListItemDto apiRestoreListItemDto;
        if (this == other) {
            return true;
        }
        if (!(other instanceof ApiRestoreListItemDto)) {
            return false;
        }
        apiRestoreListItemDto = apiRestoreListItemDto;
        if (!Intrinsics.areEqual((Object)this.list, (Object)apiRestoreListItemDto.list)) {
            return false;
        }
        return this.animeId == apiRestoreListItemDto.animeId;
    }

    /*
     * WARNING - void declaration
     */
    @JvmStatic
    public static final /* synthetic */ void write$Self$KawaiiAnimesKMP_composeApp(ApiRestoreListItemDto self, CompositeEncoder output, SerialDescriptor serialDesc) {
        ApiRestoreListItemDto apiRestoreListItemDto;
        void var2_2;
        void var1_1;
        output.encodeStringElement(serialDesc, 0, self.list);
        var1_1.encodeIntElement((SerialDescriptor)var2_2, 1, apiRestoreListItemDto.animeId);
    }

    /*
     * WARNING - void declaration
     */
    public /* synthetic */ ApiRestoreListItemDto(int seen0, String list, int animeId) {
        void var3_3;
        void var2_2;
        if (3 != (3 & seen0)) {
            void var1_1;
            PluginExceptionsKt.throwMissingFieldException((int)var1_1, (int)3, (SerialDescriptor)$serializer.INSTANCE.getDescriptor());
        }
        this.list = var2_2;
        this.animeId = var3_3;
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a8\u0006\u0007"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiRestoreListItemDto$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiRestoreListItemDto;", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        private Companion() {
        }

        public final KSerializer<ApiRestoreListItemDto> serializer() {
            return (KSerializer)$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(byte by) {
            this();
        }
    }
}

