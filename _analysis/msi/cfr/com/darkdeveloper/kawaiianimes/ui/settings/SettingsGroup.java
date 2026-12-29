/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  androidx.compose.ui.graphics.vector.ImageVector
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.ui.settings;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.graphics.vector.ImageVector;
import com.darkdeveloper.kawaiianimes.ui.settings.SettingRow;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\u0005H\u00c6\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u00c6\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J9\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u001b\u001a\u00020\u001cH\u00d6\u0081\u0004J\n\u0010\u001d\u001a\u00020\u0003H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\r\u00ca\u0001\f\b\u001f\u0012\b\b \u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006\u001e"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/settings/SettingsGroup;", "", "title", "", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "rows", "", "Lcom/darkdeveloper/kawaiianimes/ui/settings/SettingRow;", "footer", "<init>", "(Ljava/lang/String;Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/util/List;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getIcon", "()Landroidx/compose/ui/graphics/vector/ImageVector;", "getRows", "()Ljava/util/List;", "getFooter", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
public final class SettingsGroup {
    private final String title;
    private final ImageVector icon;
    private final List<SettingRow> rows;
    private final String footer;
    @JvmField
    public static final int $stable = 8;

    /*
     * WARNING - void declaration
     */
    public SettingsGroup(String title, ImageVector icon, List<? extends SettingRow> rows, String footer) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)title, (String)"title");
        Intrinsics.checkNotNullParameter((Object)icon, (String)"icon");
        Intrinsics.checkNotNullParameter(rows, (String)"rows");
        this.title = var1_1;
        this.icon = var2_2;
        this.rows = var3_3;
        this.footer = footer;
    }

    public /* synthetic */ SettingsGroup(String string2, ImageVector imageVector, List list, String string3, int n) {
        this(string2, imageVector, list, null);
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

    /*
     * WARNING - void declaration
     */
    private static SettingsGroup copy(String title, ImageVector icon, List<? extends SettingRow> rows, String footer) {
        void var3_3;
        void var2_2;
        void var1_1;
        String string2;
        Intrinsics.checkNotNullParameter((Object)title, (String)"title");
        Intrinsics.checkNotNullParameter((Object)icon, (String)"icon");
        Intrinsics.checkNotNullParameter(rows, (String)"rows");
        return new SettingsGroup(string2, (ImageVector)var1_1, (List<? extends SettingRow>)var2_2, (String)var3_3);
    }

    private static /* synthetic */ SettingsGroup copy$default$5cf81b4a(SettingsGroup object, String string2, ImageVector object2, List object3, String string3, int n) {
        if ((n & 1) != 0) {
            string2 = ((SettingsGroup)object).title;
        }
        if ((n & 2) != 0) {
            object2 = ((SettingsGroup)object).icon;
        }
        if ((n & 4) != 0) {
            object3 = ((SettingsGroup)object).rows;
        }
        if ((n & 8) != 0) {
            string3 = ((SettingsGroup)object).footer;
        }
        String string4 = string2;
        ImageVector imageVector = object2;
        List<SettingRow> list = object3;
        object3 = string3;
        object2 = list;
        string2 = imageVector;
        object = string4;
        Intrinsics.checkNotNullParameter((Object)string4, (String)"title");
        Intrinsics.checkNotNullParameter((Object)string2, (String)"icon");
        Intrinsics.checkNotNullParameter((Object)object2, (String)"rows");
        return new SettingsGroup((String)object, (ImageVector)string2, (List<? extends SettingRow>)object2, (String)object3);
    }

    public final String toString() {
        return "SettingsGroup(title=" + this.title + ", icon=" + this.icon + ", rows=" + this.rows + ", footer=" + this.footer + ")";
    }

    public final int hashCode() {
        int n = this.title.hashCode();
        n = n * 31 + this.icon.hashCode();
        n = n * 31 + ((Object)this.rows).hashCode();
        n = n * 31 + (this.footer == null ? 0 : this.footer.hashCode());
        return n;
    }

    public final boolean equals(Object other) {
        SettingsGroup settingsGroup;
        if (this == other) {
            return true;
        }
        if (!(other instanceof SettingsGroup)) {
            return false;
        }
        settingsGroup = settingsGroup;
        if (!Intrinsics.areEqual((Object)this.title, (Object)settingsGroup.title)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.icon, (Object)settingsGroup.icon)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.rows, settingsGroup.rows)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.footer, (Object)settingsGroup.footer);
    }
}

