/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.ui.profile.appearance;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.ui.profile.appearance.AppearanceControl;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0005\u00a2\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0015\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0005H\u00c6\u0003J+\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0005H\u00c6\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014H\u00d6\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003H\u00d6\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001d\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00ca\u0001\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006\u0016"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/ControlGroup;", "", "title", "", "rows", "", "Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceControl;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getTitle", "()Ljava/lang/String;", "getRows", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
public final class ControlGroup {
    private final String title;
    private final List<List<AppearanceControl>> rows;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    public ControlGroup(String title, List<? extends List<AppearanceControl>> rows) {
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter(rows, (String)"rows");
        this.title = var1_1;
        this.rows = var2_2;
    }

    public final String getTitle() {
        return this.title;
    }

    public final List<List<AppearanceControl>> getRows() {
        return this.rows;
    }

    private String component1() {
        return this.title;
    }

    private List<List<AppearanceControl>> component2() {
        return this.rows;
    }

    /*
     * WARNING - void declaration
     */
    private static ControlGroup copy(String title, List<? extends List<AppearanceControl>> rows) {
        void var1_1;
        String string2;
        Intrinsics.checkNotNullParameter(rows, (String)"rows");
        return new ControlGroup(string2, (List<? extends List<AppearanceControl>>)var1_1);
    }

    private static /* synthetic */ ControlGroup copy$default$2a0c8869(ControlGroup object, String object2, List list, int n) {
        if ((n & 1) != 0) {
            object2 = ((ControlGroup)object).title;
        }
        if ((n & 2) != 0) {
            list = ((ControlGroup)object).rows;
        }
        String string2 = object2;
        object2 = list;
        object = string2;
        Intrinsics.checkNotNullParameter((Object)object2, (String)"rows");
        return new ControlGroup((String)object, (List<? extends List<AppearanceControl>>)object2);
    }

    public final String toString() {
        return "ControlGroup(title=" + this.title + ", rows=" + this.rows + ")";
    }

    public final int hashCode() {
        int n = this.title == null ? 0 : this.title.hashCode();
        n = n * 31 + ((Object)this.rows).hashCode();
        return n;
    }

    public final boolean equals(Object other) {
        ControlGroup controlGroup;
        if (this == other) {
            return true;
        }
        if (!(other instanceof ControlGroup)) {
            return false;
        }
        controlGroup = controlGroup;
        if (!Intrinsics.areEqual((Object)this.title, (Object)controlGroup.title)) {
            return false;
        }
        return Intrinsics.areEqual(this.rows, controlGroup.rows);
    }
}

