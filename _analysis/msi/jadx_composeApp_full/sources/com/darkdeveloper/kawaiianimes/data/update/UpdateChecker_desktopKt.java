package com.darkdeveloper.kawaiianimes.data.update;

import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: UpdateChecker.desktop.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/update/UpdateChecker_desktopKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\u001a\u0006\u0010\u0000\u001a\u00020\u0001\u001a\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u0006\u0010\u0004\u001a\u00020\u0003\u001a\u0006\u0010\u0005\u001a\u00020\u0003\u001a\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"getAppVersionCode", "", "getAppVersionName", "", "getVersionJsonUrl", "getDefaultUpdateDownloadUrl", "isTestingUpdateChannel", "", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension({"SMAP\nUpdateChecker.desktop.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UpdateChecker.desktop.kt\ncom/darkdeveloper/kawaiianimes/data/update/UpdateChecker_desktopKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,24:1\n1#2:25\n*E\n"})
public final class UpdateChecker_desktopKt {
    public static final int getAppVersionCode() {
        String property = System.getProperty("kawaii.versionCode");
        if (property == null) {
            return 5;
        }
        Integer intOrNull = StringsKt.toIntOrNull(property);
        if (intOrNull != null) {
            return intOrNull.intValue();
        }
        return 5;
    }

    public static final String getAppVersionName() {
        String property = System.getProperty("kawaii.versionName");
        if (property != null) {
            String str = !StringsKt.isBlank(property) ? property : null;
            if (str != null) {
                return str;
            }
        }
        return "1.0.4";
    }

    public static final String getVersionJsonUrl() {
        String property;
        if (SetsKt.setOf(new String[]{"dev", "testing"}).contains(System.getProperty("kawaii.env")) && (property = System.getProperty("kawaii.updateConfigUrl")) != null) {
            String str = !StringsKt.isBlank(property) ? property : null;
            String str2 = str;
            if (str != null) {
                return str2;
            }
        }
        if (Intrinsics.areEqual(System.getProperty("kawaii.env"), "testing")) {
            return "";
        }
        return "https://raw.githubusercontent.com/animelhd/kawaii-animes/refs/heads/main/version_pc.json";
    }

    public static final String getDefaultUpdateDownloadUrl() {
        return "";
    }

    public static final boolean isTestingUpdateChannel() {
        return Intrinsics.areEqual(System.getProperty("kawaii.env"), "testing");
    }
}
