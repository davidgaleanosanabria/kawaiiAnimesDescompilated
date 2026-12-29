package com.darkdeveloper.kawaiianimes.data.repository;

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

/* JADX INFO: compiled from: RemoteProfileFrames.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/RemoteFrameManifest.class */
@Serializable
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\b\u0083\b\u0018\u0000 +2\u00020\u0001:\u0002*+B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000bBG\b\u0010\u0012\u0006\u0010\f\u001a\u00020\u0006\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\n\u0010\u000fJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0006HÆ\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J7\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0001J\u0014\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001f\u001a\u00020\u0006HÖ\u0081\u0004J\n\u0010 \u001a\u00020\u0003HÖ\u0081\u0004J)\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u00002\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'H\u0001b\u0002\b)¢\u0006\u0002\b(R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016Ê\u0001\u0002\b-¨\u0006,"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/repository/RemoteFrameManifest;", "", "id", "", "sha256", "bytes", "", "effects", "", "Lcom/darkdeveloper/kawaiianimes/data/repository/RemoteFrameEffect;", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/util/List;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;ILjava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()Ljava/lang/String;", "getSha256", "getBytes", "()I", "getEffects", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$KawaiiAnimesKMP_composeApp", "Lkotlin/jvm/JvmStatic;", "$serializer", "Companion", "KawaiiAnimesKMP:composeApp", "Lkotlinx/serialization/Serializable;"})
final /* data */ class RemoteFrameManifest {
    private final String id;
    private final String sha256;
    private final int bytes;
    private final List<RemoteFrameEffect> effects;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);

    @JvmField
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> {
        return new ArrayListSerializer(RemoteFrameEffect$$serializer.INSTANCE);
    })};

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

    private static RemoteFrameManifest copy(String id, String sha256, int bytes, List<RemoteFrameEffect> effects) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(sha256, "sha256");
        Intrinsics.checkNotNullParameter(effects, "effects");
        return new RemoteFrameManifest(id, sha256, bytes, effects);
    }

    public final String toString() {
        return "RemoteFrameManifest(id=" + this.id + ", sha256=" + this.sha256 + ", bytes=" + this.bytes + ", effects=" + this.effects + ")";
    }

    public final int hashCode() {
        return (((((this.id.hashCode() * 31) + this.sha256.hashCode()) * 31) + Integer.hashCode(this.bytes)) * 31) + this.effects.hashCode();
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RemoteFrameManifest)) {
            return false;
        }
        RemoteFrameManifest remoteFrameManifest = (RemoteFrameManifest) other;
        return Intrinsics.areEqual(this.id, remoteFrameManifest.id) && Intrinsics.areEqual(this.sha256, remoteFrameManifest.sha256) && this.bytes == remoteFrameManifest.bytes && Intrinsics.areEqual(this.effects, remoteFrameManifest.effects);
    }

    /* JADX INFO: compiled from: RemoteProfileFrames.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/RemoteFrameManifest$Companion.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/repository/RemoteFrameManifest$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/darkdeveloper/kawaiianimes/data/repository/RemoteFrameManifest;", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        public /* synthetic */ Companion(byte b) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<RemoteFrameManifest> serializer() {
            return RemoteFrameManifest$$serializer.INSTANCE;
        }
    }

    private RemoteFrameManifest(String id, String sha256, int bytes, List<RemoteFrameEffect> list) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(sha256, "sha256");
        Intrinsics.checkNotNullParameter(list, "effects");
        this.id = id;
        this.sha256 = sha256;
        this.bytes = bytes;
        this.effects = list;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$KawaiiAnimesKMP_composeApp(RemoteFrameManifest self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeStringElement(serialDesc, 0, self.id);
        output.encodeStringElement(serialDesc, 1, self.sha256);
        output.encodeIntElement(serialDesc, 2, self.bytes);
        boolean z = output.shouldEncodeElementDefault(serialDesc, 3) || !Intrinsics.areEqual(self.effects, CollectionsKt.emptyList());
        if (z) {
            output.encodeSerializableElement(serialDesc, 3, (SerializationStrategy) lazyArr[3].getValue(), self.effects);
        }
    }

    public /* synthetic */ RemoteFrameManifest(int seen0, String id, String sha256, int bytes, List effects) {
        if (7 != (7 & seen0)) {
            PluginExceptionsKt.throwMissingFieldException(seen0, 7, RemoteFrameManifest$$serializer.INSTANCE.getDescriptor());
        }
        this.id = id;
        this.sha256 = sha256;
        this.bytes = bytes;
        if ((seen0 & 8) == 0) {
            this.effects = CollectionsKt.emptyList();
        } else {
            this.effects = effects;
        }
    }

    private /* synthetic */ RemoteFrameManifest(String str, String str2, int i, List list, int i2) {
        this(str, str2, i, (i2 & 8) != 0 ? CollectionsKt.emptyList() : list);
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

    private static /* synthetic */ RemoteFrameManifest copy$default$42e81462(RemoteFrameManifest remoteFrameManifest, String str, String str2, int i, List list, int i2) {
        if ((i2 & 1) != 0) {
            str = remoteFrameManifest.id;
        }
        if ((i2 & 2) != 0) {
            str2 = remoteFrameManifest.sha256;
        }
        if ((i2 & 4) != 0) {
            i = remoteFrameManifest.bytes;
        }
        if ((i2 & 8) != 0) {
            list = remoteFrameManifest.effects;
        }
        String str3 = str;
        String str4 = str2;
        List list2 = list;
        Intrinsics.checkNotNullParameter(str3, "id");
        Intrinsics.checkNotNullParameter(str4, "sha256");
        Intrinsics.checkNotNullParameter(list2, "effects");
        return new RemoteFrameManifest(str3, str4, i, list2);
    }
}
