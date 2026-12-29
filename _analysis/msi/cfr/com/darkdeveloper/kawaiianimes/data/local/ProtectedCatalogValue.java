/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.data.local;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\r\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013H\u00d6\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0005H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u0015"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/local/ProtectedCatalogValue;", "", "id", "", "value", "", "<init>", "(JLjava/lang/String;)V", "getId", "()J", "getValue", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp"})
final class ProtectedCatalogValue {
    private final long id;
    private final String value;

    /*
     * WARNING - void declaration
     */
    public ProtectedCatalogValue(long id, String value) {
        void var3_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)value, (String)"value");
        this.id = var1_1;
        this.value = var3_2;
    }

    public final long getId() {
        return this.id;
    }

    public final String getValue() {
        return this.value;
    }

    private long component1() {
        return this.id;
    }

    private String component2() {
        return this.value;
    }

    /*
     * WARNING - void declaration
     */
    private static ProtectedCatalogValue copy(long id, String value) {
        void var2_1;
        long l;
        Intrinsics.checkNotNullParameter((Object)value, (String)"value");
        return new ProtectedCatalogValue(l, (String)var2_1);
    }

    private static /* synthetic */ ProtectedCatalogValue copy$default$24f8ede6(ProtectedCatalogValue object, long l, String string2, int n) {
        if ((n & 1) != 0) {
            l = ((ProtectedCatalogValue)object).id;
        }
        if ((n & 2) != 0) {
            string2 = ((ProtectedCatalogValue)object).value;
        }
        object = string2;
        long l2 = l;
        Intrinsics.checkNotNullParameter((Object)object, (String)"value");
        return new ProtectedCatalogValue(l2, (String)object);
    }

    public final String toString() {
        return "ProtectedCatalogValue(id=" + this.id + ", value=" + this.value + ")";
    }

    public final int hashCode() {
        int n = Long.hashCode(this.id);
        n = n * 31 + this.value.hashCode();
        return n;
    }

    public final boolean equals(Object other) {
        ProtectedCatalogValue protectedCatalogValue;
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProtectedCatalogValue)) {
            return false;
        }
        protectedCatalogValue = protectedCatalogValue;
        if (this.id != protectedCatalogValue.id) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.value, (Object)protectedCatalogValue.value);
    }
}

