package com.unity3d.ads;

import defpackage.fu2;
import defpackage.km3;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001!B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR#\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u00188F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0016R\u0011\u0010\u001f\u001a\u00020\u001e8F¢\u0006\u0006\u001a\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Lcom/unity3d/ads/TokenConfiguration;", "", "Lcom/unity3d/ads/AdFormat;", "adFormat", "", "", "extras", "<init>", "(Lcom/unity3d/ads/AdFormat;Ljava/util/Map;)V", "a", "Lcom/unity3d/ads/AdFormat;", "getAdFormat", "()Lcom/unity3d/ads/AdFormat;", "b", "Ljava/util/Map;", "getExtras", "()Ljava/util/Map;", "Lcom/unity3d/ads/MediationInfo;", "getMediationInfo", "()Lcom/unity3d/ads/MediationInfo;", "mediationInfo", "getPlacementId", "()Ljava/lang/String;", "placementId", "Lcom/unity3d/ads/BannerSize;", "getBannerSize", "()Lcom/unity3d/ads/BannerSize;", "bannerSize", "getMediationAdUnitId", "mediationAdUnitId", "", "isNewApi", "()Z", "Builder", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TokenConfiguration {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final AdFormat adFormat;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Map extras;
    public final MediationInfo c;
    public final String d;
    public final BannerSize e;
    public final String f;
    public final boolean g;

    /* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00002\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00002\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00002\b\u0010\u0012\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0013\u0010\rJ!\u0010\u0016\u001a\u00020\u00002\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/unity3d/ads/TokenConfiguration$Builder;", "", "Lcom/unity3d/ads/AdFormat;", "adFormat", "<init>", "(Lcom/unity3d/ads/AdFormat;)V", "Lcom/unity3d/ads/MediationInfo;", "mediationInfo", "withMediationInfo", "(Lcom/unity3d/ads/MediationInfo;)Lcom/unity3d/ads/TokenConfiguration$Builder;", "", "placementId", "withPlacementId", "(Ljava/lang/String;)Lcom/unity3d/ads/TokenConfiguration$Builder;", "Lcom/unity3d/ads/BannerSize;", "bannerSize", "withBannerSize", "(Lcom/unity3d/ads/BannerSize;)Lcom/unity3d/ads/TokenConfiguration$Builder;", "mediationAdUnitId", "withMediationAdUnitId", "", "extras", "withExtras", "(Ljava/util/Map;)Lcom/unity3d/ads/TokenConfiguration$Builder;", "Lcom/unity3d/ads/TokenConfiguration;", "build", "()Lcom/unity3d/ads/TokenConfiguration;", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Builder {
        public final AdFormat a;
        public MediationInfo b;
        public String c;
        public BannerSize d;
        public String e;
        public Map f;

        public Builder(AdFormat adFormat) {
            adFormat.getClass();
            this.a = adFormat;
            this.f = km3.D;
        }

        public final TokenConfiguration build() {
            return new TokenConfiguration(this.a, this.b, this.c, this.d, this.e, this.f, true, null);
        }

        public final Builder withBannerSize(BannerSize bannerSize) {
            this.d = bannerSize;
            return this;
        }

        public final Builder withExtras(Map<String, String> extras) {
            extras.getClass();
            this.f = extras;
            return this;
        }

        public final Builder withMediationAdUnitId(String mediationAdUnitId) {
            this.e = mediationAdUnitId;
            return this;
        }

        public final Builder withMediationInfo(MediationInfo mediationInfo) {
            this.b = mediationInfo;
            return this;
        }

        public final Builder withPlacementId(String placementId) {
            this.c = placementId;
            return this;
        }
    }

    public TokenConfiguration(AdFormat adFormat, Map<String, String> map) {
        adFormat.getClass();
        map.getClass();
        this.adFormat = adFormat;
        this.extras = map;
    }

    public final AdFormat getAdFormat() {
        return this.adFormat;
    }

    /* JADX INFO: renamed from: getBannerSize, reason: from getter */
    public final BannerSize getE() {
        return this.e;
    }

    public final Map<String, String> getExtras() {
        return this.extras;
    }

    /* JADX INFO: renamed from: getMediationAdUnitId, reason: from getter */
    public final String getF() {
        return this.f;
    }

    /* JADX INFO: renamed from: getMediationInfo, reason: from getter */
    public final MediationInfo getC() {
        return this.c;
    }

    /* JADX INFO: renamed from: getPlacementId, reason: from getter */
    public final String getD() {
        return this.d;
    }

    /* JADX INFO: renamed from: isNewApi, reason: from getter */
    public final boolean getG() {
        return this.g;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public TokenConfiguration(AdFormat adFormat) {
        this(adFormat, null, 2, 0 == true ? 1 : 0);
        adFormat.getClass();
    }

    public /* synthetic */ TokenConfiguration(AdFormat adFormat, Map map, int i, fu2 fu2Var) {
        this(adFormat, (i & 2) != 0 ? km3.D : map);
    }

    public TokenConfiguration(AdFormat adFormat, MediationInfo mediationInfo, String str, BannerSize bannerSize, String str2, Map map, boolean z, fu2 fu2Var) {
        this(adFormat, map);
        this.c = mediationInfo;
        this.d = str;
        this.e = bannerSize;
        this.f = str2;
        this.g = z;
    }
}
