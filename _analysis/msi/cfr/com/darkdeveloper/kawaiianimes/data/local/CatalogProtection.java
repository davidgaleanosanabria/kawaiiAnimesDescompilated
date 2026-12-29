/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.data.local;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\r\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013H\u00d6\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00ca\u0001\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006\u0015"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/local/CatalogProtection;", "", "keyId", "", "key", "", "<init>", "(Ljava/lang/String;[B)V", "getKeyId", "()Ljava/lang/String;", "getKey", "()[B", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
public final class CatalogProtection {
    private final String keyId;
    private final byte[] key;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    public CatalogProtection(String keyId, byte[] key) {
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)keyId, (String)"keyId");
        Intrinsics.checkNotNullParameter((Object)key, (String)"key");
        this.keyId = var1_1;
        this.key = var2_2;
    }

    public final String getKeyId() {
        return this.keyId;
    }

    public final byte[] getKey() {
        return this.key;
    }

    private String component1() {
        return this.keyId;
    }

    private byte[] component2() {
        return this.key;
    }

    /*
     * WARNING - void declaration
     */
    private static CatalogProtection copy(String keyId, byte[] key) {
        void var1_1;
        String string2;
        Intrinsics.checkNotNullParameter((Object)keyId, (String)"keyId");
        Intrinsics.checkNotNullParameter((Object)key, (String)"key");
        return new CatalogProtection(string2, (byte[])var1_1);
    }

    private static /* synthetic */ CatalogProtection copy$default$330b33cd(CatalogProtection object, String object2, byte[] byArray, int n) {
        if ((n & 1) != 0) {
            object2 = ((CatalogProtection)object).keyId;
        }
        if ((n & 2) != 0) {
            byArray = ((CatalogProtection)object).key;
        }
        String string2 = object2;
        object2 = byArray;
        object = string2;
        Intrinsics.checkNotNullParameter((Object)string2, (String)"keyId");
        Intrinsics.checkNotNullParameter((Object)object2, (String)"key");
        return new CatalogProtection((String)object, (byte[])object2);
    }

    public final String toString() {
        return "CatalogProtection(keyId=" + this.keyId + ", key=" + Arrays.toString(this.key) + ")";
    }

    public final int hashCode() {
        int n = this.keyId.hashCode();
        n = n * 31 + Arrays.hashCode(this.key);
        return n;
    }

    public final boolean equals(Object other) {
        CatalogProtection catalogProtection;
        if (this == other) {
            return true;
        }
        if (!(other instanceof CatalogProtection)) {
            return false;
        }
        catalogProtection = catalogProtection;
        if (!Intrinsics.areEqual((Object)this.keyId, (Object)catalogProtection.keyId)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.key, (Object)catalogProtection.key);
    }
}

