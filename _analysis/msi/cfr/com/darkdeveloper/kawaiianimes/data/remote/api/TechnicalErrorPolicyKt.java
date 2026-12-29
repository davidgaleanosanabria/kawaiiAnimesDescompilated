/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.text.StringsKt
 */
package com.darkdeveloper.kawaiianimes.data.remote.api;

import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0010\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u001a\u0010\u0010\u0003\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u00a8\u0006\u0004"}, d2={"sanitizePlaybackErrorMessage", "", "rawMessage", "sanitizeDownloadErrorMessage", "KawaiiAnimesKMP:composeApp"})
public final class TechnicalErrorPolicyKt {
    /*
     * WARNING - void declaration
     */
    public static final String sanitizePlaybackErrorMessage(String rawMessage) {
        void var1_1;
        String string2 = rawMessage;
        String string3 = string2 != null ? ((Object)StringsKt.trim((CharSequence)string2)).toString() : null;
        if (string3 == null) {
            string3 = "";
        }
        String raw = string3;
        String string4 = string3.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue((Object)string4, (String)"toLowerCase(...)");
        String normalized = string4;
        if (StringsKt.startsWith$default((String)raw, (String)"Debes cargar el capitulo", (boolean)false, (int)2, null) || StringsKt.startsWith$default((String)raw, (String)"El servidor ", (boolean)false, (int)2, null) || StringsKt.startsWith$default((String)raw, (String)"No se encontr\u00f3 el controlador de video", (boolean)false, (int)2, null) || StringsKt.startsWith$default((String)raw, (String)"No se pudo crear el contexto gr\u00e1fico", (boolean)false, (int)2, null) || StringsKt.startsWith$default((String)raw, (String)"No se pudo inicializar el decodificador de video", (boolean)false, (int)2, null)) {
            String string5;
            return string5;
        }
        if (StringsKt.contains$default((CharSequence)normalized, (CharSequence)"internet_disconnected", (boolean)false, (int)2, null) || StringsKt.contains$default((CharSequence)normalized, (CharSequence)"network is unreachable", (boolean)false, (int)2, null) || StringsKt.contains$default((CharSequence)normalized, (CharSequence)"unable to resolve host", (boolean)false, (int)2, null)) {
            return "Se perdi\u00f3 la conexi\u00f3n a internet";
        }
        if (StringsKt.contains$default((CharSequence)normalized, (CharSequence)"timeout", (boolean)false, (int)2, null) || StringsKt.contains$default((CharSequence)normalized, (CharSequence)"timed out", (boolean)false, (int)2, null)) {
            return "El servidor de video tard\u00f3 demasiado en responder";
        }
        if (StringsKt.contains$default((CharSequence)normalized, (CharSequence)"403", (boolean)false, (int)2, null) || StringsKt.contains$default((CharSequence)normalized, (CharSequence)"404", (boolean)false, (int)2, null)) {
            return "El enlace del video venci\u00f3 o ya no est\u00e1 disponible";
        }
        if (StringsKt.contains$default((CharSequence)normalized, (CharSequence)"mediacodec", (boolean)false, (int)2, null) || StringsKt.contains$default((CharSequence)normalized, (CharSequence)"decoder", (boolean)false, (int)2, null) || StringsKt.contains$default((CharSequence)normalized, (CharSequence)"codec", (boolean)false, (int)2, null) || StringsKt.contains$default((CharSequence)normalized, (CharSequence)"queueinputbuffer", (boolean)false, (int)2, null) || StringsKt.contains$default((CharSequence)normalized, (CharSequence)"releaseoutputbuffer", (boolean)false, (int)2, null) || StringsKt.contains$default((CharSequence)((CharSequence)var1_1), (CharSequence)"released state", (boolean)false, (int)2, null)) {
            return "El decodificador del dispositivo no pudo continuar la reproducci\u00f3n";
        }
        return "No se pudo continuar la reproducci\u00f3n. Intenta nuevamente";
    }

    public static final String sanitizeDownloadErrorMessage(String rawMessage) {
        String string2;
        String normalized;
        String string3;
        String string4;
        String string5 = rawMessage;
        if (string5 != null) {
            String string6 = string5.toLowerCase(Locale.ROOT);
            string4 = string6;
            Intrinsics.checkNotNullExpressionValue((Object)string6, (String)"toLowerCase(...)");
        } else {
            string4 = string3 = null;
        }
        if (string4 == null) {
            string3 = normalized = "";
        }
        if (StringsKt.contains$default((CharSequence)string3, (CharSequence)"no space", (boolean)false, (int)2, null) || StringsKt.contains$default((CharSequence)normalized, (CharSequence)"enospc", (boolean)false, (int)2, null) || StringsKt.contains$default((CharSequence)normalized, (CharSequence)"disk full", (boolean)false, (int)2, null)) {
            return "No hay suficiente espacio disponible para completar la descarga";
        }
        if (StringsKt.contains$default((CharSequence)normalized, (CharSequence)"internet_disconnected", (boolean)false, (int)2, null) || StringsKt.contains$default((CharSequence)normalized, (CharSequence)"unknownhost", (boolean)false, (int)2, null) || StringsKt.contains$default((CharSequence)normalized, (CharSequence)"unable to resolve host", (boolean)false, (int)2, null) || StringsKt.contains$default((CharSequence)normalized, (CharSequence)"network is unreachable", (boolean)false, (int)2, null)) {
            return "No se pudo descargar. Revisa tu conexi\u00f3n a internet";
        }
        if (StringsKt.contains$default((CharSequence)normalized, (CharSequence)"timeout", (boolean)false, (int)2, null) || StringsKt.contains$default((CharSequence)normalized, (CharSequence)"timed out", (boolean)false, (int)2, null)) {
            return "El servidor tard\u00f3 demasiado en responder durante la descarga";
        }
        if (StringsKt.contains$default((CharSequence)normalized, (CharSequence)"403", (boolean)false, (int)2, null) || StringsKt.contains$default((CharSequence)normalized, (CharSequence)"404", (boolean)false, (int)2, null) || StringsKt.contains$default((CharSequence)string2, (CharSequence)"expired", (boolean)false, (int)2, null)) {
            return "El enlace de descarga venci\u00f3 y no pudo renovarse";
        }
        return "La descarga se interrumpi\u00f3 y no pudo reanudarse";
    }
}

