package com.unity3d.ads;

import defpackage.uo3;
import defpackage.wo3;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/unity3d/ads/AdFormat;", "", "UNSPECIFIED", "INTERSTITIAL", "REWARDED", "BANNER", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AdFormat {
    public static final AdFormat BANNER;
    public static final /* synthetic */ AdFormat[] D;
    public static final /* synthetic */ wo3 E;
    public static final AdFormat INTERSTITIAL;
    public static final AdFormat REWARDED;
    public static final AdFormat UNSPECIFIED;

    static {
        AdFormat adFormat = new AdFormat("UNSPECIFIED", 0);
        UNSPECIFIED = adFormat;
        AdFormat adFormat2 = new AdFormat("INTERSTITIAL", 1);
        INTERSTITIAL = adFormat2;
        AdFormat adFormat3 = new AdFormat("REWARDED", 2);
        REWARDED = adFormat3;
        AdFormat adFormat4 = new AdFormat("BANNER", 3);
        BANNER = adFormat4;
        AdFormat[] adFormatArr = {adFormat, adFormat2, adFormat3, adFormat4};
        D = adFormatArr;
        E = new wo3(adFormatArr);
    }

    public static uo3 getEntries() {
        return E;
    }

    public static AdFormat valueOf(String str) {
        return (AdFormat) Enum.valueOf(AdFormat.class, str);
    }

    public static AdFormat[] values() {
        return (AdFormat[]) D.clone();
    }
}
