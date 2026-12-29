package com.unity3d.services.banners;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class BannerErrorCode {
    public static final /* synthetic */ BannerErrorCode[] D;
    public static final BannerErrorCode NATIVE_ERROR;
    public static final BannerErrorCode NO_FILL;
    public static final BannerErrorCode UNKNOWN;
    public static final BannerErrorCode WEBVIEW_ERROR;

    static {
        BannerErrorCode bannerErrorCode = new BannerErrorCode("UNKNOWN", 0);
        UNKNOWN = bannerErrorCode;
        BannerErrorCode bannerErrorCode2 = new BannerErrorCode("NATIVE_ERROR", 1);
        NATIVE_ERROR = bannerErrorCode2;
        BannerErrorCode bannerErrorCode3 = new BannerErrorCode("WEBVIEW_ERROR", 2);
        WEBVIEW_ERROR = bannerErrorCode3;
        BannerErrorCode bannerErrorCode4 = new BannerErrorCode("NO_FILL", 3);
        NO_FILL = bannerErrorCode4;
        D = new BannerErrorCode[]{bannerErrorCode, bannerErrorCode2, bannerErrorCode3, bannerErrorCode4};
    }

    public static BannerErrorCode valueOf(String str) {
        return (BannerErrorCode) Enum.valueOf(BannerErrorCode.class, str);
    }

    public static BannerErrorCode[] values() {
        return (BannerErrorCode[]) D.clone();
    }
}
