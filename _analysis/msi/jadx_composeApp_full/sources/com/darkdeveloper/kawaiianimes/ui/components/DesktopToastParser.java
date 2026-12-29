package com.darkdeveloper.kawaiianimes.ui.components;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: DesktopToastContent.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/components/DesktopToastParser.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0005J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\bX\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u000f"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/components/DesktopToastParser;", "", "<init>", "()V", "ADDED_PREFIX", "", "REMOVED_PREFIX", "errorMarkers", "", "parse", "Lcom/darkdeveloper/kawaiianimes/ui/components/DesktopToastContent;", "message", "kindOf", "Lcom/darkdeveloper/kawaiianimes/ui/components/ToastKind;", "list", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nDesktopToastContent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopToastContent.kt\ncom/darkdeveloper/kawaiianimes/ui/components/DesktopToastParser\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,80:1\n2091#2,3:81\n*S KotlinDebug\n*F\n+ 1 DesktopToastContent.kt\ncom/darkdeveloper/kawaiianimes/ui/components/DesktopToastParser\n*L\n60#1:81,3\n*E\n"})
public final class DesktopToastParser {
    private static final String ADDED_PREFIX = "Añadido a la lista de ";
    private static final String REMOVED_PREFIX = "Eliminado de la lista de ";

    @JvmField
    private static int $stable;
    public static final DesktopToastParser INSTANCE = new DesktopToastParser();
    private static final List<String> errorMarkers = CollectionsKt.listOf(new String[]{"error", "no se pudo", "falló", "fallo", "inténtalo", "intenta de nuevo", "alcanzaste el límite"});

    private DesktopToastParser() {
    }

    public final DesktopToastContent parse(String message) {
        Boolean bool;
        boolean z;
        ToastKind toastKind;
        Intrinsics.checkNotNullParameter(message, "message");
        String text = StringsKt.trim(message).toString();
        if (StringsKt.startsWith(text, ADDED_PREFIX, true)) {
            bool = Boolean.TRUE;
        } else {
            bool = StringsKt.startsWith(text, REMOVED_PREFIX, true) ? Boolean.FALSE : null;
        }
        Boolean added = bool;
        if (bool != null) {
            String strSubstring = text.substring((added.booleanValue() ? ADDED_PREFIX : REMOVED_PREFIX).length());
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            String list = StringsKt.trim(strSubstring).toString();
            Intrinsics.checkNotNullParameter(list, "list");
            String text2 = list.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(text2, "toLowerCase(...)");
            if (StringsKt.contains$default(text2, "favorit", false, 2, (Object) null)) {
                toastKind = ToastKind.Favorite;
            } else if (StringsKt.contains$default(text2, "viendo", false, 2, (Object) null)) {
                toastKind = ToastKind.Watching;
            } else if (StringsKt.contains$default(text2, "finaliz", false, 2, (Object) null) || StringsKt.contains$default(text2, "terminad", false, 2, (Object) null)) {
                toastKind = ToastKind.Finished;
            } else {
                toastKind = (StringsKt.contains$default(text2, "después", false, 2, (Object) null) || StringsKt.contains$default(text2, "despues", false, 2, (Object) null)) ? ToastKind.WatchLater : ToastKind.Info;
            }
            return new DesktopToastContent(toastKind, (added.booleanValue() ? "Añadido a " : "Quitado de ") + list, added.booleanValue() ? "Lo encuentras en tu perfil" : null, added);
        }
        if (!StringsKt.contains(text, "cola", true) || (!StringsKt.contains(text, "agregad", true) && !StringsKt.contains(text, "descargad", true))) {
            Iterable $this$any$iv = errorMarkers;
            if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                Iterator it = $this$any$iv.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = false;
                        break;
                    }
                    String it2 = (String) it.next();
                    if (StringsKt.contains(text, it2, true)) {
                        z = true;
                        break;
                    }
                }
            } else {
                z = false;
                break;
            }
            boolean isError = z;
            return new DesktopToastContent(isError ? ToastKind.Error : ToastKind.Info, text, null, null);
        }
        return new DesktopToastContent(ToastKind.Download, text, "Se descargan en segundo plano", Boolean.TRUE);
    }

    private static ToastKind kindOf(String list) {
        Intrinsics.checkNotNullParameter(list, "list");
        String name = list.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(name, "toLowerCase(...)");
        if (StringsKt.contains$default(name, "favorit", false, 2, (Object) null)) {
            return ToastKind.Favorite;
        }
        if (StringsKt.contains$default(name, "viendo", false, 2, (Object) null)) {
            return ToastKind.Watching;
        }
        if (StringsKt.contains$default(name, "finaliz", false, 2, (Object) null) || StringsKt.contains$default(name, "terminad", false, 2, (Object) null)) {
            return ToastKind.Finished;
        }
        return (StringsKt.contains$default(name, "después", false, 2, (Object) null) || StringsKt.contains$default(name, "despues", false, 2, (Object) null)) ? ToastKind.WatchLater : ToastKind.Info;
    }
}
