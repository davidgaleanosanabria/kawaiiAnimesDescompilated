/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 *  kotlin.text.StringsKt
 */
package com.darkdeveloper.kawaiianimes.data.download;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000\u0018\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\u001a\u000e\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003\u001a\u000e\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003\u001a(\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\n"}, d2={"MAX_CONCURRENT_OFFLINE_DOWNLOADS", "", "stableHlsResourceIdentity", "", "url", "stableHlsSegmentKey", "segmentIndexesToInvalidate", "", "previousIdentities", "currentIdentities", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension(value={"SMAP\nHlsResumePolicy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HlsResumePolicy.kt\ncom/darkdeveloper/kawaiianimes/data/download/HlsResumePolicyKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,52:1\n777#2:53\n873#2,2:54\n777#2:56\n873#2,2:57\n*S KotlinDebug\n*F\n+ 1 HlsResumePolicy.kt\ncom/darkdeveloper/kawaiianimes/data/download/HlsResumePolicyKt\n*L\n35#1:53\n35#1:54,2\n48#1:56\n48#1:57,2\n*E\n"})
public final class HlsResumePolicyKt {
    private static int MAX_CONCURRENT_OFFLINE_DOWNLOADS = 2;

    /*
     * WARNING - void declaration
     */
    public static final String stableHlsResourceIdentity(String url) {
        String string2;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)url, (String)"url");
        String withoutVolatileParts = StringsKt.substringBefore$default((String)StringsKt.substringBefore$default((String)url, (char)'#', null, (int)2, null), (char)'?', null, (int)2, null);
        int schemeEnd = StringsKt.indexOf$default((CharSequence)withoutVolatileParts, (String)"://", (int)0, (boolean)false, (int)6, null);
        if (schemeEnd < 0) {
            return withoutVolatileParts;
        }
        int pathStart = StringsKt.indexOf$default((CharSequence)withoutVolatileParts, (char)'/', (int)(schemeEnd + 3), (boolean)false, (int)4, null);
        int authorityEnd = pathStart >= 0 ? pathStart : withoutVolatileParts.length();
        String string3 = withoutVolatileParts.substring(0, authorityEnd);
        Intrinsics.checkNotNullExpressionValue((Object)string3, (String)"substring(...)");
        String string4 = string3.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue((Object)string4, (String)"toLowerCase(...)");
        String authority = string4;
        String string5 = withoutVolatileParts.substring((int)var1_1);
        Intrinsics.checkNotNullExpressionValue((Object)string5, (String)"substring(...)");
        String path = string5;
        return (String)var2_2 + string2;
    }

    /*
     * WARNING - void declaration
     */
    public static final String stableHlsSegmentKey(String url) {
        String string2;
        void var2_3;
        Iterator $this$filterTo$iv$iv;
        String string3;
        Intrinsics.checkNotNullParameter((Object)url, (String)"url");
        String stableResource = HlsResumePolicyKt.stableHlsResourceIdentity(url);
        int schemeEnd = StringsKt.indexOf$default((CharSequence)stableResource, (String)"://", (int)0, (boolean)false, (int)6, null);
        if (schemeEnd >= 0) {
            int pathStart = StringsKt.indexOf$default((CharSequence)stableResource, (char)'/', (int)(schemeEnd + 3), (boolean)false, (int)4, null);
            if (pathStart >= 0) {
                String string4 = stableResource.substring(pathStart);
                string3 = string4;
                Intrinsics.checkNotNullExpressionValue((Object)string4, (String)"substring(...)");
            } else {
                string3 = stableResource;
            }
        } else {
            string3 = stableResource;
        }
        Object pathStart = string3;
        char[] cArray = new char[1];
        pathStart = cArray;
        cArray[0] = 47;
        pathStart = StringsKt.split$default((CharSequence)string3, (char[])pathStart, (boolean)false, (int)0, (int)6, null);
        Collection destination$iv$iv = new ArrayList();
        $this$filterTo$iv$iv = $this$filterTo$iv$iv.iterator();
        while ($this$filterTo$iv$iv.hasNext()) {
            void var3_4;
            Object element$iv$iv = $this$filterTo$iv$iv.next();
            String string5 = (String)element$iv$iv;
            if (!(!StringsKt.isBlank((CharSequence)string5))) continue;
            destination$iv$iv.add(var3_4);
        }
        List components = (List)var2_3;
        if (components.size() >= 2) {
            return CollectionsKt.joinToString$default((Iterable)CollectionsKt.takeLast((List)components, (int)2), (CharSequence)"/", null, null, (int)0, null, null, (int)62, null);
        }
        if (!((Collection)components).isEmpty()) {
            void var1_2;
            return (String)CollectionsKt.last((List)var1_2);
        }
        return string2;
    }

    /*
     * WARNING - void declaration
     */
    private static List<Integer> segmentIndexesToInvalidate(List<String> previousIdentities, List<String> currentIdentities) {
        void var3_3;
        Intrinsics.checkNotNullParameter(previousIdentities, (String)"previousIdentities");
        Intrinsics.checkNotNullParameter(currentIdentities, (String)"currentIdentities");
        if (previousIdentities.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        Object object = (Iterable)RangesKt.until((int)0, (int)Math.max(previousIdentities.size(), currentIdentities.size()));
        Collection destination$iv$iv = new ArrayList();
        object = object.iterator();
        while (object.hasNext()) {
            Object element$iv$iv = object.next();
            int index = ((Number)element$iv$iv).intValue();
            if (!(!Intrinsics.areEqual((Object)CollectionsKt.getOrNull(previousIdentities, (int)index), (Object)CollectionsKt.getOrNull(currentIdentities, (int)index)))) continue;
            destination$iv$iv.add(element$iv$iv);
        }
        return (List)var3_3;
    }
}

