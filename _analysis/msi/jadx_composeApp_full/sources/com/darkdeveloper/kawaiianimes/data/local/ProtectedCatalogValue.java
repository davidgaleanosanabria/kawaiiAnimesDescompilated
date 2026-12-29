package com.darkdeveloper.kawaiianimes.data.local;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DriverFactory.desktop.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/local/ProtectedCatalogValue.class */
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/local/ProtectedCatalogValue;", "", "id", "", "value", "", "<init>", "(JLjava/lang/String;)V", "getId", "()J", "getValue", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp"})
final /* data */ class ProtectedCatalogValue {
    private final long id;
    private final String value;

    private long component1() {
        return this.id;
    }

    private String component2() {
        return this.value;
    }

    private static ProtectedCatalogValue copy(long id, String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return new ProtectedCatalogValue(id, value);
    }

    public final String toString() {
        long j = this.id;
        String str = this.value;
        return "ProtectedCatalogValue(id=" + j + ", value=" + j + ")";
    }

    public final int hashCode() {
        return (Long.hashCode(this.id) * 31) + this.value.hashCode();
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProtectedCatalogValue)) {
            return false;
        }
        ProtectedCatalogValue protectedCatalogValue = (ProtectedCatalogValue) other;
        return this.id == protectedCatalogValue.id && Intrinsics.areEqual(this.value, protectedCatalogValue.value);
    }

    public ProtectedCatalogValue(long id, String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.id = id;
        this.value = value;
    }

    public final long getId() {
        return this.id;
    }

    public final String getValue() {
        return this.value;
    }

    private static /* synthetic */ ProtectedCatalogValue copy$default$24f8ede6(ProtectedCatalogValue protectedCatalogValue, long j, String str, int i) {
        if ((i & 1) != 0) {
            j = protectedCatalogValue.id;
        }
        if ((i & 2) != 0) {
            str = protectedCatalogValue.value;
        }
        String str2 = str;
        Intrinsics.checkNotNullParameter(str2, "value");
        return new ProtectedCatalogValue(j, str2);
    }
}
