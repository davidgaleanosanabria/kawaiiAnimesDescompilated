package com.darkdeveloper.kawaiianimes.ui.auth;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: EmailSuggestions.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/auth/EmailSuggestions.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\n\u001a\u00020\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\f\b\f\u0012\b\b\r\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u000b"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/auth/EmailSuggestions;", "", "<init>", "()V", "LIMIT", "", "domains", "", "", "forInput", "input", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nEmailSuggestions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EmailSuggestions.kt\ncom/darkdeveloper/kawaiianimes/ui/auth/EmailSuggestions\n+ 2 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,30:1\n1111#2,2:31\n777#3:33\n873#3,2:34\n1745#3:36\n1820#3,3:37\n*S KotlinDebug\n*F\n+ 1 EmailSuggestions.kt\ncom/darkdeveloper/kawaiianimes/ui/auth/EmailSuggestions\n*L\n25#1:31,2\n27#1:33\n27#1:34,2\n27#1:36\n27#1:37,3\n*E\n"})
public final class EmailSuggestions {
    private static int LIMIT = 5;

    @JvmField
    private static int $stable;
    public static final EmailSuggestions INSTANCE = new EmailSuggestions();
    private static final List<String> domains = CollectionsKt.listOf(new String[]{"gmail.com", "hotmail.com", "outlook.com", "yahoo.com", "icloud.com", "live.com", "outlook.es", "hotmail.es", "yahoo.es", "protonmail.com", "proton.me", "msn.com"});

    private EmailSuggestions() {
    }

    public static List<String> forInput(String input) {
        boolean z;
        Intrinsics.checkNotNullParameter(input, "input");
        int at = StringsKt.indexOf$default(input, '@', 0, false, 6, (Object) null);
        if (at <= 0 || at != StringsKt.lastIndexOf$default(input, '@', 0, false, 6, (Object) null)) {
            return CollectionsKt.emptyList();
        }
        CharSequence local = input.substring(0, at);
        Intrinsics.checkNotNullExpressionValue(local, "substring(...)");
        CharSequence $this$any$iv = local;
        int i = 0;
        while (true) {
            if (i >= $this$any$iv.length()) {
                z = false;
                break;
            }
            if (CharsKt.isWhitespace($this$any$iv.charAt(i))) {
                z = true;
                break;
            }
            i++;
        }
        if (z) {
            return CollectionsKt.emptyList();
        }
        String strSubstring = input.substring(at + 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        String typed = strSubstring.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(typed, "toLowerCase(...)");
        Iterable $this$filterTo$iv$iv = domains;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filterTo$iv$iv) {
            String it = (String) element$iv$iv;
            if (StringsKt.startsWith$default(it, typed, false, 2, (Object) null) && !Intrinsics.areEqual(it, typed)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$map$iv = CollectionsKt.take((List) destination$iv$iv, 5);
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            destination$iv$iv2.add(local + "@" + ((String) item$iv$iv));
        }
        return (List) destination$iv$iv2;
    }
}
