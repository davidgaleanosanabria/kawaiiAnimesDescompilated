package com.darkdeveloper.kawaiianimes.ui.profile;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.model.PremiumDevice;
import com.darkdeveloper.kawaiianimes.domain.model.PremiumSessionStatus;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: DevicesLogic.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/DevicesLogic.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\bJ\u001e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rJ\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0006J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u0015Ê\u0001\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0016"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/profile/DevicesLogic;", "", "<init>", "()V", "rows", "", "Lcom/darkdeveloper/kawaiianimes/ui/profile/DeviceRow;", "status", "Lcom/darkdeveloper/kawaiianimes/domain/model/PremiumSessionStatus;", "move", "Lcom/darkdeveloper/kawaiianimes/ui/profile/DevicesCursor;", "cursor", "step", "", "size", "canRevoke", "", "row", "lastActive", "", "device", "Lcom/darkdeveloper/kawaiianimes/domain/model/PremiumDevice;", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nDevicesLogic.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DevicesLogic.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/DevicesLogic\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,28:1\n2199#2,2:29\n1#3:31\n*S KotlinDebug\n*F\n+ 1 DevicesLogic.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/DevicesLogic\n*L\n16#1:29,2\n*E\n"})
public final class DevicesLogic {
    public static final DevicesLogic INSTANCE = new DevicesLogic();

    @JvmField
    private static int $stable;

    private DevicesLogic() {
    }

    public static List<DeviceRow> rows(PremiumSessionStatus status) {
        List<PremiumDevice> devices;
        List $this$rows_u24lambda_u240 = CollectionsKt.createListBuilder();
        if (status != null && (devices = status.getDevices()) != null) {
            for (PremiumDevice it : devices) {
                $this$rows_u24lambda_u240.add(new DeviceRow.Device(it));
            }
        }
        boolean z = status != null && status.getActiveElsewhere();
        if (z && !status.getActiveHere()) {
            $this$rows_u24lambda_u240.add(DeviceRow.ActivateHere.INSTANCE);
        }
        $this$rows_u24lambda_u240.add(DeviceRow.Refresh.INSTANCE);
        return CollectionsKt.build($this$rows_u24lambda_u240);
    }

    public static DevicesCursor move(DevicesCursor cursor, int step, int size) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        return DevicesCursor.copy$default$6da0a00f(cursor, RangesKt.coerceIn(cursor.getIndex() + step, 0, RangesKt.coerceAtLeast(size - 1, 0)), null, false, 6);
    }

    private static boolean canRevoke(DeviceRow row) {
        Intrinsics.checkNotNullParameter(row, "row");
        return (row instanceof DeviceRow.Device) && !((DeviceRow.Device) row).getDevice().getCurrent();
    }

    public static String lastActive(PremiumDevice device) {
        Intrinsics.checkNotNullParameter(device, "device");
        String lastActiveAt = device.getLastActiveAt();
        if (lastActiveAt != null) {
            return "Última actividad: " + StringsKt.replace$default(StringsKt.take(lastActiveAt, 19), 'T', ' ', false, 4, (Object) null) + " UTC";
        }
        return null;
    }
}
