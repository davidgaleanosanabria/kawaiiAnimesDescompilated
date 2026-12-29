/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  com.sun.jna.Pointer
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.ui.player.mpv;

import androidx.compose.runtime.internal.StabilityInferred;
import com.sun.jna.Pointer;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u00c7\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0006\u001a\u00020\u0007\u00ca\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\f"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/MpvEvent;", "", "<init>", "()V", "getEventId", "", "ptr", "Lcom/sun/jna/Pointer;", "getError", "getReplyUserdata", "", "getData", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class MpvEvent {
    public static final MpvEvent INSTANCE = new MpvEvent();
    @JvmField
    public static final int $stable;

    private MpvEvent() {
    }

    /*
     * WARNING - void declaration
     */
    public final int getEventId(Pointer ptr) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)ptr, (String)"ptr");
        return var1_1.getInt(0L);
    }

    /*
     * WARNING - void declaration
     */
    public final int getError(Pointer ptr) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)ptr, (String)"ptr");
        return var1_1.getInt(4L);
    }

    /*
     * WARNING - void declaration
     */
    public final long getReplyUserdata(Pointer ptr) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)ptr, (String)"ptr");
        return var1_1.getLong(8L);
    }

    /*
     * WARNING - void declaration
     */
    public final Pointer getData(Pointer ptr) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)ptr, (String)"ptr");
        return var1_1.getPointer(16L);
    }
}

