package com.darkdeveloper.kawaiianimes.ui.components;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DesktopToastContent.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/components/DesktopToastContent.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0011J:\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u0018J\u0014\u0010\u0019\u001a\u00020\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011Ê\u0001\f\b\u001f\u0012\b\b \u0012\u0004\b\u0003\u0010\u0002¨\u0006\u001e"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/components/DesktopToastContent;", "", "kind", "Lcom/darkdeveloper/kawaiianimes/ui/components/ToastKind;", "title", "", "subtitle", "added", "", "<init>", "(Lcom/darkdeveloper/kawaiianimes/ui/components/ToastKind;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "getKind", "()Lcom/darkdeveloper/kawaiianimes/ui/components/ToastKind;", "getTitle", "()Ljava/lang/String;", "getSubtitle", "getAdded", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "copy", "(Lcom/darkdeveloper/kawaiianimes/ui/components/ToastKind;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/darkdeveloper/kawaiianimes/ui/components/DesktopToastContent;", "equals", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class DesktopToastContent {
    private final ToastKind kind;
    private final String title;
    private final String subtitle;
    private final Boolean added;

    @JvmField
    public static final int $stable = 0;

    private ToastKind component1() {
        return this.kind;
    }

    private String component2() {
        return this.title;
    }

    private String component3() {
        return this.subtitle;
    }

    private Boolean component4() {
        return this.added;
    }

    private static DesktopToastContent copy(ToastKind kind, String title, String subtitle, Boolean added) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(title, "title");
        return new DesktopToastContent(kind, title, subtitle, added);
    }

    public final String toString() {
        return "DesktopToastContent(kind=" + this.kind + ", title=" + this.title + ", subtitle=" + this.subtitle + ", added=" + this.added + ")";
    }

    public final int hashCode() {
        return (((((this.kind.hashCode() * 31) + this.title.hashCode()) * 31) + (this.subtitle == null ? 0 : this.subtitle.hashCode())) * 31) + (this.added == null ? 0 : this.added.hashCode());
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DesktopToastContent)) {
            return false;
        }
        DesktopToastContent desktopToastContent = (DesktopToastContent) other;
        return this.kind == desktopToastContent.kind && Intrinsics.areEqual(this.title, desktopToastContent.title) && Intrinsics.areEqual(this.subtitle, desktopToastContent.subtitle) && Intrinsics.areEqual(this.added, desktopToastContent.added);
    }

    public DesktopToastContent(ToastKind kind, String title, String subtitle, Boolean added) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(title, "title");
        this.kind = kind;
        this.title = title;
        this.subtitle = subtitle;
        this.added = added;
    }

    public final ToastKind getKind() {
        return this.kind;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    private Boolean getAdded() {
        return this.added;
    }

    private static /* synthetic */ DesktopToastContent copy$default$49a6b5e2(DesktopToastContent desktopToastContent, ToastKind toastKind, String str, String str2, Boolean bool, int i) {
        if ((i & 1) != 0) {
            toastKind = desktopToastContent.kind;
        }
        if ((i & 2) != 0) {
            str = desktopToastContent.title;
        }
        if ((i & 4) != 0) {
            str2 = desktopToastContent.subtitle;
        }
        if ((i & 8) != 0) {
            bool = desktopToastContent.added;
        }
        ToastKind toastKind2 = toastKind;
        String str3 = str;
        Intrinsics.checkNotNullParameter(toastKind2, "kind");
        Intrinsics.checkNotNullParameter(str3, "title");
        return new DesktopToastContent(toastKind2, str3, str2, bool);
    }
}
