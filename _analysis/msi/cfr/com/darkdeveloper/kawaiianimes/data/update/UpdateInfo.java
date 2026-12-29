/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.data.update;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0004\b\f\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0019\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001a\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001b\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00030\tH\u00c6\u0003J\t\u0010\u001d\u001a\u00020\u000bH\u00c6\u0003JU\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t2\b\b\u0002\u0010\n\u001a\u00020\u000bH\u00c6\u0001J\u0014\u0010\u001f\u001a\u00020\u000b2\b\u0010 \u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010!\u001a\u00020\"H\u00d6\u0081\u0004J\n\u0010#\u001a\u00020\u0003H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\n\u001a\u00020\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0016\u00ca\u0001\f\b%\u0012\b\b&\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006$"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/update/UpdateInfo;", "", "latestVersion", "", "currentVersion", "downloadUrl", "downloadUrlWeb", "changelog", "changelogList", "", "isRequired", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Z)V", "getLatestVersion", "()Ljava/lang/String;", "getCurrentVersion", "getDownloadUrl", "getDownloadUrlWeb", "getChangelog", "getChangelogList", "()Ljava/util/List;", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
public final class UpdateInfo {
    private final String latestVersion;
    private final String currentVersion;
    private final String downloadUrl;
    private final String downloadUrlWeb;
    private final String changelog;
    private final List<String> changelogList;
    private final boolean isRequired;
    @JvmField
    public static final int $stable = 8;

    /*
     * WARNING - void declaration
     */
    public UpdateInfo(String latestVersion, String currentVersion, String downloadUrl, String downloadUrlWeb, String changelog, List<String> changelogList, boolean isRequired) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)latestVersion, (String)"latestVersion");
        Intrinsics.checkNotNullParameter((Object)currentVersion, (String)"currentVersion");
        Intrinsics.checkNotNullParameter((Object)downloadUrl, (String)"downloadUrl");
        Intrinsics.checkNotNullParameter((Object)downloadUrlWeb, (String)"downloadUrlWeb");
        Intrinsics.checkNotNullParameter((Object)changelog, (String)"changelog");
        Intrinsics.checkNotNullParameter(changelogList, (String)"changelogList");
        this.latestVersion = var1_1;
        this.currentVersion = var2_2;
        this.downloadUrl = var3_3;
        this.downloadUrlWeb = downloadUrlWeb;
        this.changelog = changelog;
        this.changelogList = changelogList;
        this.isRequired = isRequired;
    }

    private /* synthetic */ UpdateInfo(String string2, String string3, String string4, String string5, String string6, List list, boolean bl, int n) {
        if ((n & 8) != 0) {
            string5 = "https://kawaiianimes.app";
        }
        if ((n & 0x20) != 0) {
            list = CollectionsKt.emptyList();
        }
        if ((n & 0x40) != 0) {
            bl = false;
        }
        this(string2, string3, string4, string5, string6, list, bl);
    }

    public final String getLatestVersion() {
        return this.latestVersion;
    }

    private String getCurrentVersion() {
        return this.currentVersion;
    }

    public final String getDownloadUrl() {
        return this.downloadUrl;
    }

    public final String getDownloadUrlWeb() {
        return this.downloadUrlWeb;
    }

    private String getChangelog() {
        return this.changelog;
    }

    public final List<String> getChangelogList() {
        return this.changelogList;
    }

    public final boolean isRequired() {
        return this.isRequired;
    }

    private String component1() {
        return this.latestVersion;
    }

    private String component2() {
        return this.currentVersion;
    }

    private String component3() {
        return this.downloadUrl;
    }

    private String component4() {
        return this.downloadUrlWeb;
    }

    private String component5() {
        return this.changelog;
    }

    private List<String> component6() {
        return this.changelogList;
    }

    private boolean component7() {
        return this.isRequired;
    }

    /*
     * WARNING - void declaration
     */
    private static UpdateInfo copy(String latestVersion, String currentVersion, String downloadUrl, String downloadUrlWeb, String changelog, List<String> changelogList, boolean isRequired) {
        void var3_3;
        void var2_2;
        void var1_1;
        String string2;
        Intrinsics.checkNotNullParameter((Object)latestVersion, (String)"latestVersion");
        Intrinsics.checkNotNullParameter((Object)currentVersion, (String)"currentVersion");
        Intrinsics.checkNotNullParameter((Object)downloadUrl, (String)"downloadUrl");
        Intrinsics.checkNotNullParameter((Object)downloadUrlWeb, (String)"downloadUrlWeb");
        Intrinsics.checkNotNullParameter((Object)changelog, (String)"changelog");
        Intrinsics.checkNotNullParameter(changelogList, (String)"changelogList");
        return new UpdateInfo(string2, (String)var1_1, (String)var2_2, (String)var3_3, changelog, changelogList, isRequired);
    }

    private static /* synthetic */ UpdateInfo copy$default$21e7758d(UpdateInfo object, String string2, String string3, String string4, String string5, String object2, List list, boolean bl, int n) {
        if ((n & 1) != 0) {
            string2 = ((UpdateInfo)object).latestVersion;
        }
        if ((n & 2) != 0) {
            string3 = ((UpdateInfo)object).currentVersion;
        }
        if ((n & 4) != 0) {
            string4 = ((UpdateInfo)object).downloadUrl;
        }
        if ((n & 8) != 0) {
            string5 = ((UpdateInfo)object).downloadUrlWeb;
        }
        if ((n & 0x10) != 0) {
            object2 = ((UpdateInfo)object).changelog;
        }
        if ((n & 0x20) != 0) {
            list = ((UpdateInfo)object).changelogList;
        }
        if ((n & 0x40) != 0) {
            bl = ((UpdateInfo)object).isRequired;
        }
        String string6 = string2;
        String string7 = string3;
        String string8 = string4;
        String string9 = string5;
        String string10 = object2;
        boolean bl2 = bl;
        object2 = list;
        string5 = string10;
        string4 = string9;
        string3 = string8;
        string2 = string7;
        object = string6;
        Intrinsics.checkNotNullParameter((Object)string6, (String)"latestVersion");
        Intrinsics.checkNotNullParameter((Object)string2, (String)"currentVersion");
        Intrinsics.checkNotNullParameter((Object)string3, (String)"downloadUrl");
        Intrinsics.checkNotNullParameter((Object)string4, (String)"downloadUrlWeb");
        Intrinsics.checkNotNullParameter((Object)string5, (String)"changelog");
        Intrinsics.checkNotNullParameter((Object)object2, (String)"changelogList");
        return new UpdateInfo((String)object, string2, string3, string4, string5, (List<String>)object2, bl2);
    }

    public final String toString() {
        return "UpdateInfo(latestVersion=" + this.latestVersion + ", currentVersion=" + this.currentVersion + ", downloadUrl=" + this.downloadUrl + ", downloadUrlWeb=" + this.downloadUrlWeb + ", changelog=" + this.changelog + ", changelogList=" + this.changelogList + ", isRequired=" + this.isRequired + ")";
    }

    public final int hashCode() {
        int n = this.latestVersion.hashCode();
        n = n * 31 + this.currentVersion.hashCode();
        n = n * 31 + this.downloadUrl.hashCode();
        n = n * 31 + this.downloadUrlWeb.hashCode();
        n = n * 31 + this.changelog.hashCode();
        n = n * 31 + ((Object)this.changelogList).hashCode();
        n = n * 31 + Boolean.hashCode(this.isRequired);
        return n;
    }

    public final boolean equals(Object other) {
        UpdateInfo updateInfo;
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpdateInfo)) {
            return false;
        }
        updateInfo = updateInfo;
        if (!Intrinsics.areEqual((Object)this.latestVersion, (Object)updateInfo.latestVersion)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.currentVersion, (Object)updateInfo.currentVersion)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.downloadUrl, (Object)updateInfo.downloadUrl)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.downloadUrlWeb, (Object)updateInfo.downloadUrlWeb)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.changelog, (Object)updateInfo.changelog)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.changelogList, updateInfo.changelogList)) {
            return false;
        }
        return this.isRequired == updateInfo.isRequired;
    }
}

