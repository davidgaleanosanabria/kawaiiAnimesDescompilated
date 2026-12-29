/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.MatchResult
 *  kotlin.text.Regex
 *  kotlin.text.StringsKt
 */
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

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0000\u00a8\u0006\u0003"}, d2={"dlnaLoadErrorMessage", "", "error", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension(value={"SMAP\nDlnaLoadErrorMessage.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DlnaLoadErrorMessage.kt\ncom/darkdeveloper/kawaiianimes/data/cast/DlnaLoadErrorMessageKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,15:1\n1#2:16\n*E\n"})
public final class DlnaLoadErrorMessageKt {
    public static final String dlnaLoadErrorMessage(String error) {
        CharSequence charSequence;
        Intrinsics.checkNotNullParameter((Object)error, (String)"error");
        charSequence = charSequence;
        Regex regex = new Regex("(?i)\\b(?:https?|rtsp)://[^\\s<>\"']+");
        Object object = DlnaLoadErrorMessageKt::dlnaLoadErrorMessage$lambda$0;
        charSequence = regex.replace(charSequence, object);
        regex = new Regex("(?im)(\\b(?:authorization|cookie|set-cookie)[ \\t]*:[ \\t]*)[^\\r\\n]*");
        object = "$1[oculto]";
        charSequence = regex.replace(charSequence, (String)object);
        return "DLNA: " + ((Object)StringsKt.trim((CharSequence)charSequence)).toString();
    }

    private static final CharSequence dlnaLoadErrorMessage$lambda$0(MatchResult match2) {
        URI uRI;
        String host;
        Object object;
        Intrinsics.checkNotNullParameter((Object)match2, (String)"match");
        try {
            object = Result.constructor-impl((Object)new URI(match2.getValue()));
        }
        catch (Throwable match2) {
            object = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)match2));
        }
        URI uri = (URI)(Result.isFailure-impl((Object)object) ? null : object);
        String string2 = host = uri != null ? uri.getHost() : null;
        if (uri == null || host == null) {
            return "[URL oculta]";
        }
        return uri.getScheme() + "://" + (String)object + (String)(uri.getPort() >= 0 ? ":" + uRI.getPort() : "") + "/[URL oculta]";
    }
}

