package com.darkdeveloper.kawaiianimes.data.local;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DriverFactory.desktop.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/local/CatalogProtection.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bÊ\u0001\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u0015"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/local/CatalogProtection;", "", "keyId", "", "key", "", "<init>", "(Ljava/lang/String;[B)V", "getKeyId", "()Ljava/lang/String;", "getKey", "()[B", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class CatalogProtection {
    private final String keyId;
    private final byte[] key;

    @JvmField
    private static int $stable;

    private String component1() {
        return this.keyId;
    }

    private byte[] component2() {
        return this.key;
    }

    private static CatalogProtection copy(String keyId, byte[] key) {
        Intrinsics.checkNotNullParameter(keyId, "keyId");
        Intrinsics.checkNotNullParameter(key, "key");
        return new CatalogProtection(keyId, key);
    }

    public final String toString() {
        return "CatalogProtection(keyId=" + this.keyId + ", key=" + Arrays.toString(this.key) + ")";
    }

    public final int hashCode() {
        return (this.keyId.hashCode() * 31) + Arrays.hashCode(this.key);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CatalogProtection)) {
            return false;
        }
        CatalogProtection catalogProtection = (CatalogProtection) other;
        return Intrinsics.areEqual(this.keyId, catalogProtection.keyId) && Intrinsics.areEqual(this.key, catalogProtection.key);
    }

    public CatalogProtection(String keyId, byte[] key) {
        Intrinsics.checkNotNullParameter(keyId, "keyId");
        Intrinsics.checkNotNullParameter(key, "key");
        this.keyId = keyId;
        this.key = key;
    }

    public final String getKeyId() {
        return this.keyId;
    }

    public final byte[] getKey() {
        return this.key;
    }

    private static /* synthetic */ CatalogProtection copy$default$330b33cd(CatalogProtection catalogProtection, String str, byte[] bArr, int i) {
        if ((i & 1) != 0) {
            str = catalogProtection.keyId;
        }
        if ((i & 2) != 0) {
            bArr = catalogProtection.key;
        }
        String str2 = str;
        byte[] bArr2 = bArr;
        Intrinsics.checkNotNullParameter(str2, "keyId");
        Intrinsics.checkNotNullParameter(bArr2, "key");
        return new CatalogProtection(str2, bArr2);
    }
}
