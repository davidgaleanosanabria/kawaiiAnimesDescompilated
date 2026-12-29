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
import com.darkdeveloper.kawaiianimes.data.remote.dto.ApiProgressDeletionDto$;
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
@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u0000 (2\u00020\u0001:\u0002'(B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0005\u0010\u0006B/\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u00a2\u0006\u0004\b\u0005\u0010\u000bJ\t\u0010\u0016\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\u0003H\u00c6\u0003J\u001d\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u00c6\u0001J\u0014\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u001c\u001a\u00020\bH\u00d6\u0081\u0004J\n\u0010\u001d\u001a\u00020\u0003H\u00d6\u0081\u0004J)\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u00002\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$H\u0001b\u0002\b&\u00a2\u0006\u0002\b%R*\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u00a2\u0006\u000e\n\u0000\u0012\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR*\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0015\u00a2\u0006\u000e\n\u0000\u0012\u0004\b\u0013\u0010\r\u001a\u0004\b\u0014\u0010\u000f\u00ca\u0001\u0002\b*\u00ca\u0001\f\b+\u0012\b\b,\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006)"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiProgressDeletionDto;", "", "animeId", "", "deletedAt", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getAnimeId$annotations", "()V", "getAnimeId", "()Ljava/lang/String;", "Lkotlinx/serialization/SerialName;", "value", "anime_id", "getDeletedAt$annotations", "getDeletedAt", "deleted_at", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$KawaiiAnimesKMP_composeApp", "Lkotlin/jvm/JvmStatic;", "$serializer", "Companion", "KawaiiAnimesKMP:composeApp", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class ApiProgressDeletionDto {
    public static final Companion Companion = new Companion(0);
    private final String animeId;
    private final String deletedAt;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    private ApiProgressDeletionDto(String animeId, String deletedAt) {
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)animeId, (String)"animeId");
        Intrinsics.checkNotNullParameter((Object)deletedAt, (String)"deletedAt");
        this.animeId = var1_1;
        this.deletedAt = var2_2;
    }

    public final String getAnimeId() {
        return this.animeId;
    }

    private static /* synthetic */ void getAnimeId$annotations() {
    }

    public final String getDeletedAt() {
        return this.deletedAt;
    }

    private static /* synthetic */ void getDeletedAt$annotations() {
    }

    private String component1() {
        return this.animeId;
    }

    private String component2() {
        return this.deletedAt;
    }

    /*
     * WARNING - void declaration
     */
    private static ApiProgressDeletionDto copy(String animeId, String deletedAt) {
        void var1_1;
        String string2;
        Intrinsics.checkNotNullParameter((Object)animeId, (String)"animeId");
        Intrinsics.checkNotNullParameter((Object)deletedAt, (String)"deletedAt");
        return new ApiProgressDeletionDto(string2, (String)var1_1);
    }

    private static /* synthetic */ ApiProgressDeletionDto copy$default$50ba3e30(ApiProgressDeletionDto object, String string2, String string3, int n) {
        if ((n & 1) != 0) {
            string2 = ((ApiProgressDeletionDto)object).animeId;
        }
        if ((n & 2) != 0) {
            string3 = ((ApiProgressDeletionDto)object).deletedAt;
        }
        String string4 = string2;
        string2 = string3;
        object = string4;
        Intrinsics.checkNotNullParameter((Object)string4, (String)"animeId");
        Intrinsics.checkNotNullParameter((Object)string2, (String)"deletedAt");
        return new ApiProgressDeletionDto((String)object, string2);
    }

    public final String toString() {
        return "ApiProgressDeletionDto(animeId=" + this.animeId + ", deletedAt=" + this.deletedAt + ")";
    }

    public final int hashCode() {
        int n = this.animeId.hashCode();
        n = n * 31 + this.deletedAt.hashCode();
        return n;
    }

    public final boolean equals(Object other) {
        ApiProgressDeletionDto apiProgressDeletionDto;
        if (this == other) {
            return true;
        }
        if (!(other instanceof ApiProgressDeletionDto)) {
            return false;
        }
        apiProgressDeletionDto = apiProgressDeletionDto;
        if (!Intrinsics.areEqual((Object)this.animeId, (Object)apiProgressDeletionDto.animeId)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.deletedAt, (Object)apiProgressDeletionDto.deletedAt);
    }

    /*
     * WARNING - void declaration
     */
    @JvmStatic
    public static final /* synthetic */ void write$Self$KawaiiAnimesKMP_composeApp(ApiProgressDeletionDto self, CompositeEncoder output, SerialDescriptor serialDesc) {
        ApiProgressDeletionDto apiProgressDeletionDto;
        void var2_2;
        void var1_1;
        output.encodeStringElement(serialDesc, 0, self.animeId);
        var1_1.encodeStringElement((SerialDescriptor)var2_2, 1, apiProgressDeletionDto.deletedAt);
    }

    /*
     * WARNING - void declaration
     */
    public /* synthetic */ ApiProgressDeletionDto(int seen0, String animeId, String deletedAt) {
        void var3_3;
        void var2_2;
        if (3 != (3 & seen0)) {
            void var1_1;
            PluginExceptionsKt.throwMissingFieldException((int)var1_1, (int)3, (SerialDescriptor)$serializer.INSTANCE.getDescriptor());
        }
        this.animeId = var2_2;
        this.deletedAt = var3_3;
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a8\u0006\u0007"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiProgressDeletionDto$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiProgressDeletionDto;", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        private Companion() {
        }

        public final KSerializer<ApiProgressDeletionDto> serializer() {
            return (KSerializer)$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(byte by) {
            this();
        }
    }
}

