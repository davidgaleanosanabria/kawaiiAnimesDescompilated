package com.darkdeveloper.kawaiianimes.domain.model;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;

/* JADX INFO: compiled from: DownloadedEpisode.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/model/DownloadConstants.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000Ê\u0001\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\u0003\u0010\u0002¨\u0006\r"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadConstants;", "", "<init>", "()V", "DEFAULT_MAX_DOWNLOADS", "", "MAX_BATCH_DOWNLOADS", "NOTIFICATION_CHANNEL_ID", "", "NOTIFICATION_CHANNEL_NAME", "FOREGROUND_NOTIFICATION_ID", "COMPLETED_NOTIFICATION_ID", "QUEUE_NOTIFICATION_ID", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DownloadConstants {
    private static DownloadConstants INSTANCE;
    private static int DEFAULT_MAX_DOWNLOADS = 120;
    private static int MAX_BATCH_DOWNLOADS = 20;
    private static String NOTIFICATION_CHANNEL_ID = "kawaii_downloads";
    private static String NOTIFICATION_CHANNEL_NAME = "Descargas";
    private static int FOREGROUND_NOTIFICATION_ID = 1002;
    private static int COMPLETED_NOTIFICATION_ID = 1003;
    private static int QUEUE_NOTIFICATION_ID = 1004;

    @JvmField
    private static int $stable;

    static {
        new DownloadConstants();
    }

    private DownloadConstants() {
    }
}
