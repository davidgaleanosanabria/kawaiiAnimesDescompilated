package com.darkdeveloper.kawaiianimes.data.cast;

import java.net.URI;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: DlnaLoadErrorMessage.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/DlnaLoadErrorMessageKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¨\u0006\u0003"}, d2 = {"dlnaLoadErrorMessage", "", "error", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension({"SMAP\nDlnaLoadErrorMessage.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DlnaLoadErrorMessage.kt\ncom/darkdeveloper/kawaiianimes/data/cast/DlnaLoadErrorMessageKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,15:1\n1#2:16\n*E\n"})
public final class DlnaLoadErrorMessageKt {
    public static final String dlnaLoadErrorMessage(String error) {
        Intrinsics.checkNotNullParameter(error, "error");
        return "DLNA: " + StringsKt.trim(new Regex("(?im)(\\b(?:authorization|cookie|set-cookie)[ \\t]*:[ \\t]*)[^\\r\\n]*").replace(new Regex("(?i)\\b(?:https?|rtsp)://[^\\s<>\"']+").replace(error, DlnaLoadErrorMessageKt::dlnaLoadErrorMessage$lambda$0), "$1[oculto]")).toString();
    }

    private static final CharSequence dlnaLoadErrorMessage$lambda$0(MatchResult match) {
        Object obj;
        Intrinsics.checkNotNullParameter(match, "match");
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.constructor-impl(new URI(match.getValue()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        URI uri = (URI) (Result.isFailure-impl(obj) ? null : obj);
        String host = uri != null ? uri.getHost() : null;
        if (uri == null || host == null) {
            return "[URL oculta]";
        }
        return uri.getScheme() + "://" + host + (uri.getPort() >= 0 ? ":" + uri.getPort() : "") + "/[URL oculta]";
    }
}
