package com.unity3d.ads;

import defpackage.fu2;
import defpackage.km3;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u000eR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R#\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\u000f"}, d2 = {"Lcom/unity3d/ads/ShowConfiguration;", "", "", "a", "Ljava/lang/String;", "getCustomRewardString", "()Ljava/lang/String;", "customRewardString", "", "b", "Ljava/util/Map;", "getExtras", "()Ljava/util/Map;", "extras", "Builder", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ShowConfiguration {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String customRewardString;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Map extras;

    /* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\n\u001a\u00020\u00002\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\b¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/unity3d/ads/ShowConfiguration$Builder;", "", "<init>", "()V", "", "customRewardString", "withCustomRewardString", "(Ljava/lang/String;)Lcom/unity3d/ads/ShowConfiguration$Builder;", "", "extras", "withExtras", "(Ljava/util/Map;)Lcom/unity3d/ads/ShowConfiguration$Builder;", "Lcom/unity3d/ads/ShowConfiguration;", "build", "()Lcom/unity3d/ads/ShowConfiguration;", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Builder {
        public String a;
        public Map b = km3.D;

        public final ShowConfiguration build() {
            return new ShowConfiguration(this.a, this.b, null);
        }

        public final Builder withCustomRewardString(String customRewardString) {
            customRewardString.getClass();
            this.a = customRewardString;
            return this;
        }

        public final Builder withExtras(Map<String, String> extras) {
            extras.getClass();
            this.b = extras;
            return this;
        }
    }

    public ShowConfiguration(String str, Map map, fu2 fu2Var) {
        this.customRewardString = str;
        this.extras = map;
    }

    public final String getCustomRewardString() {
        return this.customRewardString;
    }

    public final Map<String, String> getExtras() {
        return this.extras;
    }
}
