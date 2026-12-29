package com.unity3d.ads;

import defpackage.fu2;
import defpackage.km3;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0001&R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\r\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0013\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R#\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0004\u001a\u0004\b\u001b\u0010\u0006R\u0019\u0010\"\u001a\u0004\u0018\u00010\u001d8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010%\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\u0004\u001a\u0004\b$\u0010\u0006¨\u0006'"}, d2 = {"Lcom/unity3d/ads/BannerConfiguration;", "", "", "a", "Ljava/lang/String;", "getPlacementId", "()Ljava/lang/String;", "placementId", "Lcom/unity3d/ads/BannerSize;", "b", "Lcom/unity3d/ads/BannerSize;", "getBannerSize", "()Lcom/unity3d/ads/BannerSize;", "bannerSize", "Lcom/unity3d/ads/BannerShowListener;", "c", "Lcom/unity3d/ads/BannerShowListener;", "getListener", "()Lcom/unity3d/ads/BannerShowListener;", "listener", "", "d", "Ljava/util/Map;", "getExtras", "()Ljava/util/Map;", "extras", "e", "getAdMarkup", "adMarkup", "Lcom/unity3d/ads/MediationInfo;", "f", "Lcom/unity3d/ads/MediationInfo;", "getMediationInfo", "()Lcom/unity3d/ads/MediationInfo;", "mediationInfo", "g", "getMediationAdUnitId", "mediationAdUnitId", "Builder", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BannerConfiguration {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String placementId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final BannerSize bannerSize;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final BannerShowListener listener;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Map extras;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final String adMarkup;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final MediationInfo mediationInfo;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final String mediationAdUnitId;

    /* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000b\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u00002\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0002¢\u0006\u0004\b\u0016\u0010\fJ\r\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/unity3d/ads/BannerConfiguration$Builder;", "", "", "placementId", "Lcom/unity3d/ads/BannerSize;", "bannerSize", "Lcom/unity3d/ads/BannerShowListener;", "listener", "<init>", "(Ljava/lang/String;Lcom/unity3d/ads/BannerSize;Lcom/unity3d/ads/BannerShowListener;)V", "adMarkup", "withAdMarkup", "(Ljava/lang/String;)Lcom/unity3d/ads/BannerConfiguration$Builder;", "", "extras", "withExtras", "(Ljava/util/Map;)Lcom/unity3d/ads/BannerConfiguration$Builder;", "Lcom/unity3d/ads/MediationInfo;", "mediationInfo", "withMediationInfo", "(Lcom/unity3d/ads/MediationInfo;)Lcom/unity3d/ads/BannerConfiguration$Builder;", "mediationAdUnitId", "withMediationAdUnitId", "Lcom/unity3d/ads/BannerConfiguration;", "build", "()Lcom/unity3d/ads/BannerConfiguration;", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Builder {
        public final String a;
        public final BannerSize b;
        public final BannerShowListener c;
        public String d;
        public Map e;
        public MediationInfo f;
        public String g;

        public Builder(String str, BannerSize bannerSize, BannerShowListener bannerShowListener) {
            str.getClass();
            bannerSize.getClass();
            bannerShowListener.getClass();
            this.a = str;
            this.b = bannerSize;
            this.c = bannerShowListener;
            this.e = km3.D;
        }

        public final BannerConfiguration build() {
            return new BannerConfiguration(this.a, this.b, this.c, this.e, this.d, this.f, this.g, null);
        }

        public final Builder withAdMarkup(String adMarkup) {
            adMarkup.getClass();
            this.d = adMarkup;
            return this;
        }

        public final Builder withExtras(Map<String, String> extras) {
            extras.getClass();
            this.e = extras;
            return this;
        }

        public final Builder withMediationAdUnitId(String mediationAdUnitId) {
            mediationAdUnitId.getClass();
            this.g = mediationAdUnitId;
            return this;
        }

        public final Builder withMediationInfo(MediationInfo mediationInfo) {
            mediationInfo.getClass();
            this.f = mediationInfo;
            return this;
        }
    }

    public BannerConfiguration(String str, BannerSize bannerSize, BannerShowListener bannerShowListener, Map map, String str2, MediationInfo mediationInfo, String str3, fu2 fu2Var) {
        this.placementId = str;
        this.bannerSize = bannerSize;
        this.listener = bannerShowListener;
        this.extras = map;
        this.adMarkup = str2;
        this.mediationInfo = mediationInfo;
        this.mediationAdUnitId = str3;
    }

    public final String getAdMarkup() {
        return this.adMarkup;
    }

    public final BannerSize getBannerSize() {
        return this.bannerSize;
    }

    public final Map<String, String> getExtras() {
        return this.extras;
    }

    public final BannerShowListener getListener() {
        return this.listener;
    }

    public final String getMediationAdUnitId() {
        return this.mediationAdUnitId;
    }

    public final MediationInfo getMediationInfo() {
        return this.mediationInfo;
    }

    public final String getPlacementId() {
        return this.placementId;
    }
}
