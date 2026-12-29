package com.darkdeveloper.kawaiianimes.ui.profile.appearance;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppearanceLogic.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceControl.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003J\t\u0010\u001a\u001a\u00020\bHÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003JG\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u001d\u001a\u00020\b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001f\u001a\u00020 HÖ\u0081\u0004J\n\u0010!\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010Ê\u0001\f\b#\u0012\b\b$\u0012\u0004\b\u0003\u0010\u0002¨\u0006\""}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceControl;", "", "target", "Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceTarget;", "id", "", "label", "selected", "", "enabled", "swatch", "<init>", "(Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceTarget;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/String;)V", "getTarget", "()Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceTarget;", "getId", "()Ljava/lang/String;", "getLabel", "getSelected", "()Z", "getEnabled", "getSwatch", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class AppearanceControl {
    private final AppearanceTarget target;
    private final String id;
    private final String label;
    private final boolean selected;
    private final boolean enabled;
    private final String swatch;

    @JvmField
    public static final int $stable = 0;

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

    private static AppearanceControl copy(AppearanceTarget target, String id, String label, boolean selected, boolean enabled, String swatch) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(label, "label");
        return new AppearanceControl(target, id, label, selected, enabled, swatch);
    }

    public final String toString() {
        return "AppearanceControl(target=" + this.target + ", id=" + this.id + ", label=" + this.label + ", selected=" + this.selected + ", enabled=" + this.enabled + ", swatch=" + this.swatch + ")";
    }

    public final int hashCode() {
        return (((((((((this.target.hashCode() * 31) + this.id.hashCode()) * 31) + this.label.hashCode()) * 31) + Boolean.hashCode(this.selected)) * 31) + Boolean.hashCode(this.enabled)) * 31) + (this.swatch == null ? 0 : this.swatch.hashCode());
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppearanceControl)) {
            return false;
        }
        AppearanceControl appearanceControl = (AppearanceControl) other;
        return this.target == appearanceControl.target && Intrinsics.areEqual(this.id, appearanceControl.id) && Intrinsics.areEqual(this.label, appearanceControl.label) && this.selected == appearanceControl.selected && this.enabled == appearanceControl.enabled && Intrinsics.areEqual(this.swatch, appearanceControl.swatch);
    }

    private AppearanceControl(AppearanceTarget target, String id, String label, boolean selected, boolean enabled, String swatch) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(label, "label");
        this.target = target;
        this.id = id;
        this.label = label;
        this.selected = selected;
        this.enabled = enabled;
        this.swatch = swatch;
    }

    public /* synthetic */ AppearanceControl(AppearanceTarget appearanceTarget, String str, String str2, boolean z, boolean z2, String str3, int i) {
        this(appearanceTarget, str, str2, (i & 8) != 0 ? false : z, (i & 16) != 0 ? true : z2, (i & 32) != 0 ? null : str3);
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

    public static /* synthetic */ AppearanceControl copy$default$7dce8d25(AppearanceControl appearanceControl, AppearanceTarget appearanceTarget, String str, String str2, boolean z, boolean z2, String str3, int i) {
        AppearanceTarget appearanceTarget2 = appearanceControl.target;
        String str4 = appearanceControl.id;
        boolean z3 = appearanceControl.selected;
        boolean z4 = appearanceControl.enabled;
        String str5 = appearanceControl.swatch;
        Intrinsics.checkNotNullParameter(appearanceTarget2, "target");
        Intrinsics.checkNotNullParameter(str4, "id");
        Intrinsics.checkNotNullParameter(str2, "label");
        return new AppearanceControl(appearanceTarget2, str4, str2, z3, z4, str5);
    }
}
