/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 */
package com.darkdeveloper.kawaiianimes.ui.browse;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u00c6\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0003H\u00d6\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b\u00ca\u0001\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0013"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/browse/BrowsePicker;", "", "control", "", "cursor", "<init>", "(II)V", "getControl", "()I", "getCursor", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class BrowsePicker {
    private final int control;
    private final int cursor;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    public BrowsePicker(int control, int cursor) {
        void var2_2;
        void var1_1;
        this.control = var1_1;
        this.cursor = var2_2;
    }

    public final int getControl() {
        return this.control;
    }

    public final int getCursor() {
        return this.cursor;
    }

    private int component1() {
        return this.control;
    }

    private int component2() {
        return this.cursor;
    }

    /*
     * WARNING - void declaration
     */
    private static BrowsePicker copy(int control, int cursor) {
        void var1_1;
        int n;
        return new BrowsePicker(n, (int)var1_1);
    }

    public static /* synthetic */ BrowsePicker copy$default$29e4c024(BrowsePicker browsePicker, int n, int n2, int n3) {
        int n4 = browsePicker.control;
        n = n4;
        n = n2;
        int n5 = n4;
        return new BrowsePicker(n5, n);
    }

    public final String toString() {
        return "BrowsePicker(control=" + this.control + ", cursor=" + this.cursor + ")";
    }

    public final int hashCode() {
        int n = Integer.hashCode(this.control);
        n = n * 31 + Integer.hashCode(this.cursor);
        return n;
    }

    public final boolean equals(Object other) {
        BrowsePicker browsePicker;
        if (this == other) {
            return true;
        }
        if (!(other instanceof BrowsePicker)) {
            return false;
        }
        browsePicker = browsePicker;
        if (this.control != browsePicker.control) {
            return false;
        }
        return this.cursor == browsePicker.cursor;
    }
}

