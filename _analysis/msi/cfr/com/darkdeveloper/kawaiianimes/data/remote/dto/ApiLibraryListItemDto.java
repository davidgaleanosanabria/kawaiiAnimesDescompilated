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
import com.darkdeveloper.kawaiianimes.data.remote.dto.ApiLibraryListItemDto$;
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
@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u0000 .2\u00020\u0001:\u0002-.B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0007\u0010\bBC\b\u0010\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u00a2\u0006\u0004\b\u0007\u0010\rJ\t\u0010\u001a\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001c\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001d\u001a\u00020\u0003H\u00c6\u0003J1\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003H\u00c6\u0001J\u0014\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\"\u001a\u00020\nH\u00d6\u0081\u0004J\n\u0010#\u001a\u00020\u0003H\u00d6\u0081\u0004J)\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u00002\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*H\u0001b\u0002\b,\u00a2\u0006\u0002\b+R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR*\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u00a2\u0006\u000e\n\u0000\u0012\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR*\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0019\u00a2\u0006\u000e\n\u0000\u0012\u0004\b\u0017\u0010\u0011\u001a\u0004\b\u0018\u0010\u000f\u00ca\u0001\u0002\b0\u00ca\u0001\f\b1\u0012\b\b2\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006/"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiLibraryListItemDto;", "", "list", "", "animeId", "revision", "updatedAt", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getList", "()Ljava/lang/String;", "getAnimeId$annotations", "()V", "getAnimeId", "Lkotlinx/serialization/SerialName;", "value", "anime_id", "getRevision", "getUpdatedAt$annotations", "getUpdatedAt", "updated_at", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$KawaiiAnimesKMP_composeApp", "Lkotlin/jvm/JvmStatic;", "$serializer", "Companion", "KawaiiAnimesKMP:composeApp", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class ApiLibraryListItemDto {
    public static final Companion Companion = new Companion(0);
    private final String list;
    private final String animeId;
    private final String revision;
    private final String updatedAt;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    private ApiLibraryListItemDto(String list, String animeId, String revision, String updatedAt) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)list, (String)"list");
        Intrinsics.checkNotNullParameter((Object)animeId, (String)"animeId");
        Intrinsics.checkNotNullParameter((Object)revision, (String)"revision");
        Intrinsics.checkNotNullParameter((Object)updatedAt, (String)"updatedAt");
        this.list = var1_1;
        this.animeId = var2_2;
        this.revision = var3_3;
        this.updatedAt = updatedAt;
    }

    private /* synthetic */ ApiLibraryListItemDto(String string2, String string3, String string4, String string5, int n) {
        if ((n & 8) != 0) {
            string5 = "";
        }
        this(string2, string3, string4, string5);
    }

    public final String getList() {
        return this.list;
    }

    public final String getAnimeId() {
        return this.animeId;
    }

    private static /* synthetic */ void getAnimeId$annotations() {
    }

    private String getRevision() {
        return this.revision;
    }

    public final String getUpdatedAt() {
        return this.updatedAt;
    }

    private static /* synthetic */ void getUpdatedAt$annotations() {
    }

    private String component1() {
        return this.list;
    }

    private String component2() {
        return this.animeId;
    }

    private String component3() {
        return this.revision;
    }

    private String component4() {
        return this.updatedAt;
    }

    /*
     * WARNING - void declaration
     */
    private static ApiLibraryListItemDto copy(String list, String animeId, String revision, String updatedAt) {
        void var3_3;
        void var2_2;
        void var1_1;
        String string2;
        Intrinsics.checkNotNullParameter((Object)list, (String)"list");
        Intrinsics.checkNotNullParameter((Object)animeId, (String)"animeId");
        Intrinsics.checkNotNullParameter((Object)revision, (String)"revision");
        Intrinsics.checkNotNullParameter((Object)updatedAt, (String)"updatedAt");
        return new ApiLibraryListItemDto(string2, (String)var1_1, (String)var2_2, (String)var3_3);
    }

    private static /* synthetic */ ApiLibraryListItemDto copy$default$4d672c92(ApiLibraryListItemDto object, String string2, String string3, String string4, String string5, int n) {
        if ((n & 1) != 0) {
            string2 = ((ApiLibraryListItemDto)object).list;
        }
        if ((n & 2) != 0) {
            string3 = ((ApiLibraryListItemDto)object).animeId;
        }
        if ((n & 4) != 0) {
            string4 = ((ApiLibraryListItemDto)object).revision;
        }
        if ((n & 8) != 0) {
            string5 = ((ApiLibraryListItemDto)object).updatedAt;
        }
        String string6 = string2;
        String string7 = string3;
        String string8 = string4;
        string4 = string5;
        string3 = string8;
        string2 = string7;
        object = string6;
        Intrinsics.checkNotNullParameter((Object)string6, (String)"list");
        Intrinsics.checkNotNullParameter((Object)string2, (String)"animeId");
        Intrinsics.checkNotNullParameter((Object)string3, (String)"revision");
        Intrinsics.checkNotNullParameter((Object)string4, (String)"updatedAt");
        return new ApiLibraryListItemDto((String)object, string2, string3, string4);
    }

    public final String toString() {
        return "ApiLibraryListItemDto(list=" + this.list + ", animeId=" + this.animeId + ", revision=" + this.revision + ", updatedAt=" + this.updatedAt + ")";
    }

    public final int hashCode() {
        int n = this.list.hashCode();
        n = n * 31 + this.animeId.hashCode();
        n = n * 31 + this.revision.hashCode();
        n = n * 31 + this.updatedAt.hashCode();
        return n;
    }

    public final boolean equals(Object other) {
        ApiLibraryListItemDto apiLibraryListItemDto;
        if (this == other) {
            return true;
        }
        if (!(other instanceof ApiLibraryListItemDto)) {
            return false;
        }
        apiLibraryListItemDto = apiLibraryListItemDto;
        if (!Intrinsics.areEqual((Object)this.list, (Object)apiLibraryListItemDto.list)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.animeId, (Object)apiLibraryListItemDto.animeId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.revision, (Object)apiLibraryListItemDto.revision)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.updatedAt, (Object)apiLibraryListItemDto.updatedAt);
    }

    /*
     * WARNING - void declaration
     */
    @JvmStatic
    public static final /* synthetic */ void write$Self$KawaiiAnimesKMP_composeApp(ApiLibraryListItemDto self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeStringElement(serialDesc, 0, self.list);
        output.encodeStringElement(serialDesc, 1, self.animeId);
        output.encodeStringElement(serialDesc, 2, self.revision);
        if (output.shouldEncodeElementDefault(serialDesc, 3) ? true : !Intrinsics.areEqual((Object)self.updatedAt, (Object)"")) {
            ApiLibraryListItemDto apiLibraryListItemDto;
            void var2_2;
            void var1_1;
            var1_1.encodeStringElement((SerialDescriptor)var2_2, 3, apiLibraryListItemDto.updatedAt);
        }
    }

    /*
     * WARNING - void declaration
     */
    public /* synthetic */ ApiLibraryListItemDto(int seen0, String list, String animeId, String revision, String updatedAt) {
        void var1_1;
        void var3_3;
        void var2_2;
        if (7 != (7 & seen0)) {
            PluginExceptionsKt.throwMissingFieldException((int)seen0, (int)7, (SerialDescriptor)$serializer.INSTANCE.getDescriptor());
        }
        this.list = var2_2;
        this.animeId = var3_3;
        this.revision = revision;
        if ((var1_1 & 8) == 0) {
            this.updatedAt = "";
            return;
        }
        this.updatedAt = updatedAt;
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a8\u0006\u0007"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiLibraryListItemDto$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiLibraryListItemDto;", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        private Companion() {
        }

        public final KSerializer<ApiLibraryListItemDto> serializer() {
            return (KSerializer)$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(byte by) {
            this();
        }
    }
}

