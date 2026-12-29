package com.darkdeveloper.kawaiianimes.data.update;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UpdateChecker.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/update/UpdateInfo.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00030\tHÆ\u0003J\t\u0010\u001d\u001a\u00020\u000bHÆ\u0003JU\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0014\u0010\u001f\u001a\u00020\u000b2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010!\u001a\u00020\"HÖ\u0081\u0004J\n\u0010#\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0016Ê\u0001\f\b%\u0012\b\b&\u0012\u0004\b\u0003\u0010\u0000¨\u0006$"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/update/UpdateInfo;", "", "latestVersion", "", "currentVersion", "downloadUrl", "downloadUrlWeb", "changelog", "changelogList", "", "isRequired", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Z)V", "getLatestVersion", "()Ljava/lang/String;", "getCurrentVersion", "getDownloadUrl", "getDownloadUrlWeb", "getChangelog", "getChangelogList", "()Ljava/util/List;", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class UpdateInfo {
    private final String latestVersion;
    private final String currentVersion;
    private final String downloadUrl;
    private final String downloadUrlWeb;
    private final String changelog;
    private final List<String> changelogList;
    private final boolean isRequired;

    @JvmField
    public static final int $stable = 8;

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

    private static UpdateInfo copy(String latestVersion, String currentVersion, String downloadUrl, String downloadUrlWeb, String changelog, List<String> changelogList, boolean isRequired) {
        Intrinsics.checkNotNullParameter(latestVersion, "latestVersion");
        Intrinsics.checkNotNullParameter(currentVersion, "currentVersion");
        Intrinsics.checkNotNullParameter(downloadUrl, "downloadUrl");
        Intrinsics.checkNotNullParameter(downloadUrlWeb, "downloadUrlWeb");
        Intrinsics.checkNotNullParameter(changelog, "changelog");
        Intrinsics.checkNotNullParameter(changelogList, "changelogList");
        return new UpdateInfo(latestVersion, currentVersion, downloadUrl, downloadUrlWeb, changelog, changelogList, isRequired);
    }

    public final String toString() {
        return "UpdateInfo(latestVersion=" + this.latestVersion + ", currentVersion=" + this.currentVersion + ", downloadUrl=" + this.downloadUrl + ", downloadUrlWeb=" + this.downloadUrlWeb + ", changelog=" + this.changelog + ", changelogList=" + this.changelogList + ", isRequired=" + this.isRequired + ")";
    }

    public final int hashCode() {
        return (((((((((((this.latestVersion.hashCode() * 31) + this.currentVersion.hashCode()) * 31) + this.downloadUrl.hashCode()) * 31) + this.downloadUrlWeb.hashCode()) * 31) + this.changelog.hashCode()) * 31) + this.changelogList.hashCode()) * 31) + Boolean.hashCode(this.isRequired);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpdateInfo)) {
            return false;
        }
        UpdateInfo updateInfo = (UpdateInfo) other;
        return Intrinsics.areEqual(this.latestVersion, updateInfo.latestVersion) && Intrinsics.areEqual(this.currentVersion, updateInfo.currentVersion) && Intrinsics.areEqual(this.downloadUrl, updateInfo.downloadUrl) && Intrinsics.areEqual(this.downloadUrlWeb, updateInfo.downloadUrlWeb) && Intrinsics.areEqual(this.changelog, updateInfo.changelog) && Intrinsics.areEqual(this.changelogList, updateInfo.changelogList) && this.isRequired == updateInfo.isRequired;
    }

    public UpdateInfo(String latestVersion, String currentVersion, String downloadUrl, String downloadUrlWeb, String changelog, List<String> list, boolean isRequired) {
        Intrinsics.checkNotNullParameter(latestVersion, "latestVersion");
        Intrinsics.checkNotNullParameter(currentVersion, "currentVersion");
        Intrinsics.checkNotNullParameter(downloadUrl, "downloadUrl");
        Intrinsics.checkNotNullParameter(downloadUrlWeb, "downloadUrlWeb");
        Intrinsics.checkNotNullParameter(changelog, "changelog");
        Intrinsics.checkNotNullParameter(list, "changelogList");
        this.latestVersion = latestVersion;
        this.currentVersion = currentVersion;
        this.downloadUrl = downloadUrl;
        this.downloadUrlWeb = downloadUrlWeb;
        this.changelog = changelog;
        this.changelogList = list;
        this.isRequired = isRequired;
    }

    private /* synthetic */ UpdateInfo(String str, String str2, String str3, String str4, String str5, List list, boolean z, int i) {
        this(str, str2, str3, (i & 8) != 0 ? "https://kawaiianimes.app" : str4, str5, (i & 32) != 0 ? CollectionsKt.emptyList() : list, (i & 64) != 0 ? false : z);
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

    private static /* synthetic */ UpdateInfo copy$default$21e7758d(UpdateInfo updateInfo, String str, String str2, String str3, String str4, String str5, List list, boolean z, int i) {
        if ((i & 1) != 0) {
            str = updateInfo.latestVersion;
        }
        if ((i & 2) != 0) {
            str2 = updateInfo.currentVersion;
        }
        if ((i & 4) != 0) {
            str3 = updateInfo.downloadUrl;
        }
        if ((i & 8) != 0) {
            str4 = updateInfo.downloadUrlWeb;
        }
        if ((i & 16) != 0) {
            str5 = updateInfo.changelog;
        }
        if ((i & 32) != 0) {
            list = updateInfo.changelogList;
        }
        if ((i & 64) != 0) {
            z = updateInfo.isRequired;
        }
        String str6 = str;
        String str7 = str2;
        String str8 = str3;
        String str9 = str4;
        String str10 = str5;
        List list2 = list;
        Intrinsics.checkNotNullParameter(str6, "latestVersion");
        Intrinsics.checkNotNullParameter(str7, "currentVersion");
        Intrinsics.checkNotNullParameter(str8, "downloadUrl");
        Intrinsics.checkNotNullParameter(str9, "downloadUrlWeb");
        Intrinsics.checkNotNullParameter(str10, "changelog");
        Intrinsics.checkNotNullParameter(list2, "changelogList");
        return new UpdateInfo(str6, str7, str8, str9, str10, list2, z);
    }
}
