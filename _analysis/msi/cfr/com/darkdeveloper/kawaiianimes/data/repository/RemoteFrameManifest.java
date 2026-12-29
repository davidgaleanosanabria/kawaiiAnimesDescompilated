/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Lazy
 *  kotlin.LazyKt
 *  kotlin.LazyThreadSafetyMode
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.JvmStatic
 *  kotlin.jvm.internal.Intrinsics
 *  kotlinx.serialization.KSerializer
 *  kotlinx.serialization.Serializable
 *  kotlinx.serialization.SerializationStrategy
 *  kotlinx.serialization.descriptors.SerialDescriptor
 *  kotlinx.serialization.encoding.CompositeEncoder
 *  kotlinx.serialization.internal.ArrayListSerializer
 *  kotlinx.serialization.internal.PluginExceptionsKt
 */
package com.darkdeveloper.kawaiianimes.data.repository;

import com.darkdeveloper.kawaiianimes.data.repository.RemoteFrameEffect;
import com.darkdeveloper.kawaiianimes.data.repository.RemoteFrameEffect$;
import com.darkdeveloper.kawaiianimes.data.repository.RemoteFrameManifest$;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\b\u0083\b\u0018\u0000 +2\u00020\u0001:\u0002*+B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u00a2\u0006\u0004\b\n\u0010\u000bBG\b\u0010\u0012\u0006\u0010\f\u001a\u00020\u0006\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u00a2\u0006\u0004\b\n\u0010\u000fJ\t\u0010\u0017\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0019\u001a\u00020\u0006H\u00c6\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u00c6\u0003J7\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u00c6\u0001J\u0014\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u001f\u001a\u00020\u0006H\u00d6\u0081\u0004J\n\u0010 \u001a\u00020\u0003H\u00d6\u0081\u0004J)\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u00002\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'H\u0001b\u0002\b)\u00a2\u0006\u0002\b(R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016\u00ca\u0001\u0002\b-\u00a8\u0006,"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/repository/RemoteFrameManifest;", "", "id", "", "sha256", "bytes", "", "effects", "", "Lcom/darkdeveloper/kawaiianimes/data/repository/RemoteFrameEffect;", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/util/List;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;ILjava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()Ljava/lang/String;", "getSha256", "getBytes", "()I", "getEffects", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$KawaiiAnimesKMP_composeApp", "Lkotlin/jvm/JvmStatic;", "$serializer", "Companion", "KawaiiAnimesKMP:composeApp", "Lkotlinx/serialization/Serializable;"})
final class RemoteFrameManifest {
    public static final Companion Companion = new Companion(0);
    private final String id;
    private final String sha256;
    private final int bytes;
    private final List<RemoteFrameEffect> effects;
    @JvmField
    private static final Lazy<KSerializer<Object>>[] $childSerializers;

    /*
     * WARNING - void declaration
     */
    private RemoteFrameManifest(String id, String sha256, int bytes, List<RemoteFrameEffect> effects) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)sha256, (String)"sha256");
        Intrinsics.checkNotNullParameter(effects, (String)"effects");
        this.id = var1_1;
        this.sha256 = var2_2;
        this.bytes = var3_3;
        this.effects = effects;
    }

    private /* synthetic */ RemoteFrameManifest(String string2, String string3, int n, List list, int n2) {
        if ((n2 & 8) != 0) {
            list = CollectionsKt.emptyList();
        }
        this(string2, string3, n, list);
    }

    public final String getId() {
        return this.id;
    }

    public final String getSha256() {
        return this.sha256;
    }

    public final int getBytes() {
        return this.bytes;
    }

    public final List<RemoteFrameEffect> getEffects() {
        return this.effects;
    }

    private String component1() {
        return this.id;
    }

    private String component2() {
        return this.sha256;
    }

    private int component3() {
        return this.bytes;
    }

    private List<RemoteFrameEffect> component4() {
        return this.effects;
    }

    /*
     * WARNING - void declaration
     */
    private static RemoteFrameManifest copy(String id, String sha256, int bytes, List<RemoteFrameEffect> effects) {
        void var3_3;
        void var2_2;
        void var1_1;
        String string2;
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)sha256, (String)"sha256");
        Intrinsics.checkNotNullParameter(effects, (String)"effects");
        return new RemoteFrameManifest(string2, (String)var1_1, (int)var2_2, (List<RemoteFrameEffect>)var3_3);
    }

    private static /* synthetic */ RemoteFrameManifest copy$default$42e81462(RemoteFrameManifest object, String string2, String string3, int n, List list, int n2) {
        if ((n2 & 1) != 0) {
            string2 = ((RemoteFrameManifest)object).id;
        }
        if ((n2 & 2) != 0) {
            string3 = ((RemoteFrameManifest)object).sha256;
        }
        if ((n2 & 4) != 0) {
            n = ((RemoteFrameManifest)object).bytes;
        }
        if ((n2 & 8) != 0) {
            list = ((RemoteFrameManifest)object).effects;
        }
        String string4 = string2;
        List<RemoteFrameEffect> list2 = list;
        int n3 = n;
        string2 = string3;
        object = string4;
        Intrinsics.checkNotNullParameter((Object)string4, (String)"id");
        Intrinsics.checkNotNullParameter((Object)string2, (String)"sha256");
        Intrinsics.checkNotNullParameter(list2, (String)"effects");
        return new RemoteFrameManifest((String)object, string2, n3, list2);
    }

    public final String toString() {
        return "RemoteFrameManifest(id=" + this.id + ", sha256=" + this.sha256 + ", bytes=" + this.bytes + ", effects=" + this.effects + ")";
    }

    public final int hashCode() {
        int n = this.id.hashCode();
        n = n * 31 + this.sha256.hashCode();
        n = n * 31 + Integer.hashCode(this.bytes);
        n = n * 31 + ((Object)this.effects).hashCode();
        return n;
    }

    public final boolean equals(Object other) {
        RemoteFrameManifest remoteFrameManifest;
        if (this == other) {
            return true;
        }
        if (!(other instanceof RemoteFrameManifest)) {
            return false;
        }
        remoteFrameManifest = remoteFrameManifest;
        if (!Intrinsics.areEqual((Object)this.id, (Object)remoteFrameManifest.id)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.sha256, (Object)remoteFrameManifest.sha256)) {
            return false;
        }
        if (this.bytes != remoteFrameManifest.bytes) {
            return false;
        }
        return Intrinsics.areEqual(this.effects, remoteFrameManifest.effects);
    }

    /*
     * WARNING - void declaration
     */
    @JvmStatic
    public static final /* synthetic */ void write$Self$KawaiiAnimesKMP_composeApp(RemoteFrameManifest self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArray = $childSerializers;
        output.encodeStringElement(serialDesc, 0, self.id);
        output.encodeStringElement(serialDesc, 1, self.sha256);
        output.encodeIntElement(serialDesc, 2, self.bytes);
        if (output.shouldEncodeElementDefault(serialDesc, 3) ? true : !Intrinsics.areEqual(self.effects, (Object)CollectionsKt.emptyList())) {
            RemoteFrameManifest remoteFrameManifest;
            void var2_2;
            void var1_1;
            var1_1.encodeSerializableElement((SerialDescriptor)var2_2, 3, (SerializationStrategy)lazyArray[3].getValue(), remoteFrameManifest.effects);
        }
    }

    /*
     * WARNING - void declaration
     */
    public /* synthetic */ RemoteFrameManifest(int seen0, String id, String sha256, int bytes, List effects) {
        void var1_1;
        void var3_3;
        void var2_2;
        if (7 != (7 & seen0)) {
            PluginExceptionsKt.throwMissingFieldException((int)seen0, (int)7, (SerialDescriptor)$serializer.INSTANCE.getDescriptor());
        }
        this.id = var2_2;
        this.sha256 = var3_3;
        this.bytes = bytes;
        if ((var1_1 & 8) == 0) {
            this.effects = CollectionsKt.emptyList();
            return;
        }
        this.effects = effects;
    }

    public static final /* synthetic */ Lazy[] access$get$childSerializers$cp() {
        return $childSerializers;
    }

    static {
        Lazy[] lazyArray = new Lazy[4];
        Lazy[] lazyArray2 = lazyArray;
        lazyArray[0] = null;
        lazyArray2[1] = null;
        lazyArray2[2] = null;
        lazyArray2[3] = LazyKt.lazy((LazyThreadSafetyMode)LazyThreadSafetyMode.PUBLICATION, () -> (KSerializer)new ArrayListSerializer((KSerializer)RemoteFrameEffect$.serializer.INSTANCE));
        $childSerializers = lazyArray2;
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a8\u0006\u0007"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/repository/RemoteFrameManifest$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/darkdeveloper/kawaiianimes/data/repository/RemoteFrameManifest;", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        private Companion() {
        }

        public final KSerializer<RemoteFrameManifest> serializer() {
            return (KSerializer)$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(byte by) {
            this();
        }
    }
}

