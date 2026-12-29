/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.domain.cast;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001:\u0001$BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u00a2\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0006H\u00c6\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010\u001c\u001a\u00020\u0003H\u00c6\u0003JU\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\n\u001a\u00020\u0003H\u00c6\u0001J\u0014\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010!\u001a\u00020\"H\u00d6\u0081\u0004J\n\u0010#\u001a\u00020\u0003H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0011\u0010\n\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e\u00ca\u0001\f\b&\u0012\b\b'\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006%"}, d2={"Lcom/darkdeveloper/kawaiianimes/domain/cast/CastDevice;", "", "id", "", "name", "type", "Lcom/darkdeveloper/kawaiianimes/domain/cast/CastDevice$DeviceType;", "manufacturer", "model", "address", "stableId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/darkdeveloper/kawaiianimes/domain/cast/CastDevice$DeviceType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getName", "getType", "()Lcom/darkdeveloper/kawaiianimes/domain/cast/CastDevice$DeviceType;", "getManufacturer", "getModel", "getAddress", "getStableId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "DeviceType", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class CastDevice {
    private final String id;
    private final String name;
    private final DeviceType type;
    private final String manufacturer;
    private final String model;
    private final String address;
    private final String stableId;
    @JvmField
    public static final int $stable;

    /*
     * WARNING - void declaration
     */
    public CastDevice(String id, String name, DeviceType type, String manufacturer, String model, String address, String stableId) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)((Object)type), (String)"type");
        Intrinsics.checkNotNullParameter((Object)stableId, (String)"stableId");
        this.id = var1_1;
        this.name = var2_2;
        this.type = var3_3;
        this.manufacturer = manufacturer;
        this.model = model;
        this.address = address;
        this.stableId = stableId;
    }

    public /* synthetic */ CastDevice(String string2, String string3, DeviceType deviceType, String string4, String string5, String string6, String string7, int n) {
        if ((n & 0x10) != 0) {
            string5 = null;
        }
        if ((n & 0x20) != 0) {
            string6 = null;
        }
        if ((n & 0x40) != 0) {
            string7 = string2;
        }
        this(string2, string3, deviceType, null, string5, string6, string7);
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

    /*
     * WARNING - void declaration
     */
    private static CastDevice copy(String id, String name, DeviceType type, String manufacturer, String model, String address, String stableId) {
        void var3_3;
        void var2_2;
        void var1_1;
        String string2;
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)((Object)type), (String)"type");
        Intrinsics.checkNotNullParameter((Object)stableId, (String)"stableId");
        return new CastDevice(string2, (String)var1_1, (DeviceType)var2_2, (String)var3_3, model, address, stableId);
    }

    private static /* synthetic */ CastDevice copy$default$7ce2b954(CastDevice object, String string2, String object2, DeviceType object3, String string3, String string4, String string5, String string6, int n) {
        if ((n & 1) != 0) {
            string2 = ((CastDevice)object).id;
        }
        if ((n & 2) != 0) {
            object2 = ((CastDevice)object).name;
        }
        if ((n & 4) != 0) {
            object3 = ((CastDevice)object).type;
        }
        if ((n & 8) != 0) {
            string3 = ((CastDevice)object).manufacturer;
        }
        if ((n & 0x10) != 0) {
            string4 = ((CastDevice)object).model;
        }
        if ((n & 0x20) != 0) {
            string5 = ((CastDevice)object).address;
        }
        if ((n & 0x40) != 0) {
            string6 = ((CastDevice)object).stableId;
        }
        String string7 = string2;
        String string8 = object2;
        DeviceType deviceType = object3;
        String string9 = string3;
        String string10 = string4;
        String string11 = string5;
        string5 = string6;
        string4 = string11;
        string3 = string10;
        object3 = string9;
        object2 = deviceType;
        string2 = string8;
        object = string7;
        Intrinsics.checkNotNullParameter((Object)string7, (String)"id");
        Intrinsics.checkNotNullParameter((Object)string2, (String)"name");
        Intrinsics.checkNotNullParameter((Object)object2, (String)"type");
        Intrinsics.checkNotNullParameter((Object)string5, (String)"stableId");
        return new CastDevice((String)object, string2, (DeviceType)((Object)object2), (String)object3, string3, string4, string5);
    }

    public final String toString() {
        return "CastDevice(id=" + this.id + ", name=" + this.name + ", type=" + this.type + ", manufacturer=" + this.manufacturer + ", model=" + this.model + ", address=" + this.address + ", stableId=" + this.stableId + ")";
    }

    public final int hashCode() {
        int n = this.id.hashCode();
        n = n * 31 + this.name.hashCode();
        n = n * 31 + this.type.hashCode();
        n = n * 31 + (this.manufacturer == null ? 0 : this.manufacturer.hashCode());
        n = n * 31 + (this.model == null ? 0 : this.model.hashCode());
        n = n * 31 + (this.address == null ? 0 : this.address.hashCode());
        n = n * 31 + this.stableId.hashCode();
        return n;
    }

    public final boolean equals(Object other) {
        CastDevice castDevice;
        if (this == other) {
            return true;
        }
        if (!(other instanceof CastDevice)) {
            return false;
        }
        castDevice = castDevice;
        if (!Intrinsics.areEqual((Object)this.id, (Object)castDevice.id)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.name, (Object)castDevice.name)) {
            return false;
        }
        if (this.type != castDevice.type) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.manufacturer, (Object)castDevice.manufacturer)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.model, (Object)castDevice.model)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.address, (Object)castDevice.address)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.stableId, (Object)castDevice.stableId);
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005\u00a8\u0006\u0006"}, d2={"Lcom/darkdeveloper/kawaiianimes/domain/cast/CastDevice$DeviceType;", "", "<init>", "(Ljava/lang/String;I)V", "CHROMECAST", "DLNA", "KawaiiAnimesKMP:composeApp"})
    public static final class DeviceType
    extends Enum<DeviceType> {
        public static final /* enum */ DeviceType CHROMECAST = new DeviceType();
        public static final /* enum */ DeviceType DLNA = new DeviceType();
        private static final /* synthetic */ DeviceType[] $VALUES;
        private static final /* synthetic */ EnumEntries $ENTRIES;

        /*
         * WARNING - void declaration
         */
        private DeviceType() {
            void var2_2;
            void var1_1;
        }

        public static DeviceType[] values() {
            return (DeviceType[])$VALUES.clone();
        }

        public static DeviceType valueOf(String value) {
            String string2;
            return Enum.valueOf(DeviceType.class, string2);
        }

        private static EnumEntries<DeviceType> getEntries() {
            return $ENTRIES;
        }

        private static final /* synthetic */ DeviceType[] $values() {
            DeviceType[] deviceTypeArray = new DeviceType[2];
            DeviceType[] deviceTypeArray2 = deviceTypeArray;
            deviceTypeArray[0] = CHROMECAST;
            deviceTypeArray2[1] = DLNA;
            return deviceTypeArray2;
        }

        static {
            DeviceType[] deviceTypeArray = new DeviceType[2];
            DeviceType[] deviceTypeArray2 = deviceTypeArray;
            deviceTypeArray[0] = CHROMECAST;
            deviceTypeArray2[1] = DLNA;
            $VALUES = deviceTypeArray2;
            $ENTRIES = EnumEntriesKt.enumEntries((Enum[])deviceTypeArray2);
        }
    }
}

