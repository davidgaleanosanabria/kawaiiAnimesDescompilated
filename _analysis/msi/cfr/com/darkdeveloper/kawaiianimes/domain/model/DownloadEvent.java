/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.domain.model;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t\u00a8\u0006\n\u00c0\u0006\u0003"}, d2={"Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadEvent;", "", "LowDiskSpace", "NetworkError", "DownloadCompleted", "DownloadFailed", "Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadEvent$DownloadCompleted;", "Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadEvent$DownloadFailed;", "Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadEvent$LowDiskSpace;", "Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadEvent$NetworkError;", "KawaiiAnimesKMP:composeApp"})
public sealed interface DownloadEvent {

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0006H\u00c6\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006H\u00c6\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u00d6\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0006H\u00d6\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0003H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r\u00ca\u0001\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0018"}, d2={"Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadEvent$DownloadCompleted;", "Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadEvent;", "downloadId", "", "animeName", "episodeNumber", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;I)V", "getDownloadId", "()Ljava/lang/String;", "getAnimeName", "getEpisodeNumber", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @StabilityInferred(parameters=1)
    public static final class DownloadCompleted
    implements DownloadEvent {
        private final String downloadId;
        private final String animeName;
        private final int episodeNumber;
        @JvmField
        private static int $stable;

        /*
         * WARNING - void declaration
         */
        public DownloadCompleted(String downloadId, String animeName, int episodeNumber) {
            void var3_3;
            void var2_2;
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)downloadId, (String)"downloadId");
            Intrinsics.checkNotNullParameter((Object)animeName, (String)"animeName");
            this.downloadId = var1_1;
            this.animeName = var2_2;
            this.episodeNumber = var3_3;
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

        private String component1() {
            return this.downloadId;
        }

        private String component2() {
            return this.animeName;
        }

        private int component3() {
            return this.episodeNumber;
        }

        /*
         * WARNING - void declaration
         */
        private static DownloadCompleted copy(String downloadId, String animeName, int episodeNumber) {
            void var2_2;
            void var1_1;
            String string2;
            Intrinsics.checkNotNullParameter((Object)downloadId, (String)"downloadId");
            Intrinsics.checkNotNullParameter((Object)animeName, (String)"animeName");
            return new DownloadCompleted(string2, (String)var1_1, (int)var2_2);
        }

        private static /* synthetic */ DownloadCompleted copy$default$25503621(DownloadCompleted object, String string2, String string3, int n, int n2) {
            if ((n2 & 1) != 0) {
                string2 = ((DownloadCompleted)object).downloadId;
            }
            if ((n2 & 2) != 0) {
                string3 = ((DownloadCompleted)object).animeName;
            }
            if ((n2 & 4) != 0) {
                n = ((DownloadCompleted)object).episodeNumber;
            }
            String string4 = string2;
            int n3 = n;
            string2 = string3;
            object = string4;
            Intrinsics.checkNotNullParameter((Object)string4, (String)"downloadId");
            Intrinsics.checkNotNullParameter((Object)string2, (String)"animeName");
            return new DownloadCompleted((String)object, string2, n3);
        }

        public final String toString() {
            return "DownloadCompleted(downloadId=" + this.downloadId + ", animeName=" + this.animeName + ", episodeNumber=" + this.episodeNumber + ")";
        }

        public final int hashCode() {
            int n = this.downloadId.hashCode();
            n = n * 31 + this.animeName.hashCode();
            n = n * 31 + Integer.hashCode(this.episodeNumber);
            return n;
        }

        public final boolean equals(Object other) {
            DownloadCompleted downloadCompleted;
            if (this == other) {
                return true;
            }
            if (!(other instanceof DownloadCompleted)) {
                return false;
            }
            downloadCompleted = downloadCompleted;
            if (!Intrinsics.areEqual((Object)this.downloadId, (Object)downloadCompleted.downloadId)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.animeName, (Object)downloadCompleted.animeName)) {
                return false;
            }
            return this.episodeNumber == downloadCompleted.episodeNumber;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u00c6\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u00d6\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012H\u00d6\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0003H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b\u00ca\u0001\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0014"}, d2={"Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadEvent$DownloadFailed;", "Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadEvent;", "downloadId", "", "reason", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getDownloadId", "()Ljava/lang/String;", "getReason", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @StabilityInferred(parameters=1)
    public static final class DownloadFailed
    implements DownloadEvent {
        private final String downloadId;
        private final String reason;
        @JvmField
        private static int $stable;

        /*
         * WARNING - void declaration
         */
        public DownloadFailed(String downloadId, String reason) {
            void var2_2;
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)downloadId, (String)"downloadId");
            Intrinsics.checkNotNullParameter((Object)reason, (String)"reason");
            this.downloadId = var1_1;
            this.reason = var2_2;
        }

        private String getDownloadId() {
            return this.downloadId;
        }

        public final String getReason() {
            return this.reason;
        }

        private String component1() {
            return this.downloadId;
        }

        private String component2() {
            return this.reason;
        }

        /*
         * WARNING - void declaration
         */
        private static DownloadFailed copy(String downloadId, String reason) {
            void var1_1;
            String string2;
            Intrinsics.checkNotNullParameter((Object)downloadId, (String)"downloadId");
            Intrinsics.checkNotNullParameter((Object)reason, (String)"reason");
            return new DownloadFailed(string2, (String)var1_1);
        }

        private static /* synthetic */ DownloadFailed copy$default$1401c704(DownloadFailed object, String string2, String string3, int n) {
            if ((n & 1) != 0) {
                string2 = ((DownloadFailed)object).downloadId;
            }
            if ((n & 2) != 0) {
                string3 = ((DownloadFailed)object).reason;
            }
            String string4 = string2;
            string2 = string3;
            object = string4;
            Intrinsics.checkNotNullParameter((Object)string4, (String)"downloadId");
            Intrinsics.checkNotNullParameter((Object)string2, (String)"reason");
            return new DownloadFailed((String)object, string2);
        }

        public final String toString() {
            return "DownloadFailed(downloadId=" + this.downloadId + ", reason=" + this.reason + ")";
        }

        public final int hashCode() {
            int n = this.downloadId.hashCode();
            n = n * 31 + this.reason.hashCode();
            return n;
        }

        public final boolean equals(Object other) {
            DownloadFailed downloadFailed;
            if (this == other) {
                return true;
            }
            if (!(other instanceof DownloadFailed)) {
                return false;
            }
            downloadFailed = downloadFailed;
            if (!Intrinsics.areEqual((Object)this.downloadId, (Object)downloadFailed.downloadId)) {
                return false;
            }
            return Intrinsics.areEqual((Object)this.reason, (Object)downloadFailed.reason);
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u00d6\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fH\u00d6\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00ca\u0001\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0012"}, d2={"Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadEvent$LowDiskSpace;", "Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadEvent;", "availableSpaceMB", "", "<init>", "(J)V", "getAvailableSpaceMB", "()J", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @StabilityInferred(parameters=1)
    public static final class LowDiskSpace
    implements DownloadEvent {
        private final long availableSpaceMB;
        @JvmField
        private static int $stable;

        /*
         * WARNING - void declaration
         */
        public LowDiskSpace(long availableSpaceMB) {
            void var1_1;
            this.availableSpaceMB = var1_1;
        }

        private long getAvailableSpaceMB() {
            return this.availableSpaceMB;
        }

        private long component1() {
            return this.availableSpaceMB;
        }

        private static LowDiskSpace copy(long availableSpaceMB) {
            long l;
            return new LowDiskSpace(l);
        }

        private static /* synthetic */ LowDiskSpace copy$default$75325fa(LowDiskSpace lowDiskSpace, long l, int n) {
            if ((n & 1) != 0) {
                l = lowDiskSpace.availableSpaceMB;
            }
            long l2 = l;
            return new LowDiskSpace(l2);
        }

        public final String toString() {
            return "LowDiskSpace(availableSpaceMB=" + this.availableSpaceMB + ")";
        }

        public final int hashCode() {
            return Long.hashCode(this.availableSpaceMB);
        }

        public final boolean equals(Object other) {
            LowDiskSpace lowDiskSpace;
            if (this == other) {
                return true;
            }
            if (!(other instanceof LowDiskSpace)) {
                return false;
            }
            lowDiskSpace = lowDiskSpace;
            return this.availableSpaceMB == lowDiskSpace.availableSpaceMB;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u00c6\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u00d6\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012H\u00d6\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0003H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b\u00ca\u0001\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0014"}, d2={"Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadEvent$NetworkError;", "Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadEvent;", "downloadId", "", "message", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getDownloadId", "()Ljava/lang/String;", "getMessage", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @StabilityInferred(parameters=1)
    public static final class NetworkError
    implements DownloadEvent {
        private final String downloadId;
        private final String message;
        @JvmField
        private static int $stable;

        /*
         * WARNING - void declaration
         */
        private NetworkError(String downloadId, String message) {
            void var2_2;
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)downloadId, (String)"downloadId");
            Intrinsics.checkNotNullParameter((Object)message, (String)"message");
            this.downloadId = var1_1;
            this.message = var2_2;
        }

        private String getDownloadId() {
            return this.downloadId;
        }

        public final String getMessage() {
            return this.message;
        }

        private String component1() {
            return this.downloadId;
        }

        private String component2() {
            return this.message;
        }

        /*
         * WARNING - void declaration
         */
        private static NetworkError copy(String downloadId, String message) {
            void var1_1;
            String string2;
            Intrinsics.checkNotNullParameter((Object)downloadId, (String)"downloadId");
            Intrinsics.checkNotNullParameter((Object)message, (String)"message");
            return new NetworkError(string2, (String)var1_1);
        }

        private static /* synthetic */ NetworkError copy$default$1c075492(NetworkError object, String string2, String string3, int n) {
            if ((n & 1) != 0) {
                string2 = ((NetworkError)object).downloadId;
            }
            if ((n & 2) != 0) {
                string3 = ((NetworkError)object).message;
            }
            String string4 = string2;
            string2 = string3;
            object = string4;
            Intrinsics.checkNotNullParameter((Object)string4, (String)"downloadId");
            Intrinsics.checkNotNullParameter((Object)string2, (String)"message");
            return new NetworkError((String)object, string2);
        }

        public final String toString() {
            return "NetworkError(downloadId=" + this.downloadId + ", message=" + this.message + ")";
        }

        public final int hashCode() {
            int n = this.downloadId.hashCode();
            n = n * 31 + this.message.hashCode();
            return n;
        }

        public final boolean equals(Object other) {
            NetworkError networkError;
            if (this == other) {
                return true;
            }
            if (!(other instanceof NetworkError)) {
                return false;
            }
            networkError = networkError;
            if (!Intrinsics.areEqual((Object)this.downloadId, (Object)networkError.downloadId)) {
                return false;
            }
            return Intrinsics.areEqual((Object)this.message, (Object)networkError.message);
        }
    }
}

