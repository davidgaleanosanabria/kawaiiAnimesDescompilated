package com.darkdeveloper.kawaiianimes.ui.profile.appearance;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppearanceLogic.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/appearance/ControlGroup.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0005HÆ\u0003J+\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0005HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001d\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fÊ\u0001\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u0016"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/ControlGroup;", "", "title", "", "rows", "", "Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceControl;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getTitle", "()Ljava/lang/String;", "getRows", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class ControlGroup {
    private final String title;
    private final List<List<AppearanceControl>> rows;

    @JvmField
    private static int $stable;

    private String component1() {
        return this.title;
    }

    private List<List<AppearanceControl>> component2() {
        return this.rows;
    }

    private static ControlGroup copy(String title, List<? extends List<AppearanceControl>> rows) {
        Intrinsics.checkNotNullParameter(rows, "rows");
        return new ControlGroup(title, rows);
    }

    public final String toString() {
        return "ControlGroup(title=" + this.title + ", rows=" + this.rows + ")";
    }

    public final int hashCode() {
        return ((this.title == null ? 0 : this.title.hashCode()) * 31) + this.rows.hashCode();
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ControlGroup)) {
            return false;
        }
        ControlGroup controlGroup = (ControlGroup) other;
        return Intrinsics.areEqual(this.title, controlGroup.title) && Intrinsics.areEqual(this.rows, controlGroup.rows);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ControlGroup(String title, List<? extends List<AppearanceControl>> list) {
        Intrinsics.checkNotNullParameter(list, "rows");
        this.title = title;
        this.rows = list;
    }

    public final String getTitle() {
        return this.title;
    }

    public final List<List<AppearanceControl>> getRows() {
        return this.rows;
    }

    private static /* synthetic */ ControlGroup copy$default$2a0c8869(ControlGroup controlGroup, String str, List list, int i) {
        if ((i & 1) != 0) {
            str = controlGroup.title;
        }
        if ((i & 2) != 0) {
            list = controlGroup.rows;
        }
        List list2 = list;
        Intrinsics.checkNotNullParameter(list2, "rows");
        return new ControlGroup(str, list2);
    }
}
