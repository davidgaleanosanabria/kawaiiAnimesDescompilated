package com.unity3d.ads;

import defpackage.fu2;
import defpackage.km3;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010$\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001aR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0004\u001a\u0004\b\u0012\u0010\u0006R#\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, d2 = {"Lcom/unity3d/ads/LoadConfiguration;", "", "", "a", "Ljava/lang/String;", "getPlacementId", "()Ljava/lang/String;", "placementId", "b", "getAdMarkup", "adMarkup", "Lcom/unity3d/ads/MediationInfo;", "c", "Lcom/unity3d/ads/MediationInfo;", "getMediationInfo", "()Lcom/unity3d/ads/MediationInfo;", "mediationInfo", "d", "getMediationAdUnitId", "mediationAdUnitId", "", "e", "Ljava/util/Map;", "getExtras", "()Ljava/util/Map;", "extras", "Builder", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LoadConfiguration {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String placementId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final String adMarkup;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final MediationInfo mediationInfo;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final String mediationAdUnitId;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Map extras;

    /* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000b\u001a\u00020\u00002\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0002¢\u0006\u0004\b\u0012\u0010\bJ\r\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/unity3d/ads/LoadConfiguration$Builder;", "", "", "placementId", "<init>", "(Ljava/lang/String;)V", "adMarkup", "withAdMarkup", "(Ljava/lang/String;)Lcom/unity3d/ads/LoadConfiguration$Builder;", "", "extras", "withExtras", "(Ljava/util/Map;)Lcom/unity3d/ads/LoadConfiguration$Builder;", "Lcom/unity3d/ads/MediationInfo;", "mediationInfo", "withMediationInfo", "(Lcom/unity3d/ads/MediationInfo;)Lcom/unity3d/ads/LoadConfiguration$Builder;", "mediationAdUnitId", "withMediationAdUnitId", "Lcom/unity3d/ads/LoadConfiguration;", "build", "()Lcom/unity3d/ads/LoadConfiguration;", "a", "Ljava/lang/String;", "getPlacementId", "()Ljava/lang/String;", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final String placementId;
        public String b;
        public MediationInfo c;
        public String d;
        public Map e;

        public Builder(String str) {
            str.getClass();
            this.placementId = str;
            this.e = km3.D;
        }

        public final LoadConfiguration build() {
            return new LoadConfiguration(this.placementId, this.b, this.c, this.d, this.e, null);
        }

        public final String getPlacementId() {
            return this.placementId;
        }

        public final Builder withAdMarkup(String adMarkup) {
            adMarkup.getClass();
            this.b = adMarkup;
            return this;
        }

        public final Builder withExtras(Map<String, String> extras) {
            extras.getClass();
            this.e = extras;
            return this;
        }

        public final Builder withMediationAdUnitId(String mediationAdUnitId) {
            mediationAdUnitId.getClass();
            this.d = mediationAdUnitId;
            return this;
        }

        public final Builder withMediationInfo(MediationInfo mediationInfo) {
            mediationInfo.getClass();
            this.c = mediationInfo;
            return this;
        }
    }

    public LoadConfiguration(String str, String str2, MediationInfo mediationInfo, String str3, Map map, fu2 fu2Var) {
        this.placementId = str;
        this.adMarkup = str2;
        this.mediationInfo = mediationInfo;
        this.mediationAdUnitId = str3;
        this.extras = map;
    }

    public final String getAdMarkup() {
        return this.adMarkup;
    }

    public final Map<String, String> getExtras() {
        return this.extras;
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
