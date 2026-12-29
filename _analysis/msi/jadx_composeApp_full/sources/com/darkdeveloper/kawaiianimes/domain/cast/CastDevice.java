package com.darkdeveloper.kawaiianimes.domain.cast;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CastManager.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/cast/CastDevice.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001:\u0001$BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003JU\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\n\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010!\u001a\u00020\"HÖ\u0081\u0004J\n\u0010#\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000eÊ\u0001\f\b&\u0012\b\b'\u0012\u0004\b\u0003\u0010\u0002¨\u0006%"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/domain/cast/CastDevice;", "", "id", "", "name", "type", "Lcom/darkdeveloper/kawaiianimes/domain/cast/CastDevice$DeviceType;", "manufacturer", "model", "address", "stableId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/darkdeveloper/kawaiianimes/domain/cast/CastDevice$DeviceType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getName", "getType", "()Lcom/darkdeveloper/kawaiianimes/domain/cast/CastDevice$DeviceType;", "getManufacturer", "getModel", "getAddress", "getStableId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "DeviceType", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class CastDevice {
    private final String id;
    private final String name;
    private final DeviceType type;
    private final String manufacturer;
    private final String model;
    private final String address;
    private final String stableId;

    @JvmField
    public static final int $stable = 0;

    private String component1() {
        return this.id;
    }

    private String component2() {
        return this.name;
    }

    private DeviceType component3() {
        return this.type;
    }

    private String component4() {
        return this.manufacturer;
    }

    private String component5() {
        return this.model;
    }

    private String component6() {
        return this.address;
    }

    private String component7() {
        return this.stableId;
    }

    private static CastDevice copy(String id, String name, DeviceType type, String manufacturer, String model, String address, String stableId) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(stableId, "stableId");
        return new CastDevice(id, name, type, manufacturer, model, address, stableId);
    }

    public final String toString() {
        return "CastDevice(id=" + this.id + ", name=" + this.name + ", type=" + this.type + ", manufacturer=" + this.manufacturer + ", model=" + this.model + ", address=" + this.address + ", stableId=" + this.stableId + ")";
    }

    public final int hashCode() {
        return (((((((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.type.hashCode()) * 31) + (this.manufacturer == null ? 0 : this.manufacturer.hashCode())) * 31) + (this.model == null ? 0 : this.model.hashCode())) * 31) + (this.address == null ? 0 : this.address.hashCode())) * 31) + this.stableId.hashCode();
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CastDevice)) {
            return false;
        }
        CastDevice castDevice = (CastDevice) other;
        return Intrinsics.areEqual(this.id, castDevice.id) && Intrinsics.areEqual(this.name, castDevice.name) && this.type == castDevice.type && Intrinsics.areEqual(this.manufacturer, castDevice.manufacturer) && Intrinsics.areEqual(this.model, castDevice.model) && Intrinsics.areEqual(this.address, castDevice.address) && Intrinsics.areEqual(this.stableId, castDevice.stableId);
    }

    public CastDevice(String id, String name, DeviceType type, String manufacturer, String model, String address, String stableId) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(stableId, "stableId");
        this.id = id;
        this.name = name;
        this.type = type;
        this.manufacturer = manufacturer;
        this.model = model;
        this.address = address;
        this.stableId = stableId;
    }

    public /* synthetic */ CastDevice(String str, String str2, DeviceType deviceType, String str3, String str4, String str5, String str6, int i) {
        this(str, str2, deviceType, null, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? null : str5, (i & 64) != 0 ? str : str6);
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final DeviceType getType() {
        return this.type;
    }

    private String getManufacturer() {
        return this.manufacturer;
    }

    public final String getModel() {
        return this.model;
    }

    public final String getAddress() {
        return this.address;
    }

    public final String getStableId() {
        return this.stableId;
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v3 com.darkdeveloper.kawaiianimes.domain.cast.CastDevice$DeviceType[], still in use, count: 1, list:
  (r0v3 com.darkdeveloper.kawaiianimes.domain.cast.CastDevice$DeviceType[]) from 0x0033: INVOKE (r0v3 com.darkdeveloper.kawaiianimes.domain.cast.CastDevice$DeviceType[]) STATIC call: kotlin.enums.EnumEntriesKt.enumEntries(java.lang.Enum[]):kotlin.enums.EnumEntries A[WRAPPED]
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
    	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: compiled from: CastManager.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/cast/CastDevice$DeviceType.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/domain/cast/CastDevice$DeviceType;", "", "<init>", "(Ljava/lang/String;I)V", "CHROMECAST", "DLNA", "KawaiiAnimesKMP:composeApp"})
    public static final class DeviceType {
        CHROMECAST,
        DLNA;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(new DeviceType[]{CHROMECAST, DLNA});

        public static DeviceType[] values() {
            return (DeviceType[]) $VALUES.clone();
        }

        public static DeviceType valueOf(String value) {
            return (DeviceType) Enum.valueOf(DeviceType.class, value);
        }

        private static EnumEntries<DeviceType> getEntries() {
            return $ENTRIES;
        }

        private static final /* synthetic */ DeviceType[] $values() {
            return new DeviceType[]{CHROMECAST, DLNA};
        }

        private DeviceType() {
            super($enum$name, $enum$ordinal);
        }

        static {
        }
    }

    private static /* synthetic */ CastDevice copy$default$7ce2b954(CastDevice castDevice, String str, String str2, DeviceType deviceType, String str3, String str4, String str5, String str6, int i) {
        if ((i & 1) != 0) {
            str = castDevice.id;
        }
        if ((i & 2) != 0) {
            str2 = castDevice.name;
        }
        if ((i & 4) != 0) {
            deviceType = castDevice.type;
        }
        if ((i & 8) != 0) {
            str3 = castDevice.manufacturer;
        }
        if ((i & 16) != 0) {
            str4 = castDevice.model;
        }
        if ((i & 32) != 0) {
            str5 = castDevice.address;
        }
        if ((i & 64) != 0) {
            str6 = castDevice.stableId;
        }
        String str7 = str;
        String str8 = str2;
        DeviceType deviceType2 = deviceType;
        String str9 = str6;
        Intrinsics.checkNotNullParameter(str7, "id");
        Intrinsics.checkNotNullParameter(str8, "name");
        Intrinsics.checkNotNullParameter(deviceType2, "type");
        Intrinsics.checkNotNullParameter(str9, "stableId");
        return new CastDevice(str7, str8, deviceType2, str3, str4, str5, str9);
    }
}
