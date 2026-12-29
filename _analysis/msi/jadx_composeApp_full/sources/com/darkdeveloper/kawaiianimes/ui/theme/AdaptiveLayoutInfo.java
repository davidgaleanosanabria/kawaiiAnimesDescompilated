package com.darkdeveloper.kawaiianimes.ui.theme;

import androidx.compose.runtime.Immutable;
import androidx.compose.ui.unit.DpSize;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Dimens.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/theme/AdaptiveLayoutInfo.class */
@Immutable
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u001c\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u000eJ\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\bHÆ\u0003J\t\u0010!\u001a\u00020\nHÆ\u0003JB\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001¢\u0006\u0004\b#\u0010$J\u0014\u0010%\u001a\u00020\n2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010'\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010(\u001a\u00020)HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0015R\u0011\u0010\u0016\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u0017\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0015R\u0011\u0010\u0018\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0015R\u0011\u0010\u001a\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0015Ê\u0001\u0002\b+¨\u0006*"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/theme/AdaptiveLayoutInfo;", "", "windowSize", "Landroidx/compose/ui/unit/DpSize;", "widthLevel", "", "deviceLevel", "formFactor", "Lcom/darkdeveloper/kawaiianimes/ui/theme/AppFormFactor;", "isTabletop", "", "<init>", "(JIILcom/darkdeveloper/kawaiianimes/ui/theme/AppFormFactor;ZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getWindowSize-MYxV2XQ", "()J", "J", "getWidthLevel", "()I", "getDeviceLevel", "getFormFactor", "()Lcom/darkdeveloper/kawaiianimes/ui/theme/AppFormFactor;", "()Z", "isCompactWidth", "isTablet", "usesNavigationRail", "getUsesNavigationRail", "showsAllNavigationLabels", "getShowsAllNavigationLabels", "component1", "component1-MYxV2XQ", "component2", "component3", "component4", "component5", "copy", "copy-IbIYxLY", "(JIILcom/darkdeveloper/kawaiianimes/ui/theme/AppFormFactor;Z)Lcom/darkdeveloper/kawaiianimes/ui/theme/AdaptiveLayoutInfo;", "equals", "other", "hashCode", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/Immutable;"})
public final /* data */ class AdaptiveLayoutInfo {
    private final long windowSize;
    private final int widthLevel;
    private final int deviceLevel;
    private final AppFormFactor formFactor;
    private final boolean isTabletop;

    @JvmField
    private static int $stable;

    /* JADX INFO: renamed from: component1-MYxV2XQ, reason: not valid java name */
    private long m1832component1MYxV2XQ() {
        return this.windowSize;
    }

    private int component2() {
        return this.widthLevel;
    }

    private int component3() {
        return this.deviceLevel;
    }

    private AppFormFactor component4() {
        return this.formFactor;
    }

    private boolean component5() {
        return this.isTabletop;
    }

    /* JADX INFO: renamed from: copy-IbIYxLY, reason: not valid java name */
    private static AdaptiveLayoutInfo m1833copyIbIYxLY(long windowSize, int widthLevel, int deviceLevel, AppFormFactor formFactor, boolean isTabletop) {
        Intrinsics.checkNotNullParameter(formFactor, "formFactor");
        return new AdaptiveLayoutInfo(windowSize, widthLevel, deviceLevel, formFactor, isTabletop, (byte) 0);
    }

    public final String toString() {
        return "AdaptiveLayoutInfo(windowSize=" + DpSize.toString-impl(this.windowSize) + ", widthLevel=" + this.widthLevel + ", deviceLevel=" + this.deviceLevel + ", formFactor=" + this.formFactor + ", isTabletop=" + this.isTabletop + ")";
    }

    public final int hashCode() {
        return (((((((DpSize.hashCode-impl(this.windowSize) * 31) + Integer.hashCode(this.widthLevel)) * 31) + Integer.hashCode(this.deviceLevel)) * 31) + this.formFactor.hashCode()) * 31) + Boolean.hashCode(this.isTabletop);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdaptiveLayoutInfo)) {
            return false;
        }
        AdaptiveLayoutInfo adaptiveLayoutInfo = (AdaptiveLayoutInfo) other;
        return DpSize.equals-impl0(this.windowSize, adaptiveLayoutInfo.windowSize) && this.widthLevel == adaptiveLayoutInfo.widthLevel && this.deviceLevel == adaptiveLayoutInfo.deviceLevel && this.formFactor == adaptiveLayoutInfo.formFactor && this.isTabletop == adaptiveLayoutInfo.isTabletop;
    }

    public /* synthetic */ AdaptiveLayoutInfo(long windowSize, int widthLevel, int deviceLevel, AppFormFactor formFactor, boolean isTabletop, byte b) {
        this(windowSize, widthLevel, deviceLevel, formFactor, isTabletop);
    }

    private AdaptiveLayoutInfo(long windowSize, int widthLevel, int deviceLevel, AppFormFactor formFactor, boolean isTabletop) {
        Intrinsics.checkNotNullParameter(formFactor, "formFactor");
        this.windowSize = windowSize;
        this.widthLevel = widthLevel;
        this.deviceLevel = deviceLevel;
        this.formFactor = formFactor;
        this.isTabletop = isTabletop;
    }

    /* JADX INFO: renamed from: getWindowSize-MYxV2XQ, reason: not valid java name */
    private long m1831getWindowSizeMYxV2XQ() {
        return this.windowSize;
    }

    public final int getWidthLevel() {
        return this.widthLevel;
    }

    public final int getDeviceLevel() {
        return this.deviceLevel;
    }

    public final AppFormFactor getFormFactor() {
        return this.formFactor;
    }

    private boolean isTabletop() {
        return this.isTabletop;
    }

    public final boolean isCompactWidth() {
        return this.widthLevel == 0;
    }

    public final boolean isTablet() {
        return this.formFactor == AppFormFactor.TABLET;
    }

    private boolean getUsesNavigationRail() {
        return this.formFactor == AppFormFactor.TABLET || this.formFactor == AppFormFactor.DESKTOP;
    }

    public final boolean getShowsAllNavigationLabels() {
        return this.formFactor != AppFormFactor.PHONE || DpSize.getWidth-D9Ej5fM(this.windowSize) > 300.0f;
    }

    /* JADX INFO: renamed from: copy-IbIYxLY$default$1ee814ad, reason: not valid java name */
    private static /* synthetic */ AdaptiveLayoutInfo m1834copyIbIYxLY$default$1ee814ad(AdaptiveLayoutInfo adaptiveLayoutInfo, long j, int i, int i2, AppFormFactor appFormFactor, boolean z, int i3) {
        if ((i3 & 1) != 0) {
            j = adaptiveLayoutInfo.windowSize;
        }
        if ((i3 & 2) != 0) {
            i = adaptiveLayoutInfo.widthLevel;
        }
        if ((i3 & 4) != 0) {
            i2 = adaptiveLayoutInfo.deviceLevel;
        }
        if ((i3 & 8) != 0) {
            appFormFactor = adaptiveLayoutInfo.formFactor;
        }
        if ((i3 & 16) != 0) {
            z = adaptiveLayoutInfo.isTabletop;
        }
        AppFormFactor appFormFactor2 = appFormFactor;
        Intrinsics.checkNotNullParameter(appFormFactor2, "formFactor");
        return new AdaptiveLayoutInfo(j, i, i2, appFormFactor2, z, (byte) 0);
    }
}
