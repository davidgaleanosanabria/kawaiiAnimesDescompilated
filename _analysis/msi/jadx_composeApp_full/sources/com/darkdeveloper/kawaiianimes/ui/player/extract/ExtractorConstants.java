package com.darkdeveloper.kawaiianimes.ui.player.extract;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.data.network.StreamingClientProfile;
import com.darkdeveloper.kawaiianimes.data.network.StreamingRequestPolicy;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ExtractorConstants.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/extract/ExtractorConstants.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\n\u001a\u00020\u000bJ,\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\b2\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u0005J$\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\b2\u0006\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u0005J(\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\b2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\bH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000Ê\u0001\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0013"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/player/extract/ExtractorConstants;", "", "<init>", "()V", "USER_AGENT", "", "ACCEPT_LANGUAGE", "buildExtractorHeaders", "", "refererUrl", "isIframe", "", "buildApiHeaders", "originUrl", "accept", "buildPlaybackHeaders", "streamUrl", "legacyExtractorHeaderNames", "headers", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nExtractorConstants.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExtractorConstants.kt\ncom/darkdeveloper/kawaiianimes/ui/player/extract/ExtractorConstants\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,66:1\n625#2:67\n571#2:68\n1425#3,4:69\n*S KotlinDebug\n*F\n+ 1 ExtractorConstants.kt\ncom/darkdeveloper/kawaiianimes/ui/player/extract/ExtractorConstants\n*L\n57#1:67\n57#1:68\n57#1:69,4\n*E\n"})
public final class ExtractorConstants {
    public static final ExtractorConstants INSTANCE = new ExtractorConstants();
    private static String USER_AGENT = "Mozilla/5.0 (iPhone; CPU iPhone OS 16_6 like Mac OS X) AppleWebKit/605.1.15 (KHTML like Gecko) Version/16.6 Mobile/15E148 Safari/604.1";
    private static String ACCEPT_LANGUAGE = "es-419,es;q=0.9,en;q=0.8";

    @JvmField
    private static int $stable;

    private ExtractorConstants() {
    }

    private Map<String, String> buildExtractorHeaders(String refererUrl, boolean isIframe) {
        return legacyExtractorHeaderNames(StreamingRequestPolicy.embedHeaders$default$5b8b2a4(StreamingRequestPolicy.INSTANCE, refererUrl, isIframe, null, 4));
    }

    public static /* synthetic */ Map buildApiHeaders$default$1d683e03(ExtractorConstants extractorConstants, String str, String str2, String str3, int i) {
        Intrinsics.checkNotNullParameter(str, "refererUrl");
        Intrinsics.checkNotNullParameter(str2, "originUrl");
        Intrinsics.checkNotNullParameter("application/json", "accept");
        return legacyExtractorHeaderNames(StreamingRequestPolicy.apiHeaders$default$30020cfc(StreamingRequestPolicy.INSTANCE, str, str2, "application/json", null, 8));
    }

    private Map<String, String> buildApiHeaders(String refererUrl, String originUrl, String accept) {
        Intrinsics.checkNotNullParameter(refererUrl, "refererUrl");
        Intrinsics.checkNotNullParameter(originUrl, "originUrl");
        Intrinsics.checkNotNullParameter(accept, "accept");
        return legacyExtractorHeaderNames(StreamingRequestPolicy.apiHeaders$default$30020cfc(StreamingRequestPolicy.INSTANCE, refererUrl, originUrl, accept, null, 8));
    }

    private static /* synthetic */ Map buildPlaybackHeaders$default$985d147(ExtractorConstants extractorConstants, String str, String str2, int i) {
        if ((i & 2) != 0) {
            str2 = str;
        }
        return extractorConstants.buildPlaybackHeaders(str, str2);
    }

    public final Map<String, String> buildPlaybackHeaders(String streamUrl, String refererUrl) {
        Intrinsics.checkNotNullParameter(streamUrl, "streamUrl");
        Intrinsics.checkNotNullParameter(refererUrl, "refererUrl");
        return legacyExtractorHeaderNames(StreamingRequestPolicy.INSTANCE.playbackHeaders(streamUrl, MapsKt.mapOf(TuplesKt.to("Referer", refererUrl)), StreamingClientProfile.MOBILE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Map<String, String> legacyExtractorHeaderNames(Map<String, String> headers) {
        String str;
        Map destination$iv$iv = new LinkedHashMap(MapsKt.mapCapacity(headers.size()));
        Iterable $this$associateByTo$iv$iv$iv = headers.entrySet();
        for (Object element$iv$iv$iv : $this$associateByTo$iv$iv$iv) {
            String name = (String) ((Map.Entry) element$iv$iv$iv).getKey();
            if (StringsKt.equals(name, "Referer", true)) {
                str = "referer";
            } else if (StringsKt.equals(name, "Accept", true)) {
                str = "accept";
            } else {
                str = StringsKt.equals(name, "Origin", true) ? "origin" : name;
            }
            Map.Entry it$iv$iv = (Map.Entry) element$iv$iv$iv;
            destination$iv$iv.put(str, it$iv$iv.getValue());
        }
        return destination$iv$iv;
    }
}
