package com.darkdeveloper.kawaiianimes.data.remote.dns;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DohRuntimeConfig.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/remote/dns/DohProviderEndpoint.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bÊ\u0001\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u0015"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/remote/dns/DohProviderEndpoint;", "", "url", "", "bootstrapIpv4", "", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getUrl", "()Ljava/lang/String;", "getBootstrapIpv4", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class DohProviderEndpoint {
    private final String url;
    private final List<String> bootstrapIpv4;

    @JvmField
    private static int $stable;

    private String component1() {
        return this.url;
    }

    private List<String> component2() {
        return this.bootstrapIpv4;
    }

    private static DohProviderEndpoint copy(String url, List<String> bootstrapIpv4) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(bootstrapIpv4, "bootstrapIpv4");
        return new DohProviderEndpoint(url, bootstrapIpv4);
    }

    public final String toString() {
        return "DohProviderEndpoint(url=" + this.url + ", bootstrapIpv4=" + this.bootstrapIpv4 + ")";
    }

    public final int hashCode() {
        return (this.url.hashCode() * 31) + this.bootstrapIpv4.hashCode();
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DohProviderEndpoint)) {
            return false;
        }
        DohProviderEndpoint dohProviderEndpoint = (DohProviderEndpoint) other;
        return Intrinsics.areEqual(this.url, dohProviderEndpoint.url) && Intrinsics.areEqual(this.bootstrapIpv4, dohProviderEndpoint.bootstrapIpv4);
    }

    public DohProviderEndpoint(String url, List<String> list) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(list, "bootstrapIpv4");
        this.url = url;
        this.bootstrapIpv4 = list;
    }

    public final String getUrl() {
        return this.url;
    }

    public final List<String> getBootstrapIpv4() {
        return this.bootstrapIpv4;
    }

    private static /* synthetic */ DohProviderEndpoint copy$default$59588cff(DohProviderEndpoint dohProviderEndpoint, String str, List list, int i) {
        if ((i & 1) != 0) {
            str = dohProviderEndpoint.url;
        }
        if ((i & 2) != 0) {
            list = dohProviderEndpoint.bootstrapIpv4;
        }
        String str2 = str;
        List list2 = list;
        Intrinsics.checkNotNullParameter(str2, "url");
        Intrinsics.checkNotNullParameter(list2, "bootstrapIpv4");
        return new DohProviderEndpoint(str2, list2);
    }
}
