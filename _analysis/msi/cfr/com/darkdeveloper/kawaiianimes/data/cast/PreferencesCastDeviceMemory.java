/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 */
package com.darkdeveloper.kawaiianimes.data.cast;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.data.cast.CastDeviceMemory;
import com.darkdeveloper.kawaiianimes.domain.cast.CastDevice;
import java.util.prefs.Preferences;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00ca\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006\f"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/cast/PreferencesCastDeviceMemory;", "Lcom/darkdeveloper/kawaiianimes/data/cast/CastDeviceMemory;", "node", "Ljava/util/prefs/Preferences;", "<init>", "(Ljava/util/prefs/Preferences;)V", "read", "Lcom/darkdeveloper/kawaiianimes/domain/cast/CastDevice;", "write", "", "device", "Companion", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
@SourceDebugExtension(value={"SMAP\nDesktopCastSupport.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopCastSupport.kt\ncom/darkdeveloper/kawaiianimes/data/cast/PreferencesCastDeviceMemory\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,77:1\n1#2:78\n*E\n"})
public final class PreferencesCastDeviceMemory
implements CastDeviceMemory {
    private static final Companion Companion;
    private final Preferences node;
    @JvmField
    private static int $stable;
    @Deprecated
    private static String KEY_ID = "id";
    @Deprecated
    private static String KEY_NAME = "name";
    @Deprecated
    private static String KEY_ADDRESS = "address";
    @Deprecated
    private static String KEY_TYPE = "type";

    /*
     * WARNING - void declaration
     */
    private PreferencesCastDeviceMemory(Preferences node) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)node, (String)"node");
        this.node = var1_1;
    }

    public /* synthetic */ PreferencesCastDeviceMemory(Preferences preferences, int n) {
        Preferences preferences2 = Preferences.userRoot().node("com/darkdeveloper/kawaiianimes/cast");
        Intrinsics.checkNotNullExpressionValue((Object)preferences2, (String)"node(...)");
        preferences = preferences2;
        this(preferences);
    }

    @Override
    public final CastDevice read() {
        Object object = this;
        try {
            CastDevice castDevice;
            block7: {
                String string2;
                String string3;
                String string4;
                Object object2;
                Object object3;
                String string5;
                String string6;
                block9: {
                    block8: {
                        String id;
                        String string7;
                        PreferencesCastDeviceMemory $this$read_u24lambda_u240;
                        block6: {
                            $this$read_u24lambda_u240 = object;
                            string7 = $this$read_u24lambda_u240.node.get("id", null);
                            if (string7 != null) break block6;
                            castDevice = null;
                            break block7;
                        }
                        string6 = id = string7;
                        String string8 = $this$read_u24lambda_u240.node.get("name", "TV");
                        string5 = string8;
                        Intrinsics.checkNotNullExpressionValue((Object)string8, (String)"get(...)");
                        object3 = $this$read_u24lambda_u240.node.get("type", null);
                        if (object3 == null) break block8;
                        object2 = object3;
                        string4 = string5;
                        string3 = string6;
                        try {
                            object2 = Result.constructor-impl((Object)((Object)CastDevice.DeviceType.valueOf((String)object2)));
                        }
                        catch (Throwable throwable) {
                            object2 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)throwable));
                        }
                        object2 = (CastDevice.DeviceType)((Object)(Result.isFailure-impl((Object)object2) ? null : object2));
                        string6 = string3;
                        string5 = string4;
                        object3 = object2;
                        if (object3 != null) break block9;
                    }
                    object3 = CastDevice.DeviceType.DLNA;
                }
                object = string2;
                string2 = ((PreferencesCastDeviceMemory)object).node.get("address", null);
                object2 = object3;
                string4 = string5;
                string3 = string6;
                castDevice = new CastDevice(string3, string4, (CastDevice.DeviceType)((Object)object2), null, null, string2, (String)object, 24);
            }
            object = Result.constructor-impl(castDevice);
        }
        catch (Throwable throwable) {
            object = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)throwable));
        }
        return (CastDevice)(Result.isFailure-impl((Object)object) ? null : object);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public final void write(CastDevice device) {
        Intrinsics.checkNotNullParameter((Object)device, (String)"device");
        PreferencesCastDeviceMemory preferencesCastDeviceMemory = this;
        try {
            PreferencesCastDeviceMemory $this$write_u24lambda_u240 = preferencesCastDeviceMemory;
            $this$write_u24lambda_u240.node.put("id", device.getStableId());
            $this$write_u24lambda_u240.node.put("name", device.getName());
            $this$write_u24lambda_u240.node.put("type", device.getType().name());
            String string2 = device.getAddress();
            if (string2 != null) {
                void var1_1;
                String it = string2;
                $this$write_u24lambda_u240.node.put("address", (String)var1_1);
            } else {
                $this$write_u24lambda_u240.node.remove("address");
            }
            preferencesCastDeviceMemory.node.flush();
            Result.constructor-impl((Object)Unit.INSTANCE);
            return;
        }
        catch (Throwable throwable) {
            Result.constructor-impl((Object)ResultKt.createFailure((Throwable)throwable));
            return;
        }
    }

    public PreferencesCastDeviceMemory() {
        this(null, 1);
    }

    static {
        new Companion(0);
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\t"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/cast/PreferencesCastDeviceMemory$Companion;", "", "<init>", "()V", "KEY_ID", "", "KEY_NAME", "KEY_ADDRESS", "KEY_TYPE", "KawaiiAnimesKMP:composeApp"})
    private static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(byte by) {
            this();
        }
    }
}

