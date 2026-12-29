/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 */
package com.darkdeveloper.kawaiianimes.domain.model;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.model.AppSettings;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u00c7\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\t\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u001e\u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0005J\u001e\u0010\r\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0005J\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\u000f2\u0006\u0010\u0010\u001a\u00020\u0005\u00ca\u0001\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0011"}, d2={"Lcom/darkdeveloper/kawaiianimes/domain/model/ServerAccessPolicy;", "", "<init>", "()V", "isPremiumServer", "", "serverName", "", "isServerEnabled", "isFallbackOnly", "isPlaybackServerAllowed", "isLoggedIn", "isPremium", "isServerAllowed", "availableSettingOptions", "", "canUsePremiumServer", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
@SourceDebugExtension(value={"SMAP\nServerAccessPolicy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ServerAccessPolicy.kt\ncom/darkdeveloper/kawaiianimes/domain/model/ServerAccessPolicy\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,36:1\n777#2:37\n873#2,2:38\n*S KotlinDebug\n*F\n+ 1 ServerAccessPolicy.kt\ncom/darkdeveloper/kawaiianimes/domain/model/ServerAccessPolicy\n*L\n32#1:37\n32#1:38,2\n*E\n"})
public final class ServerAccessPolicy {
    public static final ServerAccessPolicy INSTANCE = new ServerAccessPolicy();
    @JvmField
    private static int $stable;

    private ServerAccessPolicy() {
    }

    public static boolean isPremiumServer(String serverName) {
        String string2;
        Intrinsics.checkNotNullParameter((Object)serverName, (String)"serverName");
        return StringsKt.equals((String)((Object)StringsKt.trim((CharSequence)string2)).toString(), (String)"Gamma", (boolean)true);
    }

    /*
     * WARNING - void declaration
     */
    public final boolean isServerEnabled(String serverName) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)serverName, (String)"serverName");
        return !ServerAccessPolicy.isPremiumServer((String)var1_1);
    }

    public static boolean isFallbackOnly(String serverName) {
        String string2;
        Intrinsics.checkNotNullParameter((Object)serverName, (String)"serverName");
        return StringsKt.equals((String)((Object)StringsKt.trim((CharSequence)string2)).toString(), (String)"Gamma", (boolean)true);
    }

    /*
     * WARNING - void declaration
     */
    public final boolean isPlaybackServerAllowed(String serverName, boolean isLoggedIn, boolean isPremium2) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)serverName, (String)"serverName");
        return ServerAccessPolicy.isFallbackOnly(serverName) || this.isServerAllowed((String)var1_1, (boolean)var2_2, (boolean)var3_3);
    }

    /*
     * WARNING - void declaration
     */
    public final boolean isServerAllowed(String serverName, boolean isLoggedIn, boolean isPremium2) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)serverName, (String)"serverName");
        return this.isServerEnabled(serverName) && (!ServerAccessPolicy.isPremiumServer((String)var1_1) || var2_2 != false && var3_3 != false);
    }

    /*
     * WARNING - void declaration
     */
    public static List<String> availableSettingOptions(boolean canUsePremiumServer) {
        void var2_2;
        Object object = AppSettings.Companion.getSERVER_OPTIONS();
        Collection destination$iv$iv = new ArrayList();
        object = object.iterator();
        while (object.hasNext()) {
            void var3_3;
            Object element$iv$iv = object.next();
            String it = (String)element$iv$iv;
            boolean bl = canUsePremiumServer;
            if (!INSTANCE.isServerAllowed(it, bl, bl)) continue;
            destination$iv$iv.add(var3_3);
        }
        return (List)var2_2;
    }
}

