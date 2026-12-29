/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.MatchResult
 *  kotlin.text.Regex
 *  kotlin.text.StringsKt
 */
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

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u00c1\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005J\u0016\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0005J*\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u000eJ6\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u00102\u0006\u0010\u0012\u001a\u00020\u00052\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u000e\u00ca\u0001\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0014"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/download/HlsPlaylistSupport;", "", "<init>", "()V", "extractAttribute", "", "attributes", "key", "resolveUrl", "relative", "baseUrl", "rewriteUriAttribute", "line", "transform", "Lkotlin/Function1;", "rewriteLocalPlaylist", "", "originalLines", "sourceUrl", "localPathFor", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
@SourceDebugExtension(value={"SMAP\nHlsPlaylistSupport.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HlsPlaylistSupport.kt\ncom/darkdeveloper/kawaiianimes/data/download/HlsPlaylistSupport\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,83:1\n1#2:84\n1745#3:85\n1820#3,3:86\n2091#3,3:89\n*S KotlinDebug\n*F\n+ 1 HlsPlaylistSupport.kt\ncom/darkdeveloper/kawaiianimes/data/download/HlsPlaylistSupport\n*L\n68#1:85\n68#1:86,3\n79#1:89,3\n*E\n"})
public final class HlsPlaylistSupport {
    public static final HlsPlaylistSupport INSTANCE = new HlsPlaylistSupport();
    @JvmField
    private static int $stable;

    private HlsPlaylistSupport() {
    }

    public static String extractAttribute(String attributes, String key) {
        String string2;
        CharSequence charSequence;
        Intrinsics.checkNotNullParameter((Object)attributes, (String)"attributes");
        Intrinsics.checkNotNullParameter((Object)key, (String)"key");
        String escapedKey = Regex.Companion.escape(key);
        MatchResult matchResult = Regex.find$default((Regex)new Regex("(?:^|,)" + (String)charSequence + "=(\"([^\"]*)\"|([^,\\s]+))"), (CharSequence)attributes, (int)0, (int)2, null);
        if (matchResult == null) {
            return null;
        }
        String match = matchResult;
        charSequence = (CharSequence)matchResult.getGroupValues().get(2);
        return (String)(charSequence.length() == 0 ? (String)string2.getGroupValues().get(3) : charSequence);
    }

    /*
     * WARNING - void declaration
     */
    public final String resolveUrl(String relative, String baseUrl) {
        Object object;
        String it;
        CharSequence charSequence;
        Object base2;
        Intrinsics.checkNotNullParameter((Object)relative, (String)"relative");
        Intrinsics.checkNotNullParameter((Object)baseUrl, (String)"baseUrl");
        HlsPlaylistSupport hlsPlaylistSupport = this;
        try {
            String string2;
            base2 = new URI(baseUrl);
            URI resolved = ((URI)base2).resolve(relative);
            if (!StringsKt.contains$default((CharSequence)relative, (char)'?', (boolean)false, (int)2, null) && resolved.getRawQuery() == null && ((URI)base2).getRawQuery() != null) {
                charSequence = new StringBuilder();
                StringBuilder $this$resolveUrl_u24lambda_u240_u240 = charSequence;
                ((StringBuilder)charSequence).append(resolved.getScheme());
                $this$resolveUrl_u24lambda_u240_u240.append("://");
                $this$resolveUrl_u24lambda_u240_u240.append(resolved.getRawAuthority());
                $this$resolveUrl_u24lambda_u240_u240.append(resolved.getRawPath());
                $this$resolveUrl_u24lambda_u240_u240.append('?');
                $this$resolveUrl_u24lambda_u240_u240.append(((URI)base2).getRawQuery());
                String string3 = resolved.getRawFragment();
                if (string3 != null) {
                    it = string3;
                    $this$resolveUrl_u24lambda_u240_u240.append('#').append(it);
                }
                string2 = ((StringBuilder)charSequence).toString();
            } else {
                string2 = ((URI)((Object)it)).toASCIIString();
            }
            base2 = Result.constructor-impl((Object)string2);
        }
        catch (Throwable base2) {
            base2 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)base2));
        }
        if (Result.exceptionOrNull-impl((Object)base2) == null) {
            object = base2;
        } else {
            void var1_1;
            Object object2;
            Object object3;
            String string4;
            String baseWithoutQuery = StringsKt.substringBefore$default((String)baseUrl, (char)'?', null, (int)2, null);
            it = StringsKt.substringAfter((String)string4, (char)'?', (String)"");
            charSequence = it;
            string4 = ((CharSequence)it).length() > 0 && !StringsKt.contains$default((CharSequence)relative, (char)'?', (boolean)false, (int)2, null) ? it : null;
            if (string4 != null) {
                charSequence = string4;
                object3 = "?" + (String)charSequence;
            } else {
                object3 = object2 = null;
            }
            if (object3 == null) {
                object2 = "";
            }
            String inheritedQuery = object2;
            object = StringsKt.substringBeforeLast$default((String)((Object)hlsPlaylistSupport), (char)'/', null, (int)2, null) + "/" + (String)var1_1 + inheritedQuery;
        }
        return (String)object;
    }

    /*
     * WARNING - void declaration
     */
    private static String rewriteUriAttribute(String line, String baseUrl, Function1<? super String, String> transform) {
        void var1_1;
        void var2_2;
        String string2;
        Intrinsics.checkNotNullParameter((Object)line, (String)"line");
        Intrinsics.checkNotNullParameter((Object)baseUrl, (String)"baseUrl");
        Intrinsics.checkNotNullParameter(transform, (String)"transform");
        Regex regex = new Regex("URI=(\"([^\"]+)\"|([^,]+))");
        return regex.replace((CharSequence)string2, arg_0 -> HlsPlaylistSupport.rewriteUriAttribute$lambda$0((Function1)var2_2, (String)var1_1, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    public static List<String> rewriteLocalPlaylist(List<String> originalLines, String sourceUrl, Function1<? super String, String> localPathFor) {
        Collection<void> collection;
        boolean bl;
        Intrinsics.checkNotNullParameter(originalLines, (String)"originalLines");
        Intrinsics.checkNotNullParameter((Object)sourceUrl, (String)"sourceUrl");
        Intrinsics.checkNotNullParameter(localPathFor, (String)"localPathFor");
        Collection<void> $this$map$iv = originalLines;
        Iterator iterator = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, (int)10));
        iterator = iterator.iterator();
        while (iterator.hasNext()) {
            String string2;
            void line;
            Object item$iv$iv = iterator.next();
            item$iv$iv = (String)item$iv$iv;
            $this$map$iv = destination$iv$iv;
            if (((CharSequence)line).length() > 0 && !StringsKt.startsWith$default((String)line, (String)"#", (boolean)false, (int)2, null) && !StringsKt.startsWith$default((String)line, (String)"<", (boolean)false, (int)2, null)) {
                string2 = (String)localPathFor.invoke((Object)INSTANCE.resolveUrl(StringsKt.substringBefore$default((String)line, (char)'<', null, (int)2, null), sourceUrl));
            } else if (StringsKt.startsWith$default((String)line, (String)"#EXT-X-KEY:", (boolean)false, (int)2, null) || StringsKt.startsWith$default((String)line, (String)"#EXT-X-MAP:", (boolean)false, (int)2, null)) {
                Function1<? super String, String> function1 = localPathFor;
                String string3 = sourceUrl;
                Intrinsics.checkNotNullParameter((Object)line, (String)"line");
                Intrinsics.checkNotNullParameter((Object)string3, (String)"baseUrl");
                Intrinsics.checkNotNullParameter(function1, (String)"transform");
                Regex regex = new Regex("URI=(\"([^\"]+)\"|([^,]+))");
                string2 = regex.replace((CharSequence)line, arg_0 -> HlsPlaylistSupport.rewriteUriAttribute$lambda$0(function1, string3, arg_0));
            } else {
                string2 = line;
            }
            $this$map$iv.add((void)string2);
        }
        Collection<void> lines2 = (List)destination$iv$iv;
        Iterable $this$any$iv = lines2;
        if (!((Collection)$this$any$iv).isEmpty()) {
            for (Object object : $this$any$iv) {
                if (!Intrinsics.areEqual((Object)(object = (String)object), (Object)"#EXT-X-ENDLIST")) continue;
                bl = true;
                break;
            }
        } else {
            bl = false;
        }
        if (bl) {
            return lines2;
        }
        return CollectionsKt.plus((Collection)collection, (Object)"#EXT-X-ENDLIST");
    }

    /*
     * WARNING - void declaration
     */
    private static final CharSequence rewriteUriAttribute$lambda$0(Function1 $transform, String $baseUrl, MatchResult match) {
        void var1_1;
        void var2_2;
        Function1 function1;
        Intrinsics.checkNotNullParameter((Object)match, (String)"match");
        CharSequence charSequence = (CharSequence)match.getGroupValues().get(2);
        String rawUri = ((Object)StringsKt.trim((CharSequence)((String)(charSequence.length() == 0 ? (String)match.getGroupValues().get(3) : charSequence)))).toString();
        return "URI=\"" + function1.invoke((Object)INSTANCE.resolveUrl((String)var2_2, (String)var1_1)) + "\"";
    }
}

