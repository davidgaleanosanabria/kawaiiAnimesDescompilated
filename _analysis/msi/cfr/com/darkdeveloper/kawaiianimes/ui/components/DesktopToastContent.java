/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.ui.components;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.ui.components.ToastKind;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u00a2\u0006\u0004\b\t\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\u0005H\u00c6\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\bH\u00c6\u0003\u00a2\u0006\u0002\u0010\u0011J:\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bH\u00c6\u0001\u00a2\u0006\u0002\u0010\u0018J\u0014\u0010\u0019\u001a\u00020\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u001b\u001a\u00020\u001cH\u00d6\u0081\u0004J\n\u0010\u001d\u001a\u00020\u0005H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b\u00a2\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011\u00ca\u0001\f\b\u001f\u0012\b\b \u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u001e"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/components/DesktopToastContent;", "", "kind", "Lcom/darkdeveloper/kawaiianimes/ui/components/ToastKind;", "title", "", "subtitle", "added", "", "<init>", "(Lcom/darkdeveloper/kawaiianimes/ui/components/ToastKind;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "getKind", "()Lcom/darkdeveloper/kawaiianimes/ui/components/ToastKind;", "getTitle", "()Ljava/lang/String;", "getSubtitle", "getAdded", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "copy", "(Lcom/darkdeveloper/kawaiianimes/ui/components/ToastKind;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/darkdeveloper/kawaiianimes/ui/components/DesktopToastContent;", "equals", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class DesktopToastContent {
    private final ToastKind kind;
    private final String title;
    private final String subtitle;
    private final Boolean added;
    @JvmField
    public static final int $stable;

    /*
     * WARNING - void declaration
     */
    public DesktopToastContent(ToastKind kind, String title, String subtitle, Boolean added) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)((Object)kind), (String)"kind");
        Intrinsics.checkNotNullParameter((Object)title, (String)"title");
        this.kind = var1_1;
        this.title = var2_2;
        this.subtitle = var3_3;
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

    /*
     * WARNING - void declaration
     */
    private static DesktopToastContent copy(ToastKind kind, String title, String subtitle, Boolean added) {
        void var3_3;
        void var2_2;
        void var1_1;
        ToastKind toastKind;
        Intrinsics.checkNotNullParameter((Object)((Object)kind), (String)"kind");
        Intrinsics.checkNotNullParameter((Object)title, (String)"title");
        return new DesktopToastContent(toastKind, (String)var1_1, (String)var2_2, (Boolean)var3_3);
    }

    private static /* synthetic */ DesktopToastContent copy$default$49a6b5e2(DesktopToastContent object, ToastKind object2, String string2, String object3, Boolean bl, int n) {
        if ((n & 1) != 0) {
            object2 = object.kind;
        }
        if ((n & 2) != 0) {
            string2 = object.title;
        }
        if ((n & 4) != 0) {
            object3 = object.subtitle;
        }
        if ((n & 8) != 0) {
            bl = object.added;
        }
        ToastKind toastKind = object2;
        String string3 = string2;
        String string4 = object3;
        object3 = bl;
        string2 = string4;
        object2 = string3;
        object = toastKind;
        Intrinsics.checkNotNullParameter((Object)((Object)toastKind), (String)"kind");
        Intrinsics.checkNotNullParameter((Object)object2, (String)"title");
        return new DesktopToastContent((ToastKind)((Object)object), (String)object2, string2, (Boolean)object3);
    }

    public final String toString() {
        return "DesktopToastContent(kind=" + this.kind + ", title=" + this.title + ", subtitle=" + this.subtitle + ", added=" + this.added + ")";
    }

    public final int hashCode() {
        int n = this.kind.hashCode();
        n = n * 31 + this.title.hashCode();
        n = n * 31 + (this.subtitle == null ? 0 : this.subtitle.hashCode());
        n = n * 31 + (this.added == null ? 0 : ((Object)this.added).hashCode());
        return n;
    }

    public final boolean equals(Object other) {
        DesktopToastContent desktopToastContent;
        if (this == other) {
            return true;
        }
        if (!(other instanceof DesktopToastContent)) {
            return false;
        }
        desktopToastContent = desktopToastContent;
        if (this.kind != desktopToastContent.kind) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.title, (Object)desktopToastContent.title)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.subtitle, (Object)desktopToastContent.subtitle)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.added, (Object)desktopToastContent.added);
    }
}

