package com.darkdeveloper.kawaiianimes.domain.model;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DownloadedEpisode.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/model/DownloadEvent.class */
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadEvent;", "", "LowDiskSpace", "NetworkError", "DownloadCompleted", "DownloadFailed", "Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadEvent$DownloadCompleted;", "Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadEvent$DownloadFailed;", "Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadEvent$LowDiskSpace;", "Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadEvent$NetworkError;", "KawaiiAnimesKMP:composeApp"})
public interface DownloadEvent {

    /* JADX INFO: compiled from: DownloadedEpisode.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/model/DownloadEvent$LowDiskSpace.class */
    @StabilityInferred(parameters = 1)
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007Ê\u0001\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0012"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadEvent$LowDiskSpace;", "Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadEvent;", "availableSpaceMB", "", "<init>", "(J)V", "getAvailableSpaceMB", "()J", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    public static final /* data */ class LowDiskSpace implements DownloadEvent {
        private final long availableSpaceMB;

        @JvmField
        private static int $stable;

        private long component1() {
            return this.availableSpaceMB;
        }

        private static LowDiskSpace copy(long availableSpaceMB) {
            return new LowDiskSpace(availableSpaceMB);
        }

        public final String toString() {
            return "LowDiskSpace(availableSpaceMB=" + this.availableSpaceMB + ")";
        }

        public final int hashCode() {
            return Long.hashCode(this.availableSpaceMB);
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof LowDiskSpace) && this.availableSpaceMB == ((LowDiskSpace) other).availableSpaceMB;
        }

        public LowDiskSpace(long availableSpaceMB) {
            this.availableSpaceMB = availableSpaceMB;
        }

        private long getAvailableSpaceMB() {
            return this.availableSpaceMB;
        }

        private static /* synthetic */ LowDiskSpace copy$default$75325fa(LowDiskSpace lowDiskSpace, long j, int i) {
            if ((i & 1) != 0) {
                j = lowDiskSpace.availableSpaceMB;
            }
            return new LowDiskSpace(j);
        }
    }

    /* JADX INFO: compiled from: DownloadedEpisode.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/model/DownloadEvent$NetworkError.class */
    @StabilityInferred(parameters = 1)
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bÊ\u0001\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0014"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadEvent$NetworkError;", "Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadEvent;", "downloadId", "", "message", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getDownloadId", "()Ljava/lang/String;", "getMessage", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    public static final /* data */ class NetworkError implements DownloadEvent {
        private final String downloadId;
        private final String message;

        @JvmField
        private static int $stable;

        private String component1() {
            return this.downloadId;
        }

        private String component2() {
            return this.message;
        }

        private static NetworkError copy(String downloadId, String message) {
            Intrinsics.checkNotNullParameter(downloadId, "downloadId");
            Intrinsics.checkNotNullParameter(message, "message");
            return new NetworkError(downloadId, message);
        }

        public final String toString() {
            return "NetworkError(downloadId=" + this.downloadId + ", message=" + this.message + ")";
        }

        public final int hashCode() {
            return (this.downloadId.hashCode() * 31) + this.message.hashCode();
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NetworkError)) {
                return false;
            }
            NetworkError networkError = (NetworkError) other;
            return Intrinsics.areEqual(this.downloadId, networkError.downloadId) && Intrinsics.areEqual(this.message, networkError.message);
        }

        private NetworkError(String downloadId, String message) {
            Intrinsics.checkNotNullParameter(downloadId, "downloadId");
            Intrinsics.checkNotNullParameter(message, "message");
            this.downloadId = downloadId;
            this.message = message;
        }

        private String getDownloadId() {
            return this.downloadId;
        }

        public final String getMessage() {
            return this.message;
        }

        private static /* synthetic */ NetworkError copy$default$1c075492(NetworkError networkError, String str, String str2, int i) {
            if ((i & 1) != 0) {
                str = networkError.downloadId;
            }
            if ((i & 2) != 0) {
                str2 = networkError.message;
            }
            String str3 = str;
            String str4 = str2;
            Intrinsics.checkNotNullParameter(str3, "downloadId");
            Intrinsics.checkNotNullParameter(str4, "message");
            return new NetworkError(str3, str4);
        }
    }

    /* JADX INFO: compiled from: DownloadedEpisode.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/model/DownloadEvent$DownloadCompleted.class */
    @StabilityInferred(parameters = 1)
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0006HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rÊ\u0001\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0018"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadEvent$DownloadCompleted;", "Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadEvent;", "downloadId", "", "animeName", "episodeNumber", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;I)V", "getDownloadId", "()Ljava/lang/String;", "getAnimeName", "getEpisodeNumber", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    public static final /* data */ class DownloadCompleted implements DownloadEvent {
        private final String downloadId;
        private final String animeName;
        private final int episodeNumber;

        @JvmField
        private static int $stable;

        private String component1() {
            return this.downloadId;
        }

        private String component2() {
            return this.animeName;
        }

        private int component3() {
            return this.episodeNumber;
        }

        private static DownloadCompleted copy(String downloadId, String animeName, int episodeNumber) {
            Intrinsics.checkNotNullParameter(downloadId, "downloadId");
            Intrinsics.checkNotNullParameter(animeName, "animeName");
            return new DownloadCompleted(downloadId, animeName, episodeNumber);
        }

        public final String toString() {
            return "DownloadCompleted(downloadId=" + this.downloadId + ", animeName=" + this.animeName + ", episodeNumber=" + this.episodeNumber + ")";
        }

        public final int hashCode() {
            return (((this.downloadId.hashCode() * 31) + this.animeName.hashCode()) * 31) + Integer.hashCode(this.episodeNumber);
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DownloadCompleted)) {
                return false;
            }
            DownloadCompleted downloadCompleted = (DownloadCompleted) other;
            return Intrinsics.areEqual(this.downloadId, downloadCompleted.downloadId) && Intrinsics.areEqual(this.animeName, downloadCompleted.animeName) && this.episodeNumber == downloadCompleted.episodeNumber;
        }

        public DownloadCompleted(String downloadId, String animeName, int episodeNumber) {
            Intrinsics.checkNotNullParameter(downloadId, "downloadId");
            Intrinsics.checkNotNullParameter(animeName, "animeName");
            this.downloadId = downloadId;
            this.animeName = animeName;
            this.episodeNumber = episodeNumber;
        }

        private String getDownloadId() {
            return this.downloadId;
        }

        private String getAnimeName() {
            return this.animeName;
        }

        private int getEpisodeNumber() {
            return this.episodeNumber;
        }

        private static /* synthetic */ DownloadCompleted copy$default$25503621(DownloadCompleted downloadCompleted, String str, String str2, int i, int i2) {
            if ((i2 & 1) != 0) {
                str = downloadCompleted.downloadId;
            }
            if ((i2 & 2) != 0) {
                str2 = downloadCompleted.animeName;
            }
            if ((i2 & 4) != 0) {
                i = downloadCompleted.episodeNumber;
            }
            String str3 = str;
            String str4 = str2;
            Intrinsics.checkNotNullParameter(str3, "downloadId");
            Intrinsics.checkNotNullParameter(str4, "animeName");
            return new DownloadCompleted(str3, str4, i);
        }
    }

    /* JADX INFO: compiled from: DownloadedEpisode.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/model/DownloadEvent$DownloadFailed.class */
    @StabilityInferred(parameters = 1)
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bÊ\u0001\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0014"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadEvent$DownloadFailed;", "Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadEvent;", "downloadId", "", "reason", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getDownloadId", "()Ljava/lang/String;", "getReason", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    public static final /* data */ class DownloadFailed implements DownloadEvent {
        private final String downloadId;
        private final String reason;

        @JvmField
        private static int $stable;

        private String component1() {
            return this.downloadId;
        }

        private String component2() {
            return this.reason;
        }

        private static DownloadFailed copy(String downloadId, String reason) {
            Intrinsics.checkNotNullParameter(downloadId, "downloadId");
            Intrinsics.checkNotNullParameter(reason, "reason");
            return new DownloadFailed(downloadId, reason);
        }

        public final String toString() {
            return "DownloadFailed(downloadId=" + this.downloadId + ", reason=" + this.reason + ")";
        }

        public final int hashCode() {
            return (this.downloadId.hashCode() * 31) + this.reason.hashCode();
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DownloadFailed)) {
                return false;
            }
            DownloadFailed downloadFailed = (DownloadFailed) other;
            return Intrinsics.areEqual(this.downloadId, downloadFailed.downloadId) && Intrinsics.areEqual(this.reason, downloadFailed.reason);
        }

        public DownloadFailed(String downloadId, String reason) {
            Intrinsics.checkNotNullParameter(downloadId, "downloadId");
            Intrinsics.checkNotNullParameter(reason, "reason");
            this.downloadId = downloadId;
            this.reason = reason;
        }

        private String getDownloadId() {
            return this.downloadId;
        }

        public final String getReason() {
            return this.reason;
        }

        private static /* synthetic */ DownloadFailed copy$default$1401c704(DownloadFailed downloadFailed, String str, String str2, int i) {
            if ((i & 1) != 0) {
                str = downloadFailed.downloadId;
            }
            if ((i & 2) != 0) {
                str2 = downloadFailed.reason;
            }
            String str3 = str;
            String str4 = str2;
            Intrinsics.checkNotNullParameter(str3, "downloadId");
            Intrinsics.checkNotNullParameter(str4, "reason");
            return new DownloadFailed(str3, str4);
        }
    }
}
