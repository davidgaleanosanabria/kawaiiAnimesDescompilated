package com.darkdeveloper.kawaiianimes.ui.downloads;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.model.DownloadStatus;
import com.darkdeveloper.kawaiianimes.domain.model.DownloadedEpisode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: DownloadsLogic.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/downloads/DownloadsFormat.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0011J\u000e\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0007J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0015\u001a\u00020\u0016J\u0018\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0010\u001a\u00020\u0011Ê\u0001\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0018"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsFormat;", "", "<init>", "()V", "bytes", "", "value", "", "percent", "", "progress", "", "statusLabel", "status", "Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadStatus;", "speed", "bytesPerSecond", "", "eta", "seconds", "sizes", "download", "Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadedEpisode;", "detail", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nDownloadsLogic.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DownloadsLogic.kt\ncom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsFormat\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,247:1\n1#2:248\n*E\n"})
public final class DownloadsFormat {
    public static final DownloadsFormat INSTANCE = new DownloadsFormat();

    @JvmField
    private static int $stable;

    /* JADX INFO: compiled from: DownloadsLogic.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/downloads/DownloadsFormat$WhenMappings.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DownloadStatus.values().length];
            try {
                iArr[DownloadStatus.DOWNLOADING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DownloadStatus.PENDING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DownloadStatus.QUEUED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[DownloadStatus.PAUSED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[DownloadStatus.COMPLETED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[DownloadStatus.FAILED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private DownloadsFormat() {
    }

    public static String bytes(long value) {
        if (value <= 0) {
            return "0 B";
        }
        String[] units = {"B", "KB", "MB", "GB", "TB"};
        double amount = value;
        int unit = 0;
        while (amount >= 1024.0d && unit < ArraysKt.getLastIndex(units)) {
            amount /= 1024.0d;
            unit++;
        }
        double d = ((long) (amount * 10.0d)) / 10.0d;
        String str = units[unit];
        return d + " " + d;
    }

    public static int percent(float progress) {
        return (int) (RangesKt.coerceIn(progress, 0.0f, 1.0f) * 100.0f);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static String statusLabel(DownloadStatus status) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(status, "status");
        switch (WhenMappings.$EnumSwitchMapping$0[status.ordinal()]) {
            case 1:
                return "Descargando";
            case 2:
                return "Preparando";
            case 3:
                return "En cola";
            case 4:
                return "En pausa";
            case 5:
                return "Listo";
            case 6:
                return "Falló";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final String speed(double bytesPerSecond) {
        return bytes((long) bytesPerSecond) + "/s";
    }

    public static String eta(long seconds) {
        if (seconds < 1) {
            return "unos segundos";
        }
        if (seconds < 60) {
            return seconds + " s";
        }
        if (seconds < 3600) {
            return (seconds / 60) + " min";
        }
        long j = seconds / 3600;
        long j2 = (seconds % 3600) / 60;
        return j + " h " + j + " min";
    }

    private String sizes(DownloadedEpisode download) {
        Intrinsics.checkNotNullParameter(download, "download");
        DownloadSpeed downloadSpeed = DownloadSpeed.INSTANCE;
        long total = DownloadSpeed.estimatedTotal(download);
        if (download.getDownloadStatus() == DownloadStatus.COMPLETED) {
            return bytes(download.getTotalBytes());
        }
        if (total > 0) {
            return bytes(download.getDownloadedBytes()) + " de ~" + bytes(total);
        }
        if (download.getDownloadedBytes() > 0) {
            return bytes(download.getDownloadedBytes());
        }
        return null;
    }

    private static /* synthetic */ String detail$default$1318756a(DownloadsFormat downloadsFormat, DownloadedEpisode downloadedEpisode, double d, int i) {
        if ((i & 2) != 0) {
            d = 0.0d;
        }
        return downloadsFormat.detail(downloadedEpisode, d);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final String detail(DownloadedEpisode download, double bytesPerSecond) throws NoWhenBranchMatchedException {
        String str;
        Intrinsics.checkNotNullParameter(download, "download");
        switch (WhenMappings.$EnumSwitchMapping$0[download.getDownloadStatus().ordinal()]) {
            case 1:
            case 2:
                String[] strArr = new String[4];
                strArr[0] = percent(download.getDownloadProgress()) + "%";
                strArr[1] = sizes(download);
                strArr[2] = (bytesPerSecond > 0.0d ? 1 : (bytesPerSecond == 0.0d ? 0 : -1)) > 0 ? speed(bytesPerSecond) : null;
                String[] strArr2 = strArr;
                char c = 3;
                DownloadSpeed downloadSpeed = DownloadSpeed.INSTANCE;
                Intrinsics.checkNotNullParameter(download, "download");
                long jRemainingBytes = downloadSpeed.remainingBytes(download);
                Long lValueOf = (bytesPerSecond <= 0.0d || jRemainingBytes <= 0) ? null : Long.valueOf((long) (jRemainingBytes / bytesPerSecond));
                if (lValueOf != null) {
                    long it = lValueOf.longValue();
                    strArr2 = strArr2;
                    c = 3;
                    str = eta(it) + " restantes";
                } else {
                    str = null;
                }
                strArr2[c] = str;
                return CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull(strArr), " · ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
            case 3:
                return "Esperando su turno";
            case 4:
                return CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull(new String[]{"Pausado en " + percent(download.getDownloadProgress()) + "%", sizes(download)}), " · ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
            case 5:
                return bytes(download.getTotalBytes());
            case 6:
                String lastError = download.getLastError();
                if (lastError == null) {
                    return "No se pudo completar";
                }
                String str2 = !StringsKt.isBlank(lastError) ? lastError : null;
                return str2 == null ? "No se pudo completar" : str2;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
