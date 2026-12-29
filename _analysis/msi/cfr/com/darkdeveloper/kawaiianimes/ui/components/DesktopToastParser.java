/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 */
package com.darkdeveloper.kawaiianimes.ui.components;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.ui.components.DesktopToastContent;
import com.darkdeveloper.kawaiianimes.ui.components.ToastKind;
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

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u00c1\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0005J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00ca\u0001\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u000f"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/components/DesktopToastParser;", "", "<init>", "()V", "ADDED_PREFIX", "", "REMOVED_PREFIX", "errorMarkers", "", "parse", "Lcom/darkdeveloper/kawaiianimes/ui/components/DesktopToastContent;", "message", "kindOf", "Lcom/darkdeveloper/kawaiianimes/ui/components/ToastKind;", "list", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
@SourceDebugExtension(value={"SMAP\nDesktopToastContent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopToastContent.kt\ncom/darkdeveloper/kawaiianimes/ui/components/DesktopToastParser\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,80:1\n2091#2,3:81\n*S KotlinDebug\n*F\n+ 1 DesktopToastContent.kt\ncom/darkdeveloper/kawaiianimes/ui/components/DesktopToastParser\n*L\n60#1:81,3\n*E\n"})
public final class DesktopToastParser {
    public static final DesktopToastParser INSTANCE = new DesktopToastParser();
    private static final String ADDED_PREFIX = "A\u00f1adido a la lista de ";
    private static final String REMOVED_PREFIX = "Eliminado de la lista de ";
    private static final List<String> errorMarkers;
    @JvmField
    private static int $stable;

    private DesktopToastParser() {
    }

    /*
     * WARNING - void declaration
     */
    public final DesktopToastContent parse(String message) {
        void var1_1;
        void var3_5;
        boolean bl;
        Boolean added;
        Intrinsics.checkNotNullParameter((Object)message, (String)"message");
        String text = ((Object)StringsKt.trim((CharSequence)message)).toString();
        if ((StringsKt.startsWith((String)text, (String)ADDED_PREFIX, (boolean)true) ? Boolean.TRUE : (added = StringsKt.startsWith((String)text, (String)REMOVED_PREFIX, (boolean)true) ? Boolean.FALSE : null)) != null) {
            String list;
            String string2 = text.substring((added != false ? ADDED_PREFIX : REMOVED_PREFIX).length());
            Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"substring(...)");
            text = list = ((Object)StringsKt.trim((CharSequence)string2)).toString();
            Intrinsics.checkNotNullParameter((Object)text, (String)"list");
            String string3 = text.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue((Object)string3, (String)"toLowerCase(...)");
            text = string3;
            return new DesktopToastContent(StringsKt.contains$default((CharSequence)string3, (CharSequence)"favorit", (boolean)false, (int)2, null) ? ToastKind.Favorite : (StringsKt.contains$default((CharSequence)text, (CharSequence)"viendo", (boolean)false, (int)2, null) ? ToastKind.Watching : (StringsKt.contains$default((CharSequence)text, (CharSequence)"finaliz", (boolean)false, (int)2, null) || StringsKt.contains$default((CharSequence)text, (CharSequence)"terminad", (boolean)false, (int)2, null) ? ToastKind.Finished : (StringsKt.contains$default((CharSequence)text, (CharSequence)"despu\u00e9s", (boolean)false, (int)2, null) || StringsKt.contains$default((CharSequence)text, (CharSequence)"despues", (boolean)false, (int)2, null) ? ToastKind.WatchLater : ToastKind.Info))), (added != false ? "A\u00f1adido a " : "Quitado de ") + list, added != false ? "Lo encuentras en tu perfil" : null, added);
        }
        if (StringsKt.contains((CharSequence)text, (CharSequence)"cola", (boolean)true) && (StringsKt.contains((CharSequence)text, (CharSequence)"agregad", (boolean)true) || StringsKt.contains((CharSequence)text, (CharSequence)"descargad", (boolean)true))) {
            return new DesktopToastContent(ToastKind.Download, text, "Se descargan en segundo plano", Boolean.TRUE);
        }
        Iterable $this$any$iv = errorMarkers;
        if (!($this$any$iv instanceof Collection) || !((Collection)$this$any$iv).isEmpty()) {
            Iterator iterator;
            iterator = iterator.iterator();
            while (iterator.hasNext()) {
                Object list = iterator.next();
                String it = (String)list;
                if (!StringsKt.contains((CharSequence)text, (CharSequence)it, (boolean)true)) continue;
                bl = true;
                break;
            }
        } else {
            bl = false;
        }
        boolean isError = bl;
        return new DesktopToastContent(var3_5 != false ? ToastKind.Error : ToastKind.Info, (String)var1_1, null, null);
    }

    private static ToastKind kindOf(String list) {
        String string2;
        Intrinsics.checkNotNullParameter((Object)list, (String)"list");
        String string3 = list.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue((Object)string3, (String)"toLowerCase(...)");
        String name = string3;
        if (StringsKt.contains$default((CharSequence)string3, (CharSequence)"favorit", (boolean)false, (int)2, null)) {
            return ToastKind.Favorite;
        }
        if (StringsKt.contains$default((CharSequence)name, (CharSequence)"viendo", (boolean)false, (int)2, null)) {
            return ToastKind.Watching;
        }
        if (StringsKt.contains$default((CharSequence)name, (CharSequence)"finaliz", (boolean)false, (int)2, null) || StringsKt.contains$default((CharSequence)name, (CharSequence)"terminad", (boolean)false, (int)2, null)) {
            return ToastKind.Finished;
        }
        if (StringsKt.contains$default((CharSequence)name, (CharSequence)"despu\u00e9s", (boolean)false, (int)2, null) || StringsKt.contains$default((CharSequence)string2, (CharSequence)"despues", (boolean)false, (int)2, null)) {
            return ToastKind.WatchLater;
        }
        return ToastKind.Info;
    }

    static {
        Object[] objectArray = new String[7];
        Object[] objectArray2 = objectArray;
        objectArray[0] = "error";
        objectArray2[1] = "no se pudo";
        objectArray2[2] = "fall\u00f3";
        objectArray2[3] = "fallo";
        objectArray2[4] = "int\u00e9ntalo";
        objectArray2[5] = "intenta de nuevo";
        objectArray2[6] = "alcanzaste el l\u00edmite";
        errorMarkers = CollectionsKt.listOf((Object[])objectArray2);
    }
}

