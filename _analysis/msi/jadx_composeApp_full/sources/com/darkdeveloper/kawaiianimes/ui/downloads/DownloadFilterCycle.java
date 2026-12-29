package com.darkdeveloper.kawaiianimes.ui.downloads;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: DownloadsLogic.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/downloads/DownloadFilterCycle.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bJ\u001c\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\n2\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\rJ\u0016\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\rÊ\u0001\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0010"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadFilterCycle;", "", "<init>", "()V", "next", "Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel$DownloadFilter;", "current", "step", "", "visible", "", "selected", "summary", "Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsSummary;", "count", "filter", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nDownloadsLogic.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DownloadsLogic.kt\ncom/darkdeveloper/kawaiianimes/ui/downloads/DownloadFilterCycle\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,247:1\n777#2:248\n873#2,2:249\n*S KotlinDebug\n*F\n+ 1 DownloadsLogic.kt\ncom/darkdeveloper/kawaiianimes/ui/downloads/DownloadFilterCycle\n*L\n207#1:248\n207#1:249,2\n*E\n"})
public final class DownloadFilterCycle {
    public static final DownloadFilterCycle INSTANCE = new DownloadFilterCycle();

    @JvmField
    private static int $stable;

    /* JADX INFO: compiled from: DownloadsLogic.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/downloads/DownloadFilterCycle$WhenMappings.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DownloadsViewModel.DownloadFilter.values().length];
            try {
                iArr[DownloadsViewModel.DownloadFilter.ALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DownloadsViewModel.DownloadFilter.ACTIVE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DownloadsViewModel.DownloadFilter.QUEUED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[DownloadsViewModel.DownloadFilter.PAUSED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[DownloadsViewModel.DownloadFilter.COMPLETED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[DownloadsViewModel.DownloadFilter.FAILED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private DownloadFilterCycle() {
    }

    public static DownloadsViewModel.DownloadFilter next(DownloadsViewModel.DownloadFilter current, int step) {
        Intrinsics.checkNotNullParameter(current, "current");
        EnumEntries<DownloadsViewModel.DownloadFilter> entries = DownloadsViewModel.DownloadFilter.getEntries();
        return (DownloadsViewModel.DownloadFilter) entries.get(Math.floorMod(entries.indexOf(current) + step, entries.size()));
    }

    public static List<DownloadsViewModel.DownloadFilter> visible(DownloadsViewModel.DownloadFilter selected, DownloadsSummary summary) {
        Intrinsics.checkNotNullParameter(selected, "selected");
        Intrinsics.checkNotNullParameter(summary, "summary");
        Iterable $this$filterTo$iv$iv = DownloadsViewModel.DownloadFilter.getEntries();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filterTo$iv$iv) {
            DownloadsViewModel.DownloadFilter it = (DownloadsViewModel.DownloadFilter) element$iv$iv;
            if (it == DownloadsViewModel.DownloadFilter.ALL || it == selected || count(it, summary) > 0) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        return (List) destination$iv$iv;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static int count(DownloadsViewModel.DownloadFilter filter, DownloadsSummary summary) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(filter, "filter");
        Intrinsics.checkNotNullParameter(summary, "summary");
        switch (WhenMappings.$EnumSwitchMapping$0[filter.ordinal()]) {
            case 1:
                return summary.getTotal();
            case 2:
                return summary.getRunning();
            case 3:
                return summary.getQueued();
            case 4:
                return summary.getPaused();
            case 5:
                return summary.getCompleted();
            case 6:
                return summary.getFailed();
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
