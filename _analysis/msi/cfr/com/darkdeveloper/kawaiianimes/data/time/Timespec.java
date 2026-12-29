/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  com.sun.jna.NativeLong
 *  com.sun.jna.Structure
 *  com.sun.jna.Structure$FieldOrder
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 */
package com.darkdeveloper.kawaiianimes.data.time;

import androidx.compose.runtime.internal.StabilityInferred;
import com.sun.jna.NativeLong;
import com.sun.jna.Structure;
import kotlin.Metadata;
import kotlin.jvm.JvmField;

@Structure.FieldOrder(value={"seconds", "nanos"})
@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e\u0092\u0002\u0002\b\u0006\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0007\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e\u0092\u0002\u0002\b\u0006\u00a2\u0006\u0002\n\u0000\u00ca\u0001\u0016\b\t\u0012\u0012\b\n\u0012\u000e\b\fJ\u0004\b\b(\u0004J\u0004\b\b(\u0007\u00ca\u0001\f\b\u000b\u0012\b\b\f\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006\b"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/time/Timespec;", "Lcom/sun/jna/Structure;", "<init>", "()V", "seconds", "Lcom/sun/jna/NativeLong;", "Lkotlin/jvm/JvmField;", "nanos", "KawaiiAnimesKMP:composeApp", "Lcom/sun/jna/Structure$FieldOrder;", "value", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
public final class Timespec
extends Structure {
    @JvmField
    public NativeLong seconds = new NativeLong();
    @JvmField
    public NativeLong nanos = new NativeLong();
    @JvmField
    public static final int $stable = 8;
}

