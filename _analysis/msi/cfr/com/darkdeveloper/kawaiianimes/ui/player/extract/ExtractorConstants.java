/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.TuplesKt
 *  kotlin.collections.MapsKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 */
package com.darkdeveloper.kawaiianimes.ui.player.extract;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.data.network.StreamingRequestPolicy;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\b\u00c7\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\n\u001a\u00020\u000bJ,\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\b2\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u0005J$\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\b2\u0006\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u0005J(\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\b2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\bH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000\u00ca\u0001\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0013"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/extract/ExtractorConstants;", "", "<init>", "()V", "USER_AGENT", "", "ACCEPT_LANGUAGE", "buildExtractorHeaders", "", "refererUrl", "isIframe", "", "buildApiHeaders", "originUrl", "accept", "buildPlaybackHeaders", "streamUrl", "legacyExtractorHeaderNames", "headers", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
@SourceDebugExtension(value={"SMAP\nExtractorConstants.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExtractorConstants.kt\ncom/darkdeveloper/kawaiianimes/ui/player/extract/ExtractorConstants\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,66:1\n625#2:67\n571#2:68\n1425#3,4:69\n*S KotlinDebug\n*F\n+ 1 ExtractorConstants.kt\ncom/darkdeveloper/kawaiianimes/ui/player/extract/ExtractorConstants\n*L\n57#1:67\n57#1:68\n57#1:69,4\n*E\n"})
public final class ExtractorConstants {
    public static final ExtractorConstants INSTANCE = new ExtractorConstants();
    private static String USER_AGENT = "Mozilla/5.0 (iPhone; CPU iPhone OS 16_6 like Mac OS X) AppleWebKit/605.1.15 (KHTML like Gecko) Version/16.6 Mobile/15E148 Safari/604.1";
    private static String ACCEPT_LANGUAGE = "es-419,es;q=0.9,en;q=0.8";
    @JvmField
    private static int $stable;

    private ExtractorConstants() {
    }

    /*
     * WARNING - void declaration
     */
    private Map<String, String> buildExtractorHeaders(String refererUrl, boolean isIframe) {
        void var2_2;
        void var1_1;
        return ExtractorConstants.legacyExtractorHeaderNames(StreamingRequestPolicy.embedHeaders$default$5b8b2a4(StreamingRequestPolicy.INSTANCE, (String)var1_1, (boolean)var2_2, null, 4));
    }

    public static /* synthetic */ Map buildExtractorHeaders$default$1f664863(ExtractorConstants extractorConstants, String string2, boolean bl, int n) {
        bl = false;
        string2 = null;
        return ExtractorConstants.legacyExtractorHeaderNames(StreamingRequestPolicy.embedHeaders$default$5b8b2a4(StreamingRequestPolicy.INSTANCE, string2, bl, null, 4));
    }

    /*
     * WARNING - void declaration
     */
    private Map<String, String> buildApiHeaders(String refererUrl, String originUrl, String accept) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)refererUrl, (String)"refererUrl");
        Intrinsics.checkNotNullParameter((Object)originUrl, (String)"originUrl");
        Intrinsics.checkNotNullParameter((Object)accept, (String)"accept");
        return ExtractorConstants.legacyExtractorHeaderNames(StreamingRequestPolicy.apiHeaders$default$30020cfc(StreamingRequestPolicy.INSTANCE, (String)var1_1, (String)var2_2, (String)var3_3, null, 8));
    }

    public static /* synthetic */ Map buildApiHeaders$default$1d683e03(ExtractorConstants extractorConstants, String string2, String string3, String string4, int n) {
        string4 = "application/json";
        Intrinsics.checkNotNullParameter((Object)string2, (String)"refererUrl");
        Intrinsics.checkNotNullParameter((Object)string3, (String)"originUrl");
        Intrinsics.checkNotNullParameter((Object)string4, (String)"accept");
        return ExtractorConstants.legacyExtractorHeaderNames(StreamingRequestPolicy.apiHeaders$default$30020cfc(StreamingRequestPolicy.INSTANCE, string2, string3, string4, null, 8));
    }

    /*
     * WARNING - void declaration
     */
    public final Map<String, String> buildPlaybackHeaders(String streamUrl, String refererUrl) {
        void var2_2;
        Map map2;
        Intrinsics.checkNotNullParameter((Object)streamUrl, (String)"streamUrl");
        Intrinsics.checkNotNullParameter((Object)refererUrl, (String)"refererUrl");
        map2 = StreamingRequestPolicy.playbackHeaders$default$3a969b4b(StreamingRequestPolicy.INSTANCE, (String)((Object)map2), MapsKt.mapOf((Pair)TuplesKt.to((Object)"Referer", (Object)var2_2)), null, 4);
        return ExtractorConstants.legacyExtractorHeaderNames(map2);
    }

    private static /* synthetic */ Map buildPlaybackHeaders$default$985d147(ExtractorConstants extractorConstants, String string2, String string3, int n) {
        if ((n & 2) != 0) {
            string3 = string2;
        }
        return extractorConstants.buildPlaybackHeaders(string2, string3);
    }

    /*
     * WARNING - void declaration
     */
    private static Map<String, String> legacyExtractorHeaderNames(Map<String, String> headers) {
        Map map2;
        Iterable $this$mapKeysTo$iv$iv;
        Map $this$mapKeys$iv = headers;
        Object object = $this$mapKeys$iv;
        Map destination$iv$iv = new LinkedHashMap(MapsKt.mapCapacity((int)$this$mapKeys$iv.size()));
        $this$mapKeysTo$iv$iv = $this$mapKeysTo$iv$iv.entrySet();
        object = object.iterator();
        while (object.hasNext()) {
            void var2_2;
            Map destination$iv$iv$iv;
            Object element$iv$iv$iv = object.next();
            Map.Entry entry = (Map.Entry)element$iv$iv$iv;
            Object object2 = destination$iv$iv$iv;
            element$iv$iv$iv = (Map.Entry)element$iv$iv$iv;
            String name = (String)entry.getKey();
            object2 = StringsKt.equals((String)name, (String)"Referer", (boolean)true) ? "referer" : (StringsKt.equals((String)name, (String)"Accept", (boolean)true) ? "accept" : (StringsKt.equals((String)name, (String)"Origin", (boolean)true) ? "origin" : entry));
            Map map3 = object2;
            entry = var2_2.getValue();
            map3.put(object2, entry);
        }
        return map2;
    }
}

