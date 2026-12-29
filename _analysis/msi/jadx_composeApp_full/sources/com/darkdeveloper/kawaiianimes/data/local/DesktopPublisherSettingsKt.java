package com.darkdeveloper.kawaiianimes.data.local;

import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: DesktopPublisherSettings.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/local/DesktopPublisherSettingsKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u0012\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¨\u0006\u0003"}, d2 = {"desktopPublisherSetting", "", "name", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension({"SMAP\nDesktopPublisherSettings.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopPublisherSettings.kt\ncom/darkdeveloper/kawaiianimes/data/local/DesktopPublisherSettingsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,26:1\n1#2:27\n1#2:41\n296#3,2:28\n1801#3,10:30\n2199#3:40\n2200#3:42\n1811#3:43\n*S KotlinDebug\n*F\n+ 1 DesktopPublisherSettings.kt\ncom/darkdeveloper/kawaiianimes/data/local/DesktopPublisherSettingsKt\n*L\n15#1:41\n14#1:28,2\n15#1:30,10\n15#1:40\n15#1:42\n15#1:43\n*E\n"})
public final class DesktopPublisherSettingsKt {
    public static final String desktopPublisherSetting(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (SetsKt.setOf(new String[]{"CATALOG_PUBLISHER_TOKEN", "CATALOG_CONTENT_KEY_ID", "CATALOG_CONTENT_KEY"}).contains(name)) {
            return null;
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }
}
