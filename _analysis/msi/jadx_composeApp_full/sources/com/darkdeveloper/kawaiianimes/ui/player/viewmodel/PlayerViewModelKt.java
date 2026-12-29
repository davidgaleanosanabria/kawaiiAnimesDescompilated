package com.darkdeveloper.kawaiianimes.ui.player.viewmodel;

import com.darkdeveloper.kawaiianimes.utils.LanguageMapper;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: PlayerViewModel.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModelKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000\u001a\u0010\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000\u001a\u0018\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u0003H\u0000\u001a0\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t2\u0006\u0010\n\u001a\u00020\u00032\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003H\u0000¨\u0006\r"}, d2 = {"isExplicitInternetDisconnected", "", "message", "", "isImmediateServerHttpFailure", "isRecoverableServerSourceFailure", "code", "", "buildLanguageFallbackOrder", "", "requestedLanguage", "availableLanguages", "preferredLanguage", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension({"SMAP\nPlayerViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlayerViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModelKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,2831:1\n2199#2,2:2832\n*S KotlinDebug\n*F\n+ 1 PlayerViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModelKt\n*L\n2829#1:2832,2\n*E\n"})
public final class PlayerViewModelKt {
    public static final boolean isExplicitInternetDisconnected(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        return StringsKt.contains(message, "ERR_INTERNET_DISCONNECTED", true);
    }

    public static final boolean isImmediateServerHttpFailure(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        String normalized = message.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(normalized, "toLowerCase(...)");
        return StringsKt.contains$default(normalized, "response code: 502", false, 2, (Object) null) || StringsKt.contains$default(normalized, "http 502", false, 2, (Object) null) || StringsKt.contains$default(normalized, "502 bad gateway", false, 2, (Object) null) || StringsKt.contains$default(normalized, "502 –", false, 2, (Object) null) || StringsKt.contains$default(normalized, "502 -", false, 2, (Object) null);
    }

    public static final boolean isRecoverableServerSourceFailure(int code, String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (isExplicitInternetDisconnected(message)) {
            return false;
        }
        if (code == -3 || code == -12668) {
            return true;
        }
        boolean z = 2000 <= code && code < 2005;
        return z || StringsKt.contains(message, "ERR_CONNECTION", true) || StringsKt.contains(message, "ERR_NAME_NOT_RESOLVED", true) || StringsKt.contains(message, "Unable to resolve host", true);
    }

    private static /* synthetic */ List buildLanguageFallbackOrder$default$6326e882(String str, List list, String str2, int i) {
        if ((i & 4) != 0) {
            str2 = null;
        }
        return buildLanguageFallbackOrder(str, list, str2);
    }

    public static final List<String> buildLanguageFallbackOrder(String requestedLanguage, List<String> list, String preferredLanguage) {
        Intrinsics.checkNotNullParameter(requestedLanguage, "requestedLanguage");
        Intrinsics.checkNotNullParameter(list, "availableLanguages");
        List $this$buildLanguageFallbackOrder_u24lambda_u240 = CollectionsKt.createListBuilder();
        LanguageMapper languageMapper = LanguageMapper.INSTANCE;
        String requestedDbCode = LanguageMapper.toDbCode(requestedLanguage);
        $this$buildLanguageFallbackOrder_u24lambda_u240.add(requestedDbCode);
        String str = preferredLanguage;
        if (!(str == null || str.length() == 0) && list.contains(preferredLanguage)) {
            $this$buildLanguageFallbackOrder_u24lambda_u240.add(preferredLanguage);
        }
        if (!Intrinsics.areEqual(requestedDbCode, "0")) {
            $this$buildLanguageFallbackOrder_u24lambda_u240.add("0");
        }
        for (String it : list) {
            LanguageMapper languageMapper2 = LanguageMapper.INSTANCE;
            $this$buildLanguageFallbackOrder_u24lambda_u240.add(LanguageMapper.toDbCode(it));
        }
        return CollectionsKt.distinct(CollectionsKt.build($this$buildLanguageFallbackOrder_u24lambda_u240));
    }
}
