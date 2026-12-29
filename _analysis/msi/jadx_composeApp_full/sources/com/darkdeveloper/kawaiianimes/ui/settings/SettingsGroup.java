package com.darkdeveloper.kawaiianimes.ui.settings;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.graphics.vector.ImageVector;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SettingsModel.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/settings/SettingsGroup.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rÊ\u0001\f\b\u001f\u0012\b\b \u0012\u0004\b\u0003\u0010\u0000¨\u0006\u001e"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/settings/SettingsGroup;", "", "title", "", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "rows", "", "Lcom/darkdeveloper/kawaiianimes/ui/settings/SettingRow;", "footer", "<init>", "(Ljava/lang/String;Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/util/List;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getIcon", "()Landroidx/compose/ui/graphics/vector/ImageVector;", "getRows", "()Ljava/util/List;", "getFooter", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class SettingsGroup {
    private final String title;
    private final ImageVector icon;
    private final List<SettingRow> rows;
    private final String footer;

    @JvmField
    public static final int $stable = 8;

    private String component1() {
        return this.title;
    }

    private ImageVector component2() {
        return this.icon;
    }

    private List<SettingRow> component3() {
        return this.rows;
    }

    private String component4() {
        return this.footer;
    }

    private static SettingsGroup copy(String title, ImageVector icon, List<? extends SettingRow> rows, String footer) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(rows, "rows");
        return new SettingsGroup(title, icon, rows, footer);
    }

    public final String toString() {
        return "SettingsGroup(title=" + this.title + ", icon=" + this.icon + ", rows=" + this.rows + ", footer=" + this.footer + ")";
    }

    public final int hashCode() {
        return (((((this.title.hashCode() * 31) + this.icon.hashCode()) * 31) + this.rows.hashCode()) * 31) + (this.footer == null ? 0 : this.footer.hashCode());
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SettingsGroup)) {
            return false;
        }
        SettingsGroup settingsGroup = (SettingsGroup) other;
        return Intrinsics.areEqual(this.title, settingsGroup.title) && Intrinsics.areEqual(this.icon, settingsGroup.icon) && Intrinsics.areEqual(this.rows, settingsGroup.rows) && Intrinsics.areEqual(this.footer, settingsGroup.footer);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SettingsGroup(String title, ImageVector icon, List<? extends SettingRow> list, String footer) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(list, "rows");
        this.title = title;
        this.icon = icon;
        this.rows = list;
        this.footer = footer;
    }

    public /* synthetic */ SettingsGroup(String str, ImageVector imageVector, List list, String str2, int i) {
        this(str, imageVector, list, null);
    }

    public final String getTitle() {
        return this.title;
    }

    public final ImageVector getIcon() {
        return this.icon;
    }

    public final List<SettingRow> getRows() {
        return this.rows;
    }

    public final String getFooter() {
        return this.footer;
    }

    private static /* synthetic */ SettingsGroup copy$default$5cf81b4a(SettingsGroup settingsGroup, String str, ImageVector imageVector, List list, String str2, int i) {
        if ((i & 1) != 0) {
            str = settingsGroup.title;
        }
        if ((i & 2) != 0) {
            imageVector = settingsGroup.icon;
        }
        if ((i & 4) != 0) {
            list = settingsGroup.rows;
        }
        if ((i & 8) != 0) {
            str2 = settingsGroup.footer;
        }
        String str3 = str;
        ImageVector imageVector2 = imageVector;
        List list2 = list;
        Intrinsics.checkNotNullParameter(str3, "title");
        Intrinsics.checkNotNullParameter(imageVector2, "icon");
        Intrinsics.checkNotNullParameter(list2, "rows");
        return new SettingsGroup(str3, imageVector2, list2, str2);
    }
}
