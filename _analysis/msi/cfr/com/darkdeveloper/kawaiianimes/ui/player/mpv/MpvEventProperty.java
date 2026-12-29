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

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u00c7\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\n\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0006\u001a\u00020\u0007J\u0015\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\rJ\u0015\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\u0010\u00ca\u0001\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0011"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/MpvEventProperty;", "", "<init>", "()V", "getName", "", "ptr", "Lcom/sun/jna/Pointer;", "getFormat", "", "getData", "getDoubleValue", "", "(Lcom/sun/jna/Pointer;)Ljava/lang/Double;", "getFlagValue", "", "(Lcom/sun/jna/Pointer;)Ljava/lang/Boolean;", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class MpvEventProperty {
    public static final MpvEventProperty INSTANCE = new MpvEventProperty();
    @JvmField
    public static final int $stable;

    private MpvEventProperty() {
    }

    /*
     * WARNING - void declaration
     */
    public final String getName(Pointer ptr) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)ptr, (String)"ptr");
        Pointer pointer = var1_1.getPointer(0L);
        if (pointer != null) {
            return pointer.getString(0L);
        }
        return null;
    }

    /*
     * WARNING - void declaration
     */
    public final int getFormat(Pointer ptr) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)ptr, (String)"ptr");
        return var1_1.getInt(8L);
    }

    /*
     * WARNING - void declaration
     */
    public final Pointer getData(Pointer ptr) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)ptr, (String)"ptr");
        return var1_1.getPointer(16L);
    }

    /*
     * WARNING - void declaration
     */
    public final Double getDoubleValue(Pointer ptr) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)ptr, (String)"ptr");
        Pointer pointer = this.getData(ptr);
        if (pointer == null) {
            return null;
        }
        Pointer dataPtr = pointer;
        if (this.getFormat((Pointer)var1_1) == 5) {
            void var2_2;
            return var2_2.getDouble(0L);
        }
        return null;
    }

    /*
     * WARNING - void declaration
     */
    public final Boolean getFlagValue(Pointer ptr) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)ptr, (String)"ptr");
        Pointer pointer = this.getData(ptr);
        if (pointer == null) {
            return null;
        }
        Pointer dataPtr = pointer;
        if (this.getFormat((Pointer)var1_1) == 3) {
            void var2_2;
            return var2_2.getInt(0L) != 0;
        }
        return null;
    }
}

