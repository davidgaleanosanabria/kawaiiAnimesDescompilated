package com.darkdeveloper.kawaiianimes.data.remote.api;

import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.runtime.SwitchBootstraps;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: ApiErrorPolicy.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/remote/api/ApiErrorPolicyKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u00002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0018\u0010\u0003\u001a\u00020\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0006\u001a\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u00022\b\u0010\b\u001a\u0004\u0018\u00010\t\u001a\u0012\u0010\n\u001a\u00020\u0002*\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0002\u001a\n\u0010\r\u001a\u00020\u0002*\u00020\u000b\u001a\u0012\u0010\u000e\u001a\u00020\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H\u0002\u001a\u0010\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u001a\n\u0010\u0012\u001a\u00020\u0010*\u00020\u0013\"\u0014\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"sensitiveServerPatterns", "", "", "sanitizeApiErrorMessage", "rawMessage", "statusCode", "", "extractApiErrorMessage", "payload", "Lkotlinx/serialization/json/JsonElement;", "toUserFacingMessage", "", "defaultMessage", "toLoginUserFacingMessage", "loginApiMessageOrFallback", "isBearerAuthenticatedRequest", "", "authorizationHeader", "isPremiumDeviceLimit", "Lcom/darkdeveloper/kawaiianimes/data/remote/api/ApiException;", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension({"SMAP\nApiErrorPolicy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ApiErrorPolicy.kt\ncom/darkdeveloper/kawaiianimes/data/remote/api/ApiErrorPolicyKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,141:1\n2091#2,3:142\n1#3:145\n*S KotlinDebug\n*F\n+ 1 ApiErrorPolicy.kt\ncom/darkdeveloper/kawaiianimes/data/remote/api/ApiErrorPolicyKt\n*L\n44#1:142,3\n*E\n"})
public final class ApiErrorPolicyKt {
    private static final List<String> sensitiveServerPatterns = CollectionsKt.listOf(new String[]{"sqlstate", "queryexception", "pdoexception", "integrity constraint", "duplicate entry", "select * from", "insert into", "update `", "delete from", "stack trace", "/vendor/laravel", "/var/www", "app\\http\\controllers"});

    /* JADX WARN: Code duplicated, block: B:51:0x015e  */
    public static final String sanitizeApiErrorMessage(String rawMessage, int statusCode) {
        boolean z;
        boolean z2;
        String string = rawMessage != null ? StringsKt.trim(rawMessage).toString() : null;
        if (string == null) {
            string = "";
        }
        String raw = string;
        String normalized = string.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(normalized, "toLowerCase(...)");
        if ((StringsKt.contains$default(normalized, "duplicate", false, 2, (Object) null) || StringsKt.contains$default(normalized, "already been taken", false, 2, (Object) null)) && (StringsKt.contains$default(normalized, "email", false, 2, (Object) null) || StringsKt.contains$default(normalized, "users_email", false, 2, (Object) null) || StringsKt.contains$default(normalized, " e ", false, 2, (Object) null))) {
            return "Este correo ya está registrado";
        }
        if ((StringsKt.contains$default(normalized, "duplicate", false, 2, (Object) null) || StringsKt.contains$default(normalized, "already been taken", false, 2, (Object) null)) && (StringsKt.contains$default(normalized, "name", false, 2, (Object) null) || StringsKt.contains$default(normalized, "users_name", false, 2, (Object) null) || StringsKt.contains$default(normalized, " n ", false, 2, (Object) null))) {
            return "Este nombre de usuario ya está en uso";
        }
        if (raw.length() > 240 || StringsKt.startsWith$default(raw, "<", false, 2, (Object) null)) {
            z = true;
        } else {
            Iterable $this$any$iv = sensitiveServerPatterns;
            if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                Iterator it = $this$any$iv.iterator();
                while (true) {
                    if (it.hasNext()) {
                        CharSequence p0 = (CharSequence) it.next();
                        if (StringsKt.contains$default(normalized, p0, false, 2, (Object) null)) {
                            z2 = true;
                            break;
                        }
                    } else {
                        z2 = false;
                        break;
                    }
                }
            } else {
                z2 = false;
                break;
            }
            if (z2 || new Regex("\\b(exception|fatal error)\\b", RegexOption.IGNORE_CASE).containsMatchIn(raw)) {
                z = true;
            } else {
                z = false;
            }
        }
        boolean isSensitive = z;
        if ((!StringsKt.isBlank(raw)) && !isSensitive) {
            return raw;
        }
        if (statusCode == 400) {
            return "La solicitud no es válida";
        }
        if (statusCode == 401) {
            return "Correo o contraseña incorrectos";
        }
        if (statusCode == 403) {
            return "No tienes permiso para realizar esta acción";
        }
        if (statusCode == 404) {
            return "No se encontró la información solicitada";
        }
        if (statusCode == 409) {
            return "Estos datos ya están registrados";
        }
        if (statusCode == 422) {
            return "Revisa los datos ingresados";
        }
        if (statusCode == 429) {
            return "Demasiados intentos. Espera un momento";
        }
        boolean z3 = 500 <= statusCode && statusCode < 600;
        return z3 ? "El servidor tuvo un problema. Intenta más tarde" : "No se pudo completar la operación";
    }

    public static final String extractApiErrorMessage(JsonElement payload) {
        String str;
        String str2;
        String contentOrNull;
        Collection collectionValues;
        String contentOrNull2;
        String str3;
        String contentOrNull3;
        String contentOrNull4;
        JsonObject jsonObject = payload instanceof JsonObject ? (JsonObject) payload : null;
        if (jsonObject == null) {
            return null;
        }
        JsonObject root = jsonObject;
        Object obj = jsonObject.get("msg");
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        JsonPrimitive jsonPrimitive2 = jsonPrimitive;
        if (jsonPrimitive != null && (contentOrNull4 = JsonElementKt.getContentOrNull(jsonPrimitive2)) != null) {
            String str4 = !StringsKt.isBlank(contentOrNull4) ? contentOrNull4 : null;
            String str5 = str4;
            if (str4 != null) {
                return str5;
            }
        }
        Object obj2 = root.get("errors");
        JsonArray jsonArray = obj2 instanceof JsonArray ? (JsonArray) obj2 : null;
        JsonElement jsonElement = jsonArray != null ? (JsonElement) CollectionsKt.firstOrNull((List) jsonArray) : null;
        JsonObject apiError = jsonElement instanceof JsonObject ? (JsonObject) jsonElement : null;
        Iterator it = CollectionsKt.listOf(new String[]{"detail", "title"}).iterator();
        while (true) {
            if (!it.hasNext()) {
                str = null;
                break;
            }
            String key = (String) it.next();
            JsonElement jsonElement2 = apiError != null ? (JsonElement) apiError.get(key) : null;
            JsonPrimitive jsonPrimitive3 = jsonElement2 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement2 : null;
            String str6 = (jsonPrimitive3 == null || (contentOrNull3 = JsonElementKt.getContentOrNull(jsonPrimitive3)) == null) ? null : !StringsKt.isBlank(contentOrNull3) ? contentOrNull3 : null;
            String str7 = str6;
            if (str6 != null) {
                str = str7;
                break;
            }
        }
        String str8 = str;
        if (str != null) {
            return str8;
        }
        Object obj3 = root.get("errors");
        JsonObject jsonObject2 = obj3 instanceof JsonObject ? (JsonObject) obj3 : null;
        if (jsonObject2 == null || (collectionValues = jsonObject2.values()) == null) {
            str2 = null;
        } else {
            Iterator it2 = collectionValues.iterator();
            while (true) {
                if (it2.hasNext()) {
                    JsonPrimitive jsonPrimitive4 = (JsonElement) it2.next();
                    switch ((int) SwitchBootstraps.typeSwitch(MethodHandles.lookup(), "typeSwitch", MethodType.methodType(Integer.TYPE, Object.class, Integer.TYPE), JsonPrimitive.class, JsonArray.class).dynamicInvoker().invoke(jsonPrimitive4, 0) /* invoke-custom */) {
                        case 0:
                            contentOrNull2 = JsonElementKt.getContentOrNull(jsonPrimitive4);
                            break;
                        case 1:
                            JsonElement jsonElement3 = (JsonElement) CollectionsKt.firstOrNull((List) jsonPrimitive4);
                            if (jsonElement3 != null) {
                                JsonPrimitive jsonPrimitive5 = JsonElementKt.getJsonPrimitive(jsonElement3);
                                if (jsonPrimitive5 != null) {
                                    contentOrNull2 = JsonElementKt.getContentOrNull(jsonPrimitive5);
                                }
                                break;
                            }
                        default:
                            contentOrNull2 = null;
                            break;
                    }
                    String str9 = contentOrNull2;
                    if (contentOrNull2 != null) {
                        str3 = !StringsKt.isBlank(str9) ? str9 : null;
                    } else {
                        str3 = null;
                    }
                    String str10 = str3;
                    if (str3 != null) {
                        str2 = str10;
                    }
                } else {
                    str2 = null;
                }
            }
        }
        if (str2 != null) {
            return str2;
        }
        for (String key2 : CollectionsKt.listOf(new String[]{"message", "error"})) {
            Object obj4 = root.get(key2);
            JsonPrimitive jsonPrimitive6 = obj4 instanceof JsonPrimitive ? (JsonPrimitive) obj4 : null;
            String str11 = (jsonPrimitive6 == null || (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive6)) == null) ? null : !StringsKt.isBlank(contentOrNull) ? contentOrNull : null;
            String str12 = str11;
            if (str11 != null) {
                return str12;
            }
        }
        return null;
    }

    public static final String toUserFacingMessage(Throwable $this$toUserFacingMessage, String defaultMessage) {
        Intrinsics.checkNotNullParameter($this$toUserFacingMessage, "<this>");
        Intrinsics.checkNotNullParameter(defaultMessage, "defaultMessage");
        if ($this$toUserFacingMessage instanceof ApiException) {
            return sanitizeApiErrorMessage($this$toUserFacingMessage.getMessage(), ((ApiException) $this$toUserFacingMessage).getStatusCode());
        }
        if ($this$toUserFacingMessage instanceof InvalidTokenException) {
            return "Tu sesión expiró. Inicia sesión nuevamente";
        }
        String simpleName = Reflection.getOrCreateKotlinClass($this$toUserFacingMessage.getClass()).getSimpleName();
        if (simpleName == null) {
            simpleName = "";
        }
        String message = $this$toUserFacingMessage.getMessage();
        if (message == null) {
            message = "";
        }
        String diagnostic = (simpleName + " " + message).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(diagnostic, "toLowerCase(...)");
        if (StringsKt.contains$default(diagnostic, "timeout", false, 2, (Object) null) || StringsKt.contains$default(diagnostic, "timed out", false, 2, (Object) null)) {
            return "El servidor tardó demasiado en responder";
        }
        if (StringsKt.contains$default(diagnostic, "unknownhost", false, 2, (Object) null) || StringsKt.contains$default(diagnostic, "connectexception", false, 2, (Object) null) || StringsKt.contains$default(diagnostic, "network is unreachable", false, 2, (Object) null) || StringsKt.contains$default(diagnostic, "failed to connect", false, 2, (Object) null)) {
            return "No se pudo conectar. Revisa tu conexión a internet";
        }
        if (StringsKt.contains$default(diagnostic, "serialization", false, 2, (Object) null) || StringsKt.contains$default(diagnostic, "json", false, 2, (Object) null)) {
            return "El servidor envió una respuesta no válida";
        }
        return defaultMessage;
    }

    public static final String toLoginUserFacingMessage(Throwable $this$toLoginUserFacingMessage) {
        Intrinsics.checkNotNullParameter($this$toLoginUserFacingMessage, "<this>");
        if (($this$toLoginUserFacingMessage instanceof ApiException) && ((ApiException) $this$toLoginUserFacingMessage).getStatusCode() == 401) {
            return loginApiMessageOrFallback($this$toLoginUserFacingMessage.getMessage());
        }
        if ($this$toLoginUserFacingMessage instanceof InvalidTokenException) {
            return loginApiMessageOrFallback($this$toLoginUserFacingMessage.getMessage());
        }
        return toUserFacingMessage($this$toLoginUserFacingMessage, "No se pudo iniciar sesión");
    }

    private static final String loginApiMessageOrFallback(String rawMessage) {
        String sanitized = sanitizeApiErrorMessage(rawMessage, 401);
        String normalized = StringsKt.trim(sanitized).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(normalized, "toLowerCase(...)");
        if (StringsKt.isBlank(normalized) || Intrinsics.areEqual(normalized, "unauthenticated.") || Intrinsics.areEqual(normalized, "unauthenticated") || Intrinsics.areEqual(normalized, "unauthorized") || StringsKt.contains$default(normalized, "token", false, 2, (Object) null) || StringsKt.contains$default(normalized, "sesión expir", false, 2, (Object) null) || StringsKt.contains$default(normalized, "sesión válida", false, 2, (Object) null) || StringsKt.contains$default(normalized, "sesion valida", false, 2, (Object) null)) {
            return "El correo o la contraseña son incorrectos";
        }
        return sanitized;
    }

    public static final boolean isBearerAuthenticatedRequest(String authorizationHeader) {
        String string;
        return (authorizationHeader == null || (string = StringsKt.trim(authorizationHeader).toString()) == null || !StringsKt.startsWith(string, "Bearer ", true)) ? false : true;
    }

    public static final boolean isPremiumDeviceLimit(ApiException $this$isPremiumDeviceLimit) {
        Intrinsics.checkNotNullParameter($this$isPremiumDeviceLimit, "<this>");
        return $this$isPremiumDeviceLimit.getStatusCode() == 409 && Intrinsics.areEqual($this$isPremiumDeviceLimit.getProblemCode(), "PREMIUM_DEVICE_LIMIT");
    }
}
