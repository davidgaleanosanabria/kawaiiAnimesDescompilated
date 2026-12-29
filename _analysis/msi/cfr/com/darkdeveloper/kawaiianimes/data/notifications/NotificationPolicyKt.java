/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.SetsKt
 *  kotlin.text.StringsKt
 */
package com.darkdeveloper.kawaiianimes.data.notifications;

import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.text.StringsKt;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000\u001c\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\u001a\u0010\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u001a'\u0010\u0006\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\u0004\u00a2\u0006\u0002\u0010\n\u001a\u0010\u0010\u000b\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u0002\"\u0014\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\r"}, d2={"ACCOUNT_NOTIFICATION_TYPES", "", "", "notificationRequiresSession", "", "type", "shouldDeliverNotification", "activeUserId", "", "topicOwnedByActiveUser", "(Ljava/lang/String;Ljava/lang/Integer;Z)Z", "isAllowedExternalVideoUrl", "url", "KawaiiAnimesKMP:composeApp"})
public final class NotificationPolicyKt {
    private static final Set<String> ACCOUNT_NOTIFICATION_TYPES;

    private static boolean notificationRequiresSession(String type) {
        String string2;
        return CollectionsKt.contains((Iterable)ACCOUNT_NOTIFICATION_TYPES, (Object)string2);
    }

    /*
     * WARNING - void declaration
     */
    private static boolean shouldDeliverNotification(String type, Integer activeUserId, boolean topicOwnedByActiveUser) {
        void var2_2;
        void var1_1;
        String string2 = type;
        return !CollectionsKt.contains((Iterable)ACCOUNT_NOTIFICATION_TYPES, (Object)string2) || activeUserId != null && var1_1.intValue() > 0 && var2_2 != false;
    }

    public static final boolean isAllowedExternalVideoUrl(String url) {
        block4: {
            block3: {
                String string2;
                String string3 = url;
                if (string3 != null ? StringsKt.startsWith((String)string3, (String)"https://", (boolean)true) : false) break block3;
                String string4 = string2;
                boolean bl = string4 != null ? StringsKt.startsWith((String)string4, (String)"http://", (boolean)true) : false;
                if (!bl) break block4;
            }
            return true;
        }
        return false;
    }

    static {
        Object[] objectArray = new String[3];
        Object[] objectArray2 = objectArray;
        objectArray[0] = "new_episode";
        objectArray2[1] = "new_language";
        objectArray2[2] = "anime_language";
        ACCOUNT_NOTIFICATION_TYPES = SetsKt.setOf((Object[])objectArray2);
    }
}

