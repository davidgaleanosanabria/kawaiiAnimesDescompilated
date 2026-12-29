package com.darkdeveloper.kawaiianimes.data.network;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: StreamingRequestPolicy.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/network/StreamingRequestPolicy.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0010%\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J2\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000eJ6\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\t2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u000eJ:\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\t2\u0006\u0010\u0013\u001a\u00020\u00052\u0014\b\u0002\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\t2\b\b\u0002\u0010\r\u001a\u00020\u000eJB\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\t2\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00182\u0014\b\u0002\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\t2\b\b\u0002\u0010\r\u001a\u00020\u000eJB\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\t2\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00182\u0014\b\u0002\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\t2\b\b\u0002\u0010\r\u001a\u00020\u000eJ\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001b\u001a\u00020\u0005J\u000e\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u0005J8\u0010\u001d\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u001ej\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005`\u001f2\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\tH\u0002J(\u0010!\u001a\u00020\"*\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050#2\u0006\u0010$\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u0005H\u0002J(\u0010&\u001a\u00020\"*\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050#2\u0006\u0010$\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u0005H\u0002J\u0010\u0010'\u001a\u00020\u00052\u0006\u0010$\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000Ê\u0001\f\b)\u0012\b\b*\u0012\u0004\b\u0003\u0010\u0002¨\u0006("}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/network/StreamingRequestPolicy;", "", "<init>", "()V", "MOBILE_USER_AGENT", "", "DESKTOP_USER_AGENT", "ACCEPT_LANGUAGE", "embedHeaders", "", "refererUrl", "isIframe", "", "profile", "Lcom/darkdeveloper/kawaiianimes/data/network/StreamingClientProfile;", "apiHeaders", "originUrl", "accept", "playbackHeaders", "streamUrl", "extractedHeaders", "playbackResourceHeaders", "resourceUrl", "kind", "Lcom/darkdeveloper/kawaiianimes/data/network/StreamingResourceKind;", "downloadHeaders", "originOf", "url", "classifyHlsResource", "normalized", "Ljava/util/LinkedHashMap;", "Lkotlin/collections/LinkedHashMap;", "headers", "putIfMissing", "", "", "name", "value", "putCanonical", "canonicalName", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nStreamingRequestPolicy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StreamingRequestPolicy.kt\ncom/darkdeveloper/kawaiianimes/data/network/StreamingRequestPolicy\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,154:1\n1#2:155\n221#3,2:156\n3076#4,3:158\n296#4,2:161\n*S KotlinDebug\n*F\n+ 1 StreamingRequestPolicy.kt\ncom/darkdeveloper/kawaiianimes/data/network/StreamingRequestPolicy\n*L\n129#1:156,2\n133#1:158,3\n137#1:161,2\n*E\n"})
public final class StreamingRequestPolicy {
    public static final StreamingRequestPolicy INSTANCE = new StreamingRequestPolicy();
    private static String MOBILE_USER_AGENT = "Mozilla/5.0 (iPhone; CPU iPhone OS 16_6 like Mac OS X) AppleWebKit/605.1.15 (KHTML like Gecko) Version/16.6 Mobile/15E148 Safari/604.1";
    private static String DESKTOP_USER_AGENT = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36";
    private static String ACCEPT_LANGUAGE = "es-419,es;q=0.9,en;q=0.8";

    @JvmField
    private static int $stable;

    private StreamingRequestPolicy() {
    }

    public static /* synthetic */ Map embedHeaders$default$5b8b2a4(StreamingRequestPolicy streamingRequestPolicy, String str, boolean z, StreamingClientProfile streamingClientProfile, int i) {
        StreamingClientProfile streamingClientProfile2 = StreamingClientProfile.MOBILE;
        Intrinsics.checkNotNullParameter(streamingClientProfile2, "profile");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        INSTANCE.putCanonical(linkedHashMap, "User-Agent", streamingClientProfile2.getUserAgent());
        INSTANCE.putCanonical(linkedHashMap, "Accept", "text/html,application/xhtml+xml,application/xml;q=0.9,image/webp,image/apng,*/*;q=0.8");
        INSTANCE.putCanonical(linkedHashMap, "Accept-Language", "es-419,es;q=0.9,en;q=0.8");
        INSTANCE.putCanonical(linkedHashMap, "Upgrade-Insecure-Requests", "1");
        if (z) {
            INSTANCE.putCanonical(linkedHashMap, "Sec-Fetch-Site", str != null ? "cross-site" : "none");
            INSTANCE.putCanonical(linkedHashMap, "Sec-Fetch-Mode", "navigate");
            INSTANCE.putCanonical(linkedHashMap, "Sec-Fetch-User", "?1");
            INSTANCE.putCanonical(linkedHashMap, "Sec-Fetch-Dest", "iframe");
        }
        if (str != null) {
            INSTANCE.putCanonical(linkedHashMap, "Referer", str);
        }
        return linkedHashMap;
    }

    private static Map<String, String> embedHeaders(String refererUrl, boolean isIframe, StreamingClientProfile profile) {
        Intrinsics.checkNotNullParameter(profile, "profile");
        LinkedHashMap $this$embedHeaders_u24lambda_u240 = new LinkedHashMap();
        INSTANCE.putCanonical($this$embedHeaders_u24lambda_u240, "User-Agent", profile.getUserAgent());
        INSTANCE.putCanonical($this$embedHeaders_u24lambda_u240, "Accept", "text/html,application/xhtml+xml,application/xml;q=0.9,image/webp,image/apng,*/*;q=0.8");
        INSTANCE.putCanonical($this$embedHeaders_u24lambda_u240, "Accept-Language", "es-419,es;q=0.9,en;q=0.8");
        INSTANCE.putCanonical($this$embedHeaders_u24lambda_u240, "Upgrade-Insecure-Requests", "1");
        if (isIframe) {
            INSTANCE.putCanonical($this$embedHeaders_u24lambda_u240, "Sec-Fetch-Site", refererUrl != null ? "cross-site" : "none");
            INSTANCE.putCanonical($this$embedHeaders_u24lambda_u240, "Sec-Fetch-Mode", "navigate");
            INSTANCE.putCanonical($this$embedHeaders_u24lambda_u240, "Sec-Fetch-User", "?1");
            INSTANCE.putCanonical($this$embedHeaders_u24lambda_u240, "Sec-Fetch-Dest", "iframe");
        }
        if (refererUrl != null) {
            INSTANCE.putCanonical($this$embedHeaders_u24lambda_u240, "Referer", refererUrl);
        }
        return $this$embedHeaders_u24lambda_u240;
    }

    public static /* synthetic */ Map apiHeaders$default$30020cfc(StreamingRequestPolicy streamingRequestPolicy, String str, String str2, String str3, StreamingClientProfile streamingClientProfile, int i) {
        StreamingClientProfile streamingClientProfile2 = StreamingClientProfile.MOBILE;
        Intrinsics.checkNotNullParameter(str, "refererUrl");
        Intrinsics.checkNotNullParameter(str2, "originUrl");
        Intrinsics.checkNotNullParameter(str3, "accept");
        Intrinsics.checkNotNullParameter(streamingClientProfile2, "profile");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        INSTANCE.putCanonical(linkedHashMap, "User-Agent", streamingClientProfile2.getUserAgent());
        INSTANCE.putCanonical(linkedHashMap, "Accept", str3);
        INSTANCE.putCanonical(linkedHashMap, "Accept-Language", "es-419,es;q=0.9,en;q=0.8");
        INSTANCE.putCanonical(linkedHashMap, "Referer", str);
        INSTANCE.putCanonical(linkedHashMap, "Origin", str2);
        INSTANCE.putCanonical(linkedHashMap, "Sec-Fetch-Site", "same-origin");
        INSTANCE.putCanonical(linkedHashMap, "Sec-Fetch-Mode", "cors");
        INSTANCE.putCanonical(linkedHashMap, "Sec-Fetch-Dest", "empty");
        return linkedHashMap;
    }

    private static Map<String, String> apiHeaders(String refererUrl, String originUrl, String accept, StreamingClientProfile profile) {
        Intrinsics.checkNotNullParameter(refererUrl, "refererUrl");
        Intrinsics.checkNotNullParameter(originUrl, "originUrl");
        Intrinsics.checkNotNullParameter(accept, "accept");
        Intrinsics.checkNotNullParameter(profile, "profile");
        LinkedHashMap $this$apiHeaders_u24lambda_u240 = new LinkedHashMap();
        INSTANCE.putCanonical($this$apiHeaders_u24lambda_u240, "User-Agent", profile.getUserAgent());
        INSTANCE.putCanonical($this$apiHeaders_u24lambda_u240, "Accept", accept);
        INSTANCE.putCanonical($this$apiHeaders_u24lambda_u240, "Accept-Language", "es-419,es;q=0.9,en;q=0.8");
        INSTANCE.putCanonical($this$apiHeaders_u24lambda_u240, "Referer", refererUrl);
        INSTANCE.putCanonical($this$apiHeaders_u24lambda_u240, "Origin", originUrl);
        INSTANCE.putCanonical($this$apiHeaders_u24lambda_u240, "Sec-Fetch-Site", "same-origin");
        INSTANCE.putCanonical($this$apiHeaders_u24lambda_u240, "Sec-Fetch-Mode", "cors");
        INSTANCE.putCanonical($this$apiHeaders_u24lambda_u240, "Sec-Fetch-Dest", "empty");
        return $this$apiHeaders_u24lambda_u240;
    }

    public final Map<String, String> playbackHeaders(String streamUrl, Map<String, String> extractedHeaders, StreamingClientProfile profile) {
        Intrinsics.checkNotNullParameter(streamUrl, "streamUrl");
        Intrinsics.checkNotNullParameter(extractedHeaders, "extractedHeaders");
        Intrinsics.checkNotNullParameter(profile, "profile");
        LinkedHashMap<String, String> linkedHashMapNormalized = normalized(extractedHeaders);
        INSTANCE.putCanonical(linkedHashMapNormalized, "User-Agent", profile.getUserAgent());
        INSTANCE.putIfMissing(linkedHashMapNormalized, "Referer", streamUrl);
        INSTANCE.putIfMissing(linkedHashMapNormalized, "Accept", "*/*");
        INSTANCE.putIfMissing(linkedHashMapNormalized, "Accept-Language", "es-419,es;q=0.9,en;q=0.8");
        INSTANCE.putIfMissing(linkedHashMapNormalized, "Sec-Fetch-Site", "cross-site");
        INSTANCE.putIfMissing(linkedHashMapNormalized, "Sec-Fetch-Mode", "cors");
        INSTANCE.putIfMissing(linkedHashMapNormalized, "Sec-Fetch-Dest", "video");
        return linkedHashMapNormalized;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static /* synthetic */ Map playbackResourceHeaders$default$18974999(StreamingRequestPolicy streamingRequestPolicy, String str, StreamingResourceKind streamingResourceKind, Map map, StreamingClientProfile streamingClientProfile, int i) {
        if ((i & 4) != 0) {
            map = MapsKt.emptyMap();
        }
        if ((i & 8) != 0) {
            streamingClientProfile = StreamingClientProfile.MOBILE;
        }
        return streamingRequestPolicy.playbackResourceHeaders(str, streamingResourceKind, map, streamingClientProfile);
    }

    public final Map<String, String> playbackResourceHeaders(String resourceUrl, StreamingResourceKind kind, Map<String, String> extractedHeaders, StreamingClientProfile profile) {
        Intrinsics.checkNotNullParameter(resourceUrl, "resourceUrl");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(extractedHeaders, "extractedHeaders");
        Intrinsics.checkNotNullParameter(profile, "profile");
        if (!((kind == StreamingResourceKind.EMBED || kind == StreamingResourceKind.API) ? false : true)) {
            throw new IllegalArgumentException("playbackResourceHeaders solo acepta recursos HLS".toString());
        }
        return playbackHeaders(resourceUrl, extractedHeaders, profile);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static /* synthetic */ Map downloadHeaders$default$18974999(StreamingRequestPolicy streamingRequestPolicy, String str, StreamingResourceKind streamingResourceKind, Map map, StreamingClientProfile streamingClientProfile, int i) {
        if ((i & 4) != 0) {
            map = MapsKt.emptyMap();
        }
        if ((i & 8) != 0) {
            streamingClientProfile = StreamingClientProfile.MOBILE;
        }
        return streamingRequestPolicy.downloadHeaders(str, streamingResourceKind, map, streamingClientProfile);
    }

    private static String originOf(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        MatchResult it = Regex.find$default(new Regex("^(https?)://([^/?#]+)", RegexOption.IGNORE_CASE), url, 0, 2, (Object) null);
        if (it == null) {
            return null;
        }
        String lowerCase = ((String) it.getGroupValues().get(1)).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase + "://" + it.getGroupValues().get(2);
    }

    private static StreamingResourceKind classifyHlsResource(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (StringsKt.contains(url, "key", true) || StringsKt.contains(url, "license", true)) {
            return StreamingResourceKind.ENCRYPTION_KEY;
        }
        if (StringsKt.endsWith(StringsKt.substringBefore$default(url, '?', (String) null, 2, (Object) null), ".m3u8", true)) {
            return StreamingResourceKind.QUALITY_PLAYLIST;
        }
        return StreamingResourceKind.SEGMENT;
    }

    private static LinkedHashMap<String, String> normalized(Map<String, String> headers) {
        LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<>();
        for (Map.Entry<String, String> entry : headers.entrySet()) {
            String name = entry.getKey();
            String value = entry.getValue();
            INSTANCE.putCanonical(linkedHashMap, canonicalName(name), value);
        }
        return linkedHashMap;
    }

    private final void putIfMissing(Map<String, String> map, String name, String value) {
        boolean z;
        Iterable $this$none$iv = map.keySet();
        if (!($this$none$iv instanceof Collection) || !((Collection) $this$none$iv).isEmpty()) {
            Iterator it = $this$none$iv.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (StringsKt.equals((String) it.next(), name, true)) {
                        z = false;
                        break;
                    }
                } else {
                    z = true;
                    break;
                }
            }
        } else {
            z = true;
            break;
        }
        if (z) {
            putCanonical(map, name, value);
        }
    }

    private final void putCanonical(Map<String, String> map, String name, String value) {
        Object obj;
        Iterator<T> it = map.keySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            Object element$iv = it.next();
            if (StringsKt.equals((String) element$iv, name, true)) {
                obj = element$iv;
                break;
            }
        }
        String p0 = (String) obj;
        if (p0 != null) {
            map.remove(p0);
        }
        map.put(canonicalName(name), value);
    }

    private static String canonicalName(String name) {
        if (StringsKt.equals(name, "user-agent", true)) {
            return "User-Agent";
        }
        if (StringsKt.equals(name, "referer", true) || StringsKt.equals(name, "referrer", true)) {
            return "Referer";
        }
        if (StringsKt.equals(name, "origin", true)) {
            return "Origin";
        }
        if (StringsKt.equals(name, "accept", true)) {
            return "Accept";
        }
        if (StringsKt.equals(name, "accept-language", true)) {
            return "Accept-Language";
        }
        if (StringsKt.equals(name, "sec-fetch-site", true)) {
            return "Sec-Fetch-Site";
        }
        if (StringsKt.equals(name, "sec-fetch-mode", true)) {
            return "Sec-Fetch-Mode";
        }
        if (StringsKt.equals(name, "sec-fetch-user", true)) {
            return "Sec-Fetch-User";
        }
        return StringsKt.equals(name, "sec-fetch-dest", true) ? "Sec-Fetch-Dest" : name;
    }

    public final Map<String, String> downloadHeaders(String resourceUrl, StreamingResourceKind kind, Map<String, String> extractedHeaders, StreamingClientProfile profile) {
        String str;
        Intrinsics.checkNotNullParameter(resourceUrl, "resourceUrl");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(extractedHeaders, "extractedHeaders");
        Intrinsics.checkNotNullParameter(profile, "profile");
        if (!((kind == StreamingResourceKind.EMBED || kind == StreamingResourceKind.API) ? false : true)) {
            throw new IllegalArgumentException("downloadHeaders solo acepta recursos HLS".toString());
        }
        LinkedHashMap<String, String> linkedHashMapNormalized = normalized(extractedHeaders);
        INSTANCE.putCanonical(linkedHashMapNormalized, "User-Agent", profile.getUserAgent());
        INSTANCE.putCanonical(linkedHashMapNormalized, "Referer", resourceUrl);
        Intrinsics.checkNotNullParameter(resourceUrl, "url");
        MatchResult matchResultFind$default = Regex.find$default(new Regex("^(https?)://([^/?#]+)", RegexOption.IGNORE_CASE), resourceUrl, 0, 2, (Object) null);
        if (matchResultFind$default != null) {
            String lowerCase = ((String) matchResultFind$default.getGroupValues().get(1)).toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            str = lowerCase + "://" + matchResultFind$default.getGroupValues().get(2);
        } else {
            str = null;
        }
        if (str != null) {
            String it = str;
            INSTANCE.putCanonical(linkedHashMapNormalized, "Origin", it);
        }
        INSTANCE.putIfMissing(linkedHashMapNormalized, "Accept", "*/*");
        INSTANCE.putIfMissing(linkedHashMapNormalized, "Accept-Language", "es-419,es;q=0.9,en;q=0.8");
        return linkedHashMapNormalized;
    }
}
