/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.Regex
 *  kotlin.text.RegexOption
 *  kotlin.text.StringsKt
 *  kotlinx.serialization.json.JsonArray
 *  kotlinx.serialization.json.JsonElement
 *  kotlinx.serialization.json.JsonElementKt
 *  kotlinx.serialization.json.JsonObject
 *  kotlinx.serialization.json.JsonPrimitive
 */
package com.darkdeveloper.kawaiianimes.data.remote.api;

import com.darkdeveloper.kawaiianimes.data.remote.api.ApiException;
import com.darkdeveloper.kawaiianimes.data.remote.api.InvalidTokenException;
import java.lang.runtime.SwitchBootstraps;
import java.util.Collection;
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

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u00002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0018\u0010\u0003\u001a\u00020\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0006\u001a\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u00022\b\u0010\b\u001a\u0004\u0018\u00010\t\u001a\u0012\u0010\n\u001a\u00020\u0002*\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0002\u001a\n\u0010\r\u001a\u00020\u0002*\u00020\u000b\u001a\u0012\u0010\u000e\u001a\u00020\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H\u0002\u001a\u0010\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u001a\n\u0010\u0012\u001a\u00020\u0010*\u00020\u0013\"\u0014\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0014"}, d2={"sensitiveServerPatterns", "", "", "sanitizeApiErrorMessage", "rawMessage", "statusCode", "", "extractApiErrorMessage", "payload", "Lkotlinx/serialization/json/JsonElement;", "toUserFacingMessage", "", "defaultMessage", "toLoginUserFacingMessage", "loginApiMessageOrFallback", "isBearerAuthenticatedRequest", "", "authorizationHeader", "isPremiumDeviceLimit", "Lcom/darkdeveloper/kawaiianimes/data/remote/api/ApiException;", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension(value={"SMAP\nApiErrorPolicy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ApiErrorPolicy.kt\ncom/darkdeveloper/kawaiianimes/data/remote/api/ApiErrorPolicyKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,141:1\n2091#2,3:142\n1#3:145\n*S KotlinDebug\n*F\n+ 1 ApiErrorPolicy.kt\ncom/darkdeveloper/kawaiianimes/data/remote/api/ApiErrorPolicyKt\n*L\n44#1:142,3\n*E\n"})
public final class ApiErrorPolicyKt {
    private static final List<String> sensitiveServerPatterns;

    /*
     * Unable to fully structure code
     */
    public static final String sanitizeApiErrorMessage(String rawMessage, int statusCode) {
        v0 = rawMessage;
        v1 = v0 != null ? StringsKt.trim((CharSequence)v0).toString() : null;
        if (v1 == null) {
            v1 = "";
        }
        raw = v1;
        v2 = v1.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue((Object)v2, (String)"toLowerCase(...)");
        normalized = v2;
        if ((StringsKt.contains$default((CharSequence)v2, (CharSequence)"duplicate", (boolean)false, (int)2, null) || StringsKt.contains$default((CharSequence)normalized, (CharSequence)"already been taken", (boolean)false, (int)2, null)) && (StringsKt.contains$default((CharSequence)normalized, (CharSequence)"email", (boolean)false, (int)2, null) || StringsKt.contains$default((CharSequence)normalized, (CharSequence)"users_email", (boolean)false, (int)2, null) || StringsKt.contains$default((CharSequence)normalized, (CharSequence)" e ", (boolean)false, (int)2, null))) {
            return "Este correo ya est\u00e1 registrado";
        }
        if ((StringsKt.contains$default((CharSequence)normalized, (CharSequence)"duplicate", (boolean)false, (int)2, null) || StringsKt.contains$default((CharSequence)normalized, (CharSequence)"already been taken", (boolean)false, (int)2, null)) && (StringsKt.contains$default((CharSequence)normalized, (CharSequence)"name", (boolean)false, (int)2, null) || StringsKt.contains$default((CharSequence)normalized, (CharSequence)"users_name", (boolean)false, (int)2, null) || StringsKt.contains$default((CharSequence)normalized, (CharSequence)" n ", (boolean)false, (int)2, null))) {
            return "Este nombre de usuario ya est\u00e1 en uso";
        }
        if (raw.length() > 240 || StringsKt.startsWith$default((String)raw, (String)"<", (boolean)false, (int)2, null)) ** GOTO lbl-1000
        $this$any$iv = ApiErrorPolicyKt.sensitiveServerPatterns;
        if (!($this$any$iv instanceof Collection) || !((Collection)$this$any$iv).isEmpty()) {
            var3_4 = var3_4.iterator();
            while (var3_4.hasNext()) {
                var4_6 = var3_4.next();
                p0 = (CharSequence)var4_6;
                if (!StringsKt.contains$default((CharSequence)normalized, (CharSequence)p0, (boolean)false, (int)2, null)) continue;
                v3 = true;
                break;
            }
        } else {
            v3 = false;
        }
        if (v3 || new Regex("\\b(exception|fatal error)\\b", RegexOption.IGNORE_CASE).containsMatchIn((CharSequence)raw)) lbl-1000:
        // 2 sources

        {
            v4 = true;
        } else {
            v4 = isSensitive = false;
        }
        if (StringsKt.isBlank((CharSequence)raw) == false && var2_3 == false) {
            return var0;
        }
        var3_5 = var1_1;
        if (var3_5 == 400) {
            return "La solicitud no es v\u00e1lida";
        }
        if (var3_5 == 401) {
            return "Correo o contrase\u00f1a incorrectos";
        }
        if (var3_5 == 403) {
            return "No tienes permiso para realizar esta acci\u00f3n";
        }
        if (var3_5 == 404) {
            return "No se encontr\u00f3 la informaci\u00f3n solicitada";
        }
        if (var3_5 == 409) {
            return "Estos datos ya est\u00e1n registrados";
        }
        if (var3_5 == 422) {
            return "Revisa los datos ingresados";
        }
        if (var3_5 == 429) {
            return "Demasiados intentos. Espera un momento";
        }
        v5 = 500 <= var3_5 ? var3_5 < 600 : false;
        if (v5) {
            return "El servidor tuvo un problema. Intenta m\u00e1s tarde";
        }
        return "No se pudo completar la operaci\u00f3n";
    }

    public static final String extractApiErrorMessage(JsonElement payload) {
        Object object;
        Object object2;
        Object object3;
        Object object4;
        JsonElement root;
        block22: {
            Object object5;
            JsonPrimitive jsonPrimitive;
            block21: {
                JsonObject jsonObject = payload instanceof JsonObject ? (JsonObject)payload : null;
                if (jsonObject == null) {
                    return null;
                }
                root = jsonObject;
                jsonPrimitive = jsonObject.get((Object)"msg");
                jsonPrimitive = jsonPrimitive instanceof JsonPrimitive ? (JsonPrimitive)jsonPrimitive : null;
                if (jsonPrimitive != null && (jsonPrimitive = JsonElementKt.getContentOrNull((JsonPrimitive)jsonPrimitive)) != null) {
                    object3 = object4 = jsonPrimitive;
                    if ((object4 = !StringsKt.isBlank((CharSequence)((CharSequence)object4)) ? object4 : null) != null) {
                        object3 = object4;
                        return object4;
                    }
                }
                object4 = (object4 = root.get((Object)"errors")) instanceof JsonArray ? (JsonArray)object4 : null;
                jsonPrimitive = object4 != null ? (JsonElement)CollectionsKt.firstOrNull((List)((List)object4)) : null;
                JsonObject apiError = jsonPrimitive instanceof JsonObject ? (JsonObject)jsonPrimitive : null;
                Object[] objectArray = new String[2];
                object4 = objectArray;
                objectArray[0] = "detail";
                object4[1] = "title";
                for (String key : (Iterable)CollectionsKt.listOf((Object[])object4)) {
                    String string2;
                    JsonObject jsonObject2 = apiError;
                    key = jsonObject2 != null ? (JsonElement)jsonObject2.get((Object)key) : null;
                    Object object6 = key instanceof JsonPrimitive ? (JsonPrimitive)key : null;
                    if (object6 != null && (object6 = JsonElementKt.getContentOrNull((JsonPrimitive)object6)) != null) {
                        key = object6;
                        object2 = object6;
                        string2 = !StringsKt.isBlank((CharSequence)((CharSequence)object6)) ? key : null;
                    } else {
                        string2 = key = null;
                    }
                    if (string2 == null) continue;
                    object5 = key;
                    break block21;
                }
                object5 = jsonPrimitive = null;
            }
            if (object5 != null) {
                object4 = jsonPrimitive;
                return object4;
            }
            object4 = root.get((Object)"errors");
            Object object7 = object4 instanceof JsonObject ? (JsonObject)object4 : null;
            if (object7 != null && (object7 = object7.values()) != null) {
                for (JsonElement value : (Iterable)object7) {
                    Object object8;
                    if ((switch (SwitchBootstraps.typeSwitch("typeSwitch", new Object[]{JsonPrimitive.class, JsonArray.class}, (Object)value, 0)) {
                        case 0 -> JsonElementKt.getContentOrNull((JsonPrimitive)((JsonPrimitive)value));
                        case 1 -> {
                            JsonElement v8 = (JsonElement)CollectionsKt.firstOrNull((List)((List)value));
                            if (v8 != null && (v8 = JsonElementKt.getJsonPrimitive((JsonElement)v8)) != null) {
                                yield JsonElementKt.getContentOrNull((JsonPrimitive)v8);
                            }
                        }
                        default -> object2 = null;
                    }) != null) {
                        object4 = object2;
                        value = object4;
                        object8 = !StringsKt.isBlank((CharSequence)((CharSequence)object4)) ? object4 : null;
                    } else {
                        object8 = value = null;
                    }
                    if (object8 == null) continue;
                    object = value;
                    break block22;
                }
                object = null;
            } else {
                object = jsonPrimitive = null;
            }
        }
        if (object != null) {
            return object;
        }
        String[] stringArray = new String[2];
        object4 = stringArray;
        stringArray[0] = "message";
        object4[1] = "error";
        for (String key : (Iterable)CollectionsKt.listOf((Object[])object4)) {
            Object object9;
            Object object10 = (object3 = root.get(object3)) instanceof JsonPrimitive ? (JsonPrimitive)object3 : null;
            if (object10 != null && (object10 = JsonElementKt.getContentOrNull((JsonPrimitive)object10)) != null) {
                object3 = object10;
                object2 = object10;
                object9 = !StringsKt.isBlank((CharSequence)((CharSequence)object10)) ? object3 : null;
            } else {
                object9 = object3 = null;
            }
            if (object9 == null) continue;
            return object3;
        }
        return null;
    }

    /*
     * WARNING - void declaration
     */
    public static final String toUserFacingMessage(Throwable $this$toUserFacingMessage, String defaultMessage) {
        void var1_1;
        String string2;
        String string3;
        Intrinsics.checkNotNullParameter((Object)$this$toUserFacingMessage, (String)"<this>");
        Intrinsics.checkNotNullParameter((Object)defaultMessage, (String)"defaultMessage");
        if ($this$toUserFacingMessage instanceof ApiException) {
            return ApiErrorPolicyKt.sanitizeApiErrorMessage($this$toUserFacingMessage.getMessage(), ((ApiException)$this$toUserFacingMessage).getStatusCode());
        }
        if ($this$toUserFacingMessage instanceof InvalidTokenException) {
            return "Tu sesi\u00f3n expir\u00f3. Inicia sesi\u00f3n nuevamente";
        }
        String string4 = Reflection.getOrCreateKotlinClass($this$toUserFacingMessage.getClass()).getSimpleName();
        if (string4 == null) {
            string4 = "";
        }
        if ((string3 = $this$toUserFacingMessage.getMessage()) == null) {
            string3 = "";
        }
        String string5 = (string4 + " " + string3).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue((Object)string5, (String)"toLowerCase(...)");
        String diagnostic = string5;
        if (StringsKt.contains$default((CharSequence)string5, (CharSequence)"timeout", (boolean)false, (int)2, null) || StringsKt.contains$default((CharSequence)diagnostic, (CharSequence)"timed out", (boolean)false, (int)2, null)) {
            return "El servidor tard\u00f3 demasiado en responder";
        }
        if (StringsKt.contains$default((CharSequence)diagnostic, (CharSequence)"unknownhost", (boolean)false, (int)2, null) || StringsKt.contains$default((CharSequence)diagnostic, (CharSequence)"connectexception", (boolean)false, (int)2, null) || StringsKt.contains$default((CharSequence)diagnostic, (CharSequence)"network is unreachable", (boolean)false, (int)2, null) || StringsKt.contains$default((CharSequence)diagnostic, (CharSequence)"failed to connect", (boolean)false, (int)2, null)) {
            return "No se pudo conectar. Revisa tu conexi\u00f3n a internet";
        }
        if (StringsKt.contains$default((CharSequence)diagnostic, (CharSequence)"serialization", (boolean)false, (int)2, null) || StringsKt.contains$default((CharSequence)string2, (CharSequence)"json", (boolean)false, (int)2, null)) {
            return "El servidor envi\u00f3 una respuesta no v\u00e1lida";
        }
        return var1_1;
    }

    public static final String toLoginUserFacingMessage(Throwable $this$toLoginUserFacingMessage) {
        Throwable throwable;
        Intrinsics.checkNotNullParameter((Object)$this$toLoginUserFacingMessage, (String)"<this>");
        if ($this$toLoginUserFacingMessage instanceof ApiException && ((ApiException)$this$toLoginUserFacingMessage).getStatusCode() == 401) {
            return ApiErrorPolicyKt.loginApiMessageOrFallback($this$toLoginUserFacingMessage.getMessage());
        }
        if ($this$toLoginUserFacingMessage instanceof InvalidTokenException) {
            return ApiErrorPolicyKt.loginApiMessageOrFallback($this$toLoginUserFacingMessage.getMessage());
        }
        return ApiErrorPolicyKt.toUserFacingMessage(throwable, "No se pudo iniciar sesi\u00f3n");
    }

    /*
     * WARNING - void declaration
     */
    private static final String loginApiMessageOrFallback(String rawMessage) {
        String string2;
        void var1_1;
        String sanitized = ApiErrorPolicyKt.sanitizeApiErrorMessage(rawMessage, 401);
        String string3 = ((Object)StringsKt.trim((CharSequence)sanitized)).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue((Object)string3, (String)"toLowerCase(...)");
        String normalized = string3;
        boolean bl = StringsKt.isBlank((CharSequence)string3) || Intrinsics.areEqual((Object)normalized, (Object)"unauthenticated.") || Intrinsics.areEqual((Object)normalized, (Object)"unauthenticated") || Intrinsics.areEqual((Object)normalized, (Object)"unauthorized") || StringsKt.contains$default((CharSequence)normalized, (CharSequence)"token", (boolean)false, (int)2, null) || StringsKt.contains$default((CharSequence)normalized, (CharSequence)"sesi\u00f3n expir", (boolean)false, (int)2, null) || StringsKt.contains$default((CharSequence)normalized, (CharSequence)"sesi\u00f3n v\u00e1lida", (boolean)false, (int)2, null) || StringsKt.contains$default((CharSequence)((CharSequence)var1_1), (CharSequence)"sesion valida", (boolean)false, (int)2, null);
        if (bl) {
            return "El correo o la contrase\u00f1a son incorrectos";
        }
        return string2;
    }

    public static final boolean isBearerAuthenticatedRequest(String authorizationHeader) {
        String string2;
        if (authorizationHeader != null && (string2 = ((Object)StringsKt.trim((CharSequence)string2)).toString()) != null) {
            return StringsKt.startsWith((String)string2, (String)"Bearer ", (boolean)true);
        }
        return false;
    }

    public static final boolean isPremiumDeviceLimit(ApiException $this$isPremiumDeviceLimit) {
        ApiException apiException;
        Intrinsics.checkNotNullParameter((Object)$this$isPremiumDeviceLimit, (String)"<this>");
        return $this$isPremiumDeviceLimit.getStatusCode() == 409 && Intrinsics.areEqual((Object)apiException.getProblemCode(), (Object)"PREMIUM_DEVICE_LIMIT");
    }

    static {
        Object[] objectArray = new String[13];
        Object[] objectArray2 = objectArray;
        objectArray[0] = "sqlstate";
        objectArray2[1] = "queryexception";
        objectArray2[2] = "pdoexception";
        objectArray2[3] = "integrity constraint";
        objectArray2[4] = "duplicate entry";
        objectArray2[5] = "select * from";
        objectArray2[6] = "insert into";
        objectArray2[7] = "update `";
        objectArray2[8] = "delete from";
        objectArray2[9] = "stack trace";
        objectArray2[10] = "/vendor/laravel";
        objectArray2[11] = "/var/www";
        objectArray2[12] = "app\\http\\controllers";
        sensitiveServerPatterns = CollectionsKt.listOf((Object[])objectArray2);
    }
}

