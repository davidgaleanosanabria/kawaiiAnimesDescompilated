/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.collections.MapsKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.Regex
 *  kotlin.text.RegexOption
 *  kotlin.text.StringsKt
 */
package com.darkdeveloper.kawaiianimes.data.network;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.data.network.StreamingClientProfile;
import com.darkdeveloper.kawaiianimes.data.network.StreamingResourceKind;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0010%\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u00c7\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J2\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000eJ6\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\t2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u000eJ:\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\t2\u0006\u0010\u0013\u001a\u00020\u00052\u0014\b\u0002\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\t2\b\b\u0002\u0010\r\u001a\u00020\u000eJB\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\t2\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00182\u0014\b\u0002\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\t2\b\b\u0002\u0010\r\u001a\u00020\u000eJB\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\t2\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00182\u0014\b\u0002\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\t2\b\b\u0002\u0010\r\u001a\u00020\u000eJ\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001b\u001a\u00020\u0005J\u000e\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u0005J8\u0010\u001d\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u001ej\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005`\u001f2\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\tH\u0002J(\u0010!\u001a\u00020\"*\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050#2\u0006\u0010$\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u0005H\u0002J(\u0010&\u001a\u00020\"*\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050#2\u0006\u0010$\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u0005H\u0002J\u0010\u0010'\u001a\u00020\u00052\u0006\u0010$\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000\u00ca\u0001\f\b)\u0012\b\b*\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006("}, d2={"Lcom/darkdeveloper/kawaiianimes/data/network/StreamingRequestPolicy;", "", "<init>", "()V", "MOBILE_USER_AGENT", "", "DESKTOP_USER_AGENT", "ACCEPT_LANGUAGE", "embedHeaders", "", "refererUrl", "isIframe", "", "profile", "Lcom/darkdeveloper/kawaiianimes/data/network/StreamingClientProfile;", "apiHeaders", "originUrl", "accept", "playbackHeaders", "streamUrl", "extractedHeaders", "playbackResourceHeaders", "resourceUrl", "kind", "Lcom/darkdeveloper/kawaiianimes/data/network/StreamingResourceKind;", "downloadHeaders", "originOf", "url", "classifyHlsResource", "normalized", "Ljava/util/LinkedHashMap;", "Lkotlin/collections/LinkedHashMap;", "headers", "putIfMissing", "", "", "name", "value", "putCanonical", "canonicalName", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
@SourceDebugExtension(value={"SMAP\nStreamingRequestPolicy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StreamingRequestPolicy.kt\ncom/darkdeveloper/kawaiianimes/data/network/StreamingRequestPolicy\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,154:1\n1#2:155\n221#3,2:156\n3076#4,3:158\n296#4,2:161\n*S KotlinDebug\n*F\n+ 1 StreamingRequestPolicy.kt\ncom/darkdeveloper/kawaiianimes/data/network/StreamingRequestPolicy\n*L\n129#1:156,2\n133#1:158,3\n137#1:161,2\n*E\n"})
public final class StreamingRequestPolicy {
    public static final StreamingRequestPolicy INSTANCE = new StreamingRequestPolicy();
    private static String MOBILE_USER_AGENT = "Mozilla/5.0 (iPhone; CPU iPhone OS 16_6 like Mac OS X) AppleWebKit/605.1.15 (KHTML like Gecko) Version/16.6 Mobile/15E148 Safari/604.1";
    private static String DESKTOP_USER_AGENT = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36";
    private static String ACCEPT_LANGUAGE = "es-419,es;q=0.9,en;q=0.8";
    @JvmField
    private static int $stable;

    private StreamingRequestPolicy() {
    }

    /*
     * WARNING - void declaration
     */
    private static Map<String, String> embedHeaders(String refererUrl, boolean isIframe, StreamingClientProfile profile) {
        LinkedHashMap linkedHashMap;
        block1: {
            String string2;
            void var1_1;
            void var2_2;
            Intrinsics.checkNotNullParameter((Object)((Object)profile), (String)"profile");
            LinkedHashMap $this$embedHeaders_u24lambda_u240 = linkedHashMap = new LinkedHashMap();
            INSTANCE.putCanonical($this$embedHeaders_u24lambda_u240, "User-Agent", var2_2.getUserAgent());
            INSTANCE.putCanonical($this$embedHeaders_u24lambda_u240, "Accept", "text/html,application/xhtml+xml,application/xml;q=0.9,image/webp,image/apng,*/*;q=0.8");
            INSTANCE.putCanonical($this$embedHeaders_u24lambda_u240, "Accept-Language", "es-419,es;q=0.9,en;q=0.8");
            INSTANCE.putCanonical($this$embedHeaders_u24lambda_u240, "Upgrade-Insecure-Requests", "1");
            if (var1_1 != false) {
                INSTANCE.putCanonical($this$embedHeaders_u24lambda_u240, "Sec-Fetch-Site", refererUrl != null ? "cross-site" : "none");
                INSTANCE.putCanonical($this$embedHeaders_u24lambda_u240, "Sec-Fetch-Mode", "navigate");
                INSTANCE.putCanonical($this$embedHeaders_u24lambda_u240, "Sec-Fetch-User", "?1");
                INSTANCE.putCanonical($this$embedHeaders_u24lambda_u240, "Sec-Fetch-Dest", "iframe");
            }
            String string3 = refererUrl;
            if (string3 == null) break block1;
            String it = string3;
            INSTANCE.putCanonical($this$embedHeaders_u24lambda_u240, "Referer", string2);
        }
        return linkedHashMap;
    }

    public static /* synthetic */ Map embedHeaders$default$5b8b2a4(StreamingRequestPolicy object, String string2, boolean bl, StreamingClientProfile object2, int n) {
        block1: {
            StreamingClientProfile streamingClientProfile = object2 = StreamingClientProfile.MOBILE;
            boolean bl2 = bl;
            object = string2;
            Intrinsics.checkNotNullParameter((Object)((Object)streamingClientProfile), (String)"profile");
            object2 = new LinkedHashMap();
            LinkedHashMap linkedHashMap = object2;
            INSTANCE.putCanonical(linkedHashMap, "User-Agent", streamingClientProfile.getUserAgent());
            INSTANCE.putCanonical(linkedHashMap, "Accept", "text/html,application/xhtml+xml,application/xml;q=0.9,image/webp,image/apng,*/*;q=0.8");
            INSTANCE.putCanonical(linkedHashMap, "Accept-Language", "es-419,es;q=0.9,en;q=0.8");
            INSTANCE.putCanonical(linkedHashMap, "Upgrade-Insecure-Requests", "1");
            if (bl2) {
                INSTANCE.putCanonical(linkedHashMap, "Sec-Fetch-Site", object != null ? "cross-site" : "none");
                INSTANCE.putCanonical(linkedHashMap, "Sec-Fetch-Mode", "navigate");
                INSTANCE.putCanonical(linkedHashMap, "Sec-Fetch-User", "?1");
                INSTANCE.putCanonical(linkedHashMap, "Sec-Fetch-Dest", "iframe");
            }
            Object object3 = object;
            if (object3 == null) break block1;
            object = object3;
            INSTANCE.putCanonical(linkedHashMap, "Referer", (String)object);
        }
        return (Map)object2;
    }

    /*
     * WARNING - void declaration
     */
    private static Map<String, String> apiHeaders(String refererUrl, String originUrl, String accept, StreamingClientProfile profile) {
        void var1_1;
        String string2;
        void var2_2;
        void var3_3;
        LinkedHashMap linkedHashMap;
        Intrinsics.checkNotNullParameter((Object)refererUrl, (String)"refererUrl");
        Intrinsics.checkNotNullParameter((Object)originUrl, (String)"originUrl");
        Intrinsics.checkNotNullParameter((Object)accept, (String)"accept");
        Intrinsics.checkNotNullParameter((Object)((Object)profile), (String)"profile");
        LinkedHashMap $this$apiHeaders_u24lambda_u240 = linkedHashMap = new LinkedHashMap();
        INSTANCE.putCanonical($this$apiHeaders_u24lambda_u240, "User-Agent", var3_3.getUserAgent());
        INSTANCE.putCanonical($this$apiHeaders_u24lambda_u240, "Accept", (String)var2_2);
        INSTANCE.putCanonical($this$apiHeaders_u24lambda_u240, "Accept-Language", "es-419,es;q=0.9,en;q=0.8");
        INSTANCE.putCanonical($this$apiHeaders_u24lambda_u240, "Referer", string2);
        INSTANCE.putCanonical($this$apiHeaders_u24lambda_u240, "Origin", (String)var1_1);
        INSTANCE.putCanonical($this$apiHeaders_u24lambda_u240, "Sec-Fetch-Site", "same-origin");
        INSTANCE.putCanonical($this$apiHeaders_u24lambda_u240, "Sec-Fetch-Mode", "cors");
        INSTANCE.putCanonical($this$apiHeaders_u24lambda_u240, "Sec-Fetch-Dest", "empty");
        return linkedHashMap;
    }

    public static /* synthetic */ Map apiHeaders$default$30020cfc(StreamingRequestPolicy object, String string2, String string3, String object2, StreamingClientProfile object3, int n) {
        object3 = StreamingClientProfile.MOBILE;
        String string4 = string2;
        String string5 = string3;
        String string6 = object2;
        object2 = object3;
        string3 = string6;
        string2 = string5;
        object = string4;
        Intrinsics.checkNotNullParameter((Object)string4, (String)"refererUrl");
        Intrinsics.checkNotNullParameter((Object)string2, (String)"originUrl");
        Intrinsics.checkNotNullParameter((Object)string3, (String)"accept");
        Intrinsics.checkNotNullParameter((Object)object2, (String)"profile");
        object3 = new LinkedHashMap();
        LinkedHashMap linkedHashMap = object3;
        INSTANCE.putCanonical(linkedHashMap, "User-Agent", ((StreamingClientProfile)((Object)object2)).getUserAgent());
        INSTANCE.putCanonical(linkedHashMap, "Accept", string3);
        INSTANCE.putCanonical(linkedHashMap, "Accept-Language", "es-419,es;q=0.9,en;q=0.8");
        INSTANCE.putCanonical(linkedHashMap, "Referer", (String)object);
        INSTANCE.putCanonical(linkedHashMap, "Origin", string2);
        INSTANCE.putCanonical(linkedHashMap, "Sec-Fetch-Site", "same-origin");
        INSTANCE.putCanonical(linkedHashMap, "Sec-Fetch-Mode", "cors");
        INSTANCE.putCanonical(linkedHashMap, "Sec-Fetch-Dest", "empty");
        return (Map)object3;
    }

    /*
     * WARNING - void declaration
     */
    public final Map<String, String> playbackHeaders(String streamUrl, Map<String, String> extractedHeaders, StreamingClientProfile profile) {
        void var1_1;
        void var3_3;
        LinkedHashMap<String, String> linkedHashMap;
        Intrinsics.checkNotNullParameter((Object)streamUrl, (String)"streamUrl");
        Intrinsics.checkNotNullParameter(extractedHeaders, (String)"extractedHeaders");
        Intrinsics.checkNotNullParameter((Object)((Object)profile), (String)"profile");
        LinkedHashMap<String, String> $this$playbackHeaders_u24lambda_u240 = linkedHashMap = StreamingRequestPolicy.normalized((Map<String, String>)linkedHashMap);
        INSTANCE.putCanonical((Map<String, String>)$this$playbackHeaders_u24lambda_u240, "User-Agent", var3_3.getUserAgent());
        INSTANCE.putIfMissing((Map<String, String>)$this$playbackHeaders_u24lambda_u240, "Referer", (String)var1_1);
        INSTANCE.putIfMissing((Map<String, String>)$this$playbackHeaders_u24lambda_u240, "Accept", "*/*");
        INSTANCE.putIfMissing((Map<String, String>)$this$playbackHeaders_u24lambda_u240, "Accept-Language", "es-419,es;q=0.9,en;q=0.8");
        INSTANCE.putIfMissing((Map<String, String>)$this$playbackHeaders_u24lambda_u240, "Sec-Fetch-Site", "cross-site");
        INSTANCE.putIfMissing((Map<String, String>)$this$playbackHeaders_u24lambda_u240, "Sec-Fetch-Mode", "cors");
        INSTANCE.putIfMissing((Map<String, String>)$this$playbackHeaders_u24lambda_u240, "Sec-Fetch-Dest", "video");
        return linkedHashMap;
    }

    public static /* synthetic */ Map playbackHeaders$default$3a969b4b(StreamingRequestPolicy streamingRequestPolicy, String string2, Map map2, StreamingClientProfile streamingClientProfile, int n) {
        streamingClientProfile = StreamingClientProfile.MOBILE;
        return streamingRequestPolicy.playbackHeaders(string2, map2, streamingClientProfile);
    }

    /*
     * WARNING - void declaration
     */
    public final Map<String, String> playbackResourceHeaders(String resourceUrl, StreamingResourceKind kind, Map<String, String> extractedHeaders, StreamingClientProfile profile) {
        void var3_3;
        void var1_1;
        void var2_2;
        Intrinsics.checkNotNullParameter((Object)resourceUrl, (String)"resourceUrl");
        Intrinsics.checkNotNullParameter((Object)((Object)kind), (String)"kind");
        Intrinsics.checkNotNullParameter(extractedHeaders, (String)"extractedHeaders");
        Intrinsics.checkNotNullParameter((Object)((Object)profile), (String)"profile");
        if (!(kind != StreamingResourceKind.EMBED && var2_2 != StreamingResourceKind.API)) {
            resourceUrl = "playbackResourceHeaders solo acepta recursos HLS";
            throw new IllegalArgumentException(resourceUrl.toString());
        }
        return this.playbackHeaders((String)var1_1, (Map<String, String>)var3_3, profile);
    }

    private static /* synthetic */ Map playbackResourceHeaders$default$18974999(StreamingRequestPolicy streamingRequestPolicy, String string2, StreamingResourceKind streamingResourceKind, Map map2, StreamingClientProfile streamingClientProfile, int n) {
        if ((n & 4) != 0) {
            map2 = MapsKt.emptyMap();
        }
        if ((n & 8) != 0) {
            streamingClientProfile = StreamingClientProfile.MOBILE;
        }
        return streamingRequestPolicy.playbackResourceHeaders(string2, streamingResourceKind, map2, streamingClientProfile);
    }

    /*
     * WARNING - void declaration
     */
    public final Map<String, String> downloadHeaders(String resourceUrl, StreamingResourceKind kind, Map<String, String> extractedHeaders, StreamingClientProfile profile) {
        void var3_3;
        String string2;
        LinkedHashMap<String, String> linkedHashMap;
        Intrinsics.checkNotNullParameter((Object)resourceUrl, (String)"resourceUrl");
        Intrinsics.checkNotNullParameter((Object)((Object)kind), (String)"kind");
        Intrinsics.checkNotNullParameter(extractedHeaders, (String)"extractedHeaders");
        Intrinsics.checkNotNullParameter((Object)((Object)profile), (String)"profile");
        if (!(kind != StreamingResourceKind.EMBED && linkedHashMap != StreamingResourceKind.API)) {
            extractedHeaders = "downloadHeaders solo acepta recursos HLS";
            throw new IllegalArgumentException(extractedHeaders.toString());
        }
        LinkedHashMap<String, String> $this$downloadHeaders_u24lambda_u241 = linkedHashMap = StreamingRequestPolicy.normalized(extractedHeaders);
        INSTANCE.putCanonical((Map<String, String>)$this$downloadHeaders_u24lambda_u241, "User-Agent", profile.getUserAgent());
        INSTANCE.putCanonical((Map<String, String>)$this$downloadHeaders_u24lambda_u241, "Referer", resourceUrl);
        Intrinsics.checkNotNullParameter((Object)resourceUrl, (String)"url");
        resourceUrl = Regex.find$default((Regex)new Regex("^(https?)://([^/?#]+)", RegexOption.IGNORE_CASE), (CharSequence)resourceUrl, (int)0, (int)2, null);
        if (resourceUrl != null) {
            String string3 = ((String)resourceUrl.getGroupValues().get(1)).toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue((Object)string3, (String)"toLowerCase(...)");
            string2 = string3 + "://" + resourceUrl.getGroupValues().get(2);
        } else {
            string2 = null;
        }
        if (string2 != null) {
            void var1_1;
            String it = string2;
            INSTANCE.putCanonical((Map<String, String>)$this$downloadHeaders_u24lambda_u241, "Origin", (String)var1_1);
        }
        INSTANCE.putIfMissing((Map<String, String>)$this$downloadHeaders_u24lambda_u241, "Accept", "*/*");
        INSTANCE.putIfMissing((Map)var3_3, "Accept-Language", "es-419,es;q=0.9,en;q=0.8");
        return linkedHashMap;
    }

    private static /* synthetic */ Map downloadHeaders$default$18974999(StreamingRequestPolicy streamingRequestPolicy, String string2, StreamingResourceKind streamingResourceKind, Map map2, StreamingClientProfile streamingClientProfile, int n) {
        if ((n & 4) != 0) {
            map2 = MapsKt.emptyMap();
        }
        if ((n & 8) != 0) {
            streamingClientProfile = StreamingClientProfile.MOBILE;
        }
        return streamingRequestPolicy.downloadHeaders(string2, streamingResourceKind, map2, streamingClientProfile);
    }

    private static String originOf(String url) {
        Intrinsics.checkNotNullParameter((Object)url, (String)"url");
        url = Regex.find$default((Regex)new Regex("^(https?)://([^/?#]+)", RegexOption.IGNORE_CASE), (CharSequence)url, (int)0, (int)2, null);
        if (url != null) {
            String string2;
            String it = url;
            String string3 = ((String)it.getGroupValues().get(1)).toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue((Object)string3, (String)"toLowerCase(...)");
            return string3 + "://" + string2.getGroupValues().get(2);
        }
        return null;
    }

    private static StreamingResourceKind classifyHlsResource(String url) {
        String string2;
        Intrinsics.checkNotNullParameter((Object)url, (String)"url");
        if (StringsKt.contains((CharSequence)url, (CharSequence)"key", (boolean)true) || StringsKt.contains((CharSequence)url, (CharSequence)"license", (boolean)true)) {
            return StreamingResourceKind.ENCRYPTION_KEY;
        }
        if (StringsKt.endsWith((String)StringsKt.substringBefore$default((String)string2, (char)'?', null, (int)2, null), (String)".m3u8", (boolean)true)) {
            return StreamingResourceKind.QUALITY_PLAYLIST;
        }
        return StreamingResourceKind.SEGMENT;
    }

    private static LinkedHashMap<String, String> normalized(Map<String, String> headers) {
        Object object;
        LinkedHashMap<String, String> linkedHashMap;
        LinkedHashMap<String, String> $this$normalized_u24lambda_u240 = linkedHashMap = new LinkedHashMap<String, String>();
        for (Map.Entry entry : object.entrySet()) {
            Map.Entry entry2 = entry;
            entry2 = entry;
            String name = (String)entry.getKey();
            String value = (String)entry2.getValue();
            INSTANCE.putCanonical((Map<String, String>)$this$normalized_u24lambda_u240, StreamingRequestPolicy.canonicalName(name), (String)((Object)entry2));
        }
        return linkedHashMap;
    }

    /*
     * WARNING - void declaration
     */
    private final void putIfMissing(Map<String, String> $this$putIfMissing, String name, String value) {
        boolean bl;
        Iterable $this$none$iv = $this$putIfMissing.keySet();
        if (!($this$none$iv instanceof Collection) || !((Collection)$this$none$iv).isEmpty()) {
            for (Object object : $this$none$iv) {
                if (!StringsKt.equals((String)(object = (String)object), (String)name, (boolean)true)) continue;
                bl = false;
                break;
            }
        } else {
            bl = true;
        }
        if (bl) {
            void var3_3;
            void var2_2;
            void var1_1;
            this.putCanonical((Map<String, String>)var1_1, (String)var2_2, (String)var3_3);
        }
    }

    /*
     * WARNING - void declaration
     */
    private final void putCanonical(Map<String, String> $this$putCanonical, String name, String value) {
        void var3_3;
        void var2_2;
        void var1_1;
        Object v0;
        block2: {
            Object object = $this$putCanonical.keySet();
            object = object.iterator();
            while (object.hasNext()) {
                Object element$iv = object.next();
                String string2 = (String)element$iv;
                if (!StringsKt.equals((String)string2, (String)name, (boolean)true)) continue;
                v0 = element$iv;
                break block2;
            }
            v0 = null;
        }
        String string3 = v0;
        if (string3 != null) {
            String p0 = string3;
            $this$putCanonical.remove(p0);
        }
        var1_1.put(StreamingRequestPolicy.canonicalName((String)var2_2), var3_3);
    }

    private static String canonicalName(String name) {
        String string2;
        if (StringsKt.equals((String)name, (String)"user-agent", (boolean)true)) {
            return "User-Agent";
        }
        if (StringsKt.equals((String)name, (String)"referer", (boolean)true) || StringsKt.equals((String)name, (String)"referrer", (boolean)true)) {
            return "Referer";
        }
        if (StringsKt.equals((String)name, (String)"origin", (boolean)true)) {
            return "Origin";
        }
        if (StringsKt.equals((String)name, (String)"accept", (boolean)true)) {
            return "Accept";
        }
        if (StringsKt.equals((String)name, (String)"accept-language", (boolean)true)) {
            return "Accept-Language";
        }
        if (StringsKt.equals((String)name, (String)"sec-fetch-site", (boolean)true)) {
            return "Sec-Fetch-Site";
        }
        if (StringsKt.equals((String)name, (String)"sec-fetch-mode", (boolean)true)) {
            return "Sec-Fetch-Mode";
        }
        if (StringsKt.equals((String)name, (String)"sec-fetch-user", (boolean)true)) {
            return "Sec-Fetch-User";
        }
        if (StringsKt.equals((String)name, (String)"sec-fetch-dest", (boolean)true)) {
            return "Sec-Fetch-Dest";
        }
        return string2;
    }
}

