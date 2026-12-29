package com.darkdeveloper.kawaiianimes.data.local;

import kotlin.Metadata;

/* JADX INFO: compiled from: DriverFactory.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/local/DriverFactoryKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"DB_VERSION", "", "LEGACY_DOWNLOAD_IMPORT_SQL", "", "getLEGACY_DOWNLOAD_IMPORT_SQL", "()Ljava/lang/String;", "KawaiiAnimesKMP:composeApp"})
public final class DriverFactoryKt {
    private static int DB_VERSION = 5;
    private static final String LEGACY_DOWNLOAD_IMPORT_SQL = "INSERT OR IGNORE INTO DownloadedEpisodeEntity(\n    id, owner_user_id, anime_id, anime_name, anime_poster, episode_number, episode_id,\n    language, server_name, player_id, download_status, download_progress,\n    total_bytes, downloaded_bytes, local_path, stream_url, created_at, completed_at\n)\nSELECT\n    id, 0, anime_id, anime_name, anime_poster, episode_number, episode_id,\n    language, server_name, player_id, download_status, download_progress,\n    total_bytes, downloaded_bytes,\n    CASE\n        WHEN download_status = 3 AND stream_url IS NOT NULL THEN stream_url\n        ELSE local_path\n    END,\n    stream_url,\n    CASE\n        WHEN typeof(created_at) = 'integer'\n            THEN strftime('%Y-%m-%dT%H:%M:%SZ', created_at / 1000, 'unixepoch')\n        ELSE CAST(created_at AS TEXT)\n    END,\n    CASE\n        WHEN completed_at IS NULL THEN NULL\n        WHEN typeof(completed_at) = 'integer'\n            THEN strftime('%Y-%m-%dT%H:%M:%SZ', completed_at / 1000, 'unixepoch')\n        ELSE CAST(completed_at AS TEXT)\n    END\nFROM kw_downloads.downloaded_episodes";

    private static String getLEGACY_DOWNLOAD_IMPORT_SQL() {
        return LEGACY_DOWNLOAD_IMPORT_SQL;
    }
}
