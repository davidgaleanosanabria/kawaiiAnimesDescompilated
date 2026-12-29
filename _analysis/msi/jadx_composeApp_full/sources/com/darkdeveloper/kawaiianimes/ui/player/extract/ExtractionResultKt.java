package com.darkdeveloper.kawaiianimes.ui.player.extract;

import java.net.SocketTimeoutException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ExtractionResult.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/extract/ExtractionResultKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u00012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¨\u0006\u0005"}, d2 = {"classifyNetworkError", "Lcom/darkdeveloper/kawaiianimes/ui/player/extract/ExtractionResult$Error;", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "KawaiiAnimesKMP:composeApp"})
public final class ExtractionResultKt {
    public static final ExtractionResult.Error classifyNetworkError(Exception e) {
        ExtractionErrorType extractionErrorType;
        Intrinsics.checkNotNullParameter(e, "e");
        String message = e.getMessage();
        if (message == null) {
            message = "Unknown error";
        }
        String message2 = message;
        if (e instanceof SocketTimeoutException) {
            extractionErrorType = ExtractionErrorType.TIMEOUT;
        } else if (StringsKt.contains(message2, "UnknownHost", true) || StringsKt.contains(message2, "Unable to resolve", true) || StringsKt.contains(message2, "No address associated", true) || StringsKt.contains(message2, "Network is unreachable", true) || StringsKt.contains(message2, "No route to host", true) || StringsKt.contains(message2, "connect timed out", true) || StringsKt.contains(message2, "failed to connect", true) || StringsKt.contains(message2, "Connection refused", true) || StringsKt.contains(message2, "Software caused connection abort", true) || StringsKt.contains(message2, "unreachable", true)) {
            extractionErrorType = ExtractionErrorType.SERVER_UNREACHABLE;
        } else {
            extractionErrorType = ExtractionErrorType.SERVER_ERROR;
        }
        ExtractionErrorType type = extractionErrorType;
        return new ExtractionResult.Error(type, message2);
    }
}
