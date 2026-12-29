package com.darkdeveloper.kawaiianimes.data.remote.dto;

import androidx.compose.runtime.internal.StabilityInferred;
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

/* JADX INFO: compiled from: UserDataBackup.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/remote/dto/UserDataBackup.class */
@StabilityInferred(parameters = 1)
@Serializable
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u0000 32\u00020\u0001:\u000223Be\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\b\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\b\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\b¢\u0006\u0004\b\f\u0010\rBu\b\u0010\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\f\u0010\u0011J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00030\bHÆ\u0003J\u000f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00030\bHÆ\u0003J\u000f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00030\bHÆ\u0003J\u000f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00030\bHÆ\u0003Jg\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\b2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\b2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\bHÆ\u0001J\u0014\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010'\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010(\u001a\u00020\u0005HÖ\u0081\u0004J)\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\u00002\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020/H\u0001b\u0002\b1¢\u0006\u0002\b0R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018Ê\u0001\u0002\b5Ê\u0001\f\b6\u0012\b\b7\u0012\u0004\b\u0003\u0010\u0002¨\u00064"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/UserDataBackup;", "", "version", "", "exportedAt", "", "userId", "favorites", "", "views", "watching", "watchLater", "<init>", "(ILjava/lang/String;ILjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IILjava/lang/String;ILjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getVersion", "()I", "getExportedAt", "()Ljava/lang/String;", "getUserId", "getFavorites", "()Ljava/util/List;", "getViews", "getWatching", "getWatchLater", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$KawaiiAnimesKMP_composeApp", "Lkotlin/jvm/JvmStatic;", "$serializer", "Companion", "KawaiiAnimesKMP:composeApp", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class UserDataBackup {
    private final int version;
    private final String exportedAt;
    private final int userId;
    private final List<Integer> favorites;
    private final List<Integer> views;
    private final List<Integer> watching;
    private final List<Integer> watchLater;

    @JvmField
    private static int $stable;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);

    @JvmField
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> {
        return new ArrayListSerializer(IntSerializer.INSTANCE);
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> {
        return new ArrayListSerializer(IntSerializer.INSTANCE);
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> {
        return new ArrayListSerializer(IntSerializer.INSTANCE);
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> {
        return new ArrayListSerializer(IntSerializer.INSTANCE);
    })};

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

    private static UserDataBackup copy(int version, String exportedAt, int userId, List<Integer> favorites, List<Integer> views, List<Integer> watching, List<Integer> watchLater) {
        Intrinsics.checkNotNullParameter(exportedAt, "exportedAt");
        Intrinsics.checkNotNullParameter(favorites, "favorites");
        Intrinsics.checkNotNullParameter(views, "views");
        Intrinsics.checkNotNullParameter(watching, "watching");
        Intrinsics.checkNotNullParameter(watchLater, "watchLater");
        return new UserDataBackup(version, exportedAt, userId, favorites, views, watching, watchLater);
    }

    public final String toString() {
        return "UserDataBackup(version=" + this.version + ", exportedAt=" + this.exportedAt + ", userId=" + this.userId + ", favorites=" + this.favorites + ", views=" + this.views + ", watching=" + this.watching + ", watchLater=" + this.watchLater + ")";
    }

    public final int hashCode() {
        return (((((((((((Integer.hashCode(this.version) * 31) + this.exportedAt.hashCode()) * 31) + Integer.hashCode(this.userId)) * 31) + this.favorites.hashCode()) * 31) + this.views.hashCode()) * 31) + this.watching.hashCode()) * 31) + this.watchLater.hashCode();
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserDataBackup)) {
            return false;
        }
        UserDataBackup userDataBackup = (UserDataBackup) other;
        return this.version == userDataBackup.version && Intrinsics.areEqual(this.exportedAt, userDataBackup.exportedAt) && this.userId == userDataBackup.userId && Intrinsics.areEqual(this.favorites, userDataBackup.favorites) && Intrinsics.areEqual(this.views, userDataBackup.views) && Intrinsics.areEqual(this.watching, userDataBackup.watching) && Intrinsics.areEqual(this.watchLater, userDataBackup.watchLater);
    }

    public UserDataBackup() {
        this(0, (String) null, 0, (List) null, (List) null, (List) null, (List) null, 127);
    }

    /* JADX INFO: compiled from: UserDataBackup.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/remote/dto/UserDataBackup$Companion.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/UserDataBackup$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/UserDataBackup;", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        public /* synthetic */ Companion(byte b) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<UserDataBackup> serializer() {
            return UserDataBackup$$serializer.INSTANCE;
        }
    }

    private UserDataBackup(int version, String exportedAt, int userId, List<Integer> list, List<Integer> list2, List<Integer> list3, List<Integer> list4) {
        Intrinsics.checkNotNullParameter(exportedAt, "exportedAt");
        Intrinsics.checkNotNullParameter(list, "favorites");
        Intrinsics.checkNotNullParameter(list2, "views");
        Intrinsics.checkNotNullParameter(list3, "watching");
        Intrinsics.checkNotNullParameter(list4, "watchLater");
        this.version = version;
        this.exportedAt = exportedAt;
        this.userId = userId;
        this.favorites = list;
        this.views = list2;
        this.watching = list3;
        this.watchLater = list4;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$KawaiiAnimesKMP_composeApp(UserDataBackup self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        boolean z = output.shouldEncodeElementDefault(serialDesc, 0) || self.version != 1;
        if (z) {
            output.encodeIntElement(serialDesc, 0, self.version);
        }
        boolean z2 = output.shouldEncodeElementDefault(serialDesc, 1) || !Intrinsics.areEqual(self.exportedAt, "");
        if (z2) {
            output.encodeStringElement(serialDesc, 1, self.exportedAt);
        }
        boolean z3 = output.shouldEncodeElementDefault(serialDesc, 2) || self.userId != 0;
        if (z3) {
            output.encodeIntElement(serialDesc, 2, self.userId);
        }
        boolean z4 = output.shouldEncodeElementDefault(serialDesc, 3) || !Intrinsics.areEqual(self.favorites, CollectionsKt.emptyList());
        if (z4) {
            output.encodeSerializableElement(serialDesc, 3, (SerializationStrategy) lazyArr[3].getValue(), self.favorites);
        }
        boolean z5 = output.shouldEncodeElementDefault(serialDesc, 4) || !Intrinsics.areEqual(self.views, CollectionsKt.emptyList());
        if (z5) {
            output.encodeSerializableElement(serialDesc, 4, (SerializationStrategy) lazyArr[4].getValue(), self.views);
        }
        boolean z6 = output.shouldEncodeElementDefault(serialDesc, 5) || !Intrinsics.areEqual(self.watching, CollectionsKt.emptyList());
        if (z6) {
            output.encodeSerializableElement(serialDesc, 5, (SerializationStrategy) lazyArr[5].getValue(), self.watching);
        }
        boolean z7 = output.shouldEncodeElementDefault(serialDesc, 6) || !Intrinsics.areEqual(self.watchLater, CollectionsKt.emptyList());
        if (z7) {
            output.encodeSerializableElement(serialDesc, 6, (SerializationStrategy) lazyArr[6].getValue(), self.watchLater);
        }
    }

    public /* synthetic */ UserDataBackup(int seen0, int version, String exportedAt, int userId, List favorites, List views, List watching, List watchLater) {
        if ((0 & seen0) != 0) {
            PluginExceptionsKt.throwMissingFieldException(seen0, 0, UserDataBackup$$serializer.INSTANCE.getDescriptor());
        }
        if ((seen0 & 1) == 0) {
            this.version = 1;
        } else {
            this.version = version;
        }
        if ((seen0 & 2) == 0) {
            this.exportedAt = "";
        } else {
            this.exportedAt = exportedAt;
        }
        if ((seen0 & 4) == 0) {
            this.userId = 0;
        } else {
            this.userId = userId;
        }
        if ((seen0 & 8) == 0) {
            this.favorites = CollectionsKt.emptyList();
        } else {
            this.favorites = favorites;
        }
        if ((seen0 & 16) == 0) {
            this.views = CollectionsKt.emptyList();
        } else {
            this.views = views;
        }
        if ((seen0 & 32) == 0) {
            this.watching = CollectionsKt.emptyList();
        } else {
            this.watching = watching;
        }
        if ((seen0 & 64) == 0) {
            this.watchLater = CollectionsKt.emptyList();
        } else {
            this.watchLater = watchLater;
        }
    }

    private int getVersion() {
        return this.version;
    }

    private /* synthetic */ UserDataBackup(int i, String str, int i2, List list, List list2, List list3, List list4, int i3) {
        this(1, "", 0, CollectionsKt.emptyList(), CollectionsKt.emptyList(), CollectionsKt.emptyList(), CollectionsKt.emptyList());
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

    private static /* synthetic */ UserDataBackup copy$default$64d58a4a(UserDataBackup userDataBackup, int i, String str, int i2, List list, List list2, List list3, List list4, int i3) {
        if ((i3 & 1) != 0) {
            i = userDataBackup.version;
        }
        if ((i3 & 2) != 0) {
            str = userDataBackup.exportedAt;
        }
        if ((i3 & 4) != 0) {
            i2 = userDataBackup.userId;
        }
        if ((i3 & 8) != 0) {
            list = userDataBackup.favorites;
        }
        if ((i3 & 16) != 0) {
            list2 = userDataBackup.views;
        }
        if ((i3 & 32) != 0) {
            list3 = userDataBackup.watching;
        }
        if ((i3 & 64) != 0) {
            list4 = userDataBackup.watchLater;
        }
        String str2 = str;
        List list5 = list;
        List list6 = list2;
        List list7 = list3;
        List list8 = list4;
        Intrinsics.checkNotNullParameter(str2, "exportedAt");
        Intrinsics.checkNotNullParameter(list5, "favorites");
        Intrinsics.checkNotNullParameter(list6, "views");
        Intrinsics.checkNotNullParameter(list7, "watching");
        Intrinsics.checkNotNullParameter(list8, "watchLater");
        return new UserDataBackup(i, str2, i2, list5, list6, list7, list8);
    }
}
