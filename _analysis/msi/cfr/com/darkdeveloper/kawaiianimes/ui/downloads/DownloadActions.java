/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 */
package com.darkdeveloper.kawaiianimes.ui.downloads;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.model.DownloadStatus;
import com.darkdeveloper.kawaiianimes.domain.model.DownloadedEpisode;
import com.darkdeveloper.kawaiianimes.ui.downloads.RowAction;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u00c1\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\nJ\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\n\u00ca\u0001\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u000f"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadActions;", "", "<init>", "()V", "primary", "Lcom/darkdeveloper/kawaiianimes/ui/downloads/RowAction;", "status", "Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadStatus;", "toggleTarget", "pausable", "", "", "downloads", "Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadedEpisode;", "resumable", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
@SourceDebugExtension(value={"SMAP\nDownloadsLogic.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DownloadsLogic.kt\ncom/darkdeveloper/kawaiianimes/ui/downloads/DownloadActions\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,247:1\n777#2:248\n873#2,2:249\n1745#2:251\n1820#2,3:252\n777#2:255\n873#2,2:256\n1745#2:258\n1820#2,3:259\n*S KotlinDebug\n*F\n+ 1 DownloadsLogic.kt\ncom/darkdeveloper/kawaiianimes/ui/downloads/DownloadActions\n*L\n57#1:248\n57#1:249,2\n57#1:251\n57#1:252,3\n60#1:255\n60#1:256,2\n60#1:258\n60#1:259,3\n*E\n"})
public final class DownloadActions {
    public static final DownloadActions INSTANCE = new DownloadActions();
    @JvmField
    private static int $stable;

    private DownloadActions() {
    }

    public static RowAction primary(DownloadStatus status) {
        DownloadStatus downloadStatus;
        Intrinsics.checkNotNullParameter((Object)((Object)status), (String)"status");
        switch (WhenMappings.$EnumSwitchMapping$0[downloadStatus.ordinal()]) {
            case 1: {
                return RowAction.Play;
            }
            case 2: 
            case 3: 
            case 4: {
                return RowAction.Pause;
            }
            case 5: {
                return RowAction.Resume;
            }
            case 6: {
                return RowAction.Retry;
            }
        }
        throw new NoWhenBranchMatchedException();
    }

    public static RowAction toggleTarget(DownloadStatus status) {
        DownloadStatus downloadStatus;
        Intrinsics.checkNotNullParameter((Object)((Object)status), (String)"status");
        switch (WhenMappings.$EnumSwitchMapping$0[downloadStatus.ordinal()]) {
            case 2: 
            case 3: 
            case 4: {
                return RowAction.Pause;
            }
            case 5: 
            case 6: {
                return RowAction.Resume;
            }
            case 1: {
                return null;
            }
        }
        throw new NoWhenBranchMatchedException();
    }

    public static List<String> pausable(List<DownloadedEpisode> downloads) {
        Iterable<DownloadedEpisode> iterable;
        DownloadedEpisode downloadedEpisode;
        Object $this$filterTo$iv$iv;
        Intrinsics.checkNotNullParameter(downloads, (String)"downloads");
        downloads = downloads;
        Object object = downloads;
        Iterable<DownloadedEpisode> destination$iv$iv = new ArrayList();
        $this$filterTo$iv$iv = $this$filterTo$iv$iv.iterator();
        while ($this$filterTo$iv$iv.hasNext()) {
            Object element$iv$iv = $this$filterTo$iv$iv.next();
            downloadedEpisode = (DownloadedEpisode)element$iv$iv;
            if (!(DownloadActions.toggleTarget(downloadedEpisode.getDownloadStatus()) == RowAction.Pause)) continue;
            destination$iv$iv.add(element$iv$iv);
        }
        Iterable<DownloadedEpisode> $this$map$iv = destination$iv$iv;
        $this$filterTo$iv$iv = $this$map$iv;
        destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, (int)10));
        object = object.iterator();
        while (object.hasNext()) {
            Iterable<DownloadedEpisode> iterable2;
            Object item$iv$iv = object.next();
            DownloadedEpisode it = (DownloadedEpisode)((Object)iterable2);
            iterable2 = destination$iv$iv;
            iterable2.add((DownloadedEpisode)((Object)downloadedEpisode.getId()));
        }
        return iterable;
    }

    public static List<String> resumable(List<DownloadedEpisode> downloads) {
        Iterable<DownloadedEpisode> iterable;
        DownloadedEpisode downloadedEpisode;
        Object $this$filterTo$iv$iv;
        Intrinsics.checkNotNullParameter(downloads, (String)"downloads");
        downloads = downloads;
        Object object = downloads;
        Iterable<DownloadedEpisode> destination$iv$iv = new ArrayList();
        $this$filterTo$iv$iv = $this$filterTo$iv$iv.iterator();
        while ($this$filterTo$iv$iv.hasNext()) {
            Object element$iv$iv = $this$filterTo$iv$iv.next();
            downloadedEpisode = (DownloadedEpisode)element$iv$iv;
            if (!(DownloadActions.toggleTarget(downloadedEpisode.getDownloadStatus()) == RowAction.Resume)) continue;
            destination$iv$iv.add(element$iv$iv);
        }
        Iterable<DownloadedEpisode> $this$map$iv = destination$iv$iv;
        $this$filterTo$iv$iv = $this$map$iv;
        destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, (int)10));
        object = object.iterator();
        while (object.hasNext()) {
            Iterable<DownloadedEpisode> iterable2;
            Object item$iv$iv = object.next();
            DownloadedEpisode it = (DownloadedEpisode)((Object)iterable2);
            iterable2 = destination$iv$iv;
            iterable2.add((DownloadedEpisode)((Object)downloadedEpisode.getId()));
        }
        return iterable;
    }

    @Metadata(mv={2, 4, 0}, k=3, xi=1328)
    public static final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[DownloadStatus.values().length];
            try {
                nArray[DownloadStatus.COMPLETED.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[DownloadStatus.DOWNLOADING.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[DownloadStatus.PENDING.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[DownloadStatus.QUEUED.ordinal()] = 4;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[DownloadStatus.PAUSED.ordinal()] = 5;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[DownloadStatus.FAILED.ordinal()] = 6;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

