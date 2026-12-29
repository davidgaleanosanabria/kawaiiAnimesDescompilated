package com.darkdeveloper.kawaiianimes.data.notifications;

import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: NotificationPolicy.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/notifications/NotificationPolicyKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\u001a\u0010\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u001a'\u0010\u0006\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0002\u0010\n\u001a\u0010\u0010\u000b\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u0002\"\u0014\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"ACCOUNT_NOTIFICATION_TYPES", "", "", "notificationRequiresSession", "", "type", "shouldDeliverNotification", "activeUserId", "", "topicOwnedByActiveUser", "(Ljava/lang/String;Ljava/lang/Integer;Z)Z", "isAllowedExternalVideoUrl", "url", "KawaiiAnimesKMP:composeApp"})
public final class NotificationPolicyKt {
    private static final Set<String> ACCOUNT_NOTIFICATION_TYPES = SetsKt.setOf(new String[]{"new_episode", "new_language", "anime_language"});

    private static boolean notificationRequiresSession(String type) {
        return CollectionsKt.contains(ACCOUNT_NOTIFICATION_TYPES, type);
    }

    public static final boolean isAllowedExternalVideoUrl(String url) {
        boolean z = url != null && StringsKt.startsWith(url, "https://", true);
        if (z) {
            return true;
        }
        boolean z2 = url != null && StringsKt.startsWith(url, "http://", true);
        return z2;
    }

    private static boolean shouldDeliverNotification(String type, Integer activeUserId, boolean topicOwnedByActiveUser) {
        if (CollectionsKt.contains(ACCOUNT_NOTIFICATION_TYPES, type)) {
            return activeUserId != null && activeUserId.intValue() > 0 && topicOwnedByActiveUser;
        }
        return true;
    }
}
