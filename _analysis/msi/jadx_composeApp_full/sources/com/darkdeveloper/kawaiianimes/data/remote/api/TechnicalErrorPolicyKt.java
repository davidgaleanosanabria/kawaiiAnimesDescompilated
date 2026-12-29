package com.darkdeveloper.kawaiianimes.data.remote.api;

import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: TechnicalErrorPolicy.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/remote/api/TechnicalErrorPolicyKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0010\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u001a\u0010\u0010\u0003\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001¨\u0006\u0004"}, d2 = {"sanitizePlaybackErrorMessage", "", "rawMessage", "sanitizeDownloadErrorMessage", "KawaiiAnimesKMP:composeApp"})
public final class TechnicalErrorPolicyKt {
    public static final String sanitizePlaybackErrorMessage(String rawMessage) {
        String string = rawMessage != null ? StringsKt.trim(rawMessage).toString() : null;
        if (string == null) {
            string = "";
        }
        String raw = string;
        String normalized = string.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(normalized, "toLowerCase(...)");
        if (StringsKt.startsWith$default(raw, "Debes cargar el capitulo", false, 2, (Object) null) || StringsKt.startsWith$default(raw, "El servidor ", false, 2, (Object) null) || StringsKt.startsWith$default(raw, "No se encontró el controlador de video", false, 2, (Object) null) || StringsKt.startsWith$default(raw, "No se pudo crear el contexto gráfico", false, 2, (Object) null) || StringsKt.startsWith$default(raw, "No se pudo inicializar el decodificador de video", false, 2, (Object) null)) {
            return raw;
        }
        if (StringsKt.contains$default(normalized, "internet_disconnected", false, 2, (Object) null) || StringsKt.contains$default(normalized, "network is unreachable", false, 2, (Object) null) || StringsKt.contains$default(normalized, "unable to resolve host", false, 2, (Object) null)) {
            return "Se perdió la conexión a internet";
        }
        if (StringsKt.contains$default(normalized, "timeout", false, 2, (Object) null) || StringsKt.contains$default(normalized, "timed out", false, 2, (Object) null)) {
            return "El servidor de video tardó demasiado en responder";
        }
        if (StringsKt.contains$default(normalized, "403", false, 2, (Object) null) || StringsKt.contains$default(normalized, "404", false, 2, (Object) null)) {
            return "El enlace del video venció o ya no está disponible";
        }
        if (StringsKt.contains$default(normalized, "mediacodec", false, 2, (Object) null) || StringsKt.contains$default(normalized, "decoder", false, 2, (Object) null) || StringsKt.contains$default(normalized, "codec", false, 2, (Object) null) || StringsKt.contains$default(normalized, "queueinputbuffer", false, 2, (Object) null) || StringsKt.contains$default(normalized, "releaseoutputbuffer", false, 2, (Object) null) || StringsKt.contains$default(normalized, "released state", false, 2, (Object) null)) {
            return "El decodificador del dispositivo no pudo continuar la reproducción";
        }
        return "No se pudo continuar la reproducción. Intenta nuevamente";
    }

    public static final String sanitizeDownloadErrorMessage(String rawMessage) {
        String lowerCase;
        if (rawMessage != null) {
            lowerCase = rawMessage.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = null;
        }
        if (lowerCase == null) {
            lowerCase = "";
        }
        String normalized = lowerCase;
        if (StringsKt.contains$default(lowerCase, "no space", false, 2, (Object) null) || StringsKt.contains$default(normalized, "enospc", false, 2, (Object) null) || StringsKt.contains$default(normalized, "disk full", false, 2, (Object) null)) {
            return "No hay suficiente espacio disponible para completar la descarga";
        }
        if (StringsKt.contains$default(normalized, "internet_disconnected", false, 2, (Object) null) || StringsKt.contains$default(normalized, "unknownhost", false, 2, (Object) null) || StringsKt.contains$default(normalized, "unable to resolve host", false, 2, (Object) null) || StringsKt.contains$default(normalized, "network is unreachable", false, 2, (Object) null)) {
            return "No se pudo descargar. Revisa tu conexión a internet";
        }
        if (StringsKt.contains$default(normalized, "timeout", false, 2, (Object) null) || StringsKt.contains$default(normalized, "timed out", false, 2, (Object) null)) {
            return "El servidor tardó demasiado en responder durante la descarga";
        }
        if (StringsKt.contains$default(normalized, "403", false, 2, (Object) null) || StringsKt.contains$default(normalized, "404", false, 2, (Object) null) || StringsKt.contains$default(normalized, "expired", false, 2, (Object) null)) {
            return "El enlace de descarga venció y no pudo renovarse";
        }
        return "La descarga se interrumpió y no pudo reanudarse";
    }
}
