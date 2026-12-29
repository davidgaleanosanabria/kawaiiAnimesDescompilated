package com.darkdeveloper.kawaiianimes.ui.player.mpv;

import androidx.compose.runtime.internal.StabilityInferred;
import com.sun.jna.Pointer;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LibMpv.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/mpv/MpvEventProperty.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\n\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0006\u001a\u00020\u0007J\u0015\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\rJ\u0015\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\u0010Ê\u0001\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0011"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/MpvEventProperty;", "", "<init>", "()V", "getName", "", "ptr", "Lcom/sun/jna/Pointer;", "getFormat", "", "getData", "getDoubleValue", "", "(Lcom/sun/jna/Pointer;)Ljava/lang/Double;", "getFlagValue", "", "(Lcom/sun/jna/Pointer;)Ljava/lang/Boolean;", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class MpvEventProperty {
    public static final MpvEventProperty INSTANCE = new MpvEventProperty();

    @JvmField
    public static final int $stable = 0;

    private MpvEventProperty() {
    }

    public final String getName(Pointer ptr) {
        Intrinsics.checkNotNullParameter(ptr, "ptr");
        Pointer pointer = ptr.getPointer(0L);
        if (pointer != null) {
            return pointer.getString(0L);
        }
        return null;
    }

    public final int getFormat(Pointer ptr) {
        Intrinsics.checkNotNullParameter(ptr, "ptr");
        return ptr.getInt(8L);
    }

    public final Pointer getData(Pointer ptr) {
        Intrinsics.checkNotNullParameter(ptr, "ptr");
        return ptr.getPointer(16L);
    }

    public final Double getDoubleValue(Pointer ptr) {
        Intrinsics.checkNotNullParameter(ptr, "ptr");
        Pointer dataPtr = getData(ptr);
        if (dataPtr != null && getFormat(ptr) == 5) {
            return Double.valueOf(dataPtr.getDouble(0L));
        }
        return null;
    }

    public final Boolean getFlagValue(Pointer ptr) {
        Intrinsics.checkNotNullParameter(ptr, "ptr");
        Pointer dataPtr = getData(ptr);
        if (dataPtr != null && getFormat(ptr) == 3) {
            return Boolean.valueOf(dataPtr.getInt(0L) != 0);
        }
        return null;
    }
}
