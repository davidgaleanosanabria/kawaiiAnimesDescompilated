/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.enums.EnumEntries
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 */
package com.darkdeveloper.kawaiianimes.ui.downloads;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.ui.downloads.DownloadsSummary;
import com.darkdeveloper.kawaiianimes.ui.downloads.DownloadsViewModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u00c1\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bJ\u001c\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\n2\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\rJ\u0016\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\r\u00ca\u0001\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0010"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadFilterCycle;", "", "<init>", "()V", "next", "Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel$DownloadFilter;", "current", "step", "", "visible", "", "selected", "summary", "Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsSummary;", "count", "filter", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
@SourceDebugExtension(value={"SMAP\nDownloadsLogic.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DownloadsLogic.kt\ncom/darkdeveloper/kawaiianimes/ui/downloads/DownloadFilterCycle\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,247:1\n777#2:248\n873#2,2:249\n*S KotlinDebug\n*F\n+ 1 DownloadsLogic.kt\ncom/darkdeveloper/kawaiianimes/ui/downloads/DownloadFilterCycle\n*L\n207#1:248\n207#1:249,2\n*E\n"})
public final class DownloadFilterCycle {
    public static final DownloadFilterCycle INSTANCE = new DownloadFilterCycle();
    @JvmField
    private static int $stable;

    private DownloadFilterCycle() {
    }

    /*
     * WARNING - void declaration
     */
    public static DownloadsViewModel.DownloadFilter next(DownloadsViewModel.DownloadFilter current, int step) {
        void var2_2;
        void var1_1;
        DownloadsViewModel.DownloadFilter downloadFilter;
        Intrinsics.checkNotNullParameter((Object)((Object)current), (String)"current");
        EnumEntries<DownloadsViewModel.DownloadFilter> all = DownloadsViewModel.DownloadFilter.getEntries();
        return (DownloadsViewModel.DownloadFilter)((Object)all.get(Math.floorMod(all.indexOf((Object)downloadFilter) + var1_1, var2_2.size())));
    }

    /*
     * WARNING - void declaration
     */
    public static List<DownloadsViewModel.DownloadFilter> visible(DownloadsViewModel.DownloadFilter selected, DownloadsSummary summary) {
        void var3_3;
        Intrinsics.checkNotNullParameter((Object)((Object)selected), (String)"selected");
        Intrinsics.checkNotNullParameter((Object)summary, (String)"summary");
        Object object = (Iterable)DownloadsViewModel.DownloadFilter.getEntries();
        Collection destination$iv$iv = new ArrayList();
        object = object.iterator();
        while (object.hasNext()) {
            Object element$iv$iv = object.next();
            DownloadsViewModel.DownloadFilter it = (DownloadsViewModel.DownloadFilter)((Object)element$iv$iv);
            if (!(it == DownloadsViewModel.DownloadFilter.ALL || it == selected || DownloadFilterCycle.count(it, summary) > 0)) continue;
            destination$iv$iv.add(element$iv$iv);
        }
        return (List)var3_3;
    }

    /*
     * WARNING - void declaration
     */
    public static int count(DownloadsViewModel.DownloadFilter filter, DownloadsSummary summary) {
        DownloadsViewModel.DownloadFilter downloadFilter;
        Intrinsics.checkNotNullParameter((Object)((Object)filter), (String)"filter");
        Intrinsics.checkNotNullParameter((Object)summary, (String)"summary");
        switch (WhenMappings.$EnumSwitchMapping$0[downloadFilter.ordinal()]) {
            case 1: {
                return summary.getTotal();
            }
            case 2: {
                return summary.getRunning();
            }
            case 3: {
                return summary.getQueued();
            }
            case 4: {
                return summary.getPaused();
            }
            case 5: {
                return summary.getCompleted();
            }
            case 6: {
                void var1_1;
                return var1_1.getFailed();
            }
        }
        throw new NoWhenBranchMatchedException();
    }

    @Metadata(mv={2, 4, 0}, k=3, xi=1328)
    public static final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[DownloadsViewModel.DownloadFilter.values().length];
            try {
                nArray[DownloadsViewModel.DownloadFilter.ALL.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[DownloadsViewModel.DownloadFilter.ACTIVE.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[DownloadsViewModel.DownloadFilter.QUEUED.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[DownloadsViewModel.DownloadFilter.PAUSED.ordinal()] = 4;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[DownloadsViewModel.DownloadFilter.COMPLETED.ordinal()] = 5;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[DownloadsViewModel.DownloadFilter.FAILED.ordinal()] = 6;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

