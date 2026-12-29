/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.collections.SetsKt
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 */
package com.darkdeveloper.kawaiianimes.data.update;

import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000\u0016\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\u001a\u0006\u0010\u0000\u001a\u00020\u0001\u001a\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u0006\u0010\u0004\u001a\u00020\u0003\u001a\u0006\u0010\u0005\u001a\u00020\u0003\u001a\u0006\u0010\u0006\u001a\u00020\u0007\u00a8\u0006\b"}, d2={"getAppVersionCode", "", "getAppVersionName", "", "getVersionJsonUrl", "getDefaultUpdateDownloadUrl", "isTestingUpdateChannel", "", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension(value={"SMAP\nUpdateChecker.desktop.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UpdateChecker.desktop.kt\ncom/darkdeveloper/kawaiianimes/data/update/UpdateChecker_desktopKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,24:1\n1#2:25\n*E\n"})
public final class UpdateChecker_desktopKt {
    public static final int getAppVersionCode() {
        Object object = System.getProperty("kawaii.versionCode");
        if (object != null && (object = StringsKt.toIntOrNull((String)object)) != null) {
            return (Integer)object;
        }
        return 5;
    }

    public static final String getAppVersionName() {
        String string2;
        block3: {
            block2: {
                string2 = System.getProperty("kawaii.versionName");
                if (string2 == null) break block2;
                String string3 = string2;
                String string4 = string2;
                if ((string2 = !StringsKt.isBlank((CharSequence)string2) ? string3 : null) != null) break block3;
            }
            string2 = "1.0.4";
        }
        return string2;
    }

    public static final String getVersionJsonUrl() {
        Object object;
        Object[] objectArray = new String[2];
        Object object2 = objectArray;
        objectArray[0] = "dev";
        object2[1] = "testing";
        if (SetsKt.setOf((Object[])object2).contains(System.getProperty("kawaii.env")) && (object2 = System.getProperty("kawaii.updateConfigUrl")) != null && (object2 = !StringsKt.isBlank((CharSequence)((CharSequence)(object = object2))) ? object2 : null) != null) {
            object = object2;
            return object2;
        }
        if (Intrinsics.areEqual((Object)System.getProperty("kawaii.env"), (Object)"testing")) {
            return "";
        }
        return "https://raw.githubusercontent.com/animelhd/kawaii-animes/refs/heads/main/version_pc.json";
    }

    public static final String getDefaultUpdateDownloadUrl() {
        return "";
    }

    public static final boolean isTestingUpdateChannel() {
        return Intrinsics.areEqual((Object)System.getProperty("kawaii.env"), (Object)"testing");
    }
}

