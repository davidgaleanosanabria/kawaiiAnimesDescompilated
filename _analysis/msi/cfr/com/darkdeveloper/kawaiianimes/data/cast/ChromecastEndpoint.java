/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.data.cast;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u00a2\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\bH\u00c6\u0003J=\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bH\u00c6\u0001J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u001b\u001a\u00020\bH\u00d6\u0081\u0004J\n\u0010\u001c\u001a\u00020\u0003H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011\u00ca\u0001\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u001d"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/cast/ChromecastEndpoint;", "", "id", "", "name", "model", "host", "port", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "getId", "()Ljava/lang/String;", "getName", "getModel", "getHost", "getPort", "()I", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class ChromecastEndpoint {
    private final String id;
    private final String name;
    private final String model;
    private final String host;
    private final int port;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    public ChromecastEndpoint(String id, String name, String model, String host, int port) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)host, (String)"host");
        this.id = var1_1;
        this.name = var2_2;
        this.model = var3_3;
        this.host = host;
        this.port = port;
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getModel() {
        return this.model;
    }

    public final String getHost() {
        return this.host;
    }

    public final int getPort() {
        return this.port;
    }

    private String component1() {
        return this.id;
    }

    private String component2() {
        return this.name;
    }

    private String component3() {
        return this.model;
    }

    private String component4() {
        return this.host;
    }

    private int component5() {
        return this.port;
    }

    /*
     * WARNING - void declaration
     */
    private static ChromecastEndpoint copy(String id, String name, String model, String host, int port) {
        void var3_3;
        void var2_2;
        void var1_1;
        String string2;
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)host, (String)"host");
        return new ChromecastEndpoint(string2, (String)var1_1, (String)var2_2, (String)var3_3, port);
    }

    private static /* synthetic */ ChromecastEndpoint copy$default$3d5daf7f(ChromecastEndpoint object, String string2, String string3, String string4, String string5, int n, int n2) {
        if ((n2 & 1) != 0) {
            string2 = ((ChromecastEndpoint)object).id;
        }
        if ((n2 & 2) != 0) {
            string3 = ((ChromecastEndpoint)object).name;
        }
        if ((n2 & 4) != 0) {
            string4 = ((ChromecastEndpoint)object).model;
        }
        if ((n2 & 8) != 0) {
            string5 = ((ChromecastEndpoint)object).host;
        }
        if ((n2 & 0x10) != 0) {
            n = ((ChromecastEndpoint)object).port;
        }
        String string6 = string2;
        String string7 = string3;
        String string8 = string4;
        int n3 = n;
        string4 = string5;
        string3 = string8;
        string2 = string7;
        object = string6;
        Intrinsics.checkNotNullParameter((Object)string6, (String)"id");
        Intrinsics.checkNotNullParameter((Object)string2, (String)"name");
        Intrinsics.checkNotNullParameter((Object)string4, (String)"host");
        return new ChromecastEndpoint((String)object, string2, string3, string4, n3);
    }

    public final String toString() {
        return "ChromecastEndpoint(id=" + this.id + ", name=" + this.name + ", model=" + this.model + ", host=" + this.host + ", port=" + this.port + ")";
    }

    public final int hashCode() {
        int n = this.id.hashCode();
        n = n * 31 + this.name.hashCode();
        n = n * 31 + (this.model == null ? 0 : this.model.hashCode());
        n = n * 31 + this.host.hashCode();
        n = n * 31 + Integer.hashCode(this.port);
        return n;
    }

    public final boolean equals(Object other) {
        ChromecastEndpoint chromecastEndpoint;
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChromecastEndpoint)) {
            return false;
        }
        chromecastEndpoint = chromecastEndpoint;
        if (!Intrinsics.areEqual((Object)this.id, (Object)chromecastEndpoint.id)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.name, (Object)chromecastEndpoint.name)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.model, (Object)chromecastEndpoint.model)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.host, (Object)chromecastEndpoint.host)) {
            return false;
        }
        return this.port == chromecastEndpoint.port;
    }
}

