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
 *  kotlin.ranges.RangesKt
 */
package com.darkdeveloper.kawaiianimes.ui.settings;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.ui.settings.SettingRow;
import com.darkdeveloper.kawaiianimes.ui.settings.SettingsGroup;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c1\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005J\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005J(\u0010\u000b\u001a\u0004\u0018\u00010\n2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00052\b\u0010\f\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\u000eJ\u0016\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\u000e\u00ca\u0001\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0012"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/settings/SettingsNav;", "", "<init>", "()V", "flat", "", "Lcom/darkdeveloper/kawaiianimes/ui/settings/SettingRow;", "groups", "Lcom/darkdeveloper/kawaiianimes/ui/settings/SettingsGroup;", "enabledIds", "", "step", "currentId", "direction", "", "cycled", "row", "Lcom/darkdeveloper/kawaiianimes/ui/settings/SettingRow$Choice;", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
@SourceDebugExtension(value={"SMAP\nSettingsModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SettingsModel.kt\ncom/darkdeveloper/kawaiianimes/ui/settings/SettingsNav\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,65:1\n1550#2:66\n1639#2,5:67\n777#2:72\n873#2,2:73\n1745#2:75\n1820#2,3:76\n*S KotlinDebug\n*F\n+ 1 SettingsModel.kt\ncom/darkdeveloper/kawaiianimes/ui/settings/SettingsNav\n*L\n50#1:66\n50#1:67,5\n52#1:72\n52#1:73,2\n52#1:75\n52#1:76,3\n*E\n"})
public final class SettingsNav {
    public static final SettingsNav INSTANCE = new SettingsNav();
    @JvmField
    private static int $stable;

    private SettingsNav() {
    }

    /*
     * WARNING - void declaration
     */
    public static List<SettingRow> flat(List<SettingsGroup> groups) {
        void var1_1;
        Iterator iterator;
        Intrinsics.checkNotNullParameter(groups, (String)"groups");
        groups = groups;
        Collection destination$iv$iv = new ArrayList();
        iterator = iterator.iterator();
        while (iterator.hasNext()) {
            Object object = iterator.next();
            object = (SettingsGroup)object;
            Iterable list$iv$iv = ((SettingsGroup)object).getRows();
            CollectionsKt.addAll((Collection)destination$iv$iv, object);
        }
        return (List)var1_1;
    }

    /*
     * WARNING - void declaration
     */
    public final List<String> enabledIds(List<SettingsGroup> groups) {
        void var1_1;
        SettingRow settingRow;
        Object $this$filterTo$iv$iv;
        Intrinsics.checkNotNullParameter(groups, (String)"groups");
        groups = SettingsNav.flat(groups);
        Object object = groups;
        Collection destination$iv$iv = new ArrayList();
        $this$filterTo$iv$iv = $this$filterTo$iv$iv.iterator();
        while ($this$filterTo$iv$iv.hasNext()) {
            Object element$iv$iv = $this$filterTo$iv$iv.next();
            settingRow = (SettingRow)element$iv$iv;
            if (!settingRow.getEnabled()) continue;
            destination$iv$iv.add(element$iv$iv);
        }
        Iterable $this$map$iv = (List)destination$iv$iv;
        $this$filterTo$iv$iv = $this$map$iv;
        destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        object = object.iterator();
        while (object.hasNext()) {
            void it;
            Collection collection;
            Object item$iv$iv = object.next();
            settingRow = (SettingRow)((Object)collection);
            collection = destination$iv$iv;
            collection.add(it.getId());
        }
        return (List)var1_1;
    }

    /*
     * WARNING - void declaration
     */
    public final String step(List<SettingsGroup> groups, String currentId, int direction) {
        void var1_1;
        void var3_4;
        void var2_3;
        Intrinsics.checkNotNullParameter(groups, (String)"groups");
        List<String> ids = this.enabledIds(groups);
        if (ids.isEmpty()) {
            return null;
        }
        int index = CollectionsKt.indexOf(ids, (Object)currentId);
        if (index < 0) {
            return (String)CollectionsKt.first(ids);
        }
        return ids.get(RangesKt.coerceIn((int)(var2_3 + var3_4), (int)0, (int)CollectionsKt.getLastIndex((List)var1_1)));
    }

    /*
     * WARNING - void declaration
     */
    public static int cycled(SettingRow.Choice row, int direction) {
        SettingRow.Choice choice;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)row, (String)"row");
        return Math.floorMod(row.getSelected() + var1_1, RangesKt.coerceAtLeast((int)choice.getOptions().size(), (int)1));
    }
}

