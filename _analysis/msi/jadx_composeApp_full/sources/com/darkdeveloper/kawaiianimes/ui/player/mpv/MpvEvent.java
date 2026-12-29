package com.darkdeveloper.kawaiianimes.ui.player.mpv;

import androidx.compose.runtime.internal.StabilityInferred;
import com.sun.jna.Pointer;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LibMpv.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/mpv/MpvEvent.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0006\u001a\u00020\u0007Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/MpvEvent;", "", "<init>", "()V", "getEventId", "", "ptr", "Lcom/sun/jna/Pointer;", "getError", "getReplyUserdata", "", "getData", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class MpvEvent {
    public static final MpvEvent INSTANCE = new MpvEvent();

    @JvmField
    public static final int $stable = 0;

    private MpvEvent() {
    }

    public final int getEventId(Pointer ptr) {
        Intrinsics.checkNotNullParameter(ptr, "ptr");
        return ptr.getInt(0L);
    }

    public final int getError(Pointer ptr) {
        Intrinsics.checkNotNullParameter(ptr, "ptr");
        return ptr.getInt(4L);
    }

    public final long getReplyUserdata(Pointer ptr) {
        Intrinsics.checkNotNullParameter(ptr, "ptr");
        return ptr.getLong(8L);
    }

    public final Pointer getData(Pointer ptr) {
        Intrinsics.checkNotNullParameter(ptr, "ptr");
        return ptr.getPointer(16L);
    }
}
