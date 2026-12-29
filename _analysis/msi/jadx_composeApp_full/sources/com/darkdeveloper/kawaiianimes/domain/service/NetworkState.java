package com.darkdeveloper.kawaiianimes.domain.service;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NetworkMonitor.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/service/NetworkState.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\bHÆ\u0003J3\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0014\u0010\u0016\u001a\u00020\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\bHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u000bÊ\u0001\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u001c"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/domain/service/NetworkState;", "", "isAvailable", "", "transport", "Lcom/darkdeveloper/kawaiianimes/domain/service/NetworkTransport;", "isDetermined", "identity", "", "<init>", "(ZLcom/darkdeveloper/kawaiianimes/domain/service/NetworkTransport;ZLjava/lang/String;)V", "()Z", "getTransport", "()Lcom/darkdeveloper/kawaiianimes/domain/service/NetworkTransport;", "getIdentity", "()Ljava/lang/String;", "isCellular", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "Companion", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class NetworkState {
    private final boolean isAvailable;
    private final NetworkTransport transport;
    private final boolean isDetermined;
    private final String identity;

    @JvmField
    private static int $stable;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    private static final NetworkState Determining = new NetworkState(true, NetworkTransport.OTHER, false, null, 8);

    private boolean component1() {
        return this.isAvailable;
    }

    private NetworkTransport component2() {
        return this.transport;
    }

    private boolean component3() {
        return this.isDetermined;
    }

    private String component4() {
        return this.identity;
    }

    private static NetworkState copy(boolean isAvailable, NetworkTransport transport, boolean isDetermined, String identity) {
        Intrinsics.checkNotNullParameter(transport, "transport");
        return new NetworkState(isAvailable, transport, isDetermined, identity);
    }

    public final String toString() {
        return "NetworkState(isAvailable=" + this.isAvailable + ", transport=" + this.transport + ", isDetermined=" + this.isDetermined + ", identity=" + this.identity + ")";
    }

    public final int hashCode() {
        return (((((Boolean.hashCode(this.isAvailable) * 31) + this.transport.hashCode()) * 31) + Boolean.hashCode(this.isDetermined)) * 31) + (this.identity == null ? 0 : this.identity.hashCode());
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NetworkState)) {
            return false;
        }
        NetworkState networkState = (NetworkState) other;
        return this.isAvailable == networkState.isAvailable && this.transport == networkState.transport && this.isDetermined == networkState.isDetermined && Intrinsics.areEqual(this.identity, networkState.identity);
    }

    private NetworkState(boolean isAvailable, NetworkTransport transport, boolean isDetermined, String identity) {
        Intrinsics.checkNotNullParameter(transport, "transport");
        this.isAvailable = isAvailable;
        this.transport = transport;
        this.isDetermined = isDetermined;
        this.identity = identity;
    }

    public /* synthetic */ NetworkState(boolean z, NetworkTransport networkTransport, boolean z2, String str, int i) {
        this(z, networkTransport, (i & 4) != 0 ? true : z2, (i & 8) != 0 ? null : str);
    }

    public final boolean isAvailable() {
        return this.isAvailable;
    }

    public final NetworkTransport getTransport() {
        return this.transport;
    }

    public final boolean isDetermined() {
        return this.isDetermined;
    }

    public final String getIdentity() {
        return this.identity;
    }

    public final boolean isCellular() {
        return this.transport == NetworkTransport.CELLULAR;
    }

    /* JADX INFO: compiled from: NetworkMonitor.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/service/NetworkState$Companion.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/domain/service/NetworkState$Companion;", "", "<init>", "()V", "Determining", "Lcom/darkdeveloper/kawaiianimes/domain/service/NetworkState;", "getDetermining", "()Lcom/darkdeveloper/kawaiianimes/domain/service/NetworkState;", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        public /* synthetic */ Companion(byte b) {
            this();
        }

        private Companion() {
        }

        public static NetworkState getDetermining() {
            return NetworkState.Determining;
        }
    }

    private static /* synthetic */ NetworkState copy$default$205d78c4(NetworkState networkState, boolean z, NetworkTransport networkTransport, boolean z2, String str, int i) {
        if ((i & 1) != 0) {
            z = networkState.isAvailable;
        }
        if ((i & 2) != 0) {
            networkTransport = networkState.transport;
        }
        if ((i & 4) != 0) {
            z2 = networkState.isDetermined;
        }
        if ((i & 8) != 0) {
            str = networkState.identity;
        }
        NetworkTransport networkTransport2 = networkTransport;
        Intrinsics.checkNotNullParameter(networkTransport2, "transport");
        return new NetworkState(z, networkTransport2, z2, str);
    }
}
