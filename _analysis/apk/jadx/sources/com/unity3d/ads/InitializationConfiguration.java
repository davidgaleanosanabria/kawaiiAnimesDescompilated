package com.unity3d.ads;

import android.app.Application;
import android.content.Context;
import defpackage.fu2;
import defpackage.km3;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\u0018\u00002\u00020\u0001:\u0001'BQ\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0005\u0010\u0016R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR#\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&¨\u0006("}, d2 = {"Lcom/unity3d/ads/InitializationConfiguration;", "", "", "gameId", "", "isTestModeEnabled", "Lcom/unity3d/ads/LogLevel;", "logLevel", "", "extras", "Lcom/unity3d/ads/MediationInfo;", "mediationInfo", "Landroid/content/Context;", "context", "<init>", "(Ljava/lang/String;ZLcom/unity3d/ads/LogLevel;Ljava/util/Map;Lcom/unity3d/ads/MediationInfo;Landroid/content/Context;)V", "a", "Ljava/lang/String;", "getGameId", "()Ljava/lang/String;", "b", "Z", "()Z", "c", "Lcom/unity3d/ads/LogLevel;", "getLogLevel", "()Lcom/unity3d/ads/LogLevel;", "d", "Ljava/util/Map;", "getExtras", "()Ljava/util/Map;", "e", "Lcom/unity3d/ads/MediationInfo;", "getMediationInfo", "()Lcom/unity3d/ads/MediationInfo;", "f", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Builder", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class InitializationConfiguration {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String gameId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final boolean isTestModeEnabled;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final LogLevel logLevel;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Map extras;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final MediationInfo mediationInfo;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00002\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0014\u001a\u00020\u00002\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/unity3d/ads/InitializationConfiguration$Builder;", "", "", "gameId", "<init>", "(Ljava/lang/String;)V", "Landroid/content/Context;", "context", "withContext", "(Landroid/content/Context;)Lcom/unity3d/ads/InitializationConfiguration$Builder;", "Lcom/unity3d/ads/LogLevel;", "logLevel", "withLogLevel", "(Lcom/unity3d/ads/LogLevel;)Lcom/unity3d/ads/InitializationConfiguration$Builder;", "Lcom/unity3d/ads/MediationInfo;", "mediationInfo", "withMediationInfo", "(Lcom/unity3d/ads/MediationInfo;)Lcom/unity3d/ads/InitializationConfiguration$Builder;", "", "extras", "withExtras", "(Ljava/util/Map;)Lcom/unity3d/ads/InitializationConfiguration$Builder;", "", "isTestModeEnabled", "withTestMode", "(Z)Lcom/unity3d/ads/InitializationConfiguration$Builder;", "Lcom/unity3d/ads/InitializationConfiguration;", "build", "()Lcom/unity3d/ads/InitializationConfiguration;", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Builder {
        public final String a;
        public LogLevel b;
        public MediationInfo c;
        public Map d;
        public boolean e;
        public Context f;

        public Builder(String str) {
            str.getClass();
            this.a = str;
            this.b = LogLevel.INFO;
            this.d = km3.D;
        }

        public final InitializationConfiguration build() {
            return new InitializationConfiguration(this.a, this.e, this.b, this.d, this.c, this.f);
        }

        public final Builder withContext(Context context) {
            context.getClass();
            Context applicationContext = context.getApplicationContext();
            if (applicationContext == null) {
                applicationContext = context instanceof Application ? (Application) context : null;
            }
            this.f = applicationContext;
            return this;
        }

        public final Builder withExtras(Map<String, String> extras) {
            extras.getClass();
            this.d = extras;
            return this;
        }

        public final Builder withLogLevel(LogLevel logLevel) {
            logLevel.getClass();
            this.b = logLevel;
            return this;
        }

        public final Builder withMediationInfo(MediationInfo mediationInfo) {
            this.c = mediationInfo;
            return this;
        }

        public final Builder withTestMode(boolean isTestModeEnabled) {
            this.e = isTestModeEnabled;
            return this;
        }
    }

    public /* synthetic */ InitializationConfiguration(String str, boolean z, LogLevel logLevel, Map map, MediationInfo mediationInfo, Context context, int i, fu2 fu2Var) {
        this(str, z, (i & 4) != 0 ? LogLevel.INFO : logLevel, (i & 8) != 0 ? km3.D : map, (i & 16) != 0 ? null : mediationInfo, (i & 32) != 0 ? null : context);
    }

    public final Context getContext() {
        return this.context;
    }

    public final Map<String, String> getExtras() {
        return this.extras;
    }

    public final String getGameId() {
        return this.gameId;
    }

    public final LogLevel getLogLevel() {
        return this.logLevel;
    }

    public final MediationInfo getMediationInfo() {
        return this.mediationInfo;
    }

    /* JADX INFO: renamed from: isTestModeEnabled, reason: from getter */
    public final boolean getIsTestModeEnabled() {
        return this.isTestModeEnabled;
    }

    public InitializationConfiguration(String str, boolean z, LogLevel logLevel, Map<String, String> map, MediationInfo mediationInfo, Context context) {
        str.getClass();
        logLevel.getClass();
        map.getClass();
        this.gameId = str;
        this.isTestModeEnabled = z;
        this.logLevel = logLevel;
        this.extras = map;
        this.mediationInfo = mediationInfo;
        this.context = context;
    }
}
