/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.domain.service;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.service.NetworkTransport;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u00a2\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\bH\u00c6\u0003J3\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bH\u00c6\u0001J\u0014\u0010\u0016\u001a\u00020\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019H\u00d6\u0081\u0004J\n\u0010\u001a\u001a\u00020\bH\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u00038F\u00a2\u0006\u0006\u001a\u0004\b\u0010\u0010\u000b\u00ca\u0001\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u001c"}, d2={"Lcom/darkdeveloper/kawaiianimes/domain/service/NetworkState;", "", "isAvailable", "", "transport", "Lcom/darkdeveloper/kawaiianimes/domain/service/NetworkTransport;", "isDetermined", "identity", "", "<init>", "(ZLcom/darkdeveloper/kawaiianimes/domain/service/NetworkTransport;ZLjava/lang/String;)V", "()Z", "getTransport", "()Lcom/darkdeveloper/kawaiianimes/domain/service/NetworkTransport;", "getIdentity", "()Ljava/lang/String;", "isCellular", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "Companion", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class NetworkState {
    public static final Companion Companion = new Companion(0);
    private final boolean isAvailable;
    private final NetworkTransport transport;
    private final boolean isDetermined;
    private final String identity;
    @JvmField
    private static int $stable;
    private static final NetworkState Determining;

    /*
     * WARNING - void declaration
     */
    private NetworkState(boolean isAvailable, NetworkTransport transport, boolean isDetermined, String identity) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)((Object)transport), (String)"transport");
        this.isAvailable = var1_1;
        this.transport = var2_2;
        this.isDetermined = var3_3;
        this.identity = identity;
    }

    public /* synthetic */ NetworkState(boolean bl, NetworkTransport networkTransport, boolean bl2, String string2, int n) {
        if ((n & 4) != 0) {
            bl2 = true;
        }
        if ((n & 8) != 0) {
            string2 = null;
        }
        this(bl, networkTransport, bl2, string2);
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

    /*
     * WARNING - void declaration
     */
    private static NetworkState copy(boolean isAvailable, NetworkTransport transport, boolean isDetermined, String identity) {
        void var3_3;
        void var2_2;
        void var1_1;
        boolean bl;
        Intrinsics.checkNotNullParameter((Object)((Object)transport), (String)"transport");
        return new NetworkState(bl, (NetworkTransport)var1_1, (boolean)var2_2, (String)var3_3);
    }

    private static /* synthetic */ NetworkState copy$default$205d78c4(NetworkState networkState, boolean bl, NetworkTransport networkTransport, boolean bl2, String string2, int n) {
        if ((n & 1) != 0) {
            bl = networkState.isAvailable;
        }
        if ((n & 2) != 0) {
            networkTransport = networkState.transport;
        }
        if ((n & 4) != 0) {
            bl2 = networkState.isDetermined;
        }
        if ((n & 8) != 0) {
            string2 = networkState.identity;
        }
        String string3 = string2;
        boolean bl3 = bl2;
        NetworkTransport networkTransport2 = networkTransport;
        boolean bl4 = bl;
        Intrinsics.checkNotNullParameter((Object)((Object)networkTransport2), (String)"transport");
        return new NetworkState(bl4, networkTransport2, bl3, string3);
    }

    public final String toString() {
        return "NetworkState(isAvailable=" + this.isAvailable + ", transport=" + this.transport + ", isDetermined=" + this.isDetermined + ", identity=" + this.identity + ")";
    }

    public final int hashCode() {
        int n = Boolean.hashCode(this.isAvailable);
        n = n * 31 + this.transport.hashCode();
        n = n * 31 + Boolean.hashCode(this.isDetermined);
        n = n * 31 + (this.identity == null ? 0 : this.identity.hashCode());
        return n;
    }

    public final boolean equals(Object other) {
        NetworkState networkState;
        if (this == other) {
            return true;
        }
        if (!(other instanceof NetworkState)) {
            return false;
        }
        networkState = networkState;
        if (this.isAvailable != networkState.isAvailable) {
            return false;
        }
        if (this.transport != networkState.transport) {
            return false;
        }
        if (this.isDetermined != networkState.isDetermined) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.identity, (Object)networkState.identity);
    }

    static {
        Determining = new NetworkState(true, NetworkTransport.OTHER, false, null, 8);
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b"}, d2={"Lcom/darkdeveloper/kawaiianimes/domain/service/NetworkState$Companion;", "", "<init>", "()V", "Determining", "Lcom/darkdeveloper/kawaiianimes/domain/service/NetworkState;", "getDetermining", "()Lcom/darkdeveloper/kawaiianimes/domain/service/NetworkState;", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        private Companion() {
        }

        public static NetworkState getDetermining() {
            return Determining;
        }

        public /* synthetic */ Companion(byte by) {
            this();
        }
    }
}

