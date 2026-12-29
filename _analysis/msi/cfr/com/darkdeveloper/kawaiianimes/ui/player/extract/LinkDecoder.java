/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.ui.player.extract;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.utils.NativeProtection;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u00c7\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005J\u0018\u0010\u0007\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\t\u001a\u00020\u0005\u00ca\u0001\f\b\u000b\u0012\b\b\f\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\n"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/extract/LinkDecoder;", "", "<init>", "()V", "unswapId", "", "mixedId", "buildEmbedUrl", "serverEmbed", "link", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class LinkDecoder {
    public static final LinkDecoder INSTANCE = new LinkDecoder();
    @JvmField
    private static int $stable;

    private LinkDecoder() {
    }

    private static String unswapId(String mixedId) {
        String string2;
        Intrinsics.checkNotNullParameter((Object)mixedId, (String)"mixedId");
        return NativeProtection.INSTANCE.decodeProtectedId(string2);
    }

    /*
     * WARNING - void declaration
     */
    public static String buildEmbedUrl(String serverEmbed, String link) {
        void var1_1;
        String string2;
        Intrinsics.checkNotNullParameter((Object)link, (String)"link");
        return NativeProtection.INSTANCE.preparePlayback(string2, (String)var1_1);
    }
}

