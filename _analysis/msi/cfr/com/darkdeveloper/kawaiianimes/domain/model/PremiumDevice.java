/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.JvmStatic
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  kotlinx.serialization.KSerializer
 *  kotlinx.serialization.Serializable
 *  kotlinx.serialization.SerializationStrategy
 *  kotlinx.serialization.descriptors.SerialDescriptor
 *  kotlinx.serialization.encoding.CompositeEncoder
 *  kotlinx.serialization.internal.PluginExceptionsKt
 *  kotlinx.serialization.internal.StringSerializer
 */
package com.darkdeveloper.kawaiianimes.domain.model;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.model.PremiumDevice$;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.StringSerializer;

@Serializable
@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u0000 42\u00020\u0001:\u000234B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u00a2\u0006\u0004\b\t\u0010\nBK\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u00a2\u0006\u0004\b\t\u0010\u000fJ\t\u0010 \u001a\u00020\u0003H\u00c6\u0003J\t\u0010!\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\"\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010$\u001a\u00020\bH\u00c6\u0003J=\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bH\u00c6\u0001J\u0014\u0010&\u001a\u00020\b2\b\u0010'\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010(\u001a\u00020\fH\u00d6\u0081\u0004J\n\u0010)\u001a\u00020\u0003H\u00d6\u0081\u0004J)\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020\u00002\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u000200H\u0001b\u0002\b2\u00a2\u0006\u0002\b1R*\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u00a2\u0006\u000e\n\u0000\u0012\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R,\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004r\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u001b\u00a2\u0006\u000e\n\u0000\u0012\u0004\b\u0019\u0010\u0011\u001a\u0004\b\u001a\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u001e\u001a\u00020\u00038F\u00a2\u0006\u0006\u001a\u0004\b\u001f\u0010\u0013\u00ca\u0001\u0002\b6\u00ca\u0001\f\b7\u0012\b\b8\u0012\u0004\b\u0003\u0010\u0002\u00a8\u00065"}, d2={"Lcom/darkdeveloper/kawaiianimes/domain/model/PremiumDevice;", "", "deviceId", "", "name", "platform", "lastActiveAt", "current", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getDeviceId$annotations", "()V", "getDeviceId", "()Ljava/lang/String;", "Lkotlinx/serialization/SerialName;", "value", "device_id", "getName", "getPlatform", "getLastActiveAt$annotations", "getLastActiveAt", "last_active_at", "getCurrent", "()Z", "description", "getDescription", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$KawaiiAnimesKMP_composeApp", "Lkotlin/jvm/JvmStatic;", "$serializer", "Companion", "KawaiiAnimesKMP:composeApp", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
@SourceDebugExtension(value={"SMAP\nPremiumSessionStatus.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PremiumSessionStatus.kt\ncom/darkdeveloper/kawaiianimes/domain/model/PremiumDevice\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,25:1\n1#2:26\n*E\n"})
public final class PremiumDevice {
    public static final Companion Companion = new Companion(0);
    private final String deviceId;
    private final String name;
    private final String platform;
    private final String lastActiveAt;
    private final boolean current;
    @JvmField
    public static final int $stable;

    /*
     * WARNING - void declaration
     */
    private PremiumDevice(String deviceId, String name, String platform, String lastActiveAt, boolean current) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)deviceId, (String)"deviceId");
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)platform, (String)"platform");
        this.deviceId = var1_1;
        this.name = var2_2;
        this.platform = var3_3;
        this.lastActiveAt = lastActiveAt;
        this.current = current;
    }

    private /* synthetic */ PremiumDevice(String string2, String string3, String string4, String string5, boolean bl, int n) {
        if ((n & 8) != 0) {
            string5 = null;
        }
        if ((n & 0x10) != 0) {
            bl = false;
        }
        this(string2, string3, string4, string5, bl);
    }

    public final String getDeviceId() {
        return this.deviceId;
    }

    private static /* synthetic */ void getDeviceId$annotations() {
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

    private static /* synthetic */ void getLastActiveAt$annotations() {
    }

    public final boolean getCurrent() {
        return this.current;
    }

    public final String getDescription() {
        CharSequence charSequence = this.name;
        return (StringsKt.isBlank((CharSequence)charSequence) ? this.platform : charSequence) + " \u00b7 ID " + StringsKt.take((String)this.deviceId, (int)12);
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

    /*
     * WARNING - void declaration
     */
    private static PremiumDevice copy(String deviceId, String name, String platform, String lastActiveAt, boolean current) {
        void var3_3;
        void var2_2;
        void var1_1;
        String string2;
        Intrinsics.checkNotNullParameter((Object)deviceId, (String)"deviceId");
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)platform, (String)"platform");
        return new PremiumDevice(string2, (String)var1_1, (String)var2_2, (String)var3_3, current);
    }

    private static /* synthetic */ PremiumDevice copy$default$1f06308a(PremiumDevice object, String string2, String string3, String string4, String string5, boolean bl, int n) {
        if ((n & 1) != 0) {
            string2 = ((PremiumDevice)object).deviceId;
        }
        if ((n & 2) != 0) {
            string3 = ((PremiumDevice)object).name;
        }
        if ((n & 4) != 0) {
            string4 = ((PremiumDevice)object).platform;
        }
        if ((n & 8) != 0) {
            string5 = ((PremiumDevice)object).lastActiveAt;
        }
        if ((n & 0x10) != 0) {
            bl = ((PremiumDevice)object).current;
        }
        String string6 = string2;
        String string7 = string3;
        String string8 = string4;
        boolean bl2 = bl;
        string4 = string5;
        string3 = string8;
        string2 = string7;
        object = string6;
        Intrinsics.checkNotNullParameter((Object)string6, (String)"deviceId");
        Intrinsics.checkNotNullParameter((Object)string2, (String)"name");
        Intrinsics.checkNotNullParameter((Object)string3, (String)"platform");
        return new PremiumDevice((String)object, string2, string3, string4, bl2);
    }

    public final String toString() {
        return "PremiumDevice(deviceId=" + this.deviceId + ", name=" + this.name + ", platform=" + this.platform + ", lastActiveAt=" + this.lastActiveAt + ", current=" + this.current + ")";
    }

    public final int hashCode() {
        int n = this.deviceId.hashCode();
        n = n * 31 + this.name.hashCode();
        n = n * 31 + this.platform.hashCode();
        n = n * 31 + (this.lastActiveAt == null ? 0 : this.lastActiveAt.hashCode());
        n = n * 31 + Boolean.hashCode(this.current);
        return n;
    }

    public final boolean equals(Object other) {
        PremiumDevice premiumDevice;
        if (this == other) {
            return true;
        }
        if (!(other instanceof PremiumDevice)) {
            return false;
        }
        premiumDevice = premiumDevice;
        if (!Intrinsics.areEqual((Object)this.deviceId, (Object)premiumDevice.deviceId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.name, (Object)premiumDevice.name)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.platform, (Object)premiumDevice.platform)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.lastActiveAt, (Object)premiumDevice.lastActiveAt)) {
            return false;
        }
        return this.current == premiumDevice.current;
    }

    /*
     * WARNING - void declaration
     */
    @JvmStatic
    public static final /* synthetic */ void write$Self$KawaiiAnimesKMP_composeApp(PremiumDevice self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeStringElement(serialDesc, 0, self.deviceId);
        output.encodeStringElement(serialDesc, 1, self.name);
        output.encodeStringElement(serialDesc, 2, self.platform);
        if (output.shouldEncodeElementDefault(serialDesc, 3) ? true : self.lastActiveAt != null) {
            output.encodeNullableSerializableElement(serialDesc, 3, (SerializationStrategy)StringSerializer.INSTANCE, (Object)self.lastActiveAt);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) ? true : self.current) {
            PremiumDevice premiumDevice;
            void var2_2;
            void var1_1;
            var1_1.encodeBooleanElement((SerialDescriptor)var2_2, 4, premiumDevice.current);
        }
    }

    /*
     * WARNING - void declaration
     */
    public /* synthetic */ PremiumDevice(int seen0, String deviceId, String name, String platform, String lastActiveAt, boolean current) {
        void var1_1;
        void var3_3;
        void var2_2;
        if (7 != (7 & seen0)) {
            PluginExceptionsKt.throwMissingFieldException((int)seen0, (int)7, (SerialDescriptor)$serializer.INSTANCE.getDescriptor());
        }
        this.deviceId = var2_2;
        this.name = var3_3;
        this.platform = platform;
        this.lastActiveAt = (seen0 & 8) == 0 ? null : lastActiveAt;
        if ((var1_1 & 0x10) == 0) {
            this.current = false;
            return;
        }
        this.current = current;
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a8\u0006\u0007"}, d2={"Lcom/darkdeveloper/kawaiianimes/domain/model/PremiumDevice$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/darkdeveloper/kawaiianimes/domain/model/PremiumDevice;", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        private Companion() {
        }

        public final KSerializer<PremiumDevice> serializer() {
            return (KSerializer)$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(byte by) {
            this();
        }
    }
}

