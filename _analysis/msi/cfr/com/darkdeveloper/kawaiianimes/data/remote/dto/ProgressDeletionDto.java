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
import com.darkdeveloper.kawaiianimes.data.remote.dto.ProgressDeletionDto$;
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
@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u0000 \"2\u00020\u0001:\u0002!\"B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007B-\b\u0010\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u00a2\u0006\u0004\b\u0006\u0010\u000bJ\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0003H\u00d6\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0005H\u00d6\u0081\u0004J)\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0001b\u0002\b \u00a2\u0006\u0002\b\u001fR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f\u00ca\u0001\u0002\b$\u00ca\u0001\f\b%\u0012\b\b&\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006#"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ProgressDeletionDto;", "", "animeId", "", "deletedAt", "", "<init>", "(ILjava/lang/String;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IILjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getAnimeId", "()I", "getDeletedAt", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$KawaiiAnimesKMP_composeApp", "Lkotlin/jvm/JvmStatic;", "$serializer", "Companion", "KawaiiAnimesKMP:composeApp", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class ProgressDeletionDto {
    public static final Companion Companion = new Companion(0);
    private final int animeId;
    private final String deletedAt;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    public ProgressDeletionDto(int animeId, String deletedAt) {
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)deletedAt, (String)"deletedAt");
        this.animeId = var1_1;
        this.deletedAt = var2_2;
    }

    public final int getAnimeId() {
        return this.animeId;
    }

    public final String getDeletedAt() {
        return this.deletedAt;
    }

    private int component1() {
        return this.animeId;
    }

    private String component2() {
        return this.deletedAt;
    }

    /*
     * WARNING - void declaration
     */
    private static ProgressDeletionDto copy(int animeId, String deletedAt) {
        void var1_1;
        int n;
        Intrinsics.checkNotNullParameter((Object)deletedAt, (String)"deletedAt");
        return new ProgressDeletionDto(n, (String)var1_1);
    }

    private static /* synthetic */ ProgressDeletionDto copy$default$15afda4f(ProgressDeletionDto progressDeletionDto, int n, String string2, int n2) {
        if ((n2 & 1) != 0) {
            n = progressDeletionDto.animeId;
        }
        if ((n2 & 2) != 0) {
            string2 = progressDeletionDto.deletedAt;
        }
        String string3 = string2;
        int n3 = n;
        Intrinsics.checkNotNullParameter((Object)string3, (String)"deletedAt");
        return new ProgressDeletionDto(n3, string3);
    }

    public final String toString() {
        return "ProgressDeletionDto(animeId=" + this.animeId + ", deletedAt=" + this.deletedAt + ")";
    }

    public final int hashCode() {
        int n = Integer.hashCode(this.animeId);
        n = n * 31 + this.deletedAt.hashCode();
        return n;
    }

    public final boolean equals(Object other) {
        ProgressDeletionDto progressDeletionDto;
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProgressDeletionDto)) {
            return false;
        }
        progressDeletionDto = progressDeletionDto;
        if (this.animeId != progressDeletionDto.animeId) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.deletedAt, (Object)progressDeletionDto.deletedAt);
    }

    /*
     * WARNING - void declaration
     */
    @JvmStatic
    public static final /* synthetic */ void write$Self$KawaiiAnimesKMP_composeApp(ProgressDeletionDto self, CompositeEncoder output, SerialDescriptor serialDesc) {
        ProgressDeletionDto progressDeletionDto;
        void var2_2;
        void var1_1;
        output.encodeIntElement(serialDesc, 0, self.animeId);
        var1_1.encodeStringElement((SerialDescriptor)var2_2, 1, progressDeletionDto.deletedAt);
    }

    /*
     * WARNING - void declaration
     */
    public /* synthetic */ ProgressDeletionDto(int seen0, int animeId, String deletedAt) {
        void var3_3;
        void var2_2;
        if (3 != (3 & seen0)) {
            void var1_1;
            PluginExceptionsKt.throwMissingFieldException((int)var1_1, (int)3, (SerialDescriptor)$serializer.INSTANCE.getDescriptor());
        }
        this.animeId = var2_2;
        this.deletedAt = var3_3;
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a8\u0006\u0007"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ProgressDeletionDto$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ProgressDeletionDto;", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        private Companion() {
        }

        public final KSerializer<ProgressDeletionDto> serializer() {
            return (KSerializer)$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(byte by) {
            this();
        }
    }
}

