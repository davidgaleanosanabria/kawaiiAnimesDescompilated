/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  com.sun.jna.Pointer
 *  com.sun.jna.Structure
 *  com.sun.jna.Structure$FieldOrder
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.ui.player.mpv;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.ui.player.mpv.MpvNodeUnion;
import com.sun.jna.Pointer;
import com.sun.jna.Structure;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Structure.FieldOrder(value={"u", "format"})
@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0002\u0010\u0006R\u0017\u0010\u0007\u001a\u00020\b8\u0006@\u0006X\u0087\u000e\u0092\u0002\u0002\b\t\u00a2\u0006\u0002\n\u0000R\u0017\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e\u0092\u0002\u0002\b\t\u00a2\u0006\u0002\n\u0000\u00ca\u0001\u0016\b\r\u0012\u0012\b\u000e\u0012\u000e\b\fJ\u0004\b\b(\u0007J\u0004\b\b(\n\u00ca\u0001\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006\f"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/MpvNode;", "Lcom/sun/jna/Structure;", "<init>", "()V", "memory", "Lcom/sun/jna/Pointer;", "(Lcom/sun/jna/Pointer;)V", "u", "Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/MpvNodeUnion;", "Lkotlin/jvm/JvmField;", "format", "", "KawaiiAnimesKMP:composeApp", "Lcom/sun/jna/Structure$FieldOrder;", "value", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
public final class MpvNode
extends Structure {
    @JvmField
    public MpvNodeUnion u;
    @JvmField
    public int format;
    @JvmField
    public static final int $stable = 8;

    public MpvNode() {
        this.u = new MpvNodeUnion();
    }

    /*
     * WARNING - void declaration
     */
    public MpvNode(Pointer memory) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)memory, (String)"memory");
        this();
        this.useMemory((Pointer)var1_1);
    }
}

