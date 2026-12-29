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
import com.darkdeveloper.kawaiianimes.ui.profile.appearance.AppearanceTarget;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0019\u001a\u00020\bH\u00c6\u0003J\t\u0010\u001a\u001a\u00020\bH\u00c6\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003JG\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005H\u00c6\u0001J\u0014\u0010\u001d\u001a\u00020\b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u001f\u001a\u00020 H\u00d6\u0081\u0004J\n\u0010!\u001a\u00020\u0005H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010\u00ca\u0001\f\b#\u0012\b\b$\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\""}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceControl;", "", "target", "Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceTarget;", "id", "", "label", "selected", "", "enabled", "swatch", "<init>", "(Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceTarget;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/String;)V", "getTarget", "()Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceTarget;", "getId", "()Ljava/lang/String;", "getLabel", "getSelected", "()Z", "getEnabled", "getSwatch", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class AppearanceControl {
    private final AppearanceTarget target;
    private final String id;
    private final String label;
    private final boolean selected;
    private final boolean enabled;
    private final String swatch;
    @JvmField
    public static final int $stable;

    /*
     * WARNING - void declaration
     */
    private AppearanceControl(AppearanceTarget target, String id, String label, boolean selected, boolean enabled, String swatch) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)((Object)target), (String)"target");
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)label, (String)"label");
        this.target = var1_1;
        this.id = var2_2;
        this.label = var3_3;
        this.selected = selected;
        this.enabled = enabled;
        this.swatch = swatch;
    }

    public /* synthetic */ AppearanceControl(AppearanceTarget appearanceTarget, String string2, String string3, boolean bl, boolean bl2, String string4, int n) {
        if ((n & 8) != 0) {
            bl = false;
        }
        if ((n & 0x10) != 0) {
            bl2 = true;
        }
        if ((n & 0x20) != 0) {
            string4 = null;
        }
        this(appearanceTarget, string2, string3, bl, bl2, string4);
    }

    public final AppearanceTarget getTarget() {
        return this.target;
    }

    public final String getId() {
        return this.id;
    }

    public final String getLabel() {
        return this.label;
    }

    public final boolean getSelected() {
        return this.selected;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final String getSwatch() {
        return this.swatch;
    }

    private AppearanceTarget component1() {
        return this.target;
    }

    private String component2() {
        return this.id;
    }

    private String component3() {
        return this.label;
    }

    private boolean component4() {
        return this.selected;
    }

    private boolean component5() {
        return this.enabled;
    }

    private String component6() {
        return this.swatch;
    }

    /*
     * WARNING - void declaration
     */
    private static AppearanceControl copy(AppearanceTarget target, String id, String label, boolean selected, boolean enabled, String swatch) {
        void var3_3;
        void var2_2;
        void var1_1;
        AppearanceTarget appearanceTarget;
        Intrinsics.checkNotNullParameter((Object)((Object)target), (String)"target");
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)label, (String)"label");
        return new AppearanceControl(appearanceTarget, (String)var1_1, (String)var2_2, (boolean)var3_3, enabled, swatch);
    }

    public static /* synthetic */ AppearanceControl copy$default$7dce8d25(AppearanceControl object, AppearanceTarget object2, String string2, String string3, boolean bl, boolean bl2, String string4, int n) {
        object2 = object.target;
        string2 = object.id;
        bl = object.selected;
        bl2 = object.enabled;
        string4 = object.swatch;
        AppearanceTarget appearanceTarget = object2;
        String string5 = string2;
        boolean bl3 = bl;
        String string6 = string4;
        bl = bl2;
        boolean bl4 = bl3;
        string2 = string3;
        object2 = string5;
        object = appearanceTarget;
        Intrinsics.checkNotNullParameter((Object)((Object)appearanceTarget), (String)"target");
        Intrinsics.checkNotNullParameter((Object)object2, (String)"id");
        Intrinsics.checkNotNullParameter((Object)string2, (String)"label");
        return new AppearanceControl((AppearanceTarget)((Object)object), (String)object2, string2, bl4, bl, string6);
    }

    public final String toString() {
        return "AppearanceControl(target=" + this.target + ", id=" + this.id + ", label=" + this.label + ", selected=" + this.selected + ", enabled=" + this.enabled + ", swatch=" + this.swatch + ")";
    }

    public final int hashCode() {
        int n = this.target.hashCode();
        n = n * 31 + this.id.hashCode();
        n = n * 31 + this.label.hashCode();
        n = n * 31 + Boolean.hashCode(this.selected);
        n = n * 31 + Boolean.hashCode(this.enabled);
        n = n * 31 + (this.swatch == null ? 0 : this.swatch.hashCode());
        return n;
    }

    public final boolean equals(Object other) {
        AppearanceControl appearanceControl;
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppearanceControl)) {
            return false;
        }
        appearanceControl = appearanceControl;
        if (this.target != appearanceControl.target) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.id, (Object)appearanceControl.id)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.label, (Object)appearanceControl.label)) {
            return false;
        }
        if (this.selected != appearanceControl.selected) {
            return false;
        }
        if (this.enabled != appearanceControl.enabled) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.swatch, (Object)appearanceControl.swatch);
    }
}

