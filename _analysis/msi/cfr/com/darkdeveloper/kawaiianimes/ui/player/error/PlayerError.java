/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.ui.player.error;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.ui.player.extract.ExtractionErrorType;
import java.lang.runtime.SwitchBootstraps;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0006\u000b\f\r\u000e\u000f\u0010B\t\b\u0004\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u00058F\u00a2\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u00058F\u00a2\u0006\u0006\u001a\u0004\b\t\u0010\u0007R\u0011\u0010\n\u001a\u00020\u00058F\u00a2\u0006\u0006\u001a\u0004\b\n\u0010\u0007\u0082\u0001\u0006\u0011\u0012\u0013\u0014\u0015\u0016\u00ca\u0001\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006\u0017"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/error/PlayerError;", "", "<init>", "()V", "shouldAutoFallback", "", "getShouldAutoFallback", "()Z", "shouldShowDialog", "getShouldShowDialog", "isBanner", "AllServersFailed", "ServerFailed", "NoInternet", "NetworkChanged", "PlaybackFailed", "OfflineVipRequired", "Lcom/darkdeveloper/kawaiianimes/ui/player/error/PlayerError$AllServersFailed;", "Lcom/darkdeveloper/kawaiianimes/ui/player/error/PlayerError$NetworkChanged;", "Lcom/darkdeveloper/kawaiianimes/ui/player/error/PlayerError$NoInternet;", "Lcom/darkdeveloper/kawaiianimes/ui/player/error/PlayerError$OfflineVipRequired;", "Lcom/darkdeveloper/kawaiianimes/ui/player/error/PlayerError$PlaybackFailed;", "Lcom/darkdeveloper/kawaiianimes/ui/player/error/PlayerError$ServerFailed;", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
public abstract sealed class PlayerError {
    @JvmField
    public static final int $stable = 8;

    private PlayerError() {
    }

    private boolean getShouldAutoFallback() {
        if (this instanceof ServerFailed) {
            return ((ServerFailed)this).getErrorType() != ExtractionErrorType.NETWORK_ERROR;
        }
        return false;
    }

    public final boolean getShouldShowDialog() {
        PlayerError playerError = this;
        if (playerError instanceof AllServersFailed) {
            return true;
        }
        if (playerError instanceof NoInternet) {
            return !((NoInternet)this).getHasBuffer();
        }
        if (playerError instanceof PlaybackFailed) {
            return true;
        }
        return Intrinsics.areEqual((Object)playerError, (Object)OfflineVipRequired.INSTANCE);
    }

    private boolean isBanner() {
        switch (SwitchBootstraps.typeSwitch("typeSwitch", new Object[]{NetworkChanged.class, NoInternet.class}, (Object)this, 0)) {
            case 0: {
                return true;
            }
            case 1: {
                return ((NoInternet)this).getHasBuffer();
            }
        }
        return false;
    }

    public /* synthetic */ PlayerError(byte by) {
        this();
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u00d6\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fH\u00d6\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00ca\u0001\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0011"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/error/PlayerError$AllServersFailed;", "Lcom/darkdeveloper/kawaiianimes/ui/player/error/PlayerError;", "lastErrorMessage", "", "<init>", "(Ljava/lang/String;)V", "getLastErrorMessage", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @StabilityInferred(parameters=1)
    public static final class AllServersFailed
    extends PlayerError {
        private final String lastErrorMessage;
        @JvmField
        private static int $stable;

        /*
         * WARNING - void declaration
         */
        public AllServersFailed(String lastErrorMessage) {
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)lastErrorMessage, (String)"lastErrorMessage");
            super((byte)0);
            this.lastErrorMessage = var1_1;
        }

        public final String getLastErrorMessage() {
            return this.lastErrorMessage;
        }

        private String component1() {
            return this.lastErrorMessage;
        }

        private static AllServersFailed copy(String lastErrorMessage) {
            String string2;
            Intrinsics.checkNotNullParameter((Object)lastErrorMessage, (String)"lastErrorMessage");
            return new AllServersFailed(string2);
        }

        private static /* synthetic */ AllServersFailed copy$default$2ecd9566(AllServersFailed object, String string2, int n) {
            if ((n & 1) != 0) {
                string2 = ((AllServersFailed)object).lastErrorMessage;
            }
            object = string2;
            Intrinsics.checkNotNullParameter((Object)object, (String)"lastErrorMessage");
            return new AllServersFailed((String)object);
        }

        public final String toString() {
            return "AllServersFailed(lastErrorMessage=" + this.lastErrorMessage + ")";
        }

        public final int hashCode() {
            return this.lastErrorMessage.hashCode();
        }

        public final boolean equals(Object other) {
            AllServersFailed allServersFailed;
            if (this == other) {
                return true;
            }
            if (!(other instanceof AllServersFailed)) {
                return false;
            }
            allServersFailed = allServersFailed;
            return Intrinsics.areEqual((Object)this.lastErrorMessage, (Object)allServersFailed.lastErrorMessage);
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u00c6\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u00d6\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012H\u00d6\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0003H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b\u00ca\u0001\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0014"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/error/PlayerError$NetworkChanged;", "Lcom/darkdeveloper/kawaiianimes/ui/player/error/PlayerError;", "fromNetwork", "", "toNetwork", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getFromNetwork", "()Ljava/lang/String;", "getToNetwork", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @StabilityInferred(parameters=1)
    public static final class NetworkChanged
    extends PlayerError {
        private final String fromNetwork;
        private final String toNetwork;
        @JvmField
        private static int $stable;

        /*
         * WARNING - void declaration
         */
        private NetworkChanged(String fromNetwork, String toNetwork) {
            void var2_2;
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)fromNetwork, (String)"fromNetwork");
            Intrinsics.checkNotNullParameter((Object)toNetwork, (String)"toNetwork");
            super((byte)0);
            this.fromNetwork = var1_1;
            this.toNetwork = var2_2;
        }

        private String getFromNetwork() {
            return this.fromNetwork;
        }

        private String getToNetwork() {
            return this.toNetwork;
        }

        private String component1() {
            return this.fromNetwork;
        }

        private String component2() {
            return this.toNetwork;
        }

        /*
         * WARNING - void declaration
         */
        private static NetworkChanged copy(String fromNetwork, String toNetwork) {
            void var1_1;
            String string2;
            Intrinsics.checkNotNullParameter((Object)fromNetwork, (String)"fromNetwork");
            Intrinsics.checkNotNullParameter((Object)toNetwork, (String)"toNetwork");
            return new NetworkChanged(string2, (String)var1_1);
        }

        private static /* synthetic */ NetworkChanged copy$default$4a701470(NetworkChanged object, String string2, String string3, int n) {
            if ((n & 1) != 0) {
                string2 = ((NetworkChanged)object).fromNetwork;
            }
            if ((n & 2) != 0) {
                string3 = ((NetworkChanged)object).toNetwork;
            }
            String string4 = string2;
            string2 = string3;
            object = string4;
            Intrinsics.checkNotNullParameter((Object)string4, (String)"fromNetwork");
            Intrinsics.checkNotNullParameter((Object)string2, (String)"toNetwork");
            return new NetworkChanged((String)object, string2);
        }

        public final String toString() {
            return "NetworkChanged(fromNetwork=" + this.fromNetwork + ", toNetwork=" + this.toNetwork + ")";
        }

        public final int hashCode() {
            int n = this.fromNetwork.hashCode();
            n = n * 31 + this.toNetwork.hashCode();
            return n;
        }

        public final boolean equals(Object other) {
            NetworkChanged networkChanged;
            if (this == other) {
                return true;
            }
            if (!(other instanceof NetworkChanged)) {
                return false;
            }
            networkChanged = networkChanged;
            if (!Intrinsics.areEqual((Object)this.fromNetwork, (Object)networkChanged.fromNetwork)) {
                return false;
            }
            return Intrinsics.areEqual((Object)this.toNetwork, (Object)networkChanged.toNetwork);
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0014\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00d6\u0083\u0004J\n\u0010\r\u001a\u00020\u000eH\u00d6\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00ca\u0001\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0011"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/error/PlayerError$NoInternet;", "Lcom/darkdeveloper/kawaiianimes/ui/player/error/PlayerError;", "hasBuffer", "", "<init>", "(Z)V", "getHasBuffer", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @StabilityInferred(parameters=1)
    public static final class NoInternet
    extends PlayerError {
        private final boolean hasBuffer;
        @JvmField
        private static int $stable;

        /*
         * WARNING - void declaration
         */
        public NoInternet(boolean hasBuffer) {
            super((byte)0);
            void var1_1;
            this.hasBuffer = var1_1;
        }

        public final boolean getHasBuffer() {
            return this.hasBuffer;
        }

        private boolean component1() {
            return this.hasBuffer;
        }

        private static NoInternet copy(boolean hasBuffer) {
            boolean bl;
            return new NoInternet(bl);
        }

        private static /* synthetic */ NoInternet copy$default$670c5ee8(NoInternet noInternet, boolean bl, int n) {
            if ((n & 1) != 0) {
                bl = noInternet.hasBuffer;
            }
            boolean bl2 = bl;
            return new NoInternet(bl2);
        }

        public final String toString() {
            return "NoInternet(hasBuffer=" + this.hasBuffer + ")";
        }

        public final int hashCode() {
            return Boolean.hashCode(this.hasBuffer);
        }

        public final boolean equals(Object other) {
            NoInternet noInternet;
            if (this == other) {
                return true;
            }
            if (!(other instanceof NoInternet)) {
                return false;
            }
            noInternet = noInternet;
            return this.hasBuffer == noInternet.hasBuffer;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c7\n\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u00d6\u0083\u0004J\n\u0010\b\u001a\u00020\tH\u00d6\u0081\u0004J\n\u0010\n\u001a\u00020\u000bH\u00d6\u0081\u0004\u00ca\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\f"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/error/PlayerError$OfflineVipRequired;", "Lcom/darkdeveloper/kawaiianimes/ui/player/error/PlayerError;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @StabilityInferred(parameters=1)
    public static final class OfflineVipRequired
    extends PlayerError {
        public static final OfflineVipRequired INSTANCE = new OfflineVipRequired();
        @JvmField
        private static int $stable;

        private OfflineVipRequired() {
            super((byte)0);
        }

        public final String toString() {
            return "OfflineVipRequired";
        }

        public final int hashCode() {
            return 1033202593;
        }

        /*
         * WARNING - void declaration
         */
        public final boolean equals(Object other) {
            void var1_1;
            if (this == other) {
                return true;
            }
            if (!(other instanceof OfflineVipRequired)) {
                return false;
            }
            OfflineVipRequired cfr_ignored_0 = (OfflineVipRequired)var1_1;
            return true;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\r\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u00d6\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0003H\u00d6\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0005H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00ca\u0001\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0015"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/error/PlayerError$PlaybackFailed;", "Lcom/darkdeveloper/kawaiianimes/ui/player/error/PlayerError;", "code", "", "message", "", "<init>", "(ILjava/lang/String;)V", "getCode", "()I", "getMessage", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @StabilityInferred(parameters=1)
    public static final class PlaybackFailed
    extends PlayerError {
        private final int code;
        private final String message;
        @JvmField
        private static int $stable;

        /*
         * WARNING - void declaration
         */
        public PlaybackFailed(int code, String message) {
            void var2_2;
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)message, (String)"message");
            super((byte)0);
            this.code = var1_1;
            this.message = var2_2;
        }

        public final int getCode() {
            return this.code;
        }

        public final String getMessage() {
            return this.message;
        }

        private int component1() {
            return this.code;
        }

        private String component2() {
            return this.message;
        }

        /*
         * WARNING - void declaration
         */
        private static PlaybackFailed copy(int code, String message) {
            void var1_1;
            int n;
            Intrinsics.checkNotNullParameter((Object)message, (String)"message");
            return new PlaybackFailed(n, (String)var1_1);
        }

        private static /* synthetic */ PlaybackFailed copy$default$249f545d(PlaybackFailed playbackFailed, int n, String string2, int n2) {
            if ((n2 & 1) != 0) {
                n = playbackFailed.code;
            }
            if ((n2 & 2) != 0) {
                string2 = playbackFailed.message;
            }
            String string3 = string2;
            int n3 = n;
            Intrinsics.checkNotNullParameter((Object)string3, (String)"message");
            return new PlaybackFailed(n3, string3);
        }

        public final String toString() {
            return "PlaybackFailed(code=" + this.code + ", message=" + this.message + ")";
        }

        public final int hashCode() {
            int n = Integer.hashCode(this.code);
            n = n * 31 + this.message.hashCode();
            return n;
        }

        public final boolean equals(Object other) {
            PlaybackFailed playbackFailed;
            if (this == other) {
                return true;
            }
            if (!(other instanceof PlaybackFailed)) {
                return false;
            }
            playbackFailed = playbackFailed;
            if (this.code != playbackFailed.code) {
                return false;
            }
            return Intrinsics.areEqual((Object)this.message, (Object)playbackFailed.message);
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000f\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003H\u00c6\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u00d6\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017H\u00d6\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0003H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n\u00ca\u0001\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0019"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/error/PlayerError$ServerFailed;", "Lcom/darkdeveloper/kawaiianimes/ui/player/error/PlayerError;", "serverName", "", "errorType", "Lcom/darkdeveloper/kawaiianimes/ui/player/extract/ExtractionErrorType;", "message", "<init>", "(Ljava/lang/String;Lcom/darkdeveloper/kawaiianimes/ui/player/extract/ExtractionErrorType;Ljava/lang/String;)V", "getServerName", "()Ljava/lang/String;", "getErrorType", "()Lcom/darkdeveloper/kawaiianimes/ui/player/extract/ExtractionErrorType;", "getMessage", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @StabilityInferred(parameters=1)
    public static final class ServerFailed
    extends PlayerError {
        private final String serverName;
        private final ExtractionErrorType errorType;
        private final String message;
        @JvmField
        private static int $stable;

        /*
         * WARNING - void declaration
         */
        private ServerFailed(String serverName, ExtractionErrorType errorType, String message) {
            void var3_3;
            void var2_2;
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)serverName, (String)"serverName");
            Intrinsics.checkNotNullParameter((Object)((Object)errorType), (String)"errorType");
            Intrinsics.checkNotNullParameter((Object)message, (String)"message");
            super((byte)0);
            this.serverName = var1_1;
            this.errorType = var2_2;
            this.message = var3_3;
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

        private String component1() {
            return this.serverName;
        }

        private ExtractionErrorType component2() {
            return this.errorType;
        }

        private String component3() {
            return this.message;
        }

        /*
         * WARNING - void declaration
         */
        private static ServerFailed copy(String serverName, ExtractionErrorType errorType, String message) {
            void var2_2;
            void var1_1;
            String string2;
            Intrinsics.checkNotNullParameter((Object)serverName, (String)"serverName");
            Intrinsics.checkNotNullParameter((Object)((Object)errorType), (String)"errorType");
            Intrinsics.checkNotNullParameter((Object)message, (String)"message");
            return new ServerFailed(string2, (ExtractionErrorType)var1_1, (String)var2_2);
        }

        private static /* synthetic */ ServerFailed copy$default$1b3019ec(ServerFailed object, String object2, ExtractionErrorType object3, String string2, int n) {
            if ((n & 1) != 0) {
                object2 = ((ServerFailed)object).serverName;
            }
            if ((n & 2) != 0) {
                object3 = ((ServerFailed)object).errorType;
            }
            if ((n & 4) != 0) {
                string2 = ((ServerFailed)object).message;
            }
            String string3 = object2;
            ExtractionErrorType extractionErrorType = object3;
            object3 = string2;
            object2 = extractionErrorType;
            object = string3;
            Intrinsics.checkNotNullParameter((Object)string3, (String)"serverName");
            Intrinsics.checkNotNullParameter((Object)object2, (String)"errorType");
            Intrinsics.checkNotNullParameter((Object)object3, (String)"message");
            return new ServerFailed((String)object, (ExtractionErrorType)((Object)object2), (String)object3);
        }

        public final String toString() {
            return "ServerFailed(serverName=" + this.serverName + ", errorType=" + this.errorType + ", message=" + this.message + ")";
        }

        public final int hashCode() {
            int n = this.serverName.hashCode();
            n = n * 31 + this.errorType.hashCode();
            n = n * 31 + this.message.hashCode();
            return n;
        }

        public final boolean equals(Object other) {
            ServerFailed serverFailed;
            if (this == other) {
                return true;
            }
            if (!(other instanceof ServerFailed)) {
                return false;
            }
            serverFailed = serverFailed;
            if (!Intrinsics.areEqual((Object)this.serverName, (Object)serverFailed.serverName)) {
                return false;
            }
            if (this.errorType != serverFailed.errorType) {
                return false;
            }
            return Intrinsics.areEqual((Object)this.message, (Object)serverFailed.message);
        }
    }
}

