/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.data.security;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000e\u001a\u00020\u0003H\u00c6\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003H\u00c6\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014H\u00d6\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t\u00ca\u0001\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0016"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/security/ClientDeviceIdentity;", "", "id", "", "name", "platform", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getName", "getPlatform", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class ClientDeviceIdentity {
    private final String id;
    private final String name;
    private final String platform;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    public ClientDeviceIdentity(String id, String name, String platform) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)platform, (String)"platform");
        this.id = var1_1;
        this.name = var2_2;
        this.platform = var3_3;
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getPlatform() {
        return this.platform;
    }

    private String component1() {
        return this.id;
    }

    private String component2() {
        return this.name;
    }

    private String component3() {
        return this.platform;
    }

    /*
     * WARNING - void declaration
     */
    private static ClientDeviceIdentity copy(String id, String name, String platform) {
        void var2_2;
        void var1_1;
        String string2;
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)platform, (String)"platform");
        return new ClientDeviceIdentity(string2, (String)var1_1, (String)var2_2);
    }

    private static /* synthetic */ ClientDeviceIdentity copy$default$5976886(ClientDeviceIdentity object, String string2, String string3, String string4, int n) {
        if ((n & 1) != 0) {
            string2 = ((ClientDeviceIdentity)object).id;
        }
        if ((n & 2) != 0) {
            string3 = ((ClientDeviceIdentity)object).name;
        }
        if ((n & 4) != 0) {
            string4 = ((ClientDeviceIdentity)object).platform;
        }
        String string5 = string2;
        String string6 = string3;
        string3 = string4;
        string2 = string6;
        object = string5;
        Intrinsics.checkNotNullParameter((Object)string5, (String)"id");
        Intrinsics.checkNotNullParameter((Object)string2, (String)"name");
        Intrinsics.checkNotNullParameter((Object)string3, (String)"platform");
        return new ClientDeviceIdentity((String)object, string2, string3);
    }

    public final String toString() {
        return "ClientDeviceIdentity(id=" + this.id + ", name=" + this.name + ", platform=" + this.platform + ")";
    }

    public final int hashCode() {
        int n = this.id.hashCode();
        n = n * 31 + this.name.hashCode();
        n = n * 31 + this.platform.hashCode();
        return n;
    }

    public final boolean equals(Object other) {
        ClientDeviceIdentity clientDeviceIdentity;
        if (this == other) {
            return true;
        }
        if (!(other instanceof ClientDeviceIdentity)) {
            return false;
        }
        clientDeviceIdentity = clientDeviceIdentity;
        if (!Intrinsics.areEqual((Object)this.id, (Object)clientDeviceIdentity.id)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.name, (Object)clientDeviceIdentity.name)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.platform, (Object)clientDeviceIdentity.platform);
    }
}

