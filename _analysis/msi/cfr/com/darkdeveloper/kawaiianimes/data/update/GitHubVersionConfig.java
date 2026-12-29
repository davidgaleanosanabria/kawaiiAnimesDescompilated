/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.JvmStatic
 *  kotlin.jvm.internal.Intrinsics
 *  kotlinx.serialization.KSerializer
 *  kotlinx.serialization.Serializable
 *  kotlinx.serialization.SerializationStrategy
 *  kotlinx.serialization.descriptors.SerialDescriptor
 *  kotlinx.serialization.encoding.CompositeEncoder
 *  kotlinx.serialization.internal.IntSerializer
 *  kotlinx.serialization.internal.PluginExceptionsKt
 *  kotlinx.serialization.internal.StringSerializer
 *  kotlinx.serialization.json.JsonElement
 *  kotlinx.serialization.json.JsonElementKt
 *  kotlinx.serialization.json.JsonElementSerializer
 */
package com.darkdeveloper.kawaiianimes.data.update;

import com.darkdeveloper.kawaiianimes.data.update.GitHubVersionConfig$;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonElementSerializer;

@Serializable
@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\b\u0083\b\u0018\u0000 N2\u00020\u0001:\u0002MNB\u0095\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0004\b\u0011\u0010\u0012B\u0093\u0001\b\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0003\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u00a2\u0006\u0004\b\u0011\u0010\u0016J\u0010\u00101\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\u001aJ\u0010\u00102\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\u001aJ\u000b\u00103\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J\t\u00105\u001a\u00020\tH\u00c6\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J\u009c\u0001\u0010=\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0006H\u00c6\u0001\u00a2\u0006\u0002\u0010>J\u0014\u0010?\u001a\u00020@2\b\u0010A\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010B\u001a\u00020\u0003H\u00d6\u0081\u0004J\n\u0010C\u001a\u00020\u0006H\u00d6\u0081\u0004J)\u0010D\u001a\u00020E2\u0006\u0010F\u001a\u00020\u00002\u0006\u0010G\u001a\u00020H2\u0006\u0010I\u001a\u00020JH\u0001b\u0002\bL\u00a2\u0006\u0002\bKR.\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004r\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(\u0002\u00a2\u0006\u0010\n\u0002\u0010\u001b\u0012\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR.\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004r\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(\u0004\u00a2\u0006\u0010\n\u0002\u0010\u001b\u0012\u0004\b\u001e\u0010\u0018\u001a\u0004\b\u001f\u0010\u001aR,\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004r\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(\u0005\u00a2\u0006\u000e\n\u0000\u0012\u0004\b \u0010\u0018\u001a\u0004\b!\u0010\"R,\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004r\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(\u0007\u00a2\u0006\u000e\n\u0000\u0012\u0004\b#\u0010\u0018\u001a\u0004\b$\u0010\"R*\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004r\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(\b\u00a2\u0006\u000e\n\u0000\u0012\u0004\b%\u0010\u0018\u001a\u0004\b&\u0010'R,\u0010\n\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004r\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(\n\u00a2\u0006\u000e\n\u0000\u0012\u0004\b(\u0010\u0018\u001a\u0004\b)\u0010\"R,\u0010\u000b\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004r\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(\u000b\u00a2\u0006\u000e\n\u0000\u0012\u0004\b*\u0010\u0018\u001a\u0004\b+\u0010\"R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b,\u0010\"R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b-\u0010\"R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b.\u0010\"R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b/\u0010\"R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b0\u0010\"\u00ca\u0001\u0002\bP\u00a8\u0006O"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/update/GitHubVersionConfig;", "", "versionCode", "", "minVersionCode", "versionName", "", "latestVersionName", "changelog", "Lkotlinx/serialization/json/JsonElement;", "downloadUrlDirect", "downloadUrlWeb", "downloadUrlWindows", "downloadUrlMac", "downloadUrlLinux", "downloadUrlIos", "downloadUrlBeta", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/json/JsonElement;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/json/JsonElement;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getVersionCode$annotations", "()V", "getVersionCode", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "Lkotlinx/serialization/SerialName;", "value", "getMinVersionCode$annotations", "getMinVersionCode", "getVersionName$annotations", "getVersionName", "()Ljava/lang/String;", "getLatestVersionName$annotations", "getLatestVersionName", "getChangelog$annotations", "getChangelog", "()Lkotlinx/serialization/json/JsonElement;", "getDownloadUrlDirect$annotations", "getDownloadUrlDirect", "getDownloadUrlWeb$annotations", "getDownloadUrlWeb", "getDownloadUrlWindows", "getDownloadUrlMac", "getDownloadUrlLinux", "getDownloadUrlIos", "getDownloadUrlBeta", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/json/JsonElement;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/darkdeveloper/kawaiianimes/data/update/GitHubVersionConfig;", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$KawaiiAnimesKMP_composeApp", "Lkotlin/jvm/JvmStatic;", "$serializer", "Companion", "KawaiiAnimesKMP:composeApp", "Lkotlinx/serialization/Serializable;"})
final class GitHubVersionConfig {
    public static final Companion Companion = new Companion(0);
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

    /*
     * WARNING - void declaration
     */
    private GitHubVersionConfig(Integer versionCode, Integer minVersionCode, String versionName, String latestVersionName, JsonElement changelog, String downloadUrlDirect, String downloadUrlWeb, String downloadUrlWindows, String downloadUrlMac, String downloadUrlLinux, String downloadUrlIos, String downloadUrlBeta) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)changelog, (String)"changelog");
        this.versionCode = var1_1;
        this.minVersionCode = var2_2;
        this.versionName = var3_3;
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

    private /* synthetic */ GitHubVersionConfig(Integer n, Integer n2, String string2, String string3, JsonElement jsonElement, String string4, String string5, String string6, String string7, String string8, String string9, String string10, int n3) {
        jsonElement = (JsonElement)JsonElementKt.JsonPrimitive((String)"");
        this(null, null, null, null, jsonElement, null, null, null, null, null, null, null);
    }

    public final Integer getVersionCode() {
        return this.versionCode;
    }

    private static /* synthetic */ void getVersionCode$annotations() {
    }

    public final Integer getMinVersionCode() {
        return this.minVersionCode;
    }

    private static /* synthetic */ void getMinVersionCode$annotations() {
    }

    public final String getVersionName() {
        return this.versionName;
    }

    private static /* synthetic */ void getVersionName$annotations() {
    }

    public final String getLatestVersionName() {
        return this.latestVersionName;
    }

    private static /* synthetic */ void getLatestVersionName$annotations() {
    }

    public final JsonElement getChangelog() {
        return this.changelog;
    }

    private static /* synthetic */ void getChangelog$annotations() {
    }

    public final String getDownloadUrlDirect() {
        return this.downloadUrlDirect;
    }

    private static /* synthetic */ void getDownloadUrlDirect$annotations() {
    }

    public final String getDownloadUrlWeb() {
        return this.downloadUrlWeb;
    }

    private static /* synthetic */ void getDownloadUrlWeb$annotations() {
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

    /*
     * WARNING - void declaration
     */
    private static GitHubVersionConfig copy(Integer versionCode, Integer minVersionCode, String versionName, String latestVersionName, JsonElement changelog, String downloadUrlDirect, String downloadUrlWeb, String downloadUrlWindows, String downloadUrlMac, String downloadUrlLinux, String downloadUrlIos, String downloadUrlBeta) {
        void var3_3;
        void var2_2;
        void var1_1;
        Integer n;
        Intrinsics.checkNotNullParameter((Object)changelog, (String)"changelog");
        return new GitHubVersionConfig(n, (Integer)var1_1, (String)var2_2, (String)var3_3, changelog, downloadUrlDirect, downloadUrlWeb, downloadUrlWindows, downloadUrlMac, downloadUrlLinux, downloadUrlIos, downloadUrlBeta);
    }

    private static /* synthetic */ GitHubVersionConfig copy$default$17cc426f(GitHubVersionConfig object, Integer n, Integer object2, String string2, String string3, JsonElement object3, String string4, String string5, String string6, String string7, String string8, String string9, String string10, int n2) {
        if ((n2 & 1) != 0) {
            n = ((GitHubVersionConfig)object).versionCode;
        }
        if ((n2 & 2) != 0) {
            object2 = ((GitHubVersionConfig)object).minVersionCode;
        }
        if ((n2 & 4) != 0) {
            string2 = ((GitHubVersionConfig)object).versionName;
        }
        if ((n2 & 8) != 0) {
            string3 = ((GitHubVersionConfig)object).latestVersionName;
        }
        if ((n2 & 0x10) != 0) {
            object3 = ((GitHubVersionConfig)object).changelog;
        }
        if ((n2 & 0x20) != 0) {
            string4 = ((GitHubVersionConfig)object).downloadUrlDirect;
        }
        if ((n2 & 0x40) != 0) {
            string5 = ((GitHubVersionConfig)object).downloadUrlWeb;
        }
        if ((n2 & 0x80) != 0) {
            string6 = ((GitHubVersionConfig)object).downloadUrlWindows;
        }
        if ((n2 & 0x100) != 0) {
            string7 = ((GitHubVersionConfig)object).downloadUrlMac;
        }
        if ((n2 & 0x200) != 0) {
            string8 = ((GitHubVersionConfig)object).downloadUrlLinux;
        }
        if ((n2 & 0x400) != 0) {
            string9 = ((GitHubVersionConfig)object).downloadUrlIos;
        }
        if ((n2 & 0x800) != 0) {
            string10 = ((GitHubVersionConfig)object).downloadUrlBeta;
        }
        Integer n3 = n;
        Integer n4 = object2;
        String string11 = string2;
        String string12 = string3;
        JsonElement jsonElement = object3;
        String string13 = string4;
        String string14 = string5;
        String string15 = string6;
        String string16 = string7;
        String string17 = string8;
        String string18 = string9;
        string9 = string10;
        string8 = string18;
        string7 = string17;
        string6 = string16;
        string5 = string15;
        string4 = string14;
        object3 = string13;
        string3 = jsonElement;
        string2 = string12;
        object2 = string11;
        n = n4;
        object = n3;
        Intrinsics.checkNotNullParameter((Object)string3, (String)"changelog");
        return new GitHubVersionConfig((Integer)object, n, (String)object2, string2, (JsonElement)string3, (String)object3, string4, string5, string6, string7, string8, string9);
    }

    public final String toString() {
        return "GitHubVersionConfig(versionCode=" + this.versionCode + ", minVersionCode=" + this.minVersionCode + ", versionName=" + this.versionName + ", latestVersionName=" + this.latestVersionName + ", changelog=" + this.changelog + ", downloadUrlDirect=" + this.downloadUrlDirect + ", downloadUrlWeb=" + this.downloadUrlWeb + ", downloadUrlWindows=" + this.downloadUrlWindows + ", downloadUrlMac=" + this.downloadUrlMac + ", downloadUrlLinux=" + this.downloadUrlLinux + ", downloadUrlIos=" + this.downloadUrlIos + ", downloadUrlBeta=" + this.downloadUrlBeta + ")";
    }

    public final int hashCode() {
        int n = this.versionCode == null ? 0 : ((Object)this.versionCode).hashCode();
        n = n * 31 + (this.minVersionCode == null ? 0 : ((Object)this.minVersionCode).hashCode());
        n = n * 31 + (this.versionName == null ? 0 : this.versionName.hashCode());
        n = n * 31 + (this.latestVersionName == null ? 0 : this.latestVersionName.hashCode());
        n = n * 31 + this.changelog.hashCode();
        n = n * 31 + (this.downloadUrlDirect == null ? 0 : this.downloadUrlDirect.hashCode());
        n = n * 31 + (this.downloadUrlWeb == null ? 0 : this.downloadUrlWeb.hashCode());
        n = n * 31 + (this.downloadUrlWindows == null ? 0 : this.downloadUrlWindows.hashCode());
        n = n * 31 + (this.downloadUrlMac == null ? 0 : this.downloadUrlMac.hashCode());
        n = n * 31 + (this.downloadUrlLinux == null ? 0 : this.downloadUrlLinux.hashCode());
        n = n * 31 + (this.downloadUrlIos == null ? 0 : this.downloadUrlIos.hashCode());
        n = n * 31 + (this.downloadUrlBeta == null ? 0 : this.downloadUrlBeta.hashCode());
        return n;
    }

    public final boolean equals(Object other) {
        GitHubVersionConfig gitHubVersionConfig;
        if (this == other) {
            return true;
        }
        if (!(other instanceof GitHubVersionConfig)) {
            return false;
        }
        gitHubVersionConfig = gitHubVersionConfig;
        if (!Intrinsics.areEqual((Object)this.versionCode, (Object)gitHubVersionConfig.versionCode)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.minVersionCode, (Object)gitHubVersionConfig.minVersionCode)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.versionName, (Object)gitHubVersionConfig.versionName)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.latestVersionName, (Object)gitHubVersionConfig.latestVersionName)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.changelog, (Object)gitHubVersionConfig.changelog)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.downloadUrlDirect, (Object)gitHubVersionConfig.downloadUrlDirect)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.downloadUrlWeb, (Object)gitHubVersionConfig.downloadUrlWeb)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.downloadUrlWindows, (Object)gitHubVersionConfig.downloadUrlWindows)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.downloadUrlMac, (Object)gitHubVersionConfig.downloadUrlMac)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.downloadUrlLinux, (Object)gitHubVersionConfig.downloadUrlLinux)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.downloadUrlIos, (Object)gitHubVersionConfig.downloadUrlIos)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.downloadUrlBeta, (Object)gitHubVersionConfig.downloadUrlBeta);
    }

    /*
     * WARNING - void declaration
     */
    @JvmStatic
    public static final /* synthetic */ void write$Self$KawaiiAnimesKMP_composeApp(GitHubVersionConfig self, CompositeEncoder output, SerialDescriptor serialDesc) {
        if (output.shouldEncodeElementDefault(serialDesc, 0) ? true : self.versionCode != null) {
            output.encodeNullableSerializableElement(serialDesc, 0, (SerializationStrategy)IntSerializer.INSTANCE, (Object)self.versionCode);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) ? true : self.minVersionCode != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, (SerializationStrategy)IntSerializer.INSTANCE, (Object)self.minVersionCode);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) ? true : self.versionName != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, (SerializationStrategy)StringSerializer.INSTANCE, (Object)self.versionName);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) ? true : self.latestVersionName != null) {
            output.encodeNullableSerializableElement(serialDesc, 3, (SerializationStrategy)StringSerializer.INSTANCE, (Object)self.latestVersionName);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) ? true : !Intrinsics.areEqual((Object)self.changelog, (Object)JsonElementKt.JsonPrimitive((String)""))) {
            output.encodeSerializableElement(serialDesc, 4, (SerializationStrategy)JsonElementSerializer.INSTANCE, (Object)self.changelog);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) ? true : self.downloadUrlDirect != null) {
            output.encodeNullableSerializableElement(serialDesc, 5, (SerializationStrategy)StringSerializer.INSTANCE, (Object)self.downloadUrlDirect);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) ? true : self.downloadUrlWeb != null) {
            output.encodeNullableSerializableElement(serialDesc, 6, (SerializationStrategy)StringSerializer.INSTANCE, (Object)self.downloadUrlWeb);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) ? true : self.downloadUrlWindows != null) {
            output.encodeNullableSerializableElement(serialDesc, 7, (SerializationStrategy)StringSerializer.INSTANCE, (Object)self.downloadUrlWindows);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) ? true : self.downloadUrlMac != null) {
            output.encodeNullableSerializableElement(serialDesc, 8, (SerializationStrategy)StringSerializer.INSTANCE, (Object)self.downloadUrlMac);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 9) ? true : self.downloadUrlLinux != null) {
            output.encodeNullableSerializableElement(serialDesc, 9, (SerializationStrategy)StringSerializer.INSTANCE, (Object)self.downloadUrlLinux);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 10) ? true : self.downloadUrlIos != null) {
            output.encodeNullableSerializableElement(serialDesc, 10, (SerializationStrategy)StringSerializer.INSTANCE, (Object)self.downloadUrlIos);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 11) ? true : self.downloadUrlBeta != null) {
            GitHubVersionConfig gitHubVersionConfig;
            void var2_2;
            void var1_1;
            var1_1.encodeNullableSerializableElement((SerialDescriptor)var2_2, 11, (SerializationStrategy)StringSerializer.INSTANCE, (Object)gitHubVersionConfig.downloadUrlBeta);
        }
    }

    /*
     * WARNING - void declaration
     */
    public /* synthetic */ GitHubVersionConfig(int seen0, Integer versionCode, Integer minVersionCode, String versionName, String latestVersionName, JsonElement changelog, String downloadUrlDirect, String downloadUrlWeb, String downloadUrlWindows, String downloadUrlMac, String downloadUrlLinux, String downloadUrlIos, String downloadUrlBeta) {
        void var1_1;
        void var3_3;
        void var2_2;
        if ((0 & seen0) != 0) {
            PluginExceptionsKt.throwMissingFieldException((int)seen0, (int)0, (SerialDescriptor)$serializer.INSTANCE.getDescriptor());
        }
        this.versionCode = (seen0 & 1) == 0 ? null : var2_2;
        this.minVersionCode = (seen0 & 2) == 0 ? null : var3_3;
        this.versionName = (seen0 & 4) == 0 ? null : versionName;
        this.latestVersionName = (seen0 & 8) == 0 ? null : latestVersionName;
        this.changelog = (seen0 & 0x10) == 0 ? (JsonElement)JsonElementKt.JsonPrimitive((String)"") : changelog;
        this.downloadUrlDirect = (seen0 & 0x20) == 0 ? null : downloadUrlDirect;
        this.downloadUrlWeb = (seen0 & 0x40) == 0 ? null : downloadUrlWeb;
        this.downloadUrlWindows = (seen0 & 0x80) == 0 ? null : downloadUrlWindows;
        this.downloadUrlMac = (seen0 & 0x100) == 0 ? null : downloadUrlMac;
        this.downloadUrlLinux = (seen0 & 0x200) == 0 ? null : downloadUrlLinux;
        this.downloadUrlIos = (seen0 & 0x400) == 0 ? null : downloadUrlIos;
        if ((var1_1 & 0x800) == 0) {
            this.downloadUrlBeta = null;
            return;
        }
        this.downloadUrlBeta = downloadUrlBeta;
    }

    public GitHubVersionConfig() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, 4095);
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a8\u0006\u0007"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/update/GitHubVersionConfig$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/darkdeveloper/kawaiianimes/data/update/GitHubVersionConfig;", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        private Companion() {
        }

        public final KSerializer<GitHubVersionConfig> serializer() {
            return (KSerializer)$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(byte by) {
            this();
        }
    }
}

