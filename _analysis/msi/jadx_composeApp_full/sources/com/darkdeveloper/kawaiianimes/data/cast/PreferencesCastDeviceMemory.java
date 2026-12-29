package com.darkdeveloper.kawaiianimes.data.cast;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.cast.CastDevice;
import java.util.prefs.Preferences;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: DesktopCastSupport.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/PreferencesCastDeviceMemory.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0000¨\u0006\f"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/cast/PreferencesCastDeviceMemory;", "Lcom/darkdeveloper/kawaiianimes/data/cast/CastDeviceMemory;", "node", "Ljava/util/prefs/Preferences;", "<init>", "(Ljava/util/prefs/Preferences;)V", "read", "Lcom/darkdeveloper/kawaiianimes/domain/cast/CastDevice;", "write", "", "device", "Companion", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nDesktopCastSupport.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopCastSupport.kt\ncom/darkdeveloper/kawaiianimes/data/cast/PreferencesCastDeviceMemory\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,77:1\n1#2:78\n*E\n"})
public final class PreferencesCastDeviceMemory implements CastDeviceMemory {
    private static final Companion Companion = null;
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

    public PreferencesCastDeviceMemory() {
        this(null, 1);
    }

    static {
        new Companion((byte) 0);
    }

    private PreferencesCastDeviceMemory(Preferences node) {
        Intrinsics.checkNotNullParameter(node, "node");
        this.node = node;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ PreferencesCastDeviceMemory(Preferences preferences, int i) {
        Preferences preferencesNode = Preferences.userRoot().node("com/darkdeveloper/kawaiianimes/cast");
        Intrinsics.checkNotNullExpressionValue(preferencesNode, "node(...)");
        this(preferencesNode);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x007c A[Catch: Throwable -> 0x00aa, PHI: r0 r1
  0x007c: PHI (r0v16 'id' java.lang.String) = (r0v15 'id' java.lang.String), (r0v28 'id' java.lang.String) binds: [B:7:0x003c, B:17:0x0078] A[DONT_GENERATE, DONT_INLINE]
  0x007c: PHI (r1v8 java.lang.String) = (r1v7 java.lang.String), (r1v12 java.lang.String) binds: [B:7:0x003c, B:17:0x0078] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {Throwable -> 0x00aa, blocks: (B:3:0x0002, B:21:0x00a3, B:6:0x001e, B:9:0x0044, B:12:0x0060, B:16:0x006e, B:20:0x007f, B:11:0x0054, B:19:0x007c), top: B:30:0x0002, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:27:0x00c4  */
    @Override // com.darkdeveloper.kawaiianimes.data.cast.CastDeviceMemory
    public final CastDevice read() {
        Object obj;
        Object obj2;
        Object obj3;
        CastDevice.DeviceType deviceType;
        CastDevice castDevice;
        Object obj4;
        try {
            Result.Companion companion = Result.Companion;
            PreferencesCastDeviceMemory $this$read_u24lambda_u240 = this;
            String id = $this$read_u24lambda_u240.node.get("id", null);
            if (id != null) {
                String str = $this$read_u24lambda_u240.node.get("name", "TV");
                Intrinsics.checkNotNullExpressionValue(str, "get(...)");
                String it = $this$read_u24lambda_u240.node.get("type", null);
                if (it != null) {
                    try {
                        Result.Companion companion2 = Result.Companion;
                        obj4 = Result.constructor-impl(CastDevice.DeviceType.valueOf(it));
                    } catch (Throwable th) {
                        Result.Companion companion3 = Result.Companion;
                        obj4 = Result.constructor-impl(ResultKt.createFailure(th));
                    }
                    Object obj5 = obj4;
                    CastDevice.DeviceType deviceType2 = (CastDevice.DeviceType) (Result.isFailure-impl(obj5) ? null : obj5);
                    id = id;
                    str = str;
                    deviceType = deviceType2;
                    if (deviceType == null) {
                        deviceType = CastDevice.DeviceType.DLNA;
                    }
                    String str2 = id;
                    castDevice = new CastDevice(str2, str, deviceType, null, null, $this$read_u24lambda_u240.node.get("address", null), id, 24);
                } else {
                    deviceType = CastDevice.DeviceType.DLNA;
                    String str3 = id;
                    castDevice = new CastDevice(str3, str, deviceType, null, null, $this$read_u24lambda_u240.node.get("address", null), id, 24);
                }
                obj2 = obj;
                if (Result.isFailure-impl(obj2)) {
                    obj3 = null;
                } else {
                    obj3 = obj2;
                }
                return (CastDevice) obj3;
            }
            castDevice = null;
            obj = Result.constructor-impl(castDevice);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th2));
        }
        obj2 = obj;
        if (Result.isFailure-impl(obj2)) {
            obj3 = null;
        } else {
            obj3 = obj2;
        }
        return (CastDevice) obj3;
    }

    @Override // com.darkdeveloper.kawaiianimes.data.cast.CastDeviceMemory
    public final void write(CastDevice device) {
        Intrinsics.checkNotNullParameter(device, "device");
        try {
            Result.Companion companion = Result.Companion;
            PreferencesCastDeviceMemory $this$write_u24lambda_u240 = this;
            $this$write_u24lambda_u240.node.put("id", device.getStableId());
            $this$write_u24lambda_u240.node.put("name", device.getName());
            $this$write_u24lambda_u240.node.put("type", device.getType().name());
            String it = device.getAddress();
            if (it == null) {
                $this$write_u24lambda_u240.node.remove("address");
            } else {
                $this$write_u24lambda_u240.node.put("address", it);
            }
            $this$write_u24lambda_u240.node.flush();
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    /* JADX INFO: compiled from: DesktopCastSupport.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/PreferencesCastDeviceMemory$Companion.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/cast/PreferencesCastDeviceMemory$Companion;", "", "<init>", "()V", "KEY_ID", "", "KEY_NAME", "KEY_ADDRESS", "KEY_TYPE", "KawaiiAnimesKMP:composeApp"})
    private static final class Companion {
        public /* synthetic */ Companion(byte b) {
            this();
        }

        private Companion() {
        }
    }
}
