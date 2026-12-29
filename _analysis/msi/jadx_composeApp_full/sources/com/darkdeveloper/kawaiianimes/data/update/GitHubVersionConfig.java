package com.darkdeveloper.kawaiianimes.data.update;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonElementSerializer;

/* JADX INFO: compiled from: UpdateChecker.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/update/GitHubVersionConfig.class */
@Serializable
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\b\u0083\b\u0018\u0000 N2\u00020\u0001:\u0002MNB\u0095\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0011\u0010\u0012B\u0093\u0001\b\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0003\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0011\u0010\u0016J\u0010\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001aJ\u0010\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001aJ\u000b\u00103\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u00105\u001a\u00020\tHÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u009c\u0001\u0010=\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010>J\u0014\u0010?\u001a\u00020@2\b\u0010A\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010B\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010C\u001a\u00020\u0006HÖ\u0081\u0004J)\u0010D\u001a\u00020E2\u0006\u0010F\u001a\u00020\u00002\u0006\u0010G\u001a\u00020H2\u0006\u0010I\u001a\u00020JH\u0001b\u0002\bL¢\u0006\u0002\bKR.\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004r\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(\u0002¢\u0006\u0010\n\u0002\u0010\u001b\u0012\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR.\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004r\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(\u0004¢\u0006\u0010\n\u0002\u0010\u001b\u0012\u0004\b\u001e\u0010\u0018\u001a\u0004\b\u001f\u0010\u001aR,\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004r\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(\u0005¢\u0006\u000e\n\u0000\u0012\u0004\b \u0010\u0018\u001a\u0004\b!\u0010\"R,\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004r\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(\u0007¢\u0006\u000e\n\u0000\u0012\u0004\b#\u0010\u0018\u001a\u0004\b$\u0010\"R*\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004r\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(\b¢\u0006\u000e\n\u0000\u0012\u0004\b%\u0010\u0018\u001a\u0004\b&\u0010'R,\u0010\n\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004r\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(\n¢\u0006\u000e\n\u0000\u0012\u0004\b(\u0010\u0018\u001a\u0004\b)\u0010\"R,\u0010\u000b\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004r\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(\u000b¢\u0006\u000e\n\u0000\u0012\u0004\b*\u0010\u0018\u001a\u0004\b+\u0010\"R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\"R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\"R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\"R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\"R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b0\u0010\"Ê\u0001\u0002\bP¨\u0006O"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/update/GitHubVersionConfig;", "", "versionCode", "", "minVersionCode", "versionName", "", "latestVersionName", "changelog", "Lkotlinx/serialization/json/JsonElement;", "downloadUrlDirect", "downloadUrlWeb", "downloadUrlWindows", "downloadUrlMac", "downloadUrlLinux", "downloadUrlIos", "downloadUrlBeta", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/json/JsonElement;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/json/JsonElement;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getVersionCode$annotations", "()V", "getVersionCode", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "Lkotlinx/serialization/SerialName;", "value", "getMinVersionCode$annotations", "getMinVersionCode", "getVersionName$annotations", "getVersionName", "()Ljava/lang/String;", "getLatestVersionName$annotations", "getLatestVersionName", "getChangelog$annotations", "getChangelog", "()Lkotlinx/serialization/json/JsonElement;", "getDownloadUrlDirect$annotations", "getDownloadUrlDirect", "getDownloadUrlWeb$annotations", "getDownloadUrlWeb", "getDownloadUrlWindows", "getDownloadUrlMac", "getDownloadUrlLinux", "getDownloadUrlIos", "getDownloadUrlBeta", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/json/JsonElement;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/darkdeveloper/kawaiianimes/data/update/GitHubVersionConfig;", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$KawaiiAnimesKMP_composeApp", "Lkotlin/jvm/JvmStatic;", "$serializer", "Companion", "KawaiiAnimesKMP:composeApp", "Lkotlinx/serialization/Serializable;"})
final /* data */ class GitHubVersionConfig {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    private final Integer versionCode;
    private final Integer minVersionCode;
    private final String versionName;
    private final String latestVersionName;
    private final JsonElement changelog;
    private final String downloadUrlDirect;
    private final String downloadUrlWeb;
    private final String downloadUrlWindows;
    private final String downloadUrlMac;
    private final String downloadUrlLinux;
    private final String downloadUrlIos;
    private final String downloadUrlBeta;

    private static /* synthetic */ void getVersionCode$annotations() {
    }

    private static /* synthetic */ void getMinVersionCode$annotations() {
    }

    private static /* synthetic */ void getVersionName$annotations() {
    }

    private static /* synthetic */ void getLatestVersionName$annotations() {
    }

    private static /* synthetic */ void getChangelog$annotations() {
    }

    private static /* synthetic */ void getDownloadUrlDirect$annotations() {
    }

    private static /* synthetic */ void getDownloadUrlWeb$annotations() {
    }

    private Integer component1() {
        return this.versionCode;
    }

    private Integer component2() {
        return this.minVersionCode;
    }

    private String component3() {
        return this.versionName;
    }

    private String component4() {
        return this.latestVersionName;
    }

    private JsonElement component5() {
        return this.changelog;
    }

    private String component6() {
        return this.downloadUrlDirect;
    }

    private String component7() {
        return this.downloadUrlWeb;
    }

    private String component8() {
        return this.downloadUrlWindows;
    }

    private String component9() {
        return this.downloadUrlMac;
    }

    private String component10() {
        return this.downloadUrlLinux;
    }

    private String component11() {
        return this.downloadUrlIos;
    }

    private String component12() {
        return this.downloadUrlBeta;
    }

    private static GitHubVersionConfig copy(Integer versionCode, Integer minVersionCode, String versionName, String latestVersionName, JsonElement changelog, String downloadUrlDirect, String downloadUrlWeb, String downloadUrlWindows, String downloadUrlMac, String downloadUrlLinux, String downloadUrlIos, String downloadUrlBeta) {
        Intrinsics.checkNotNullParameter(changelog, "changelog");
        return new GitHubVersionConfig(versionCode, minVersionCode, versionName, latestVersionName, changelog, downloadUrlDirect, downloadUrlWeb, downloadUrlWindows, downloadUrlMac, downloadUrlLinux, downloadUrlIos, downloadUrlBeta);
    }

    public final String toString() {
        return "GitHubVersionConfig(versionCode=" + this.versionCode + ", minVersionCode=" + this.minVersionCode + ", versionName=" + this.versionName + ", latestVersionName=" + this.latestVersionName + ", changelog=" + this.changelog + ", downloadUrlDirect=" + this.downloadUrlDirect + ", downloadUrlWeb=" + this.downloadUrlWeb + ", downloadUrlWindows=" + this.downloadUrlWindows + ", downloadUrlMac=" + this.downloadUrlMac + ", downloadUrlLinux=" + this.downloadUrlLinux + ", downloadUrlIos=" + this.downloadUrlIos + ", downloadUrlBeta=" + this.downloadUrlBeta + ")";
    }

    public final int hashCode() {
        return ((((((((((((((((((((((this.versionCode == null ? 0 : this.versionCode.hashCode()) * 31) + (this.minVersionCode == null ? 0 : this.minVersionCode.hashCode())) * 31) + (this.versionName == null ? 0 : this.versionName.hashCode())) * 31) + (this.latestVersionName == null ? 0 : this.latestVersionName.hashCode())) * 31) + this.changelog.hashCode()) * 31) + (this.downloadUrlDirect == null ? 0 : this.downloadUrlDirect.hashCode())) * 31) + (this.downloadUrlWeb == null ? 0 : this.downloadUrlWeb.hashCode())) * 31) + (this.downloadUrlWindows == null ? 0 : this.downloadUrlWindows.hashCode())) * 31) + (this.downloadUrlMac == null ? 0 : this.downloadUrlMac.hashCode())) * 31) + (this.downloadUrlLinux == null ? 0 : this.downloadUrlLinux.hashCode())) * 31) + (this.downloadUrlIos == null ? 0 : this.downloadUrlIos.hashCode())) * 31) + (this.downloadUrlBeta == null ? 0 : this.downloadUrlBeta.hashCode());
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GitHubVersionConfig)) {
            return false;
        }
        GitHubVersionConfig gitHubVersionConfig = (GitHubVersionConfig) other;
        return Intrinsics.areEqual(this.versionCode, gitHubVersionConfig.versionCode) && Intrinsics.areEqual(this.minVersionCode, gitHubVersionConfig.minVersionCode) && Intrinsics.areEqual(this.versionName, gitHubVersionConfig.versionName) && Intrinsics.areEqual(this.latestVersionName, gitHubVersionConfig.latestVersionName) && Intrinsics.areEqual(this.changelog, gitHubVersionConfig.changelog) && Intrinsics.areEqual(this.downloadUrlDirect, gitHubVersionConfig.downloadUrlDirect) && Intrinsics.areEqual(this.downloadUrlWeb, gitHubVersionConfig.downloadUrlWeb) && Intrinsics.areEqual(this.downloadUrlWindows, gitHubVersionConfig.downloadUrlWindows) && Intrinsics.areEqual(this.downloadUrlMac, gitHubVersionConfig.downloadUrlMac) && Intrinsics.areEqual(this.downloadUrlLinux, gitHubVersionConfig.downloadUrlLinux) && Intrinsics.areEqual(this.downloadUrlIos, gitHubVersionConfig.downloadUrlIos) && Intrinsics.areEqual(this.downloadUrlBeta, gitHubVersionConfig.downloadUrlBeta);
    }

    public GitHubVersionConfig() {
        this((Integer) null, (Integer) null, (String) null, (String) null, (JsonElement) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 4095);
    }

    /* JADX INFO: compiled from: UpdateChecker.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/update/GitHubVersionConfig$Companion.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/update/GitHubVersionConfig$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/darkdeveloper/kawaiianimes/data/update/GitHubVersionConfig;", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        public /* synthetic */ Companion(byte b) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<GitHubVersionConfig> serializer() {
            return GitHubVersionConfig$$serializer.INSTANCE;
        }
    }

    private GitHubVersionConfig(Integer versionCode, Integer minVersionCode, String versionName, String latestVersionName, JsonElement changelog, String downloadUrlDirect, String downloadUrlWeb, String downloadUrlWindows, String downloadUrlMac, String downloadUrlLinux, String downloadUrlIos, String downloadUrlBeta) {
        Intrinsics.checkNotNullParameter(changelog, "changelog");
        this.versionCode = versionCode;
        this.minVersionCode = minVersionCode;
        this.versionName = versionName;
        this.latestVersionName = latestVersionName;
        this.changelog = changelog;
        this.downloadUrlDirect = downloadUrlDirect;
        this.downloadUrlWeb = downloadUrlWeb;
        this.downloadUrlWindows = downloadUrlWindows;
        this.downloadUrlMac = downloadUrlMac;
        this.downloadUrlLinux = downloadUrlLinux;
        this.downloadUrlIos = downloadUrlIos;
        this.downloadUrlBeta = downloadUrlBeta;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$KawaiiAnimesKMP_composeApp(GitHubVersionConfig self, CompositeEncoder output, SerialDescriptor serialDesc) {
        boolean z = output.shouldEncodeElementDefault(serialDesc, 0) || self.versionCode != null;
        if (z) {
            output.encodeNullableSerializableElement(serialDesc, 0, IntSerializer.INSTANCE, self.versionCode);
        }
        boolean z2 = output.shouldEncodeElementDefault(serialDesc, 1) || self.minVersionCode != null;
        if (z2) {
            output.encodeNullableSerializableElement(serialDesc, 1, IntSerializer.INSTANCE, self.minVersionCode);
        }
        boolean z3 = output.shouldEncodeElementDefault(serialDesc, 2) || self.versionName != null;
        if (z3) {
            output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.versionName);
        }
        boolean z4 = output.shouldEncodeElementDefault(serialDesc, 3) || self.latestVersionName != null;
        if (z4) {
            output.encodeNullableSerializableElement(serialDesc, 3, StringSerializer.INSTANCE, self.latestVersionName);
        }
        boolean z5 = output.shouldEncodeElementDefault(serialDesc, 4) || !Intrinsics.areEqual(self.changelog, JsonElementKt.JsonPrimitive(""));
        if (z5) {
            output.encodeSerializableElement(serialDesc, 4, JsonElementSerializer.INSTANCE, self.changelog);
        }
        boolean z6 = output.shouldEncodeElementDefault(serialDesc, 5) || self.downloadUrlDirect != null;
        if (z6) {
            output.encodeNullableSerializableElement(serialDesc, 5, StringSerializer.INSTANCE, self.downloadUrlDirect);
        }
        boolean z7 = output.shouldEncodeElementDefault(serialDesc, 6) || self.downloadUrlWeb != null;
        if (z7) {
            output.encodeNullableSerializableElement(serialDesc, 6, StringSerializer.INSTANCE, self.downloadUrlWeb);
        }
        boolean z8 = output.shouldEncodeElementDefault(serialDesc, 7) || self.downloadUrlWindows != null;
        if (z8) {
            output.encodeNullableSerializableElement(serialDesc, 7, StringSerializer.INSTANCE, self.downloadUrlWindows);
        }
        boolean z9 = output.shouldEncodeElementDefault(serialDesc, 8) || self.downloadUrlMac != null;
        if (z9) {
            output.encodeNullableSerializableElement(serialDesc, 8, StringSerializer.INSTANCE, self.downloadUrlMac);
        }
        boolean z10 = output.shouldEncodeElementDefault(serialDesc, 9) || self.downloadUrlLinux != null;
        if (z10) {
            output.encodeNullableSerializableElement(serialDesc, 9, StringSerializer.INSTANCE, self.downloadUrlLinux);
        }
        boolean z11 = output.shouldEncodeElementDefault(serialDesc, 10) || self.downloadUrlIos != null;
        if (z11) {
            output.encodeNullableSerializableElement(serialDesc, 10, StringSerializer.INSTANCE, self.downloadUrlIos);
        }
        boolean z12 = output.shouldEncodeElementDefault(serialDesc, 11) || self.downloadUrlBeta != null;
        if (z12) {
            output.encodeNullableSerializableElement(serialDesc, 11, StringSerializer.INSTANCE, self.downloadUrlBeta);
        }
    }

    public /* synthetic */ GitHubVersionConfig(int seen0, Integer versionCode, Integer minVersionCode, String versionName, String latestVersionName, JsonElement changelog, String downloadUrlDirect, String downloadUrlWeb, String downloadUrlWindows, String downloadUrlMac, String downloadUrlLinux, String downloadUrlIos, String downloadUrlBeta) {
        if ((0 & seen0) != 0) {
            PluginExceptionsKt.throwMissingFieldException(seen0, 0, GitHubVersionConfig$$serializer.INSTANCE.getDescriptor());
        }
        if ((seen0 & 1) == 0) {
            this.versionCode = null;
        } else {
            this.versionCode = versionCode;
        }
        if ((seen0 & 2) == 0) {
            this.minVersionCode = null;
        } else {
            this.minVersionCode = minVersionCode;
        }
        if ((seen0 & 4) == 0) {
            this.versionName = null;
        } else {
            this.versionName = versionName;
        }
        if ((seen0 & 8) == 0) {
            this.latestVersionName = null;
        } else {
            this.latestVersionName = latestVersionName;
        }
        if ((seen0 & 16) == 0) {
            this.changelog = JsonElementKt.JsonPrimitive("");
        } else {
            this.changelog = changelog;
        }
        if ((seen0 & 32) == 0) {
            this.downloadUrlDirect = null;
        } else {
            this.downloadUrlDirect = downloadUrlDirect;
        }
        if ((seen0 & 64) == 0) {
            this.downloadUrlWeb = null;
        } else {
            this.downloadUrlWeb = downloadUrlWeb;
        }
        if ((seen0 & 128) == 0) {
            this.downloadUrlWindows = null;
        } else {
            this.downloadUrlWindows = downloadUrlWindows;
        }
        if ((seen0 & 256) == 0) {
            this.downloadUrlMac = null;
        } else {
            this.downloadUrlMac = downloadUrlMac;
        }
        if ((seen0 & 512) == 0) {
            this.downloadUrlLinux = null;
        } else {
            this.downloadUrlLinux = downloadUrlLinux;
        }
        if ((seen0 & 1024) == 0) {
            this.downloadUrlIos = null;
        } else {
            this.downloadUrlIos = downloadUrlIos;
        }
        if ((seen0 & 2048) == 0) {
            this.downloadUrlBeta = null;
        } else {
            this.downloadUrlBeta = downloadUrlBeta;
        }
    }

    public final Integer getVersionCode() {
        return this.versionCode;
    }

    public final Integer getMinVersionCode() {
        return this.minVersionCode;
    }

    public final String getVersionName() {
        return this.versionName;
    }

    public final String getLatestVersionName() {
        return this.latestVersionName;
    }

    private /* synthetic */ GitHubVersionConfig(Integer num, Integer num2, String str, String str2, JsonElement jsonElement, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i) {
        this(null, null, null, null, JsonElementKt.JsonPrimitive(""), null, null, null, null, null, null, null);
    }

    public final JsonElement getChangelog() {
        return this.changelog;
    }

    public final String getDownloadUrlDirect() {
        return this.downloadUrlDirect;
    }

    public final String getDownloadUrlWeb() {
        return this.downloadUrlWeb;
    }

    public final String getDownloadUrlWindows() {
        return this.downloadUrlWindows;
    }

    public final String getDownloadUrlMac() {
        return this.downloadUrlMac;
    }

    public final String getDownloadUrlLinux() {
        return this.downloadUrlLinux;
    }

    public final String getDownloadUrlIos() {
        return this.downloadUrlIos;
    }

    public final String getDownloadUrlBeta() {
        return this.downloadUrlBeta;
    }

    private static /* synthetic */ GitHubVersionConfig copy$default$17cc426f(GitHubVersionConfig gitHubVersionConfig, Integer num, Integer num2, String str, String str2, JsonElement jsonElement, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i) {
        if ((i & 1) != 0) {
            num = gitHubVersionConfig.versionCode;
        }
        if ((i & 2) != 0) {
            num2 = gitHubVersionConfig.minVersionCode;
        }
        if ((i & 4) != 0) {
            str = gitHubVersionConfig.versionName;
        }
        if ((i & 8) != 0) {
            str2 = gitHubVersionConfig.latestVersionName;
        }
        if ((i & 16) != 0) {
            jsonElement = gitHubVersionConfig.changelog;
        }
        if ((i & 32) != 0) {
            str3 = gitHubVersionConfig.downloadUrlDirect;
        }
        if ((i & 64) != 0) {
            str4 = gitHubVersionConfig.downloadUrlWeb;
        }
        if ((i & 128) != 0) {
            str5 = gitHubVersionConfig.downloadUrlWindows;
        }
        if ((i & 256) != 0) {
            str6 = gitHubVersionConfig.downloadUrlMac;
        }
        if ((i & 512) != 0) {
            str7 = gitHubVersionConfig.downloadUrlLinux;
        }
        if ((i & 1024) != 0) {
            str8 = gitHubVersionConfig.downloadUrlIos;
        }
        if ((i & 2048) != 0) {
            str9 = gitHubVersionConfig.downloadUrlBeta;
        }
        JsonElement jsonElement2 = jsonElement;
        Intrinsics.checkNotNullParameter(jsonElement2, "changelog");
        return new GitHubVersionConfig(num, num2, str, str2, jsonElement2, str3, str4, str5, str6, str7, str8, str9);
    }
}
