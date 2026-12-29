/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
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
 *  kotlinx.serialization.internal.IntSerializer
 *  kotlinx.serialization.internal.PluginExceptionsKt
 */
package com.darkdeveloper.kawaiianimes.data.remote.dto;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.data.remote.dto.UserDataBackup$;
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
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u0000 32\u00020\u0001:\u000223Be\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\b\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\b\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\b\u00a2\u0006\u0004\b\f\u0010\rBu\b\u0010\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u00a2\u0006\u0004\b\f\u0010\u0011J\t\u0010\u001c\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001d\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u001e\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00030\bH\u00c6\u0003J\u000f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00030\bH\u00c6\u0003J\u000f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00030\bH\u00c6\u0003J\u000f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00030\bH\u00c6\u0003Jg\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\b2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\b2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\bH\u00c6\u0001J\u0014\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010'\u001a\u00020\u0003H\u00d6\u0081\u0004J\n\u0010(\u001a\u00020\u0005H\u00d6\u0081\u0004J)\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\u00002\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020/H\u0001b\u0002\b1\u00a2\u0006\u0002\b0R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018\u00ca\u0001\u0002\b5\u00ca\u0001\f\b6\u0012\b\b7\u0012\u0004\b\u0003\u0010\u0002\u00a8\u00064"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/UserDataBackup;", "", "version", "", "exportedAt", "", "userId", "favorites", "", "views", "watching", "watchLater", "<init>", "(ILjava/lang/String;ILjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IILjava/lang/String;ILjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getVersion", "()I", "getExportedAt", "()Ljava/lang/String;", "getUserId", "getFavorites", "()Ljava/util/List;", "getViews", "getWatching", "getWatchLater", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$KawaiiAnimesKMP_composeApp", "Lkotlin/jvm/JvmStatic;", "$serializer", "Companion", "KawaiiAnimesKMP:composeApp", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class UserDataBackup {
    public static final Companion Companion = new Companion(0);
    private final int version;
    private final String exportedAt;
    private final int userId;
    private final List<Integer> favorites;
    private final List<Integer> views;
    private final List<Integer> watching;
    private final List<Integer> watchLater;
    @JvmField
    private static int $stable;
    @JvmField
    private static final Lazy<KSerializer<Object>>[] $childSerializers;

    /*
     * WARNING - void declaration
     */
    private UserDataBackup(int version, String exportedAt, int userId, List<Integer> favorites, List<Integer> views, List<Integer> watching2, List<Integer> watchLater) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)exportedAt, (String)"exportedAt");
        Intrinsics.checkNotNullParameter(favorites, (String)"favorites");
        Intrinsics.checkNotNullParameter(views, (String)"views");
        Intrinsics.checkNotNullParameter(watching2, (String)"watching");
        Intrinsics.checkNotNullParameter(watchLater, (String)"watchLater");
        this.version = var1_1;
        this.exportedAt = var2_2;
        this.userId = var3_3;
        this.favorites = favorites;
        this.views = views;
        this.watching = watching2;
        this.watchLater = watchLater;
    }

    private /* synthetic */ UserDataBackup(int n, String string2, int n2, List list, List list2, List list3, List list4, int n3) {
        string2 = "";
        list = CollectionsKt.emptyList();
        list2 = CollectionsKt.emptyList();
        list3 = CollectionsKt.emptyList();
        list4 = CollectionsKt.emptyList();
        this(1, string2, 0, list, list2, list3, list4);
    }

    private int getVersion() {
        return this.version;
    }

    private String getExportedAt() {
        return this.exportedAt;
    }

    private int getUserId() {
        return this.userId;
    }

    private List<Integer> getFavorites() {
        return this.favorites;
    }

    private List<Integer> getViews() {
        return this.views;
    }

    private List<Integer> getWatching() {
        return this.watching;
    }

    private List<Integer> getWatchLater() {
        return this.watchLater;
    }

    private int component1() {
        return this.version;
    }

    private String component2() {
        return this.exportedAt;
    }

    private int component3() {
        return this.userId;
    }

    private List<Integer> component4() {
        return this.favorites;
    }

    private List<Integer> component5() {
        return this.views;
    }

    private List<Integer> component6() {
        return this.watching;
    }

    private List<Integer> component7() {
        return this.watchLater;
    }

    /*
     * WARNING - void declaration
     */
    private static UserDataBackup copy(int version, String exportedAt, int userId, List<Integer> favorites, List<Integer> views, List<Integer> watching2, List<Integer> watchLater) {
        void var3_3;
        void var2_2;
        void var1_1;
        int n;
        Intrinsics.checkNotNullParameter((Object)exportedAt, (String)"exportedAt");
        Intrinsics.checkNotNullParameter(favorites, (String)"favorites");
        Intrinsics.checkNotNullParameter(views, (String)"views");
        Intrinsics.checkNotNullParameter(watching2, (String)"watching");
        Intrinsics.checkNotNullParameter(watchLater, (String)"watchLater");
        return new UserDataBackup(n, (String)var1_1, (int)var2_2, (List<Integer>)var3_3, views, watching2, watchLater);
    }

    private static /* synthetic */ UserDataBackup copy$default$64d58a4a(UserDataBackup userDataBackup, int n, String string2, int n2, List list, List list2, List list3, List list4, int n3) {
        if ((n3 & 1) != 0) {
            n = userDataBackup.version;
        }
        if ((n3 & 2) != 0) {
            string2 = userDataBackup.exportedAt;
        }
        if ((n3 & 4) != 0) {
            n2 = userDataBackup.userId;
        }
        if ((n3 & 8) != 0) {
            list = userDataBackup.favorites;
        }
        if ((n3 & 0x10) != 0) {
            list2 = userDataBackup.views;
        }
        if ((n3 & 0x20) != 0) {
            list3 = userDataBackup.watching;
        }
        if ((n3 & 0x40) != 0) {
            list4 = userDataBackup.watchLater;
        }
        List<Integer> list5 = list;
        List<Integer> list6 = list2;
        List<Integer> list7 = list3;
        list3 = list4;
        list2 = list7;
        list = list6;
        List<Integer> list8 = list5;
        int n4 = n2;
        String string3 = string2;
        int n5 = n;
        Intrinsics.checkNotNullParameter((Object)string3, (String)"exportedAt");
        Intrinsics.checkNotNullParameter(list8, (String)"favorites");
        Intrinsics.checkNotNullParameter(list, (String)"views");
        Intrinsics.checkNotNullParameter(list2, (String)"watching");
        Intrinsics.checkNotNullParameter(list3, (String)"watchLater");
        return new UserDataBackup(n5, string3, n4, list8, list, list2, list3);
    }

    public final String toString() {
        return "UserDataBackup(version=" + this.version + ", exportedAt=" + this.exportedAt + ", userId=" + this.userId + ", favorites=" + this.favorites + ", views=" + this.views + ", watching=" + this.watching + ", watchLater=" + this.watchLater + ")";
    }

    public final int hashCode() {
        int n = Integer.hashCode(this.version);
        n = n * 31 + this.exportedAt.hashCode();
        n = n * 31 + Integer.hashCode(this.userId);
        n = n * 31 + ((Object)this.favorites).hashCode();
        n = n * 31 + ((Object)this.views).hashCode();
        n = n * 31 + ((Object)this.watching).hashCode();
        n = n * 31 + ((Object)this.watchLater).hashCode();
        return n;
    }

    public final boolean equals(Object other) {
        UserDataBackup userDataBackup;
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserDataBackup)) {
            return false;
        }
        userDataBackup = userDataBackup;
        if (this.version != userDataBackup.version) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.exportedAt, (Object)userDataBackup.exportedAt)) {
            return false;
        }
        if (this.userId != userDataBackup.userId) {
            return false;
        }
        if (!Intrinsics.areEqual(this.favorites, userDataBackup.favorites)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.views, userDataBackup.views)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.watching, userDataBackup.watching)) {
            return false;
        }
        return Intrinsics.areEqual(this.watchLater, userDataBackup.watchLater);
    }

    /*
     * WARNING - void declaration
     */
    @JvmStatic
    public static final /* synthetic */ void write$Self$KawaiiAnimesKMP_composeApp(UserDataBackup self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArray = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) ? true : self.version != 1) {
            output.encodeIntElement(serialDesc, 0, self.version);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) ? true : !Intrinsics.areEqual((Object)self.exportedAt, (Object)"")) {
            output.encodeStringElement(serialDesc, 1, self.exportedAt);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) ? true : self.userId != 0) {
            output.encodeIntElement(serialDesc, 2, self.userId);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) ? true : !Intrinsics.areEqual(self.favorites, (Object)CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 3, (SerializationStrategy)lazyArray[3].getValue(), self.favorites);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) ? true : !Intrinsics.areEqual(self.views, (Object)CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 4, (SerializationStrategy)lazyArray[4].getValue(), self.views);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) ? true : !Intrinsics.areEqual(self.watching, (Object)CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 5, (SerializationStrategy)lazyArray[5].getValue(), self.watching);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) ? true : !Intrinsics.areEqual(self.watchLater, (Object)CollectionsKt.emptyList())) {
            UserDataBackup userDataBackup;
            void var2_2;
            void var1_1;
            var1_1.encodeSerializableElement((SerialDescriptor)var2_2, 6, (SerializationStrategy)lazyArray[6].getValue(), userDataBackup.watchLater);
        }
    }

    /*
     * WARNING - void declaration
     */
    public /* synthetic */ UserDataBackup(int seen0, int version, String exportedAt, int userId, List favorites, List views, List watching2, List watchLater) {
        void var1_1;
        void var3_3;
        void var2_2;
        if ((0 & seen0) != 0) {
            PluginExceptionsKt.throwMissingFieldException((int)seen0, (int)0, (SerialDescriptor)$serializer.INSTANCE.getDescriptor());
        }
        this.version = (seen0 & 1) == 0 ? 1 : var2_2;
        this.exportedAt = (seen0 & 2) == 0 ? "" : var3_3;
        this.userId = (seen0 & 4) == 0 ? 0 : userId;
        this.favorites = (seen0 & 8) == 0 ? CollectionsKt.emptyList() : favorites;
        this.views = (seen0 & 0x10) == 0 ? CollectionsKt.emptyList() : views;
        this.watching = (seen0 & 0x20) == 0 ? CollectionsKt.emptyList() : watching2;
        if ((var1_1 & 0x40) == 0) {
            this.watchLater = CollectionsKt.emptyList();
            return;
        }
        this.watchLater = watchLater;
    }

    public UserDataBackup() {
        this(0, null, 0, null, null, null, null, 127);
    }

    public static final /* synthetic */ Lazy[] access$get$childSerializers$cp() {
        return $childSerializers;
    }

    static {
        Lazy[] lazyArray = new Lazy[7];
        Lazy[] lazyArray2 = lazyArray;
        lazyArray[0] = null;
        lazyArray2[1] = null;
        lazyArray2[2] = null;
        lazyArray2[3] = LazyKt.lazy((LazyThreadSafetyMode)LazyThreadSafetyMode.PUBLICATION, () -> (KSerializer)new ArrayListSerializer((KSerializer)IntSerializer.INSTANCE));
        lazyArray2[4] = LazyKt.lazy((LazyThreadSafetyMode)LazyThreadSafetyMode.PUBLICATION, () -> (KSerializer)new ArrayListSerializer((KSerializer)IntSerializer.INSTANCE));
        lazyArray2[5] = LazyKt.lazy((LazyThreadSafetyMode)LazyThreadSafetyMode.PUBLICATION, () -> (KSerializer)new ArrayListSerializer((KSerializer)IntSerializer.INSTANCE));
        lazyArray2[6] = LazyKt.lazy((LazyThreadSafetyMode)LazyThreadSafetyMode.PUBLICATION, () -> (KSerializer)new ArrayListSerializer((KSerializer)IntSerializer.INSTANCE));
        $childSerializers = lazyArray2;
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a8\u0006\u0007"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/UserDataBackup$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/UserDataBackup;", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        private Companion() {
        }

        public final KSerializer<UserDataBackup> serializer() {
            return (KSerializer)$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(byte by) {
            this();
        }
    }
}

