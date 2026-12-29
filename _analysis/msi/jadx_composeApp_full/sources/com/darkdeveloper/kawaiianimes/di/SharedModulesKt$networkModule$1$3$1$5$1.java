package com.darkdeveloper.kawaiianimes.di;

import com.darkdeveloper.kawaiianimes.data.remote.api.ApiErrorPolicyKt;
import com.darkdeveloper.kawaiianimes.data.remote.api.ApiException;
import com.darkdeveloper.kawaiianimes.data.remote.api.InvalidTokenException;
import com.darkdeveloper.kawaiianimes.data.remote.api.SessionRejections;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpResponseKt;
import io.ktor.http.HttpStatusCode;
import io.ktor.http.HttpStatusCodeKt;
import java.nio.charset.Charset;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: SharedModules.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/di/SharedModulesKt$networkModule$1$3$1$5$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "response", "Lio/ktor/client/statement/HttpResponse;"})
@DebugMetadata(f = "SharedModules.kt", l = {244, 291}, nl = {248, 292}, i = {0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, s = {"L$0", "L$1", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "Z$0"}, n = {"response", "url", "isOurApi", "response", "url", "body", "errorObject", "msg", "apiError", "apiMeta", "bodyCooldownSeconds", "headerCooldownSeconds", "cooldownSeconds", "dailyLimit", "earnedToday", "leftToday", "authorization", "error", "isOurApi"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.di.SharedModulesKt$networkModule$1$3$1$5$1", v = 2)
@SourceDebugExtension({"SMAP\nSharedModules.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedModules.kt\ncom/darkdeveloper/kawaiianimes/di/SharedModulesKt$networkModule$1$3$1$5$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,556:1\n1#2:557\n*E\n"})
final class SharedModulesKt$networkModule$1$3$1$5$1 extends SuspendLambda implements Function2<HttpResponse, Continuation<? super Unit>, Object> {
    private Object L$1;
    private Object L$2;
    private Object L$3;
    private Object L$4;
    private Object L$5;
    private Object L$6;
    private Object L$7;
    private Object L$8;
    private Object L$9;
    private Object L$10;
    private Object L$11;
    private Object L$12;
    private Object L$13;
    private InvalidTokenException L$14$5f790d9c;
    private boolean Z$0;
    private int label;
    private /* synthetic */ Object L$0;
    private /* synthetic */ Json $networkJson;
    private /* synthetic */ SessionRejections $sessionRejections;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SharedModulesKt$networkModule$1$3$1$5$1(Json $networkJson, SessionRejections $sessionRejections, Continuation<? super SharedModulesKt$networkModule$1$3$1$5$1> continuation) {
        super(2, continuation);
        this.$networkJson = $networkJson;
        this.$sessionRejections = $sessionRejections;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        Continuation<Unit> sharedModulesKt$networkModule$1$3$1$5$1 = new SharedModulesKt$networkModule$1$3$1$5$1(this.$networkJson, this.$sessionRejections, continuation);
        sharedModulesKt$networkModule$1$3$1$5$1.L$0 = value;
        return sharedModulesKt$networkModule$1$3$1$5$1;
    }

    private Object invoke(HttpResponse p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:109:0x0410  */
    /* JADX WARN: Code duplicated, block: B:111:0x041c  */
    /* JADX WARN: Code duplicated, block: B:113:0x0423  */
    /* JADX WARN: Code duplicated, block: B:114:0x0429  */
    /* JADX WARN: Code duplicated, block: B:18:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:19:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:22:0x00df  */
    /* JADX WARN: Code duplicated, block: B:23:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:29:0x0107  */
    /* JADX WARN: Code duplicated, block: B:32:0x010f  */
    /* JADX WARN: Code duplicated, block: B:34:0x011b  */
    /* JADX WARN: Code duplicated, block: B:35:0x0121  */
    /* JADX WARN: Code duplicated, block: B:45:0x0155  */
    /* JADX WARN: Code duplicated, block: B:47:0x015b  */
    /* JADX WARN: Code duplicated, block: B:49:0x0167  */
    /* JADX WARN: Code duplicated, block: B:51:0x016e  */
    /* JADX WARN: Code duplicated, block: B:52:0x0174  */
    /* JADX WARN: Code duplicated, block: B:55:0x0188  */
    /* JADX WARN: Code duplicated, block: B:67:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:75:0x020b  */
    /* JADX WARN: Code duplicated, block: B:83:0x0236  */
    /* JADX WARN: Code duplicated, block: B:91:0x0261  */
    public final Object invokeSuspend(Object $result) throws InvalidTokenException, ApiException {
        InvalidTokenException error;
        boolean isOurApi;
        String url;
        Object objBodyAsText$default;
        String body;
        JsonObject jsonObject;
        JsonObject errorObject;
        String msg;
        JsonElement jsonElement;
        JsonElement jsonElement2;
        JsonArray jsonArray;
        JsonObject jsonObject2;
        JsonObject apiError;
        JsonObject jsonObject3;
        JsonObject apiMeta;
        Integer intOrNull;
        JsonElement jsonElement3;
        JsonPrimitive jsonPrimitive;
        Integer num;
        Integer cooldownSeconds;
        Integer intOrNull2;
        Integer dailyLimit;
        Integer intOrNull3;
        Integer earnedToday;
        Integer intOrNull4;
        Integer leftToday;
        String content;
        JsonElement jsonElement4;
        JsonPrimitive jsonPrimitive2;
        JsonElement jsonElement5;
        JsonPrimitive jsonPrimitive3;
        JsonElement jsonElement6;
        JsonPrimitive jsonPrimitive4;
        JsonElement jsonElement7;
        JsonPrimitive jsonPrimitive5;
        String str;
        Integer intOrNull5;
        JsonElement jsonElement8;
        JsonPrimitive jsonPrimitive6;
        Integer intOrNull6;
        JsonElement jsonElement9;
        JsonElement jsonElement10;
        HttpResponse response = (HttpResponse) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                String string = response.getCall().getRequest().getUrl().toString();
                url = string;
                boolean zContains$default = StringsKt.contains$default(string, "kawaiianimes.app/api", false, 2, (Object) null);
                isOurApi = zContains$default;
                if (!zContains$default || HttpStatusCodeKt.isSuccess(response.getStatus())) {
                    return Unit.INSTANCE;
                }
                this.L$0 = response;
                this.L$1 = SpillingKt.nullOutSpilledVariable(url);
                this.Z$0 = isOurApi;
                this.label = 1;
                objBodyAsText$default = HttpResponseKt.bodyAsText$default(response, (Charset) null, (Continuation) this, 1, (Object) null);
                if (objBodyAsText$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
                body = (String) objBodyAsText$default;
                try {
                    jsonObject = JsonElementKt.getJsonObject(this.$networkJson.parseToJsonElement(body));
                    break;
                } catch (Exception unused) {
                    jsonObject = null;
                }
                errorObject = jsonObject;
                msg = ApiErrorPolicyKt.extractApiErrorMessage((JsonElement) errorObject);
                if (errorObject != null) {
                    jsonElement = (JsonElement) errorObject.get("errors");
                } else {
                    jsonElement = null;
                }
                jsonElement2 = jsonElement;
                if (jsonElement instanceof JsonArray) {
                    jsonArray = (JsonArray) jsonElement2;
                } else {
                    jsonArray = null;
                }
                JsonArray jsonArray2 = jsonArray;
                if (jsonArray != null || (jsonElement10 = (JsonElement) CollectionsKt.firstOrNull((List) jsonArray2)) == null) {
                    jsonObject2 = null;
                } else {
                    jsonObject2 = JsonElementKt.getJsonObject(jsonElement10);
                }
                apiError = jsonObject2;
                if (jsonObject2 != null) {
                    jsonElement9 = (JsonElement) jsonObject2.get("meta");
                    if (jsonElement9 != null) {
                        jsonObject3 = JsonElementKt.getJsonObject(jsonElement9);
                    } else {
                        jsonObject3 = null;
                    }
                } else {
                    jsonObject3 = null;
                }
                apiMeta = jsonObject3;
                if (errorObject == null && (jsonElement8 = (JsonElement) errorObject.get("cd")) != null && (jsonPrimitive6 = JsonElementKt.getJsonPrimitive(jsonElement8)) != null && (intOrNull6 = JsonElementKt.getIntOrNull(jsonPrimitive6)) != null) {
                    intOrNull = intOrNull6;
                } else if (apiMeta != null) {
                    jsonElement3 = (JsonElement) apiMeta.get("retry_after_seconds");
                    if (jsonElement3 != null) {
                        jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement3);
                        if (jsonPrimitive != null) {
                            intOrNull = JsonElementKt.getIntOrNull(jsonPrimitive);
                        } else {
                            intOrNull = null;
                        }
                    } else {
                        intOrNull = null;
                    }
                } else {
                    intOrNull = null;
                }
                Integer bodyCooldownSeconds = intOrNull;
                if (Intrinsics.areEqual(response.getStatus(), HttpStatusCode.Companion.getTooManyRequests())) {
                    str = response.getHeaders().get("Retry-After");
                    if (str != null || (intOrNull5 = StringsKt.toIntOrNull(str)) == null) {
                        num = null;
                    } else {
                        num = intOrNull5.intValue() >= 0 ? intOrNull5 : null;
                    }
                } else {
                    num = null;
                }
                Integer headerCooldownSeconds = num;
                cooldownSeconds = (Integer) CollectionsKt.maxOrNull(CollectionsKt.listOfNotNull(new Integer[]{bodyCooldownSeconds, headerCooldownSeconds}));
                if (errorObject != null || (jsonElement7 = (JsonElement) errorObject.get("limit")) == null || (jsonPrimitive5 = JsonElementKt.getJsonPrimitive(jsonElement7)) == null) {
                    intOrNull2 = null;
                } else {
                    intOrNull2 = JsonElementKt.getIntOrNull(jsonPrimitive5);
                }
                dailyLimit = intOrNull2;
                if (errorObject != null || (jsonElement6 = (JsonElement) errorObject.get("earned_today")) == null || (jsonPrimitive4 = JsonElementKt.getJsonPrimitive(jsonElement6)) == null) {
                    intOrNull3 = null;
                } else {
                    intOrNull3 = JsonElementKt.getIntOrNull(jsonPrimitive4);
                }
                earnedToday = intOrNull3;
                if (errorObject != null || (jsonElement5 = (JsonElement) errorObject.get("left_today")) == null || (jsonPrimitive3 = JsonElementKt.getJsonPrimitive(jsonElement5)) == null) {
                    intOrNull4 = null;
                } else {
                    intOrNull4 = JsonElementKt.getIntOrNull(jsonPrimitive3);
                }
                leftToday = intOrNull4;
                String authorization = response.getCall().getRequest().getHeaders().get("Authorization");
                if (Intrinsics.areEqual(response.getStatus(), HttpStatusCode.Companion.getUnauthorized()) || !ApiErrorPolicyKt.isBearerAuthenticatedRequest(authorization)) {
                    String strSanitizeApiErrorMessage = ApiErrorPolicyKt.sanitizeApiErrorMessage(msg, response.getStatus().getValue());
                    int value = response.getStatus().getValue();
                    if (apiError != null) {
                        jsonElement4 = (JsonElement) apiError.get("code");
                        if (jsonElement4 != null) {
                            jsonPrimitive2 = JsonElementKt.getJsonPrimitive(jsonElement4);
                            if (jsonPrimitive2 != null) {
                                content = jsonPrimitive2.getContent();
                            } else {
                                content = null;
                            }
                        } else {
                            content = null;
                        }
                    } else {
                        content = null;
                    }
                    throw new ApiException(strSanitizeApiErrorMessage, value, cooldownSeconds, dailyLimit, earnedToday, leftToday, content, apiMeta);
                }
                error = new InvalidTokenException(ApiErrorPolicyKt.sanitizeApiErrorMessage(msg, response.getStatus().getValue()));
                SessionRejections sessionRejections = this.$sessionRejections;
                if (authorization == null) {
                    throw new IllegalArgumentException("Required value was null.".toString());
                }
                this.L$0 = SpillingKt.nullOutSpilledVariable(response);
                this.L$1 = SpillingKt.nullOutSpilledVariable(url);
                this.L$2 = SpillingKt.nullOutSpilledVariable(body);
                this.L$3 = SpillingKt.nullOutSpilledVariable(errorObject);
                this.L$4 = SpillingKt.nullOutSpilledVariable(msg);
                this.L$5 = SpillingKt.nullOutSpilledVariable(apiError);
                this.L$6 = SpillingKt.nullOutSpilledVariable(apiMeta);
                this.L$7 = SpillingKt.nullOutSpilledVariable(bodyCooldownSeconds);
                this.L$8 = SpillingKt.nullOutSpilledVariable(headerCooldownSeconds);
                this.L$9 = SpillingKt.nullOutSpilledVariable(cooldownSeconds);
                this.L$10 = SpillingKt.nullOutSpilledVariable(dailyLimit);
                this.L$11 = SpillingKt.nullOutSpilledVariable(earnedToday);
                this.L$12 = SpillingKt.nullOutSpilledVariable(leftToday);
                this.L$13 = SpillingKt.nullOutSpilledVariable(authorization);
                this.L$14$5f790d9c = error;
                this.Z$0 = isOurApi;
                this.label = 2;
                if (sessionRejections.reject(StringsKt.trim(StringsKt.substringAfter$default(authorization, ' ', (String) null, 2, (Object) null)).toString(), error, (Continuation) this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                throw error;
            case 1:
                isOurApi = this.Z$0;
                url = (String) this.L$1;
                ResultKt.throwOnFailure($result);
                objBodyAsText$default = $result;
                body = (String) objBodyAsText$default;
                jsonObject = JsonElementKt.getJsonObject(this.$networkJson.parseToJsonElement(body));
                errorObject = jsonObject;
                msg = ApiErrorPolicyKt.extractApiErrorMessage((JsonElement) errorObject);
                if (errorObject != null) {
                    jsonElement = (JsonElement) errorObject.get("errors");
                } else {
                    jsonElement = null;
                }
                jsonElement2 = jsonElement;
                if (jsonElement instanceof JsonArray) {
                    jsonArray = (JsonArray) jsonElement2;
                } else {
                    jsonArray = null;
                }
                JsonArray jsonArray3 = jsonArray;
                if (jsonArray != null) {
                    jsonObject2 = null;
                } else {
                    jsonObject2 = null;
                }
                apiError = jsonObject2;
                if (jsonObject2 != null) {
                    jsonElement9 = (JsonElement) jsonObject2.get("meta");
                    if (jsonElement9 != null) {
                        jsonObject3 = JsonElementKt.getJsonObject(jsonElement9);
                    } else {
                        jsonObject3 = null;
                    }
                } else {
                    jsonObject3 = null;
                }
                apiMeta = jsonObject3;
                if (errorObject == null) {
                    if (apiMeta != null) {
                        jsonElement3 = (JsonElement) apiMeta.get("retry_after_seconds");
                        if (jsonElement3 != null) {
                            jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement3);
                            if (jsonPrimitive != null) {
                                intOrNull = JsonElementKt.getIntOrNull(jsonPrimitive);
                            } else {
                                intOrNull = null;
                            }
                        } else {
                            intOrNull = null;
                        }
                    } else {
                        intOrNull = null;
                    }
                } else if (apiMeta != null) {
                    jsonElement3 = (JsonElement) apiMeta.get("retry_after_seconds");
                    if (jsonElement3 != null) {
                        jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement3);
                        if (jsonPrimitive != null) {
                            intOrNull = JsonElementKt.getIntOrNull(jsonPrimitive);
                        } else {
                            intOrNull = null;
                        }
                    } else {
                        intOrNull = null;
                    }
                } else {
                    intOrNull = null;
                }
                Integer bodyCooldownSeconds2 = intOrNull;
                if (Intrinsics.areEqual(response.getStatus(), HttpStatusCode.Companion.getTooManyRequests())) {
                    str = response.getHeaders().get("Retry-After");
                    if (str != null) {
                        num = null;
                    } else {
                        num = null;
                    }
                } else {
                    num = null;
                }
                Integer headerCooldownSeconds2 = num;
                cooldownSeconds = (Integer) CollectionsKt.maxOrNull(CollectionsKt.listOfNotNull(new Integer[]{bodyCooldownSeconds2, headerCooldownSeconds2}));
                if (errorObject != null) {
                    intOrNull2 = null;
                } else {
                    intOrNull2 = null;
                }
                dailyLimit = intOrNull2;
                if (errorObject != null) {
                    intOrNull3 = null;
                } else {
                    intOrNull3 = null;
                }
                earnedToday = intOrNull3;
                if (errorObject != null) {
                    intOrNull4 = null;
                } else {
                    intOrNull4 = null;
                }
                leftToday = intOrNull4;
                String authorization2 = response.getCall().getRequest().getHeaders().get("Authorization");
                if (Intrinsics.areEqual(response.getStatus(), HttpStatusCode.Companion.getUnauthorized())) {
                    break;
                }
                String strSanitizeApiErrorMessage2 = ApiErrorPolicyKt.sanitizeApiErrorMessage(msg, response.getStatus().getValue());
                int value2 = response.getStatus().getValue();
                if (apiError != null) {
                    jsonElement4 = (JsonElement) apiError.get("code");
                    if (jsonElement4 != null) {
                        jsonPrimitive2 = JsonElementKt.getJsonPrimitive(jsonElement4);
                        if (jsonPrimitive2 != null) {
                            content = jsonPrimitive2.getContent();
                        } else {
                            content = null;
                        }
                    } else {
                        content = null;
                    }
                } else {
                    content = null;
                }
                throw new ApiException(strSanitizeApiErrorMessage2, value2, cooldownSeconds, dailyLimit, earnedToday, leftToday, content, apiMeta);
            case 2:
                boolean z = this.Z$0;
                error = this.L$14$5f790d9c;
                ResultKt.throwOnFailure($result);
                throw error;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((HttpResponse) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
