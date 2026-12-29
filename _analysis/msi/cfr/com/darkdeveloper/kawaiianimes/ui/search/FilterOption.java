/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.ui.search;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u00c6\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011H\u00d6\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0003H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b\u00ca\u0001\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0013"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/search/FilterOption;", "", "id", "", "label", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getLabel", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class FilterOption {
    private final String id;
    private final String label;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    public FilterOption(String id, String label) {
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)label, (String)"label");
        this.id = var1_1;
        this.label = var2_2;
    }

    public final String getId() {
        return this.id;
    }

    public final String getLabel() {
        return this.label;
    }

    private String component1() {
        return this.id;
    }

    private String component2() {
        return this.label;
    }

    /*
     * WARNING - void declaration
     */
    private static FilterOption copy(String id, String label) {
        void var1_1;
        String string2;
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)label, (String)"label");
        return new FilterOption(string2, (String)var1_1);
    }

    private static /* synthetic */ FilterOption copy$default$6e7c2470(FilterOption object, String string2, String string3, int n) {
        if ((n & 1) != 0) {
            string2 = ((FilterOption)object).id;
        }
        if ((n & 2) != 0) {
            string3 = ((FilterOption)object).label;
        }
        String string4 = string2;
        string2 = string3;
        object = string4;
        Intrinsics.checkNotNullParameter((Object)string4, (String)"id");
        Intrinsics.checkNotNullParameter((Object)string2, (String)"label");
        return new FilterOption((String)object, string2);
    }

    public final String toString() {
        return "FilterOption(id=" + this.id + ", label=" + this.label + ")";
    }

    public final int hashCode() {
        int n = this.id.hashCode();
        n = n * 31 + this.label.hashCode();
        return n;
    }

    public final boolean equals(Object other) {
        FilterOption filterOption;
        if (this == other) {
            return true;
        }
        if (!(other instanceof FilterOption)) {
            return false;
        }
        filterOption = filterOption;
        if (!Intrinsics.areEqual((Object)this.id, (Object)filterOption.id)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.label, (Object)filterOption.label);
    }
}

