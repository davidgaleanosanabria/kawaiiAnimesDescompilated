package com.darkdeveloper.kawaiianimes.ui.player.error;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.ui.player.extract.ExtractionErrorType;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.runtime.SwitchBootstraps;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PlayerError.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/error/PlayerError.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0006\u000b\f\r\u000e\u000f\u0010B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R\u0011\u0010\n\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\n\u0010\u0007\u0082\u0001\u0006\u0011\u0012\u0013\u0014\u0015\u0016Ê\u0001\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u0017"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/player/error/PlayerError;", "", "<init>", "()V", "shouldAutoFallback", "", "getShouldAutoFallback", "()Z", "shouldShowDialog", "getShouldShowDialog", "isBanner", "AllServersFailed", "ServerFailed", "NoInternet", "NetworkChanged", "PlaybackFailed", "OfflineVipRequired", "Lcom/darkdeveloper/kawaiianimes/ui/player/error/PlayerError$AllServersFailed;", "Lcom/darkdeveloper/kawaiianimes/ui/player/error/PlayerError$NetworkChanged;", "Lcom/darkdeveloper/kawaiianimes/ui/player/error/PlayerError$NoInternet;", "Lcom/darkdeveloper/kawaiianimes/ui/player/error/PlayerError$OfflineVipRequired;", "Lcom/darkdeveloper/kawaiianimes/ui/player/error/PlayerError$PlaybackFailed;", "Lcom/darkdeveloper/kawaiianimes/ui/player/error/PlayerError$ServerFailed;", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public abstract class PlayerError {

    @JvmField
    public static final int $stable = 8;

    public /* synthetic */ PlayerError(byte b) {
        this();
    }

    private PlayerError() {
    }

    /* JADX INFO: compiled from: PlayerError.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/error/PlayerError$AllServersFailed.class */
    @StabilityInferred(parameters = 1)
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007Ê\u0001\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0011"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/player/error/PlayerError$AllServersFailed;", "Lcom/darkdeveloper/kawaiianimes/ui/player/error/PlayerError;", "lastErrorMessage", "", "<init>", "(Ljava/lang/String;)V", "getLastErrorMessage", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    public static final /* data */ class AllServersFailed extends PlayerError {
        private final String lastErrorMessage;

        @JvmField
        private static int $stable;

        private String component1() {
            return this.lastErrorMessage;
        }

        private static AllServersFailed copy(String lastErrorMessage) {
            Intrinsics.checkNotNullParameter(lastErrorMessage, "lastErrorMessage");
            return new AllServersFailed(lastErrorMessage);
        }

        public final String toString() {
            return "AllServersFailed(lastErrorMessage=" + this.lastErrorMessage + ")";
        }

        public final int hashCode() {
            return this.lastErrorMessage.hashCode();
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AllServersFailed) && Intrinsics.areEqual(this.lastErrorMessage, ((AllServersFailed) other).lastErrorMessage);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AllServersFailed(String lastErrorMessage) {
            super((byte) 0);
            Intrinsics.checkNotNullParameter(lastErrorMessage, "lastErrorMessage");
            this.lastErrorMessage = lastErrorMessage;
        }

        public final String getLastErrorMessage() {
            return this.lastErrorMessage;
        }

        private static /* synthetic */ AllServersFailed copy$default$2ecd9566(AllServersFailed allServersFailed, String str, int i) {
            if ((i & 1) != 0) {
                str = allServersFailed.lastErrorMessage;
            }
            String str2 = str;
            Intrinsics.checkNotNullParameter(str2, "lastErrorMessage");
            return new AllServersFailed(str2);
        }
    }

    /* JADX INFO: compiled from: PlayerError.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/error/PlayerError$ServerFailed.class */
    @StabilityInferred(parameters = 1)
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nÊ\u0001\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0019"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/player/error/PlayerError$ServerFailed;", "Lcom/darkdeveloper/kawaiianimes/ui/player/error/PlayerError;", "serverName", "", "errorType", "Lcom/darkdeveloper/kawaiianimes/ui/player/extract/ExtractionErrorType;", "message", "<init>", "(Ljava/lang/String;Lcom/darkdeveloper/kawaiianimes/ui/player/extract/ExtractionErrorType;Ljava/lang/String;)V", "getServerName", "()Ljava/lang/String;", "getErrorType", "()Lcom/darkdeveloper/kawaiianimes/ui/player/extract/ExtractionErrorType;", "getMessage", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    public static final /* data */ class ServerFailed extends PlayerError {
        private final String serverName;
        private final ExtractionErrorType errorType;
        private final String message;

        @JvmField
        private static int $stable;

        private String component1() {
            return this.serverName;
        }

        private ExtractionErrorType component2() {
            return this.errorType;
        }

        private String component3() {
            return this.message;
        }

        private static ServerFailed copy(String serverName, ExtractionErrorType errorType, String message) {
            Intrinsics.checkNotNullParameter(serverName, "serverName");
            Intrinsics.checkNotNullParameter(errorType, "errorType");
            Intrinsics.checkNotNullParameter(message, "message");
            return new ServerFailed(serverName, errorType, message);
        }

        public final String toString() {
            return "ServerFailed(serverName=" + this.serverName + ", errorType=" + this.errorType + ", message=" + this.message + ")";
        }

        public final int hashCode() {
            return (((this.serverName.hashCode() * 31) + this.errorType.hashCode()) * 31) + this.message.hashCode();
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ServerFailed)) {
                return false;
            }
            ServerFailed serverFailed = (ServerFailed) other;
            return Intrinsics.areEqual(this.serverName, serverFailed.serverName) && this.errorType == serverFailed.errorType && Intrinsics.areEqual(this.message, serverFailed.message);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        private ServerFailed(String serverName, ExtractionErrorType errorType, String message) {
            super((byte) 0);
            Intrinsics.checkNotNullParameter(serverName, "serverName");
            Intrinsics.checkNotNullParameter(errorType, "errorType");
            Intrinsics.checkNotNullParameter(message, "message");
            this.serverName = serverName;
            this.errorType = errorType;
            this.message = message;
        }

        private String getServerName() {
            return this.serverName;
        }

        public final ExtractionErrorType getErrorType() {
            return this.errorType;
        }

        private String getMessage() {
            return this.message;
        }

        private static /* synthetic */ ServerFailed copy$default$1b3019ec(ServerFailed serverFailed, String str, ExtractionErrorType extractionErrorType, String str2, int i) {
            if ((i & 1) != 0) {
                str = serverFailed.serverName;
            }
            if ((i & 2) != 0) {
                extractionErrorType = serverFailed.errorType;
            }
            if ((i & 4) != 0) {
                str2 = serverFailed.message;
            }
            String str3 = str;
            ExtractionErrorType extractionErrorType2 = extractionErrorType;
            String str4 = str2;
            Intrinsics.checkNotNullParameter(str3, "serverName");
            Intrinsics.checkNotNullParameter(extractionErrorType2, "errorType");
            Intrinsics.checkNotNullParameter(str4, "message");
            return new ServerFailed(str3, extractionErrorType2, str4);
        }
    }

    /* JADX INFO: compiled from: PlayerError.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/error/PlayerError$NoInternet.class */
    @StabilityInferred(parameters = 1)
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007Ê\u0001\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0011"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/player/error/PlayerError$NoInternet;", "Lcom/darkdeveloper/kawaiianimes/ui/player/error/PlayerError;", "hasBuffer", "", "<init>", "(Z)V", "getHasBuffer", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    public static final /* data */ class NoInternet extends PlayerError {
        private final boolean hasBuffer;

        @JvmField
        private static int $stable;

        private boolean component1() {
            return this.hasBuffer;
        }

        private static NoInternet copy(boolean hasBuffer) {
            return new NoInternet(hasBuffer);
        }

        public final String toString() {
            return "NoInternet(hasBuffer=" + this.hasBuffer + ")";
        }

        public final int hashCode() {
            return Boolean.hashCode(this.hasBuffer);
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof NoInternet) && this.hasBuffer == ((NoInternet) other).hasBuffer;
        }

        public NoInternet(boolean hasBuffer) {
            super((byte) 0);
            this.hasBuffer = hasBuffer;
        }

        public final boolean getHasBuffer() {
            return this.hasBuffer;
        }

        private static /* synthetic */ NoInternet copy$default$670c5ee8(NoInternet noInternet, boolean z, int i) {
            if ((i & 1) != 0) {
                z = noInternet.hasBuffer;
            }
            return new NoInternet(z);
        }
    }

    /* JADX INFO: compiled from: PlayerError.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/error/PlayerError$NetworkChanged.class */
    @StabilityInferred(parameters = 1)
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bÊ\u0001\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0014"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/player/error/PlayerError$NetworkChanged;", "Lcom/darkdeveloper/kawaiianimes/ui/player/error/PlayerError;", "fromNetwork", "", "toNetwork", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getFromNetwork", "()Ljava/lang/String;", "getToNetwork", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    public static final /* data */ class NetworkChanged extends PlayerError {
        private final String fromNetwork;
        private final String toNetwork;

        @JvmField
        private static int $stable;

        private String component1() {
            return this.fromNetwork;
        }

        private String component2() {
            return this.toNetwork;
        }

        private static NetworkChanged copy(String fromNetwork, String toNetwork) {
            Intrinsics.checkNotNullParameter(fromNetwork, "fromNetwork");
            Intrinsics.checkNotNullParameter(toNetwork, "toNetwork");
            return new NetworkChanged(fromNetwork, toNetwork);
        }

        public final String toString() {
            return "NetworkChanged(fromNetwork=" + this.fromNetwork + ", toNetwork=" + this.toNetwork + ")";
        }

        public final int hashCode() {
            return (this.fromNetwork.hashCode() * 31) + this.toNetwork.hashCode();
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NetworkChanged)) {
                return false;
            }
            NetworkChanged networkChanged = (NetworkChanged) other;
            return Intrinsics.areEqual(this.fromNetwork, networkChanged.fromNetwork) && Intrinsics.areEqual(this.toNetwork, networkChanged.toNetwork);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        private NetworkChanged(String fromNetwork, String toNetwork) {
            super((byte) 0);
            Intrinsics.checkNotNullParameter(fromNetwork, "fromNetwork");
            Intrinsics.checkNotNullParameter(toNetwork, "toNetwork");
            this.fromNetwork = fromNetwork;
            this.toNetwork = toNetwork;
        }

        private String getFromNetwork() {
            return this.fromNetwork;
        }

        private String getToNetwork() {
            return this.toNetwork;
        }

        private static /* synthetic */ NetworkChanged copy$default$4a701470(NetworkChanged networkChanged, String str, String str2, int i) {
            if ((i & 1) != 0) {
                str = networkChanged.fromNetwork;
            }
            if ((i & 2) != 0) {
                str2 = networkChanged.toNetwork;
            }
            String str3 = str;
            String str4 = str2;
            Intrinsics.checkNotNullParameter(str3, "fromNetwork");
            Intrinsics.checkNotNullParameter(str4, "toNetwork");
            return new NetworkChanged(str3, str4);
        }
    }

    /* JADX INFO: compiled from: PlayerError.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/error/PlayerError$PlaybackFailed.class */
    @StabilityInferred(parameters = 1)
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bÊ\u0001\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0015"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/player/error/PlayerError$PlaybackFailed;", "Lcom/darkdeveloper/kawaiianimes/ui/player/error/PlayerError;", "code", "", "message", "", "<init>", "(ILjava/lang/String;)V", "getCode", "()I", "getMessage", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    public static final /* data */ class PlaybackFailed extends PlayerError {
        private final int code;
        private final String message;

        @JvmField
        private static int $stable;

        private int component1() {
            return this.code;
        }

        private String component2() {
            return this.message;
        }

        private static PlaybackFailed copy(int code, String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            return new PlaybackFailed(code, message);
        }

        public final String toString() {
            return "PlaybackFailed(code=" + this.code + ", message=" + this.message + ")";
        }

        public final int hashCode() {
            return (Integer.hashCode(this.code) * 31) + this.message.hashCode();
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PlaybackFailed)) {
                return false;
            }
            PlaybackFailed playbackFailed = (PlaybackFailed) other;
            return this.code == playbackFailed.code && Intrinsics.areEqual(this.message, playbackFailed.message);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PlaybackFailed(int code, String message) {
            super((byte) 0);
            Intrinsics.checkNotNullParameter(message, "message");
            this.code = code;
            this.message = message;
        }

        public final int getCode() {
            return this.code;
        }

        public final String getMessage() {
            return this.message;
        }

        private static /* synthetic */ PlaybackFailed copy$default$249f545d(PlaybackFailed playbackFailed, int i, String str, int i2) {
            if ((i2 & 1) != 0) {
                i = playbackFailed.code;
            }
            if ((i2 & 2) != 0) {
                str = playbackFailed.message;
            }
            String str2 = str;
            Intrinsics.checkNotNullParameter(str2, "message");
            return new PlaybackFailed(i, str2);
        }
    }

    /* JADX INFO: compiled from: PlayerError.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/error/PlayerError$OfflineVipRequired.class */
    @StabilityInferred(parameters = 1)
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/player/error/PlayerError$OfflineVipRequired;", "Lcom/darkdeveloper/kawaiianimes/ui/player/error/PlayerError;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    public static final /* data */ class OfflineVipRequired extends PlayerError {
        public static final OfflineVipRequired INSTANCE = new OfflineVipRequired();

        @JvmField
        private static int $stable;

        public final String toString() {
            return "OfflineVipRequired";
        }

        public final int hashCode() {
            return 1033202593;
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OfflineVipRequired)) {
                return false;
            }
            return true;
        }

        private OfflineVipRequired() {
            super((byte) 0);
        }
    }

    private boolean getShouldAutoFallback() {
        return (this instanceof ServerFailed) && ((ServerFailed) this).getErrorType() != ExtractionErrorType.NETWORK_ERROR;
    }

    public final boolean getShouldShowDialog() {
        if (this instanceof AllServersFailed) {
            return true;
        }
        if (this instanceof NoInternet) {
            return !((NoInternet) this).getHasBuffer();
        }
        return (this instanceof PlaybackFailed) || Intrinsics.areEqual(this, OfflineVipRequired.INSTANCE);
    }

    private boolean isBanner() {
        switch ((int) SwitchBootstraps.typeSwitch(MethodHandles.lookup(), "typeSwitch", MethodType.methodType(Integer.TYPE, Object.class, Integer.TYPE), NetworkChanged.class, NoInternet.class).dynamicInvoker().invoke(this, 0) /* invoke-custom */) {
            case 0:
                return true;
            case 1:
                return ((NoInternet) this).getHasBuffer();
            default:
                return false;
        }
    }
}
