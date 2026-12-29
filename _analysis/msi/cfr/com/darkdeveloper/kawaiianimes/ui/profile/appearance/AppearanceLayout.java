/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 */
package com.darkdeveloper.kawaiianimes.ui.profile.appearance;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.ui.profile.appearance.AppearanceControl;
import com.darkdeveloper.kawaiianimes.ui.profile.appearance.ControlGroup;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B;\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u00a2\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H\u00c6\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00070\u0005H\u00c6\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H\u00c6\u0003JE\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u00052\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H\u00c6\u0001J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u001b\u001a\u00020\u001cH\u00d6\u0081\u0004J\n\u0010\u001d\u001a\u00020\u001eH\u00d6\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u001d\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00050\u00058F\u00a2\u0006\u0006\u001a\u0004\b\u0012\u0010\u000e\u00ca\u0001\f\b \u0012\b\b!\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u001f"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceLayout;", "", "photo", "Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceControl;", "frames", "", "groups", "Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/ControlGroup;", "footer", "<init>", "(Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceControl;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getPhoto", "()Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceControl;", "getFrames", "()Ljava/util/List;", "getGroups", "getFooter", "controlRows", "getControlRows", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
@SourceDebugExtension(value={"SMAP\nAppearanceLogic.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppearanceLogic.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceLayout\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,128:1\n1550#2:129\n1639#2,5:130\n*S KotlinDebug\n*F\n+ 1 AppearanceLogic.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceLayout\n*L\n25#1:129\n25#1:130,5\n*E\n"})
public final class AppearanceLayout {
    private final AppearanceControl photo;
    private final List<AppearanceControl> frames;
    private final List<ControlGroup> groups;
    private final List<AppearanceControl> footer;
    @JvmField
    public static final int $stable;

    /*
     * WARNING - void declaration
     */
    public AppearanceLayout(AppearanceControl photo, List<AppearanceControl> frames, List<ControlGroup> groups, List<AppearanceControl> footer) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter(frames, (String)"frames");
        Intrinsics.checkNotNullParameter(groups, (String)"groups");
        Intrinsics.checkNotNullParameter(footer, (String)"footer");
        this.photo = var1_1;
        this.frames = var2_2;
        this.groups = var3_3;
        this.footer = footer;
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

    /*
     * WARNING - void declaration
     */
    public final List<List<AppearanceControl>> getControlRows() {
        void var2_2;
        Object object = this.groups;
        Collection destination$iv$iv = new ArrayList();
        object = object.iterator();
        while (object.hasNext()) {
            Object object2 = object.next();
            object2 = (ControlGroup)object2;
            Iterable list$iv$iv = ((ControlGroup)object2).getRows();
            CollectionsKt.addAll((Collection)destination$iv$iv, object2);
        }
        return (List)var2_2;
    }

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

    /*
     * WARNING - void declaration
     */
    private static AppearanceLayout copy(AppearanceControl photo, List<AppearanceControl> frames, List<ControlGroup> groups, List<AppearanceControl> footer) {
        void var3_3;
        void var2_2;
        void var1_1;
        AppearanceControl appearanceControl;
        Intrinsics.checkNotNullParameter(frames, (String)"frames");
        Intrinsics.checkNotNullParameter(groups, (String)"groups");
        Intrinsics.checkNotNullParameter(footer, (String)"footer");
        return new AppearanceLayout(appearanceControl, (List<AppearanceControl>)var1_1, (List<ControlGroup>)var2_2, (List<AppearanceControl>)var3_3);
    }

    private static /* synthetic */ AppearanceLayout copy$default$69b41196(AppearanceLayout object, AppearanceControl object2, List list, List list2, List list3, int n) {
        if ((n & 1) != 0) {
            object2 = ((AppearanceLayout)object).photo;
        }
        if ((n & 2) != 0) {
            list = ((AppearanceLayout)object).frames;
        }
        if ((n & 4) != 0) {
            list2 = ((AppearanceLayout)object).groups;
        }
        if ((n & 8) != 0) {
            list3 = ((AppearanceLayout)object).footer;
        }
        AppearanceControl appearanceControl = object2;
        List<AppearanceControl> list4 = list;
        List<ControlGroup> list5 = list2;
        list2 = list3;
        list = list5;
        object2 = list4;
        object = appearanceControl;
        Intrinsics.checkNotNullParameter((Object)object2, (String)"frames");
        Intrinsics.checkNotNullParameter(list, (String)"groups");
        Intrinsics.checkNotNullParameter(list2, (String)"footer");
        return new AppearanceLayout((AppearanceControl)object, (List<AppearanceControl>)object2, list, list2);
    }

    public final String toString() {
        return "AppearanceLayout(photo=" + this.photo + ", frames=" + this.frames + ", groups=" + this.groups + ", footer=" + this.footer + ")";
    }

    public final int hashCode() {
        int n = this.photo == null ? 0 : this.photo.hashCode();
        n = n * 31 + ((Object)this.frames).hashCode();
        n = n * 31 + ((Object)this.groups).hashCode();
        n = n * 31 + ((Object)this.footer).hashCode();
        return n;
    }

    public final boolean equals(Object other) {
        AppearanceLayout appearanceLayout;
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppearanceLayout)) {
            return false;
        }
        appearanceLayout = appearanceLayout;
        if (!Intrinsics.areEqual((Object)this.photo, (Object)appearanceLayout.photo)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.frames, appearanceLayout.frames)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.groups, appearanceLayout.groups)) {
            return false;
        }
        return Intrinsics.areEqual(this.footer, appearanceLayout.footer);
    }
}

