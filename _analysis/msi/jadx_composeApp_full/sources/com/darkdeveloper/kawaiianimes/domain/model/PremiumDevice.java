package com.darkdeveloper.kawaiianimes.domain.model;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: PremiumSessionStatus.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/model/PremiumDevice.class */
@StabilityInferred(parameters = 1)
@Serializable
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u0000 42\u00020\u0001:\u000234B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nBK\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\t\u0010\u000fJ\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010$\u001a\u00020\bHÆ\u0003J=\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0014\u0010&\u001a\u00020\b2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010(\u001a\u00020\fHÖ\u0081\u0004J\n\u0010)\u001a\u00020\u0003HÖ\u0081\u0004J)\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020\u00002\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u000200H\u0001b\u0002\b2¢\u0006\u0002\b1R*\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016¢\u0006\u000e\n\u0000\u0012\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R,\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004r\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u001b¢\u0006\u000e\n\u0000\u0012\u0004\b\u0019\u0010\u0011\u001a\u0004\b\u001a\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u001e\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0013Ê\u0001\u0002\b6Ê\u0001\f\b7\u0012\b\b8\u0012\u0004\b\u0003\u0010\u0002¨\u00065"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/domain/model/PremiumDevice;", "", "deviceId", "", "name", "platform", "lastActiveAt", "current", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getDeviceId$annotations", "()V", "getDeviceId", "()Ljava/lang/String;", "Lkotlinx/serialization/SerialName;", "value", "device_id", "getName", "getPlatform", "getLastActiveAt$annotations", "getLastActiveAt", "last_active_at", "getCurrent", "()Z", "description", "getDescription", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$KawaiiAnimesKMP_composeApp", "Lkotlin/jvm/JvmStatic;", "$serializer", "Companion", "KawaiiAnimesKMP:composeApp", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nPremiumSessionStatus.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PremiumSessionStatus.kt\ncom/darkdeveloper/kawaiianimes/domain/model/PremiumDevice\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,25:1\n1#2:26\n*E\n"})
public final /* data */ class PremiumDevice {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    private final String deviceId;
    private final String name;
    private final String platform;
    private final String lastActiveAt;
    private final boolean current;

    @JvmField
    public static final int $stable = 0;

    private static /* synthetic */ void getDeviceId$annotations() {
    }

    private static /* synthetic */ void getLastActiveAt$annotations() {
    }

    private String component1() {
        return this.deviceId;
    }

    private String component2() {
        return this.name;
    }

    private String component3() {
        return this.platform;
    }

    private String component4() {
        return this.lastActiveAt;
    }

    private boolean component5() {
        return this.current;
    }

    private static PremiumDevice copy(String deviceId, String name, String platform, String lastActiveAt, boolean current) {
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(platform, "platform");
        return new PremiumDevice(deviceId, name, platform, lastActiveAt, current);
    }

    public final String toString() {
        return "PremiumDevice(deviceId=" + this.deviceId + ", name=" + this.name + ", platform=" + this.platform + ", lastActiveAt=" + this.lastActiveAt + ", current=" + this.current + ")";
    }

    public final int hashCode() {
        return (((((((this.deviceId.hashCode() * 31) + this.name.hashCode()) * 31) + this.platform.hashCode()) * 31) + (this.lastActiveAt == null ? 0 : this.lastActiveAt.hashCode())) * 31) + Boolean.hashCode(this.current);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PremiumDevice)) {
            return false;
        }
        PremiumDevice premiumDevice = (PremiumDevice) other;
        return Intrinsics.areEqual(this.deviceId, premiumDevice.deviceId) && Intrinsics.areEqual(this.name, premiumDevice.name) && Intrinsics.areEqual(this.platform, premiumDevice.platform) && Intrinsics.areEqual(this.lastActiveAt, premiumDevice.lastActiveAt) && this.current == premiumDevice.current;
    }

    /* JADX INFO: compiled from: PremiumSessionStatus.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/model/PremiumDevice$Companion.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/domain/model/PremiumDevice$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/darkdeveloper/kawaiianimes/domain/model/PremiumDevice;", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        public /* synthetic */ Companion(byte b) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<PremiumDevice> serializer() {
            return PremiumDevice$$serializer.INSTANCE;
        }
    }

    private PremiumDevice(String deviceId, String name, String platform, String lastActiveAt, boolean current) {
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(platform, "platform");
        this.deviceId = deviceId;
        this.name = name;
        this.platform = platform;
        this.lastActiveAt = lastActiveAt;
        this.current = current;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$KawaiiAnimesKMP_composeApp(PremiumDevice self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeStringElement(serialDesc, 0, self.deviceId);
        output.encodeStringElement(serialDesc, 1, self.name);
        output.encodeStringElement(serialDesc, 2, self.platform);
        boolean z = output.shouldEncodeElementDefault(serialDesc, 3) || self.lastActiveAt != null;
        if (z) {
            output.encodeNullableSerializableElement(serialDesc, 3, StringSerializer.INSTANCE, self.lastActiveAt);
        }
        boolean z2 = output.shouldEncodeElementDefault(serialDesc, 4) || self.current;
        if (z2) {
            output.encodeBooleanElement(serialDesc, 4, self.current);
        }
    }

    public /* synthetic */ PremiumDevice(int seen0, String deviceId, String name, String platform, String lastActiveAt, boolean current) {
        if (7 != (7 & seen0)) {
            PluginExceptionsKt.throwMissingFieldException(seen0, 7, PremiumDevice$$serializer.INSTANCE.getDescriptor());
        }
        this.deviceId = deviceId;
        this.name = name;
        this.platform = platform;
        if ((seen0 & 8) == 0) {
            this.lastActiveAt = null;
        } else {
            this.lastActiveAt = lastActiveAt;
        }
        if ((seen0 & 16) == 0) {
            this.current = false;
        } else {
            this.current = current;
        }
    }

    private /* synthetic */ PremiumDevice(String str, String str2, String str3, String str4, boolean z, int i) {
        this(str, str2, str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? false : z);
    }

    public final String getDeviceId() {
        return this.deviceId;
    }

    public final String getName() {
        return this.name;
    }

    public final String getPlatform() {
        return this.platform;
    }

    public final String getLastActiveAt() {
        return this.lastActiveAt;
    }

    public final boolean getCurrent() {
        return this.current;
    }

    public final String getDescription() {
        String str = this.name;
        return (StringsKt.isBlank(str) ? this.platform : str) + " · ID " + StringsKt.take(this.deviceId, 12);
    }

    private static /* synthetic */ PremiumDevice copy$default$1f06308a(PremiumDevice premiumDevice, String str, String str2, String str3, String str4, boolean z, int i) {
        if ((i & 1) != 0) {
            str = premiumDevice.deviceId;
        }
        if ((i & 2) != 0) {
            str2 = premiumDevice.name;
        }
        if ((i & 4) != 0) {
            str3 = premiumDevice.platform;
        }
        if ((i & 8) != 0) {
            str4 = premiumDevice.lastActiveAt;
        }
        if ((i & 16) != 0) {
            z = premiumDevice.current;
        }
        String str5 = str;
        String str6 = str2;
        String str7 = str3;
        Intrinsics.checkNotNullParameter(str5, "deviceId");
        Intrinsics.checkNotNullParameter(str6, "name");
        Intrinsics.checkNotNullParameter(str7, "platform");
        return new PremiumDevice(str5, str6, str7, str4, z);
    }
}
