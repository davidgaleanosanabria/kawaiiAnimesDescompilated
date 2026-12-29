/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.text.StringsKt
 */
package com.darkdeveloper.kawaiianimes.ui.player.extract;

import com.darkdeveloper.kawaiianimes.ui.player.extract.ExtractionErrorType;
import com.darkdeveloper.kawaiianimes.ui.player.extract.ExtractionResult;
import java.net.SocketTimeoutException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u00012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004\u00a8\u0006\u0005"}, d2={"classifyNetworkError", "Lcom/darkdeveloper/kawaiianimes/ui/player/extract/ExtractionResult$Error;", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "KawaiiAnimesKMP:composeApp"})
public final class ExtractionResultKt {
    /*
     * WARNING - void declaration
     */
    public static final ExtractionResult.Error classifyNetworkError(Exception e) {
        void var1_1;
        Object object;
        String message;
        Intrinsics.checkNotNullParameter((Object)e, (String)"e");
        String string2 = e.getMessage();
        if (string2 == null) {
            string2 = message = "Unknown error";
        }
        Object type = e instanceof SocketTimeoutException ? ExtractionErrorType.TIMEOUT : (StringsKt.contains((CharSequence)message, (CharSequence)"UnknownHost", (boolean)true) || StringsKt.contains((CharSequence)message, (CharSequence)"Unable to resolve", (boolean)true) || StringsKt.contains((CharSequence)message, (CharSequence)"No address associated", (boolean)true) || StringsKt.contains((CharSequence)message, (CharSequence)"Network is unreachable", (boolean)true) || StringsKt.contains((CharSequence)message, (CharSequence)"No route to host", (boolean)true) || StringsKt.contains((CharSequence)message, (CharSequence)"connect timed out", (boolean)true) || StringsKt.contains((CharSequence)message, (CharSequence)"failed to connect", (boolean)true) || StringsKt.contains((CharSequence)message, (CharSequence)"Connection refused", (boolean)true) || StringsKt.contains((CharSequence)message, (CharSequence)"Software caused connection abort", (boolean)true) || StringsKt.contains((CharSequence)message, (CharSequence)"unreachable", (boolean)true) ? ExtractionErrorType.SERVER_UNREACHABLE : ExtractionErrorType.SERVER_ERROR);
        return new ExtractionResult.Error((ExtractionErrorType)((Object)object), (String)var1_1);
    }
}

