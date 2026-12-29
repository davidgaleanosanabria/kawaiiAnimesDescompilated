package com.darkdeveloper.kawaiianimes.ui.settings;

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
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: SettingsModel.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/settings/SettingsNav.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005J\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005J(\u0010\u000b\u001a\u0004\u0018\u00010\n2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00052\b\u0010\f\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\u000eJ\u0016\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\u000eÊ\u0001\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0012"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/settings/SettingsNav;", "", "<init>", "()V", "flat", "", "Lcom/darkdeveloper/kawaiianimes/ui/settings/SettingRow;", "groups", "Lcom/darkdeveloper/kawaiianimes/ui/settings/SettingsGroup;", "enabledIds", "", "step", "currentId", "direction", "", "cycled", "row", "Lcom/darkdeveloper/kawaiianimes/ui/settings/SettingRow$Choice;", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nSettingsModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SettingsModel.kt\ncom/darkdeveloper/kawaiianimes/ui/settings/SettingsNav\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,65:1\n1550#2:66\n1639#2,5:67\n777#2:72\n873#2,2:73\n1745#2:75\n1820#2,3:76\n*S KotlinDebug\n*F\n+ 1 SettingsModel.kt\ncom/darkdeveloper/kawaiianimes/ui/settings/SettingsNav\n*L\n50#1:66\n50#1:67,5\n52#1:72\n52#1:73,2\n52#1:75\n52#1:76,3\n*E\n"})
public final class SettingsNav {
    public static final SettingsNav INSTANCE = new SettingsNav();

    @JvmField
    private static int $stable;

    private SettingsNav() {
    }

    public static List<SettingRow> flat(List<SettingsGroup> groups) {
        Intrinsics.checkNotNullParameter(groups, "groups");
        List<SettingsGroup> $this$flatMapTo$iv$iv = groups;
        Collection destination$iv$iv = new ArrayList();
        Iterator it = $this$flatMapTo$iv$iv.iterator();
        while (it.hasNext()) {
            Iterable list$iv$iv = ((SettingsGroup) it.next()).getRows();
            CollectionsKt.addAll(destination$iv$iv, list$iv$iv);
        }
        return (List) destination$iv$iv;
    }

    public final List<String> enabledIds(List<SettingsGroup> groups) {
        Intrinsics.checkNotNullParameter(groups, "groups");
        Iterable $this$filterTo$iv$iv = flat(groups);
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filterTo$iv$iv) {
            if (((SettingRow) element$iv$iv).getEnabled()) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$map$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            SettingRow it = (SettingRow) item$iv$iv;
            destination$iv$iv2.add(it.getId());
        }
        return (List) destination$iv$iv2;
    }

    public final String step(List<SettingsGroup> groups, String currentId, int direction) {
        Intrinsics.checkNotNullParameter(groups, "groups");
        List<String> listEnabledIds = enabledIds(groups);
        if (listEnabledIds.isEmpty()) {
            return null;
        }
        int index = CollectionsKt.indexOf(listEnabledIds, currentId);
        if (index < 0) {
            return (String) CollectionsKt.first(listEnabledIds);
        }
        return listEnabledIds.get(RangesKt.coerceIn(index + direction, 0, CollectionsKt.getLastIndex(listEnabledIds)));
    }

    public static int cycled(SettingRow.Choice row, int direction) {
        Intrinsics.checkNotNullParameter(row, "row");
        return Math.floorMod(row.getSelected() + direction, RangesKt.coerceAtLeast(row.getOptions().size(), 1));
    }
}
