package com.darkdeveloper.kawaiianimes.data.download;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: HlsResumePolicy.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/download/HlsResumePolicyKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\u001a\u000e\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003\u001a\u000e\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003\u001a(\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"MAX_CONCURRENT_OFFLINE_DOWNLOADS", "", "stableHlsResourceIdentity", "", "url", "stableHlsSegmentKey", "segmentIndexesToInvalidate", "", "previousIdentities", "currentIdentities", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension({"SMAP\nHlsResumePolicy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HlsResumePolicy.kt\ncom/darkdeveloper/kawaiianimes/data/download/HlsResumePolicyKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,52:1\n777#2:53\n873#2,2:54\n777#2:56\n873#2,2:57\n*S KotlinDebug\n*F\n+ 1 HlsResumePolicy.kt\ncom/darkdeveloper/kawaiianimes/data/download/HlsResumePolicyKt\n*L\n35#1:53\n35#1:54,2\n48#1:56\n48#1:57,2\n*E\n"})
public final class HlsResumePolicyKt {
    private static int MAX_CONCURRENT_OFFLINE_DOWNLOADS = 2;

    public static final String stableHlsResourceIdentity(String url) {
        int length;
        Intrinsics.checkNotNullParameter(url, "url");
        String withoutVolatileParts = StringsKt.substringBefore$default(StringsKt.substringBefore$default(url, '#', (String) null, 2, (Object) null), '?', (String) null, 2, (Object) null);
        int schemeEnd = StringsKt.indexOf$default(withoutVolatileParts, "://", 0, false, 6, (Object) null);
        if (schemeEnd < 0) {
            return withoutVolatileParts;
        }
        int pathStart = StringsKt.indexOf$default(withoutVolatileParts, '/', schemeEnd + 3, false, 4, (Object) null);
        if (pathStart < 0) {
            length = withoutVolatileParts.length();
        } else {
            length = pathStart;
        }
        int authorityEnd = length;
        String strSubstring = withoutVolatileParts.substring(0, authorityEnd);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        String authority = strSubstring.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(authority, "toLowerCase(...)");
        String path = withoutVolatileParts.substring(authorityEnd);
        Intrinsics.checkNotNullExpressionValue(path, "substring(...)");
        return authority + path;
    }

    public static final String stableHlsSegmentKey(String url) {
        String strSubstring;
        int pathStart;
        Intrinsics.checkNotNullParameter(url, "url");
        String stableResource = stableHlsResourceIdentity(url);
        int schemeEnd = StringsKt.indexOf$default(stableResource, "://", 0, false, 6, (Object) null);
        if (schemeEnd < 0 || (pathStart = StringsKt.indexOf$default(stableResource, '/', schemeEnd + 3, false, 4, (Object) null)) < 0) {
            strSubstring = stableResource;
        } else {
            strSubstring = stableResource.substring(pathStart);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        }
        Iterable $this$filterTo$iv$iv = StringsKt.split$default(strSubstring, new char[]{'/'}, false, 0, 6, (Object) null);
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filterTo$iv$iv) {
            if (!StringsKt.isBlank((String) element$iv$iv)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List components = (List) destination$iv$iv;
        if (components.size() >= 2) {
            return CollectionsKt.joinToString$default(CollectionsKt.takeLast(components, 2), "/", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
        }
        if (!components.isEmpty()) {
            return (String) CollectionsKt.last(components);
        }
        return stableResource;
    }

    private static List<Integer> segmentIndexesToInvalidate(List<String> list, List<String> list2) {
        Intrinsics.checkNotNullParameter(list, "previousIdentities");
        Intrinsics.checkNotNullParameter(list2, "currentIdentities");
        if (list.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        Iterable $this$filterTo$iv$iv = RangesKt.until(0, Math.max(list.size(), list2.size()));
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filterTo$iv$iv) {
            int index = ((Number) element$iv$iv).intValue();
            if (!Intrinsics.areEqual(CollectionsKt.getOrNull(list, index), CollectionsKt.getOrNull(list2, index))) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        return (List) destination$iv$iv;
    }
}
