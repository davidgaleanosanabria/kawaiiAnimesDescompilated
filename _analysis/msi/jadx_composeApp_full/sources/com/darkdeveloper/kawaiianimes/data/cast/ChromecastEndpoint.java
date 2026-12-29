package com.darkdeveloper.kawaiianimes.data.cast;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MdnsCastDiscovery.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/ChromecastEndpoint.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\bHÆ\u0003J=\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\bHÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011Ê\u0001\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u001d"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/cast/ChromecastEndpoint;", "", "id", "", "name", "model", "host", "port", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "getId", "()Ljava/lang/String;", "getName", "getModel", "getHost", "getPort", "()I", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class ChromecastEndpoint {
    private final String id;
    private final String name;
    private final String model;
    private final String host;
    private final int port;

    @JvmField
    private static int $stable;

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

    private static ChromecastEndpoint copy(String id, String name, String model, String host, int port) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(host, "host");
        return new ChromecastEndpoint(id, name, model, host, port);
    }

    public final String toString() {
        return "ChromecastEndpoint(id=" + this.id + ", name=" + this.name + ", model=" + this.model + ", host=" + this.host + ", port=" + this.port + ")";
    }

    public final int hashCode() {
        return (((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + (this.model == null ? 0 : this.model.hashCode())) * 31) + this.host.hashCode()) * 31) + Integer.hashCode(this.port);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChromecastEndpoint)) {
            return false;
        }
        ChromecastEndpoint chromecastEndpoint = (ChromecastEndpoint) other;
        return Intrinsics.areEqual(this.id, chromecastEndpoint.id) && Intrinsics.areEqual(this.name, chromecastEndpoint.name) && Intrinsics.areEqual(this.model, chromecastEndpoint.model) && Intrinsics.areEqual(this.host, chromecastEndpoint.host) && this.port == chromecastEndpoint.port;
    }

    public ChromecastEndpoint(String id, String name, String model, String host, int port) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(host, "host");
        this.id = id;
        this.name = name;
        this.model = model;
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

    private static /* synthetic */ ChromecastEndpoint copy$default$3d5daf7f(ChromecastEndpoint chromecastEndpoint, String str, String str2, String str3, String str4, int i, int i2) {
        if ((i2 & 1) != 0) {
            str = chromecastEndpoint.id;
        }
        if ((i2 & 2) != 0) {
            str2 = chromecastEndpoint.name;
        }
        if ((i2 & 4) != 0) {
            str3 = chromecastEndpoint.model;
        }
        if ((i2 & 8) != 0) {
            str4 = chromecastEndpoint.host;
        }
        if ((i2 & 16) != 0) {
            i = chromecastEndpoint.port;
        }
        String str5 = str;
        String str6 = str2;
        String str7 = str4;
        Intrinsics.checkNotNullParameter(str5, "id");
        Intrinsics.checkNotNullParameter(str6, "name");
        Intrinsics.checkNotNullParameter(str7, "host");
        return new ChromecastEndpoint(str5, str6, str3, str7, i);
    }
}
