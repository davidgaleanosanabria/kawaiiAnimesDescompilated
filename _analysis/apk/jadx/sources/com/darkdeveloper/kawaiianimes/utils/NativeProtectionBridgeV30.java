package com.darkdeveloper.kawaiianimes.utils;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0086 J\u0011\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005H\u0086 J\u0011\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0086 J!\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\rH\u0086 J\u001b\u0010\u0012\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0086 J!\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0005H\u0086 J\u001b\u0010\u0017\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0010H\u0086 J\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001a\u001a\u00020\u0010H\u0086 Ê\u0001\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u001b"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/utils/NativeProtectionBridgeV30;", "", "<init>", "()V", "resolveTokenV30", "", "mixedId", "approveSourceV30", "embedUrl", "confirmRuntimeV30", "", "challenge", "installCatalogKeyV30", "", "keyId", "key", "", "makeCurrent", "preparePlaybackV30", "embed", "verifyCatalogMacV30", "body", "mac", "catalogSyncProofV30", "platform", "pointRewardProofV30", "sessionToken", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class NativeProtectionBridgeV30 {
    public static final int $stable = 0;
    public static final NativeProtectionBridgeV30 INSTANCE = new NativeProtectionBridgeV30();

    private NativeProtectionBridgeV30() {
    }

    public final native String approveSourceV30(String embedUrl);

    public final native String catalogSyncProofV30(String platform, byte[] body);

    public final native long confirmRuntimeV30(long challenge);

    public final native boolean installCatalogKeyV30(String keyId, byte[] key, boolean makeCurrent);

    public final native String pointRewardProofV30(byte[] sessionToken);

    public final native String preparePlaybackV30(String embed, String mixedId);

    public final native String resolveTokenV30(String mixedId);

    public final native boolean verifyCatalogMacV30(byte[] body, String keyId, String mac);
}
