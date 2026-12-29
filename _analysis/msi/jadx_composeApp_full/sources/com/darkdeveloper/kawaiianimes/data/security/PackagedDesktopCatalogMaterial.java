package com.darkdeveloper.kawaiianimes.data.security;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: PackagedDesktopCatalogMaterial.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/security/PackagedDesktopCatalogMaterial.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0006\u0010\u0006\u001a\u00020\u0007Ê\u0001\f\b\t\u0012\b\b\n\u0012\u0004\b\u0003\u0010\u0002¨\u0006\b"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/security/PackagedDesktopCatalogMaterial;", "", "<init>", "()V", "keyId", "", "secret", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nPackagedDesktopCatalogMaterial.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PackagedDesktopCatalogMaterial.kt\ncom/darkdeveloper/kawaiianimes/data/security/PackagedDesktopCatalogMaterial\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,13:1\n1#2:14\n*E\n"})
public final class PackagedDesktopCatalogMaterial {
    public static final PackagedDesktopCatalogMaterial INSTANCE = new PackagedDesktopCatalogMaterial();

    @JvmField
    private static int $stable;

    private PackagedDesktopCatalogMaterial() {
    }

    public static String keyId() {
        return "c2_bd0ac0000a0fdb33f6d738a1";
    }

    public static byte[] secret() {
        byte[] a = {-73, -45, -120, 115, -8, 62, -100, 120, -60, 109, -92, -11, -41, 103, -81, 53, -50, 49, 85, 126, 92, -46, 38, -45, -120, 40, -90, 79, -91, 118, 6, -102};
        byte[] b = {-37, 80, 41, -81, -121, -53, 72, -94, 90, -108, -31, -68, 51, -99, -71, -92, -120, 109, 13, -38, 70, -13, -83, 96, 97, 107, 3, -6, -65, 62, -64, 77};
        byte[] c = {-6, 98, 84, -107, 86, -21, 25, -40, 57, -17, -104, -75, -45, -8, 112, 83, 29, -126, 88, -88, -100, -89, -91, -113, 46, -74, 45, 103, -46, -30, 39, -28};
        byte[] bArr = new byte[32];
        for (int i = 0; i < 32; i++) {
            int i2 = i;
            bArr[i2] = (byte) ((a[i2] ^ b[i2]) ^ c[i2]);
        }
        ArraysKt.fill$default(a, (byte) 0, 0, 0, 6, (Object) null);
        ArraysKt.fill$default(b, (byte) 0, 0, 0, 6, (Object) null);
        ArraysKt.fill$default(c, (byte) 0, 0, 0, 6, (Object) null);
        return bArr;
    }
}
