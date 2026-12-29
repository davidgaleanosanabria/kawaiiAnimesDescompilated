/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.collections.ArraysKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 *  kotlin.text.StringsKt
 */
package com.darkdeveloper.kawaiianimes.ui.downloads;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.model.DownloadStatus;
import com.darkdeveloper.kawaiianimes.domain.model.DownloadedEpisode;
import com.darkdeveloper.kawaiianimes.ui.downloads.DownloadSpeed;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u00c1\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0011J\u000e\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0007J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0015\u001a\u00020\u0016J\u0018\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0010\u001a\u00020\u0011\u00ca\u0001\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0018"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsFormat;", "", "<init>", "()V", "bytes", "", "value", "", "percent", "", "progress", "", "statusLabel", "status", "Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadStatus;", "speed", "bytesPerSecond", "", "eta", "seconds", "sizes", "download", "Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadedEpisode;", "detail", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
@SourceDebugExtension(value={"SMAP\nDownloadsLogic.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DownloadsLogic.kt\ncom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsFormat\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,247:1\n1#2:248\n*E\n"})
public final class DownloadsFormat {
    public static final DownloadsFormat INSTANCE = new DownloadsFormat();
    @JvmField
    private static int $stable;

    private DownloadsFormat() {
    }

    /*
     * WARNING - void declaration
     */
    public static String bytes(long value) {
        void var0_1;
        void var2_4;
        void var3_3;
        if (value <= 0L) {
            return "0 B";
        }
        Object[] objectArray = new String[5];
        Object[] objectArray2 = objectArray;
        objectArray[0] = "B";
        objectArray2[1] = "KB";
        objectArray2[2] = "MB";
        objectArray2[3] = "GB";
        objectArray2[4] = "TB";
        Object[] units = objectArray2;
        double amount = value;
        for (int unit = 0; amount >= 1024.0 && unit < ArraysKt.getLastIndex((Object[])units); amount /= 1024.0, ++unit) {
        }
        double d = (double)((long)(var3_3 * 10.0)) / 10.0;
        return d + " " + (String)var2_4[var0_1];
    }

    public static int percent(float progress) {
        return (int)(RangesKt.coerceIn((float)progress, (float)0.0f, (float)1.0f) * 100.0f);
    }

    public static String statusLabel(DownloadStatus status) {
        DownloadStatus downloadStatus;
        Intrinsics.checkNotNullParameter((Object)((Object)status), (String)"status");
        switch (WhenMappings.$EnumSwitchMapping$0[downloadStatus.ordinal()]) {
            case 1: {
                return "Descargando";
            }
            case 2: {
                return "Preparando";
            }
            case 3: {
                return "En cola";
            }
            case 4: {
                return "En pausa";
            }
            case 5: {
                return "Listo";
            }
            case 6: {
                return "Fall\u00f3";
            }
        }
        throw new NoWhenBranchMatchedException();
    }

    public final String speed(double bytesPerSecond) {
        return DownloadsFormat.bytes((long)bytesPerSecond) + "/s";
    }

    public static String eta(long seconds) {
        long l;
        if (seconds < 1L) {
            return "unos segundos";
        }
        if (seconds < 60L) {
            return seconds + " s";
        }
        if (seconds < 3600L) {
            return seconds / 60L + " min";
        }
        return seconds / 3600L + " h " + l % 3600L / 60L + " min";
    }

    /*
     * WARNING - void declaration
     */
    private String sizes(DownloadedEpisode download2) {
        Intrinsics.checkNotNullParameter((Object)download2, (String)"download");
        long total = DownloadSpeed.estimatedTotal(download2);
        if (download2.getDownloadStatus() == DownloadStatus.COMPLETED) {
            return DownloadsFormat.bytes(download2.getTotalBytes());
        }
        if (total > 0L) {
            void var2_2;
            return DownloadsFormat.bytes(download2.getDownloadedBytes()) + " de ~" + DownloadsFormat.bytes((long)var2_2);
        }
        if (download2.getDownloadedBytes() > 0L) {
            void var1_1;
            return DownloadsFormat.bytes(var1_1.getDownloadedBytes());
        }
        return null;
    }

    /*
     * WARNING - void declaration
     */
    public final String detail(DownloadedEpisode download2, double bytesPerSecond) {
        String string2;
        Intrinsics.checkNotNullParameter((Object)download2, (String)"download");
        switch (WhenMappings.$EnumSwitchMapping$0[((DownloadedEpisode)download2).getDownloadStatus().ordinal()]) {
            case 5: {
                return DownloadsFormat.bytes(((DownloadedEpisode)download2).getTotalBytes());
            }
            case 1: 
            case 2: {
                String string3;
                void var2_2;
                Object[] objectArray = new String[4];
                Object[] objectArray2 = objectArray;
                objectArray[0] = DownloadsFormat.percent(((DownloadedEpisode)download2).getDownloadProgress()) + "%";
                objectArray2[1] = this.sizes((DownloadedEpisode)download2);
                String string4 = this.speed(bytesPerSecond);
                Object[] objectArray3 = objectArray2;
                boolean bl = bytesPerSecond > 0.0;
                objectArray3[2] = bl ? string4 : null;
                Object[] objectArray4 = objectArray2;
                int n = 3;
                void var13_12 = var2_2;
                DownloadedEpisode downloadedEpisode = download2;
                download2 = DownloadSpeed.INSTANCE;
                Intrinsics.checkNotNullParameter((Object)downloadedEpisode, (String)"download");
                long l = ((DownloadSpeed)download2).remainingBytes(downloadedEpisode);
                Long l2 = var13_12 <= 0.0 || l <= 0L ? null : Long.valueOf((long)((double)l / var13_12));
                if (l2 != null) {
                    void it;
                    long l3 = ((Number)l2).longValue();
                    objectArray3 = objectArray4;
                    String string5 = DownloadsFormat.eta((long)it) + " restantes";
                    objectArray4 = objectArray3;
                    n = 3;
                    string3 = string5;
                } else {
                    string3 = null;
                }
                objectArray4[n] = string3;
                return CollectionsKt.joinToString$default((Iterable)CollectionsKt.listOfNotNull((Object[])objectArray2), (CharSequence)" \u00b7 ", null, null, (int)0, null, null, (int)62, null);
            }
            case 4: {
                Object[] objectArray = new String[2];
                Object[] objectArray5 = objectArray;
                objectArray[0] = "Pausado en " + DownloadsFormat.percent(((DownloadedEpisode)download2).getDownloadProgress()) + "%";
                objectArray5[1] = this.sizes((DownloadedEpisode)download2);
                return CollectionsKt.joinToString$default((Iterable)CollectionsKt.listOfNotNull((Object[])objectArray5), (CharSequence)" \u00b7 ", null, null, (int)0, null, null, (int)62, null);
            }
            case 3: {
                return "Esperando su turno";
            }
            case 6: {
                String string6;
                string2 = ((DownloadedEpisode)((Object)string6)).getLastError();
                if (string2 != null) {
                    string6 = string2;
                    String string7 = string2;
                    if ((string2 = !StringsKt.isBlank((CharSequence)string2) ? string6 : null) != null) break;
                }
                return "No se pudo completar";
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        return string2;
    }

    private static /* synthetic */ String detail$default$1318756a(DownloadsFormat downloadsFormat, DownloadedEpisode downloadedEpisode, double d, int n) {
        if ((n & 2) != 0) {
            d = 0.0;
        }
        return downloadsFormat.detail(downloadedEpisode, d);
    }

    @Metadata(mv={2, 4, 0}, k=3, xi=1328)
    public static final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[DownloadStatus.values().length];
            try {
                nArray[DownloadStatus.DOWNLOADING.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[DownloadStatus.PENDING.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[DownloadStatus.QUEUED.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[DownloadStatus.PAUSED.ordinal()] = 4;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[DownloadStatus.COMPLETED.ordinal()] = 5;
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

