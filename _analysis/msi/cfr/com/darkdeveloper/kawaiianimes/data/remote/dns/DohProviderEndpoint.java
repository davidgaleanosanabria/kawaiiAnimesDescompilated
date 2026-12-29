/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.data.remote.dns;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H\u00c6\u0003J#\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H\u00c6\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013H\u00d6\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00ca\u0001\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006\u0015"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/remote/dns/DohProviderEndpoint;", "", "url", "", "bootstrapIpv4", "", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getUrl", "()Ljava/lang/String;", "getBootstrapIpv4", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
public final class DohProviderEndpoint {
    private final String url;
    private final List<String> bootstrapIpv4;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    public DohProviderEndpoint(String url, List<String> bootstrapIpv4) {
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)url, (String)"url");
        Intrinsics.checkNotNullParameter(bootstrapIpv4, (String)"bootstrapIpv4");
        this.url = var1_1;
        this.bootstrapIpv4 = var2_2;
    }

    public final String getUrl() {
        return this.url;
    }

    public final List<String> getBootstrapIpv4() {
        return this.bootstrapIpv4;
    }

    private String component1() {
        return this.url;
    }

    private List<String> component2() {
        return this.bootstrapIpv4;
    }

    /*
     * WARNING - void declaration
     */
    private static DohProviderEndpoint copy(String url, List<String> bootstrapIpv4) {
        void var1_1;
        String string2;
        Intrinsics.checkNotNullParameter((Object)url, (String)"url");
        Intrinsics.checkNotNullParameter(bootstrapIpv4, (String)"bootstrapIpv4");
        return new DohProviderEndpoint(string2, (List<String>)var1_1);
    }

    private static /* synthetic */ DohProviderEndpoint copy$default$59588cff(DohProviderEndpoint object, String object2, List list, int n) {
        if ((n & 1) != 0) {
            object2 = ((DohProviderEndpoint)object).url;
        }
        if ((n & 2) != 0) {
            list = ((DohProviderEndpoint)object).bootstrapIpv4;
        }
        String string2 = object2;
        object2 = list;
        object = string2;
        Intrinsics.checkNotNullParameter((Object)string2, (String)"url");
        Intrinsics.checkNotNullParameter((Object)object2, (String)"bootstrapIpv4");
        return new DohProviderEndpoint((String)object, (List<String>)object2);
    }

    public final String toString() {
        return "DohProviderEndpoint(url=" + this.url + ", bootstrapIpv4=" + this.bootstrapIpv4 + ")";
    }

    public final int hashCode() {
        int n = this.url.hashCode();
        n = n * 31 + ((Object)this.bootstrapIpv4).hashCode();
        return n;
    }

    public final boolean equals(Object other) {
        DohProviderEndpoint dohProviderEndpoint;
        if (this == other) {
            return true;
        }
        if (!(other instanceof DohProviderEndpoint)) {
            return false;
        }
        dohProviderEndpoint = dohProviderEndpoint;
        if (!Intrinsics.areEqual((Object)this.url, (Object)dohProviderEndpoint.url)) {
            return false;
        }
        return Intrinsics.areEqual(this.bootstrapIpv4, dohProviderEndpoint.bootstrapIpv4);
    }
}

