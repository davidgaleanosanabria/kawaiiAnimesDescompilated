package com.darkdeveloper.kawaiianimes.ui.profile.appearance;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AppearanceLogic.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceLayout.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B;\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00070\u0005HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003JE\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u00052\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0001J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u001eHÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u001d\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00050\u00058F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u000eÊ\u0001\f\b \u0012\b\b!\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u001f"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceLayout;", "", "photo", "Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceControl;", "frames", "", "groups", "Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/ControlGroup;", "footer", "<init>", "(Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceControl;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getPhoto", "()Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceControl;", "getFrames", "()Ljava/util/List;", "getGroups", "getFooter", "controlRows", "getControlRows", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nAppearanceLogic.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppearanceLogic.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceLayout\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,128:1\n1550#2:129\n1639#2,5:130\n*S KotlinDebug\n*F\n+ 1 AppearanceLogic.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceLayout\n*L\n25#1:129\n25#1:130,5\n*E\n"})
public final /* data */ class AppearanceLayout {
    private final AppearanceControl photo;
    private final List<AppearanceControl> frames;
    private final List<ControlGroup> groups;
    private final List<AppearanceControl> footer;

    @JvmField
    public static final int $stable = 0;

    private AppearanceControl component1() {
        return this.photo;
    }

    private List<AppearanceControl> component2() {
        return this.frames;
    }

    private List<ControlGroup> component3() {
        return this.groups;
    }

    private List<AppearanceControl> component4() {
        return this.footer;
    }

    private static AppearanceLayout copy(AppearanceControl photo, List<AppearanceControl> frames, List<ControlGroup> groups, List<AppearanceControl> footer) {
        Intrinsics.checkNotNullParameter(frames, "frames");
        Intrinsics.checkNotNullParameter(groups, "groups");
        Intrinsics.checkNotNullParameter(footer, "footer");
        return new AppearanceLayout(photo, frames, groups, footer);
    }

    public final String toString() {
        return "AppearanceLayout(photo=" + this.photo + ", frames=" + this.frames + ", groups=" + this.groups + ", footer=" + this.footer + ")";
    }

    public final int hashCode() {
        return ((((((this.photo == null ? 0 : this.photo.hashCode()) * 31) + this.frames.hashCode()) * 31) + this.groups.hashCode()) * 31) + this.footer.hashCode();
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppearanceLayout)) {
            return false;
        }
        AppearanceLayout appearanceLayout = (AppearanceLayout) other;
        return Intrinsics.areEqual(this.photo, appearanceLayout.photo) && Intrinsics.areEqual(this.frames, appearanceLayout.frames) && Intrinsics.areEqual(this.groups, appearanceLayout.groups) && Intrinsics.areEqual(this.footer, appearanceLayout.footer);
    }

    public AppearanceLayout(AppearanceControl photo, List<AppearanceControl> list, List<ControlGroup> list2, List<AppearanceControl> list3) {
        Intrinsics.checkNotNullParameter(list, "frames");
        Intrinsics.checkNotNullParameter(list2, "groups");
        Intrinsics.checkNotNullParameter(list3, "footer");
        this.photo = photo;
        this.frames = list;
        this.groups = list2;
        this.footer = list3;
    }

    public final AppearanceControl getPhoto() {
        return this.photo;
    }

    public final List<AppearanceControl> getFrames() {
        return this.frames;
    }

    public final List<ControlGroup> getGroups() {
        return this.groups;
    }

    public final List<AppearanceControl> getFooter() {
        return this.footer;
    }

    public final List<List<AppearanceControl>> getControlRows() {
        Iterable $this$flatMapTo$iv$iv = this.groups;
        Collection destination$iv$iv = new ArrayList();
        Iterator it = $this$flatMapTo$iv$iv.iterator();
        while (it.hasNext()) {
            Iterable list$iv$iv = ((ControlGroup) it.next()).getRows();
            CollectionsKt.addAll(destination$iv$iv, list$iv$iv);
        }
        return (List) destination$iv$iv;
    }

    private static /* synthetic */ AppearanceLayout copy$default$69b41196(AppearanceLayout appearanceLayout, AppearanceControl appearanceControl, List list, List list2, List list3, int i) {
        if ((i & 1) != 0) {
            appearanceControl = appearanceLayout.photo;
        }
        if ((i & 2) != 0) {
            list = appearanceLayout.frames;
        }
        if ((i & 4) != 0) {
            list2 = appearanceLayout.groups;
        }
        if ((i & 8) != 0) {
            list3 = appearanceLayout.footer;
        }
        List list4 = list;
        List list5 = list2;
        List list6 = list3;
        Intrinsics.checkNotNullParameter(list4, "frames");
        Intrinsics.checkNotNullParameter(list5, "groups");
        Intrinsics.checkNotNullParameter(list6, "footer");
        return new AppearanceLayout(appearanceControl, list4, list5, list6);
    }
}
