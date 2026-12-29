package com.darkdeveloper.kawaiianimes.data.remote.logging;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;

/* JADX INFO: compiled from: SafeNetworkLogging.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/remote/logging/SafeNetworkLoggingKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0000\u001a\u0010\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0000\"\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"sanitizeNetworkLog", "", "message", "sanitizeReleaseLog", "SENSITIVE_HEADER", "Lkotlin/text/Regex;", "BEARER_TOKEN", "SENSITIVE_JSON_VALUE", "URL_WITH_QUERY", "COMPLETE_URL", "KawaiiAnimesKMP:composeApp"})
public final class SafeNetworkLoggingKt {
    private static final Regex SENSITIVE_HEADER = new Regex("(?im)^(Authorization|Proxy-Authorization|Cookie|Set-Cookie):\\s*.*$");
    private static final Regex BEARER_TOKEN = new Regex("(?i)Bearer\\s+[^\\s,]+");
    private static final Regex SENSITIVE_JSON_VALUE = new Regex("(?i)(\\\"(?:token|password|email|video_url|videoUrl)\\\"\\s*:\\s*\\\")([^\\\"]*)(\\\")");
    private static final Regex URL_WITH_QUERY = new Regex("(https?://[^\\s?]+)\\?[^\\s]+");
    private static final Regex COMPLETE_URL = new Regex("(https?://)([^/\\s?]+)[^\\s]*");

    public static final String sanitizeNetworkLog(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        String sanitized = SENSITIVE_HEADER.replace(message, SafeNetworkLoggingKt::sanitizeNetworkLog$lambda$0);
        return URL_WITH_QUERY.replace(SENSITIVE_JSON_VALUE.replace(BEARER_TOKEN.replace(sanitized, "Bearer [redacted]"), SafeNetworkLoggingKt::sanitizeNetworkLog$lambda$1), SafeNetworkLoggingKt::sanitizeNetworkLog$lambda$2);
    }

    private static final CharSequence sanitizeNetworkLog$lambda$0(MatchResult match) {
        Intrinsics.checkNotNullParameter(match, "match");
        return match.getGroupValues().get(1) + ": [redacted]";
    }

    private static final CharSequence sanitizeNetworkLog$lambda$1(MatchResult match) {
        Intrinsics.checkNotNullParameter(match, "match");
        return match.getGroupValues().get(1) + "[redacted]" + match.getGroupValues().get(3);
    }

    private static final CharSequence sanitizeNetworkLog$lambda$2(MatchResult match) {
        Intrinsics.checkNotNullParameter(match, "match");
        return match.getGroupValues().get(1) + "?[redacted]";
    }

    public static final String sanitizeReleaseLog(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        return COMPLETE_URL.replace(sanitizeNetworkLog(message), SafeNetworkLoggingKt::sanitizeReleaseLog$lambda$0);
    }

    private static final CharSequence sanitizeReleaseLog$lambda$0(MatchResult match) {
        Intrinsics.checkNotNullParameter(match, "match");
        return match.getGroupValues().get(1) + match.getGroupValues().get(2) + "/[redacted]";
    }
}
