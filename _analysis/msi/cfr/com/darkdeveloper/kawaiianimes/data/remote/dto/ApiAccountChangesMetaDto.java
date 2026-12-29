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
import com.darkdeveloper.kawaiianimes.data.remote.dto.ApiAccountChangesMetaDto$;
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
@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u0000 ,2\u00020\u0001:\u0002+,B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0007\u0010\bB7\b\u0010\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u00a2\u0006\u0004\b\u0007\u0010\rJ\t\u0010\u001a\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001b\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u001c\u001a\u00020\u0003H\u00c6\u0003J'\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003H\u00c6\u0001J\u0014\u0010\u001e\u001a\u00020\u00052\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010 \u001a\u00020\nH\u00d6\u0081\u0004J\n\u0010!\u001a\u00020\u0003H\u00d6\u0081\u0004J)\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u00002\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(H\u0001b\u0002\b*\u00a2\u0006\u0002\b)R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR*\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004r\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u00a2\u0006\u000e\n\u0000\u0012\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R*\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0019\u00a2\u0006\u000e\n\u0000\u0012\u0004\b\u0017\u0010\u0011\u001a\u0004\b\u0018\u0010\u000f\u00ca\u0001\u0002\b.\u00ca\u0001\f\b/\u0012\b\b0\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006-"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiAccountChangesMetaDto;", "", "revision", "", "hasMore", "", "nextCursor", "<init>", "(Ljava/lang/String;ZLjava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;ZLjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getRevision", "()Ljava/lang/String;", "getHasMore$annotations", "()V", "getHasMore", "()Z", "Lkotlinx/serialization/SerialName;", "value", "has_more", "getNextCursor$annotations", "getNextCursor", "next_cursor", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$KawaiiAnimesKMP_composeApp", "Lkotlin/jvm/JvmStatic;", "$serializer", "Companion", "KawaiiAnimesKMP:composeApp", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class ApiAccountChangesMetaDto {
    public static final Companion Companion = new Companion(0);
    private final String revision;
    private final boolean hasMore;
    private final String nextCursor;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    private ApiAccountChangesMetaDto(String revision, boolean hasMore, String nextCursor) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)revision, (String)"revision");
        Intrinsics.checkNotNullParameter((Object)nextCursor, (String)"nextCursor");
        this.revision = var1_1;
        this.hasMore = var2_2;
        this.nextCursor = var3_3;
    }

    private String getRevision() {
        return this.revision;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    private static /* synthetic */ void getHasMore$annotations() {
    }

    public final String getNextCursor() {
        return this.nextCursor;
    }

    private static /* synthetic */ void getNextCursor$annotations() {
    }

    private String component1() {
        return this.revision;
    }

    private boolean component2() {
        return this.hasMore;
    }

    private String component3() {
        return this.nextCursor;
    }

    /*
     * WARNING - void declaration
     */
    private static ApiAccountChangesMetaDto copy(String revision, boolean hasMore, String nextCursor) {
        void var2_2;
        void var1_1;
        String string2;
        Intrinsics.checkNotNullParameter((Object)revision, (String)"revision");
        Intrinsics.checkNotNullParameter((Object)nextCursor, (String)"nextCursor");
        return new ApiAccountChangesMetaDto(string2, (boolean)var1_1, (String)var2_2);
    }

    private static /* synthetic */ ApiAccountChangesMetaDto copy$default$72556d62(ApiAccountChangesMetaDto object, String string2, boolean bl, String string3, int n) {
        if ((n & 1) != 0) {
            string2 = ((ApiAccountChangesMetaDto)object).revision;
        }
        if ((n & 2) != 0) {
            bl = ((ApiAccountChangesMetaDto)object).hasMore;
        }
        if ((n & 4) != 0) {
            string3 = ((ApiAccountChangesMetaDto)object).nextCursor;
        }
        String string4 = string3;
        boolean bl2 = bl;
        object = string2;
        Intrinsics.checkNotNullParameter((Object)object, (String)"revision");
        Intrinsics.checkNotNullParameter((Object)string4, (String)"nextCursor");
        return new ApiAccountChangesMetaDto((String)object, bl2, string4);
    }

    public final String toString() {
        return "ApiAccountChangesMetaDto(revision=" + this.revision + ", hasMore=" + this.hasMore + ", nextCursor=" + this.nextCursor + ")";
    }

    public final int hashCode() {
        int n = this.revision.hashCode();
        n = n * 31 + Boolean.hashCode(this.hasMore);
        n = n * 31 + this.nextCursor.hashCode();
        return n;
    }

    public final boolean equals(Object other) {
        ApiAccountChangesMetaDto apiAccountChangesMetaDto;
        if (this == other) {
            return true;
        }
        if (!(other instanceof ApiAccountChangesMetaDto)) {
            return false;
        }
        apiAccountChangesMetaDto = apiAccountChangesMetaDto;
        if (!Intrinsics.areEqual((Object)this.revision, (Object)apiAccountChangesMetaDto.revision)) {
            return false;
        }
        if (this.hasMore != apiAccountChangesMetaDto.hasMore) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.nextCursor, (Object)apiAccountChangesMetaDto.nextCursor);
    }

    /*
     * WARNING - void declaration
     */
    @JvmStatic
    public static final /* synthetic */ void write$Self$KawaiiAnimesKMP_composeApp(ApiAccountChangesMetaDto self, CompositeEncoder output, SerialDescriptor serialDesc) {
        ApiAccountChangesMetaDto apiAccountChangesMetaDto;
        void var2_2;
        void var1_1;
        output.encodeStringElement(serialDesc, 0, self.revision);
        output.encodeBooleanElement(serialDesc, 1, self.hasMore);
        var1_1.encodeStringElement((SerialDescriptor)var2_2, 2, apiAccountChangesMetaDto.nextCursor);
    }

    /*
     * WARNING - void declaration
     */
    public /* synthetic */ ApiAccountChangesMetaDto(int seen0, String revision, boolean hasMore, String nextCursor) {
        void var3_3;
        void var2_2;
        if (7 != (7 & seen0)) {
            void var1_1;
            PluginExceptionsKt.throwMissingFieldException((int)var1_1, (int)7, (SerialDescriptor)$serializer.INSTANCE.getDescriptor());
        }
        this.revision = var2_2;
        this.hasMore = var3_3;
        this.nextCursor = nextCursor;
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a8\u0006\u0007"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiAccountChangesMetaDto$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiAccountChangesMetaDto;", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        private Companion() {
        }

        public final KSerializer<ApiAccountChangesMetaDto> serializer() {
            return (KSerializer)$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(byte by) {
            this();
        }
    }
}

