package com.darkdeveloper.kawaiianimes.ui.search;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: SearchFilterPicker.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/search/PickerState.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\f\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0005J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bÊ\u0001\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0018"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/search/PickerState;", "", "kind", "Lcom/darkdeveloper/kawaiianimes/ui/search/FilterKind;", "cursor", "", "<init>", "(Lcom/darkdeveloper/kawaiianimes/ui/search/FilterKind;I)V", "getKind", "()Lcom/darkdeveloper/kawaiianimes/ui/search/FilterKind;", "getCursor", "()I", "move", "step", "size", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class PickerState {
    private final FilterKind kind;
    private final int cursor;

    @JvmField
    public static final int $stable = 0;

    private FilterKind component1() {
        return this.kind;
    }

    private int component2() {
        return this.cursor;
    }

    private static PickerState copy(FilterKind kind, int cursor) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        return new PickerState(kind, cursor);
    }

    public static /* synthetic */ PickerState copy$default$58cd2275(PickerState pickerState, FilterKind filterKind, int i, int i2) {
        return copy(pickerState.kind, i);
    }

    public final String toString() {
        return "PickerState(kind=" + this.kind + ", cursor=" + this.cursor + ")";
    }

    public final int hashCode() {
        return (this.kind.hashCode() * 31) + Integer.hashCode(this.cursor);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PickerState)) {
            return false;
        }
        PickerState pickerState = (PickerState) other;
        return this.kind == pickerState.kind && this.cursor == pickerState.cursor;
    }

    public PickerState(FilterKind kind, int cursor) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        this.kind = kind;
        this.cursor = cursor;
    }

    public final FilterKind getKind() {
        return this.kind;
    }

    public final int getCursor() {
        return this.cursor;
    }

    public final PickerState move(int step, int size) {
        return copy$default$58cd2275(this, null, RangesKt.coerceIn(this.cursor + step, 0, RangesKt.coerceAtLeast(size - 1, 0)), 1);
    }
}
