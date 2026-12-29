package com.darkdeveloper.kawaiianimes.domain.model;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ServerAccessPolicy.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/model/ServerAccessPolicy.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\t\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u001e\u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0005J\u001e\u0010\r\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0005J\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\u000f2\u0006\u0010\u0010\u001a\u00020\u0005Ê\u0001\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0011"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/domain/model/ServerAccessPolicy;", "", "<init>", "()V", "isPremiumServer", "", "serverName", "", "isServerEnabled", "isFallbackOnly", "isPlaybackServerAllowed", "isLoggedIn", "isPremium", "isServerAllowed", "availableSettingOptions", "", "canUsePremiumServer", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nServerAccessPolicy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ServerAccessPolicy.kt\ncom/darkdeveloper/kawaiianimes/domain/model/ServerAccessPolicy\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,36:1\n777#2:37\n873#2,2:38\n*S KotlinDebug\n*F\n+ 1 ServerAccessPolicy.kt\ncom/darkdeveloper/kawaiianimes/domain/model/ServerAccessPolicy\n*L\n32#1:37\n32#1:38,2\n*E\n"})
public final class ServerAccessPolicy {
    public static final ServerAccessPolicy INSTANCE = new ServerAccessPolicy();

    @JvmField
    private static int $stable;

    private ServerAccessPolicy() {
    }

    public static boolean isPremiumServer(String serverName) {
        Intrinsics.checkNotNullParameter(serverName, "serverName");
        return StringsKt.equals(StringsKt.trim(serverName).toString(), "Gamma", true);
    }

    public final boolean isServerEnabled(String serverName) {
        Intrinsics.checkNotNullParameter(serverName, "serverName");
        return !isPremiumServer(serverName);
    }

    public static boolean isFallbackOnly(String serverName) {
        Intrinsics.checkNotNullParameter(serverName, "serverName");
        return StringsKt.equals(StringsKt.trim(serverName).toString(), "Gamma", true);
    }

    public final boolean isPlaybackServerAllowed(String serverName, boolean isLoggedIn, boolean isPremium) {
        Intrinsics.checkNotNullParameter(serverName, "serverName");
        return isFallbackOnly(serverName) || isServerAllowed(serverName, isLoggedIn, isPremium);
    }

    public final boolean isServerAllowed(String serverName, boolean isLoggedIn, boolean isPremium) {
        Intrinsics.checkNotNullParameter(serverName, "serverName");
        if (!isServerEnabled(serverName)) {
            return false;
        }
        if (isPremiumServer(serverName)) {
            return isLoggedIn && isPremium;
        }
        return true;
    }

    public static List<String> availableSettingOptions(boolean canUsePremiumServer) {
        AppSettings.Companion companion = AppSettings.INSTANCE;
        Iterable $this$filterTo$iv$iv = AppSettings.Companion.getSERVER_OPTIONS();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filterTo$iv$iv) {
            String it = (String) element$iv$iv;
            if (INSTANCE.isServerAllowed(it, canUsePremiumServer, canUsePremiumServer)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        return (List) destination$iv$iv;
    }
}
