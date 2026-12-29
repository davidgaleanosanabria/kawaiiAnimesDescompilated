/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.text.MatchResult
 *  kotlin.text.Regex
 */
package com.darkdeveloper.kawaiianimes.data.remote.logging;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0000\u001a\u0010\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0000\"\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\n"}, d2={"sanitizeNetworkLog", "", "message", "sanitizeReleaseLog", "SENSITIVE_HEADER", "Lkotlin/text/Regex;", "BEARER_TOKEN", "SENSITIVE_JSON_VALUE", "URL_WITH_QUERY", "COMPLETE_URL", "KawaiiAnimesKMP:composeApp"})
public final class SafeNetworkLoggingKt {
    private static final Regex SENSITIVE_HEADER = new Regex("(?im)^(Authorization|Proxy-Authorization|Cookie|Set-Cookie):\\s*.*$");
    private static final Regex BEARER_TOKEN = new Regex("(?i)Bearer\\s+[^\\s,]+");
    private static final Regex SENSITIVE_JSON_VALUE = new Regex("(?i)(\\\"(?:token|password|email|video_url|videoUrl)\\\"\\s*:\\s*\\\")([^\\\"]*)(\\\")");
    private static final Regex URL_WITH_QUERY = new Regex("(https?://[^\\s?]+)\\?[^\\s]+");
    private static final Regex COMPLETE_URL = new Regex("(https?://)([^/\\s?]+)[^\\s]*");

    public static final String sanitizeNetworkLog(String message) {
        String string2;
        Intrinsics.checkNotNullParameter((Object)message, (String)"message");
        String sanitized = SENSITIVE_HEADER.replace((CharSequence)message, SafeNetworkLoggingKt::sanitizeNetworkLog$lambda$0);
        sanitized = BEARER_TOKEN.replace((CharSequence)sanitized, "Bearer [redacted]");
        sanitized = SENSITIVE_JSON_VALUE.replace((CharSequence)sanitized, SafeNetworkLoggingKt::sanitizeNetworkLog$lambda$1);
        return URL_WITH_QUERY.replace((CharSequence)string2, SafeNetworkLoggingKt::sanitizeNetworkLog$lambda$2);
    }

    public static final String sanitizeReleaseLog(String message) {
        String string2;
        Intrinsics.checkNotNullParameter((Object)message, (String)"message");
        return COMPLETE_URL.replace((CharSequence)SafeNetworkLoggingKt.sanitizeNetworkLog(string2), SafeNetworkLoggingKt::sanitizeReleaseLog$lambda$0);
    }

    private static final CharSequence sanitizeNetworkLog$lambda$0(MatchResult match) {
        MatchResult matchResult;
        Intrinsics.checkNotNullParameter((Object)match, (String)"match");
        return matchResult.getGroupValues().get(1) + ": [redacted]";
    }

    private static final CharSequence sanitizeNetworkLog$lambda$1(MatchResult match) {
        MatchResult matchResult;
        Intrinsics.checkNotNullParameter((Object)match, (String)"match");
        return match.getGroupValues().get(1) + "[redacted]" + matchResult.getGroupValues().get(3);
    }

    private static final CharSequence sanitizeNetworkLog$lambda$2(MatchResult match) {
        MatchResult matchResult;
        Intrinsics.checkNotNullParameter((Object)match, (String)"match");
        return matchResult.getGroupValues().get(1) + "?[redacted]";
    }

    private static final CharSequence sanitizeReleaseLog$lambda$0(MatchResult match) {
        MatchResult matchResult;
        Intrinsics.checkNotNullParameter((Object)match, (String)"match");
        return match.getGroupValues().get(1) + matchResult.getGroupValues().get(2) + "/[redacted]";
    }
}

