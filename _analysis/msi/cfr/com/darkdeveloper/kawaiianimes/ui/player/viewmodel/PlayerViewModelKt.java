/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 */
package com.darkdeveloper.kawaiianimes.ui.player.viewmodel;

import com.darkdeveloper.kawaiianimes.utils.LanguageMapper;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000\u001e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000\u001a\u0010\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000\u001a\u0018\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u0003H\u0000\u001a0\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t2\u0006\u0010\n\u001a\u00020\u00032\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003H\u0000\u00a8\u0006\r"}, d2={"isExplicitInternetDisconnected", "", "message", "", "isImmediateServerHttpFailure", "isRecoverableServerSourceFailure", "code", "", "buildLanguageFallbackOrder", "", "requestedLanguage", "availableLanguages", "preferredLanguage", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension(value={"SMAP\nPlayerViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlayerViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModelKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,2831:1\n2199#2,2:2832\n*S KotlinDebug\n*F\n+ 1 PlayerViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModelKt\n*L\n2829#1:2832,2\n*E\n"})
public final class PlayerViewModelKt {
    public static final boolean isExplicitInternetDisconnected(String message) {
        String string2;
        Intrinsics.checkNotNullParameter((Object)message, (String)"message");
        return StringsKt.contains((CharSequence)string2, (CharSequence)"ERR_INTERNET_DISCONNECTED", (boolean)true);
    }

    public static final boolean isImmediateServerHttpFailure(String message) {
        String string2;
        Intrinsics.checkNotNullParameter((Object)message, (String)"message");
        String string3 = message.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue((Object)string3, (String)"toLowerCase(...)");
        String normalized = string3;
        return StringsKt.contains$default((CharSequence)string3, (CharSequence)"response code: 502", (boolean)false, (int)2, null) || StringsKt.contains$default((CharSequence)normalized, (CharSequence)"http 502", (boolean)false, (int)2, null) || StringsKt.contains$default((CharSequence)normalized, (CharSequence)"502 bad gateway", (boolean)false, (int)2, null) || StringsKt.contains$default((CharSequence)normalized, (CharSequence)"502 \u2013", (boolean)false, (int)2, null) || StringsKt.contains$default((CharSequence)string2, (CharSequence)"502 -", (boolean)false, (int)2, null);
    }

    /*
     * WARNING - void declaration
     */
    public static final boolean isRecoverableServerSourceFailure(int code, String message) {
        block5: {
            block4: {
                void var1_1;
                int n;
                Intrinsics.checkNotNullParameter((Object)message, (String)"message");
                if (PlayerViewModelKt.isExplicitInternetDisconnected(message)) {
                    return false;
                }
                if (code == -3 || code == -12668) break block4;
                boolean bl = 2000 <= code ? n < 2005 : false;
                if (!bl && !StringsKt.contains((CharSequence)message, (CharSequence)"ERR_CONNECTION", (boolean)true) && !StringsKt.contains((CharSequence)message, (CharSequence)"ERR_NAME_NOT_RESOLVED", (boolean)true) && !StringsKt.contains((CharSequence)((CharSequence)var1_1), (CharSequence)"Unable to resolve host", (boolean)true)) break block5;
            }
            return true;
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    public static final List<String> buildLanguageFallbackOrder(String requestedLanguage, List<String> availableLanguages, String preferredLanguage) {
        String string2;
        List list;
        Intrinsics.checkNotNullParameter((Object)requestedLanguage, (String)"requestedLanguage");
        Intrinsics.checkNotNullParameter(availableLanguages, (String)"availableLanguages");
        List $this$buildLanguageFallbackOrder_u24lambda_u240 = list = CollectionsKt.createListBuilder();
        String requestedDbCode = LanguageMapper.toDbCode(requestedLanguage);
        $this$buildLanguageFallbackOrder_u24lambda_u240.add(requestedDbCode);
        Object object = preferredLanguage;
        if (!(object == null || object.length() == 0) && availableLanguages.contains(preferredLanguage)) {
            void var2_2;
            $this$buildLanguageFallbackOrder_u24lambda_u240.add(var2_2);
        }
        if (!Intrinsics.areEqual((Object)string2, (Object)"0")) {
            $this$buildLanguageFallbackOrder_u24lambda_u240.add("0");
        }
        object = availableLanguages;
        string2 = object.iterator();
        while (string2.hasNext()) {
            void var1_1;
            availableLanguages = string2.next();
            String it = (String)((Object)availableLanguages);
            $this$buildLanguageFallbackOrder_u24lambda_u240.add(LanguageMapper.toDbCode((String)var1_1));
        }
        return CollectionsKt.distinct((Iterable)CollectionsKt.build((List)list));
    }

    private static /* synthetic */ List buildLanguageFallbackOrder$default$6326e882(String string2, List list, String string3, int n) {
        if ((n & 4) != 0) {
            string3 = null;
        }
        return PlayerViewModelKt.buildLanguageFallbackOrder(string2, list, string3);
    }
}

