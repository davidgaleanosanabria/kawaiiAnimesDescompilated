/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.ranges.RangesKt
 */
package com.darkdeveloper.kawaiianimes.ui.search;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.ui.search.FilterKind;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\f\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0005J\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0005H\u00d6\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0017H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00ca\u0001\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0018"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/search/PickerState;", "", "kind", "Lcom/darkdeveloper/kawaiianimes/ui/search/FilterKind;", "cursor", "", "<init>", "(Lcom/darkdeveloper/kawaiianimes/ui/search/FilterKind;I)V", "getKind", "()Lcom/darkdeveloper/kawaiianimes/ui/search/FilterKind;", "getCursor", "()I", "move", "step", "size", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class PickerState {
    private final FilterKind kind;
    private final int cursor;
    @JvmField
    public static final int $stable;

    /*
     * WARNING - void declaration
     */
    public PickerState(FilterKind kind, int cursor) {
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)((Object)kind), (String)"kind");
        this.kind = var1_1;
        this.cursor = var2_2;
    }

    public final FilterKind getKind() {
        return this.kind;
    }

    public final int getCursor() {
        return this.cursor;
    }

    /*
     * WARNING - void declaration
     */
    public final PickerState move(int step, int size) {
        void var2_2;
        void var1_1;
        return PickerState.copy$default$58cd2275(this, null, RangesKt.coerceIn((int)(this.cursor + var1_1), (int)0, (int)RangesKt.coerceAtLeast((int)(var2_2 - true), (int)0)), 1);
    }

    private FilterKind component1() {
        return this.kind;
    }

    private int component2() {
        return this.cursor;
    }

    /*
     * WARNING - void declaration
     */
    private static PickerState copy(FilterKind kind, int cursor) {
        void var1_1;
        FilterKind filterKind;
        Intrinsics.checkNotNullParameter((Object)((Object)kind), (String)"kind");
        return new PickerState(filterKind, (int)var1_1);
    }

    public static /* synthetic */ PickerState copy$default$58cd2275(PickerState pickerState, FilterKind filterKind, int n, int n2) {
        filterKind = pickerState.kind;
        return PickerState.copy(filterKind, n);
    }

    public final String toString() {
        return "PickerState(kind=" + this.kind + ", cursor=" + this.cursor + ")";
    }

    public final int hashCode() {
        int n = this.kind.hashCode();
        n = n * 31 + Integer.hashCode(this.cursor);
        return n;
    }

    public final boolean equals(Object other) {
        PickerState pickerState;
        if (this == other) {
            return true;
        }
        if (!(other instanceof PickerState)) {
            return false;
        }
        pickerState = pickerState;
        if (this.kind != pickerState.kind) {
            return false;
        }
        return this.cursor == pickerState.cursor;
    }
}

