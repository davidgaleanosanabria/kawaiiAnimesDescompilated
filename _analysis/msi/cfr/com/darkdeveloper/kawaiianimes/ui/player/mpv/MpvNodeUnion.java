/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  com.sun.jna.Pointer
 *  com.sun.jna.Union
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 */
package com.darkdeveloper.kawaiianimes.ui.player.mpv;

import androidx.compose.runtime.internal.StabilityInferred;
import com.sun.jna.Pointer;
import com.sun.jna.Union;
import kotlin.Metadata;
import kotlin.jvm.JvmField;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e\u0092\u0002\u0002\b\u0006\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0007\u001a\u00020\b8\u0006@\u0006X\u0087\u000e\u0092\u0002\u0002\b\u0006\u00a2\u0006\u0002\n\u0000R\u0017\u0010\t\u001a\u00020\n8\u0006@\u0006X\u0087\u000e\u0092\u0002\u0002\b\u0006\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u000b\u001a\u00020\f8\u0006@\u0006X\u0087\u000e\u0092\u0002\u0002\b\u0006\u00a2\u0006\u0002\n\u0000\u00ca\u0001\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006\r"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/MpvNodeUnion;", "Lcom/sun/jna/Union;", "<init>", "()V", "pointer", "Lcom/sun/jna/Pointer;", "Lkotlin/jvm/JvmField;", "flag", "", "int64", "", "doubleValue", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
public final class MpvNodeUnion
extends Union {
    @JvmField
    public Pointer pointer;
    @JvmField
    public int flag;
    @JvmField
    public long int64;
    @JvmField
    public double doubleValue;
    @JvmField
    public static final int $stable = 8;
}

