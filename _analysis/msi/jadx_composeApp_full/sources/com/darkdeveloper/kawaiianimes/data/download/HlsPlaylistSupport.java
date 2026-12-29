package com.darkdeveloper.kawaiianimes.data.download;

import androidx.compose.runtime.internal.StabilityInferred;
import java.net.URI;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: HlsPlaylistSupport.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/download/HlsPlaylistSupport.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005J\u0016\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0005J*\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u000eJ6\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u00102\u0006\u0010\u0012\u001a\u00020\u00052\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u000eÊ\u0001\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0014"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/download/HlsPlaylistSupport;", "", "<init>", "()V", "extractAttribute", "", "attributes", "key", "resolveUrl", "relative", "baseUrl", "rewriteUriAttribute", "line", "transform", "Lkotlin/Function1;", "rewriteLocalPlaylist", "", "originalLines", "sourceUrl", "localPathFor", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nHlsPlaylistSupport.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HlsPlaylistSupport.kt\ncom/darkdeveloper/kawaiianimes/data/download/HlsPlaylistSupport\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,83:1\n1#2:84\n1745#3:85\n1820#3,3:86\n2091#3,3:89\n*S KotlinDebug\n*F\n+ 1 HlsPlaylistSupport.kt\ncom/darkdeveloper/kawaiianimes/data/download/HlsPlaylistSupport\n*L\n68#1:85\n68#1:86,3\n79#1:89,3\n*E\n"})
public final class HlsPlaylistSupport {
    public static final HlsPlaylistSupport INSTANCE = new HlsPlaylistSupport();

    @JvmField
    private static int $stable;

    private HlsPlaylistSupport() {
    }

    public static String extractAttribute(String attributes, String key) {
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        Intrinsics.checkNotNullParameter(key, "key");
        String escapedKey = Regex.Companion.escape(key);
        MatchResult match = Regex.find$default(new Regex("(?:^|,)" + escapedKey + "=(\"([^\"]*)\"|([^,\\s]+))"), attributes, 0, 2, (Object) null);
        if (match == null) {
            return null;
        }
        CharSequence charSequence = (CharSequence) match.getGroupValues().get(2);
        return (String) (charSequence.length() == 0 ? (String) match.getGroupValues().get(3) : charSequence);
    }

    public final String resolveUrl(String relative, String baseUrl) {
        Object obj;
        Object obj2;
        String aSCIIString;
        Intrinsics.checkNotNullParameter(relative, "relative");
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        try {
            Result.Companion companion = Result.Companion;
            HlsPlaylistSupport hlsPlaylistSupport = this;
            URI base = new URI(baseUrl);
            URI resolved = base.resolve(relative);
            if (!StringsKt.contains$default(relative, '?', false, 2, (Object) null) && resolved.getRawQuery() == null && base.getRawQuery() != null) {
                StringBuilder $this$resolveUrl_u24lambda_u240_u240 = new StringBuilder();
                $this$resolveUrl_u24lambda_u240_u240.append(resolved.getScheme());
                $this$resolveUrl_u24lambda_u240_u240.append("://");
                $this$resolveUrl_u24lambda_u240_u240.append(resolved.getRawAuthority());
                $this$resolveUrl_u24lambda_u240_u240.append(resolved.getRawPath());
                $this$resolveUrl_u24lambda_u240_u240.append('?');
                $this$resolveUrl_u24lambda_u240_u240.append(base.getRawQuery());
                String it = resolved.getRawFragment();
                if (it != null) {
                    $this$resolveUrl_u24lambda_u240_u240.append('#').append(it);
                }
                aSCIIString = $this$resolveUrl_u24lambda_u240_u240.toString();
            } else {
                aSCIIString = resolved.toASCIIString();
            }
            obj = Result.constructor-impl(aSCIIString);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Object obj3 = obj;
        if (Result.exceptionOrNull-impl(obj3) == null) {
            obj2 = obj3;
        } else {
            String baseWithoutQuery = StringsKt.substringBefore$default(baseUrl, '?', (String) null, 2, (Object) null);
            String strSubstringAfter = StringsKt.substringAfter(baseUrl, '?', "");
            String str = (strSubstringAfter.length() > 0) && !StringsKt.contains$default(relative, '?', false, 2, (Object) null) ? strSubstringAfter : null;
            String str2 = str != null ? "?" + str : null;
            if (str2 == null) {
                str2 = "";
            }
            String inheritedQuery = str2;
            obj2 = StringsKt.substringBeforeLast$default(baseWithoutQuery, '/', (String) null, 2, (Object) null) + "/" + relative + inheritedQuery;
        }
        return (String) obj2;
    }

    private static String rewriteUriAttribute(String line, String baseUrl, Function1<? super String, String> transform) {
        Intrinsics.checkNotNullParameter(line, "line");
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        Intrinsics.checkNotNullParameter(transform, "transform");
        return new Regex("URI=(\"([^\"]+)\"|([^,]+))").replace(line, (v2) -> {
            return rewriteUriAttribute$lambda$0(r2, r3, v2);
        });
    }

    private static final CharSequence rewriteUriAttribute$lambda$0(Function1 $transform, String $baseUrl, MatchResult match) {
        Intrinsics.checkNotNullParameter(match, "match");
        CharSequence charSequence = (CharSequence) match.getGroupValues().get(2);
        String rawUri = StringsKt.trim((String) (charSequence.length() == 0 ? (String) match.getGroupValues().get(3) : charSequence)).toString();
        return "URI=\"" + $transform.invoke(INSTANCE.resolveUrl(rawUri, $baseUrl)) + "\"";
    }

    public static List<String> rewriteLocalPlaylist(List<String> originalLines, String sourceUrl, Function1<? super String, String> localPathFor) {
        boolean z;
        String strReplace;
        Intrinsics.checkNotNullParameter(originalLines, "originalLines");
        Intrinsics.checkNotNullParameter(sourceUrl, "sourceUrl");
        Intrinsics.checkNotNullParameter(localPathFor, "localPathFor");
        List<String> $this$map$iv = originalLines;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            String line = (String) item$iv$iv;
            if ((line.length() > 0) && !StringsKt.startsWith$default(line, "#", false, 2, (Object) null) && !StringsKt.startsWith$default(line, "<", false, 2, (Object) null)) {
                strReplace = (String) localPathFor.invoke(INSTANCE.resolveUrl(StringsKt.substringBefore$default(line, '<', (String) null, 2, (Object) null), sourceUrl));
            } else if (StringsKt.startsWith$default(line, "#EXT-X-KEY:", false, 2, (Object) null) || StringsKt.startsWith$default(line, "#EXT-X-MAP:", false, 2, (Object) null)) {
                Intrinsics.checkNotNullParameter(line, "line");
                Intrinsics.checkNotNullParameter(sourceUrl, "baseUrl");
                Intrinsics.checkNotNullParameter(localPathFor, "transform");
                strReplace = new Regex("URI=(\"([^\"]+)\"|([^,]+))").replace(line, (v2) -> {
                    return rewriteUriAttribute$lambda$0(r2, r3, v2);
                });
            } else {
                strReplace = line;
            }
            destination$iv$iv.add(strReplace);
        }
        List lines = (List) destination$iv$iv;
        List $this$any$iv = lines;
        if ($this$any$iv.isEmpty()) {
            z = false;
        } else {
            Iterator it = $this$any$iv.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual((String) it.next(), "#EXT-X-ENDLIST")) {
                    z = true;
                }
            }
            z = false;
        }
        return z ? lines : CollectionsKt.plus(lines, "#EXT-X-ENDLIST");
    }
}
