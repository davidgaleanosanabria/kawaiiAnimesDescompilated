/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  co.touchlab.kermit.BaseLogger
 *  co.touchlab.kermit.Logger
 *  co.touchlab.kermit.Severity
 *  io.ktor.client.HttpClient
 *  io.ktor.client.request.HttpRequestBuilder
 *  io.ktor.client.request.HttpRequestKt
 *  io.ktor.client.statement.HttpResponse
 *  io.ktor.client.statement.HttpResponseKt
 *  io.ktor.client.statement.HttpStatement
 *  io.ktor.http.HttpMethod
 *  io.ktor.http.HttpStatusCode
 *  io.ktor.http.HttpStatusCodeKt
 *  kotlin.Metadata
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.SetsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.CoroutineContext
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.SpillingKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.Regex
 *  kotlin.text.StringsKt
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.Dispatchers
 *  kotlinx.serialization.DeserializationStrategy
 *  kotlinx.serialization.json.Json
 *  kotlinx.serialization.json.JsonArray
 *  kotlinx.serialization.json.JsonBuilder
 *  kotlinx.serialization.json.JsonElement
 *  kotlinx.serialization.json.JsonElementKt
 *  kotlinx.serialization.json.JsonKt
 *  kotlinx.serialization.json.JsonPrimitive
 */
package com.darkdeveloper.kawaiianimes.data.update;

import androidx.compose.runtime.internal.StabilityInferred;
import co.touchlab.kermit.BaseLogger;
import co.touchlab.kermit.Logger;
import co.touchlab.kermit.Severity;
import com.darkdeveloper.kawaiianimes.data.update.GitHubVersionConfig;
import com.darkdeveloper.kawaiianimes.data.update.UpdateChecker_desktopKt;
import com.darkdeveloper.kawaiianimes.data.update.UpdateInfo;
import com.darkdeveloper.kawaiianimes.data.update.UpdateInstallerKt;
import com.darkdeveloper.kawaiianimes.data.update.UpdateInstaller_desktopKt;
import com.darkdeveloper.kawaiianimes.data.update.UpdatePlatform;
import io.ktor.client.HttpClient;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.request.HttpRequestKt;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpResponseKt;
import io.ktor.client.statement.HttpStatement;
import io.ktor.http.HttpMethod;
import io.ktor.http.HttpStatusCode;
import io.ktor.http.HttpStatusCodeKt;
import java.lang.runtime.SwitchBootstraps;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.json.JsonPrimitive;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u0004\u0018\u00010\tH\u0086@\u00a2\u0006\u0002\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00ca\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006\f"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/update/UpdateChecker;", "", "httpClient", "Lio/ktor/client/HttpClient;", "<init>", "(Lio/ktor/client/HttpClient;)V", "log", "Lco/touchlab/kermit/Logger;", "checkForUpdate", "Lcom/darkdeveloper/kawaiianimes/data/update/UpdateInfo;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
public final class UpdateChecker {
    public static final Companion Companion = new Companion(0);
    private final HttpClient httpClient;
    private final Logger log;
    @JvmField
    private static int $stable;
    private static final String DOWNLOAD_WEB_URL = "https://kawaiianimes.app";
    private static final Json versionJson;

    /*
     * WARNING - void declaration
     */
    public UpdateChecker(HttpClient httpClient) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)httpClient, (String)"httpClient");
        this.httpClient = var1_1;
        this.log = Logger.Companion.withTag("UpdateChecker");
    }

    /*
     * WARNING - void declaration
     */
    public final Object checkForUpdate(Continuation<? super UpdateInfo> $completion) {
        void var1_1;
        return BuildersKt.withContext((CoroutineContext)((CoroutineContext)Dispatchers.getIO()), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super UpdateInfo>, Object>(this, null){
            private Object L$0;
            private Object L$1;
            private Object L$2;
            private Object L$3;
            private Object L$4;
            private Object L$5;
            private Object L$6;
            private Object L$7;
            private int label;
            private /* synthetic */ UpdateChecker this$0;
            {
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                super(2, (Continuation)var2_2);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object $result) {
                var9_3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = new String[2];
                        $result = v0;
                        v0[0] = "dev";
                        $result[1] = "testing";
                        if (StringsKt.isBlank((CharSequence)((CharSequence)(SetsKt.setOf((Object[])$result).contains(System.getProperty("kawaii.env")) != false && ($result = System.getProperty("kawaii.updateConfigUrl")) != null && ($result = StringsKt.isBlank((CharSequence)((CharSequence)(var2_4 = $result))) == false != false ? $result : null) != null ? (var2_4 = $result) : (versionJsonUrl = Intrinsics.areEqual((Object)System.getProperty("kawaii.env"), (Object)"testing") != false ? "" : "https://raw.githubusercontent.com/animelhd/kawaii-animes/refs/heads/main/version_pc.json"))))) {
                            return null;
                        }
                        $result = UpdateChecker.access$getHttpClient$p(this.this$0);
                        urlString$iv = versionJsonUrl;
                        var5_9 = $this$get$iv$iv = $this$get_u24default$iv;
                        var7_12 = var6_11 = new HttpRequestBuilder();
                        HttpRequestKt.url((HttpRequestBuilder)var6_11, (String)urlString$iv);
                        builder$iv$iv$iv.setMethod(HttpMethod.Get);
                        var7_12 = $this$get$iv$iv$iv;
                        builder$iv$iv$iv$iv = builder$iv$iv$iv;
                        this.L$0 = SpillingKt.nullOutSpilledVariable((Object)versionJsonUrl);
                        this.L$1 = SpillingKt.nullOutSpilledVariable((Object)$this$get_u24default$iv);
                        this.L$2 = SpillingKt.nullOutSpilledVariable((Object)urlString$iv);
                        this.L$3 = SpillingKt.nullOutSpilledVariable((Object)$this$get$iv$iv);
                        this.L$4 = SpillingKt.nullOutSpilledVariable((Object)$this$get$iv$iv$iv);
                        this.L$5 = SpillingKt.nullOutSpilledVariable((Object)builder$iv$iv$iv);
                        this.L$6 = SpillingKt.nullOutSpilledVariable((Object)$this$request$iv$iv$iv$iv);
                        this.L$7 = SpillingKt.nullOutSpilledVariable((Object)builder$iv$iv$iv$iv);
                        this.label = 1;
                        v1 = new HttpStatement((HttpRequestBuilder)builder$iv$iv$iv$iv, (HttpClient)$this$request$iv$iv$iv$iv).execute((Continuation)this);
                        ** if (v1 != var9_3) goto lbl32
lbl31:
                        // 1 sources

                        return var9_3;
lbl32:
                        // 1 sources

                        ** GOTO lbl52
                    }
                    case 1: {
                        (HttpRequestBuilder)this.L$7;
                        (HttpClient)this.L$6;
                        (HttpRequestBuilder)this.L$5;
                        (HttpClient)this.L$4;
                        (HttpClient)this.L$3;
                        (String)this.L$2;
                        (HttpClient)this.L$1;
                        versionJsonUrl = (String)this.L$0;
                        ResultKt.throwOnFailure((Object)$this$get_u24default$iv);
                        v1 = $this$get_u24default$iv;
lbl52:
                        // 2 sources

                        if (!HttpStatusCodeKt.isSuccess((HttpStatusCode)(response = (HttpResponse)v1).getStatus())) {
                            urlString$iv = "Error HTTP " + response.getStatus().getValue() + " al consultar la actualizaci\u00f3n";
                            throw new IllegalStateException(urlString$iv.toString());
                        }
                        this.L$0 = SpillingKt.nullOutSpilledVariable((Object)versionJsonUrl);
                        this.L$1 = SpillingKt.nullOutSpilledVariable((Object)response);
                        this.L$2 = null;
                        this.L$3 = null;
                        this.L$4 = null;
                        this.L$5 = null;
                        this.L$6 = null;
                        this.L$7 = null;
                        this.label = 2;
                        v2 = HttpResponseKt.bodyAsText$default((HttpResponse)response, null, (Continuation)((Continuation)this), (int)1, null);
                        ** if (v2 != var9_3) goto lbl67
lbl66:
                        // 1 sources

                        return var9_3;
lbl67:
                        // 1 sources

                        ** GOTO lbl76
                    }
                    case 2: {
                        (HttpResponse)this.L$1;
                        (String)this.L$0;
                        try {
                            ResultKt.throwOnFailure((Object)response);
                            v2 = response;
lbl76:
                            // 2 sources

                            if ((update = com.darkdeveloper.kawaiianimes.data.update.UpdateChecker$Companion.parseVersionConfig$KawaiiAnimesKMP_composeApp$default$665791b(UpdateChecker.Companion, body = (String)v2, currentVersionCode = UpdateChecker_desktopKt.getAppVersionCode(), currentVersionName = UpdateChecker_desktopKt.getAppVersionName(), "", null, Intrinsics.areEqual((Object)System.getProperty("kawaii.env"), (Object)"testing"), 16)) == null) {
                                $this$iv = UpdateChecker.access$getLog$p(this.this$0);
                                $this$iv.getTag();
                                $this$request$iv$iv$iv$iv = (BaseLogger)$this$iv;
                                severity$iv$iv = Severity.Debug;
                                if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                                    "App is up to date (" + currentVersionName + ")";
                                }
                            } else {
                                $this$iv = UpdateChecker.access$getLog$p(this.this$0);
                                $this$iv.getTag();
                                this_$iv$iv = (BaseLogger)$this$iv;
                                severity$iv$iv = Severity.Info;
                                if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                                    "Update available on GitHub: " + currentVersionCode + " (" + currentVersionName + ") \u2192 " + update.getLatestVersion();
                                }
                            }
                        }
                        catch (CancellationException v3) {
                            update = v3;
                            throw v3;
                        }
                        catch (Exception e) {
                            $this$iv = UpdateChecker.access$getLog$p(this.this$0);
                            $this$iv.getTag();
                            currentVersionName = (BaseLogger)var3_7;
                            severity$iv$iv = Severity.Warn;
                            if (var2_4.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                                "Update check failed: " + var1_2.getMessage();
                            }
                            var1_1 = null;
                        }
                        return var1_1;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            /*
             * WARNING - void declaration
             */
            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                void var2_2;
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(CoroutineScope p1, Continuation<? super UpdateInfo> p2) {
                void var2_2;
                void var1_1;
                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (Continuation)var1_1);
    }

    private static final Unit versionJson$lambda$0(JsonBuilder $this$Json) {
        JsonBuilder jsonBuilder;
        Intrinsics.checkNotNullParameter((Object)$this$Json, (String)"$this$Json");
        jsonBuilder.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ HttpClient access$getHttpClient$p(UpdateChecker $this) {
        return $this.httpClient;
    }

    public static final /* synthetic */ Logger access$getLog$p(UpdateChecker $this) {
        return $this.log;
    }

    static {
        versionJson = JsonKt.Json$default(null, UpdateChecker::versionJson$lambda$0, (int)1, null);
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\t2\u0006\u0010\n\u001a\u00020\u0005JC\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u0015H\u0000\u00a2\u0006\u0002\b\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0017"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/update/UpdateChecker$Companion;", "", "<init>", "()V", "DOWNLOAD_WEB_URL", "", "versionJson", "Lkotlinx/serialization/json/Json;", "parseCleanChangelog", "", "rawHtml", "parseVersionConfig", "Lcom/darkdeveloper/kawaiianimes/data/update/UpdateInfo;", "rawJson", "currentVersionCode", "", "currentVersionName", "defaultDownloadUrl", "platform", "Lcom/darkdeveloper/kawaiianimes/data/update/UpdatePlatform;", "testingChannel", "", "parseVersionConfig$KawaiiAnimesKMP_composeApp", "KawaiiAnimesKMP:composeApp"})
    @SourceDebugExtension(value={"SMAP\nUpdateChecker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UpdateChecker.kt\ncom/darkdeveloper/kawaiianimes/data/update/UpdateChecker$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Json.kt\nkotlinx/serialization/json/Json\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,181:1\n1745#2:182\n1820#2,3:183\n777#2:186\n873#2,2:187\n1801#2,10:190\n2199#2:200\n2200#2:202\n1811#2:203\n777#2:204\n873#2,2:205\n222#3:189\n1#4:201\n1#4:207\n*S KotlinDebug\n*F\n+ 1 UpdateChecker.kt\ncom/darkdeveloper/kawaiianimes/data/update/UpdateChecker$Companion\n*L\n86#1:182\n86#1:183,3\n89#1:186\n89#1:187,2\n109#1:190,10\n109#1:200\n109#1:202\n109#1:203\n110#1:204\n110#1:205,2\n100#1:189\n109#1:201\n*E\n"})
    public static final class Companion {
        private Companion() {
        }

        /*
         * WARNING - void declaration
         */
        private static List<String> parseCleanChangelog(String rawHtml) {
            Object object;
            void $this$filterTo$iv$iv;
            String string2;
            Object item$iv$iv2;
            void $this$mapTo$iv$iv;
            Object $this$map$iv;
            Intrinsics.checkNotNullParameter((Object)rawHtml, (String)"rawHtml");
            if (StringsKt.isBlank((CharSequence)rawHtml)) {
                return CollectionsKt.emptyList();
            }
            rawHtml = rawHtml;
            Object object2 = new Regex("(?i)</p>|<br\\s*/?>|</li>|</div>");
            Object object3 = "\n";
            rawHtml = object2.replace(rawHtml, (String)object3);
            object2 = new Regex("<[^>]*>");
            object3 = "";
            rawHtml = StringsKt.replace$default((String)StringsKt.replace$default((String)StringsKt.replace$default((String)StringsKt.replace$default((String)object2.replace(rawHtml, (String)object3), (String)"&nbsp;", (String)" ", (boolean)false, (int)4, null), (String)"&amp;", (String)"&", (boolean)false, (int)4, null), (String)"&lt;", (String)"<", (boolean)false, (int)4, null), (String)"&gt;", (String)">", (boolean)false, (int)4, null);
            object3 = $this$map$iv = (Iterable)StringsKt.lines((CharSequence)rawHtml);
            Object destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
            for (Object item$iv$iv2 : $this$mapTo$iv$iv) {
                String line = (String)item$iv$iv2;
                item$iv$iv2 = destination$iv$iv;
                item$iv$iv2.add((String)((Object)StringsKt.trim((CharSequence)StringsKt.removePrefix((String)StringsKt.removePrefix((String)StringsKt.removePrefix((String)((Object)StringsKt.trim((CharSequence)string2)).toString(), (CharSequence)"\u2022"), (CharSequence)"-"), (CharSequence)"*"))).toString());
            }
            item$iv$iv2 = destination$iv$iv = (Iterable)((List)destination$iv$iv);
            destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filterTo$iv$iv) {
                string2 = (String)element$iv$iv;
                if (!(((CharSequence)string2).length() > 0)) continue;
                destination$iv$iv.add(object3);
            }
            return (List)object;
        }

        /*
         * WARNING - void declaration
         */
        private UpdateInfo parseVersionConfig$KawaiiAnimesKMP_composeApp(String rawJson, int currentVersionCode, String currentVersionName, String defaultDownloadUrl, UpdatePlatform platform, boolean testingChannel2) {
            String string2;
            String string3;
            String string4;
            String string5;
            String string6;
            String string7;
            String string8;
            String it;
            String string9;
            String platformUrl;
            List changelogList;
            String string10;
            Object object;
            Object element$iv$iv;
            Object object2;
            String latestVersionName;
            block41: {
                block40: {
                    String string11;
                    int n;
                    void this_$iv;
                    Intrinsics.checkNotNullParameter((Object)rawJson, (String)"rawJson");
                    Intrinsics.checkNotNullParameter((Object)currentVersionName, (String)"currentVersionName");
                    Intrinsics.checkNotNullParameter((Object)defaultDownloadUrl, (String)"defaultDownloadUrl");
                    Intrinsics.checkNotNullParameter((Object)((Object)platform), (String)"platform");
                    Json json = versionJson;
                    String string$iv = rawJson;
                    void v0 = this_$iv;
                    v0.getSerializersModule();
                    GitHubVersionConfig config = (GitHubVersionConfig)v0.decodeFromString((DeserializationStrategy)GitHubVersionConfig.Companion.serializer(), string$iv);
                    Integer n2 = config.getVersionCode();
                    if (n2 != null) {
                        n = n2;
                    } else {
                        Integer n3 = config.getMinVersionCode();
                        if (n3 != null) {
                            n = n3;
                        } else {
                            throw new IllegalStateException("El JSON de actualizaci\u00f3n no contiene versionCode".toString());
                        }
                    }
                    int latestVersionCode = n;
                    if (currentVersionCode >= latestVersionCode) {
                        return null;
                    }
                    String string12 = config.getVersionName();
                    if (string12 == null && (string12 = config.getLatestVersionName()) == null) {
                        string12 = String.valueOf(latestVersionCode);
                    }
                    latestVersionName = string12;
                    JsonElement value = config.getChangelog();
                    changelogList = switch (SwitchBootstraps.typeSwitch("typeSwitch", new Object[]{JsonArray.class, JsonPrimitive.class}, (Object)value, 0)) {
                        case 0 -> {
                            void $this$filterTo$iv$iv;
                            Object it$iv$iv;
                            Iterable $this$mapNotNullTo$iv$iv;
                            object2 = (Iterable)value;
                            Iterator destination$iv$iv = new ArrayList();
                            Object currentVersionCode = $this$mapNotNullTo$iv$iv;
                            for (Object v5 : currentVersionCode) {
                                currentVersionCode = v5;
                                currentVersionCode = v5;
                                currentVersionCode = (JsonElement)v5;
                                String v6 = JsonElementKt.getContentOrNull((JsonPrimitive)JsonElementKt.getJsonPrimitive((JsonElement)currentVersionCode));
                                if ((v6 != null ? ((Object)StringsKt.trim((CharSequence)v6)).toString() : null) == null) continue;
                                it$iv$iv = it$iv$iv;
                                destination$iv$iv.add(it$iv$iv);
                            }
                            $this$mapNotNullTo$iv$iv = (List)((Object)destination$iv$iv);
                            destination$iv$iv = new ArrayList();
                            for (Object element$iv$iv : $this$filterTo$iv$iv) {
                                object = (String)element$iv$iv;
                                if (!(((CharSequence)object).length() > 0)) continue;
                                destination$iv$iv.add(element$iv$iv);
                            }
                            yield (List)((Object)destination$iv$iv);
                        }
                        case 1 -> {
                            Iterator destination$iv$iv;
                            String v8 = JsonElementKt.getContentOrNull((JsonPrimitive)((JsonPrimitive)destination$iv$iv));
                            if (v8 == null) {
                                v8 = "";
                            }
                            object = v8;
                            Intrinsics.checkNotNullParameter((Object)v8, (String)"rawHtml");
                            if (StringsKt.isBlank((CharSequence)((CharSequence)object))) {
                                yield CollectionsKt.emptyList();
                            }
                            Object it$iv$iv = (CharSequence)object;
                            destination$iv$iv = new Regex("(?i)</p>|<br\\s*/?>|</li>|</div>");
                            element$iv$iv = "\n";
                            it$iv$iv = destination$iv$iv.replace((CharSequence)it$iv$iv, (String)element$iv$iv);
                            destination$iv$iv = new Regex("<[^>]*>");
                            element$iv$iv = "";
                            string10 = StringsKt.replace$default((String)StringsKt.replace$default((String)StringsKt.replace$default((String)StringsKt.replace$default((String)destination$iv$iv.replace((CharSequence)it$iv$iv, (String)element$iv$iv), (String)"&nbsp;", (String)" ", (boolean)false, (int)4, null), (String)"&amp;", (String)"&", (boolean)false, (int)4, null), (String)"&lt;", (String)"<", (boolean)false, (int)4, null), (String)"&gt;", (String)">", (boolean)false, (int)4, null);
                            element$iv$iv = it$iv$iv = (Iterable)StringsKt.lines((CharSequence)string10);
                            it$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)it$iv$iv, (int)10));
                            destination$iv$iv = element$iv$iv.iterator();
                            while (destination$iv$iv.hasNext()) {
                                element$iv$iv = destination$iv$iv.next();
                                object = (String)element$iv$iv;
                                element$iv$iv = it$iv$iv;
                                element$iv$iv.add(((Object)StringsKt.trim((CharSequence)StringsKt.removePrefix((String)StringsKt.removePrefix((String)StringsKt.removePrefix((String)((Object)StringsKt.trim((CharSequence)((CharSequence)object))).toString(), (CharSequence)"\u2022"), (CharSequence)"-"), (CharSequence)"*"))).toString());
                            }
                            element$iv$iv = it$iv$iv = (Iterable)((List)it$iv$iv);
                            it$iv$iv = new ArrayList();
                            destination$iv$iv = element$iv$iv.iterator();
                            while (destination$iv$iv.hasNext()) {
                                element$iv$iv = destination$iv$iv.next();
                                object = (String)element$iv$iv;
                                if (!(((CharSequence)object).length() > 0)) continue;
                                it$iv$iv.add(element$iv$iv);
                            }
                            yield (List)it$iv$iv;
                        }
                        default -> CollectionsKt.emptyList();
                    };
                    switch (WhenMappings.$EnumSwitchMapping$0[platform.ordinal()]) {
                        case 1: {
                            if (testingChannel2) {
                                string11 = config.getDownloadUrlBeta();
                                break;
                            }
                            string11 = config.getDownloadUrlDirect();
                            break;
                        }
                        case 2: {
                            string11 = config.getDownloadUrlWindows();
                            if (string11 != null) break;
                            string11 = config.getDownloadUrlDirect();
                            break;
                        }
                        case 3: {
                            string11 = config.getDownloadUrlMac();
                            if (string11 != null) break;
                            string11 = config.getDownloadUrlDirect();
                            break;
                        }
                        case 4: {
                            string11 = config.getDownloadUrlLinux();
                            if (string11 != null) break;
                            string11 = config.getDownloadUrlDirect();
                            break;
                        }
                        case 5: {
                            string11 = config.getDownloadUrlIos();
                            break;
                        }
                        default: {
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                    platformUrl = string11;
                    string9 = string11;
                    if (string11 == null) break block40;
                    String testingChannel2 = string9;
                    element$iv$iv = string9;
                    if ((string9 = !StringsKt.isBlank((CharSequence)string9) ? testingChannel2 : null) != null) break block41;
                }
                string9 = defaultDownloadUrl;
            }
            element$iv$iv = string9;
            defaultDownloadUrl = it = string9;
            object = platform;
            Intrinsics.checkNotNullParameter((Object)object, (String)"<this>");
            Intrinsics.checkNotNullParameter((Object)defaultDownloadUrl, (String)"url");
            String string13 = StringsKt.substringBefore$default((String)StringsKt.substringBefore$default((String)defaultDownloadUrl, (char)'?', null, (int)2, null), (char)'#', null, (int)2, null).toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue((Object)string13, (String)"toLowerCase(...)");
            string10 = string13;
            if ((string8 = (switch (UpdateInstallerKt.WhenMappings.$EnumSwitchMapping$0[((Enum)object).ordinal()]) {
                case 1 -> StringsKt.endsWith$default((String)string10, (String)".apk", (boolean)false, (int)2, null);
                case 2, 3, 4 -> false;
                case 5 -> {
                    if (StringsKt.startsWith$default((String)defaultDownloadUrl, (String)"https://apps.apple.com/", (boolean)false, (int)2, null) || StringsKt.startsWith$default((String)defaultDownloadUrl, (String)"itms-apps://", (boolean)false, (int)2, null) || StringsKt.startsWith$default((String)defaultDownloadUrl, (String)"https://testflight.apple.com/", (boolean)false, (int)2, null)) {
                        yield true;
                    }
                    yield false;
                }
                default -> throw new NoWhenBranchMatchedException();
            }) ? element$iv$iv : null) == null) {
                string8 = "";
            }
            String directUrl = string8;
            String string14 = platformUrl;
            if (string14 != null) {
                string7 = string14;
                String url = string14;
                UpdatePlatform[] updatePlatformArray = new UpdatePlatform[3];
                object = updatePlatformArray;
                updatePlatformArray[0] = UpdatePlatform.WINDOWS;
                object[1] = UpdatePlatform.MACOS;
                object[2] = UpdatePlatform.LINUX;
                string6 = SetsKt.setOf((Object[])object).contains((Object)platform) && StringsKt.isBlank((CharSequence)directUrl) && StringsKt.startsWith((String)url, (String)"https://", (boolean)true) && !StringsKt.endsWith((String)StringsKt.substringBefore$default((String)StringsKt.substringBefore$default((String)url, (char)'?', null, (int)2, null), (char)'#', null, (int)2, null), (String)".apk", (boolean)true) ? string7 : null;
            } else {
                string6 = null;
            }
            String desktopDownloadPage = string6;
            String string15 = latestVersionName;
            String string16 = string5;
            String string17 = directUrl;
            String string18 = desktopDownloadPage;
            if (string18 == null) {
                Object object3;
                object2 = ((GitHubVersionConfig)((Object)string4)).getDownloadUrlWeb();
                if (object2 != null) {
                    void it2;
                    Object object4;
                    object = object4 = object2;
                    string3 = string17;
                    string5 = string16;
                    string4 = string15;
                    boolean bl = !StringsKt.isBlank((CharSequence)((CharSequence)it2));
                    string15 = string4;
                    string16 = string5;
                    string17 = string3;
                    object3 = bl ? object4 : null;
                } else {
                    object3 = string18 = null;
                }
                if (object3 == null) {
                    string18 = UpdateChecker.DOWNLOAD_WEB_URL;
                }
            }
            string4 = string2;
            string2 = CollectionsKt.joinToString$default((Iterable)changelogList, (CharSequence)"\n", null, null, (int)0, null, Companion::parseVersionConfig$lambda$5, (int)30, null);
            string5 = string18;
            string3 = string17;
            void var5_6 = string16;
            string7 = string15;
            return new UpdateInfo(string7, (String)var5_6, string3, string5, string2, (List<String>)((Object)string4), true);
        }

        public static /* synthetic */ UpdateInfo parseVersionConfig$KawaiiAnimesKMP_composeApp$default$665791b(Companion object, String string2, int n, String object2, String object3, UpdatePlatform object4, boolean bl, int n2) {
            Object object5;
            Object object6;
            Object object7;
            String string3;
            String string4;
            Object object8;
            Object object9;
            Object object10;
            Object object11;
            block41: {
                block40: {
                    String string5;
                    int n3;
                    Json json;
                    object4 = UpdateInstaller_desktopKt.getUpdatePlatform();
                    Intrinsics.checkNotNullParameter((Object)string2, (String)"rawJson");
                    Intrinsics.checkNotNullParameter((Object)object2, (String)"currentVersionName");
                    Intrinsics.checkNotNullParameter((Object)object3, (String)"defaultDownloadUrl");
                    Intrinsics.checkNotNullParameter((Object)object4, (String)"platform");
                    Json json2 = json = versionJson;
                    json2.getSerializersModule();
                    object = (GitHubVersionConfig)json2.decodeFromString((DeserializationStrategy)GitHubVersionConfig.Companion.serializer(), string2);
                    Integer n4 = ((GitHubVersionConfig)object).getVersionCode();
                    if (n4 != null) {
                        n3 = n4;
                    } else {
                        Integer n5 = ((GitHubVersionConfig)object).getMinVersionCode();
                        if (n5 != null) {
                            n3 = n5;
                        } else {
                            throw new IllegalStateException("El JSON de actualizaci\u00f3n no contiene versionCode".toString());
                        }
                    }
                    int n6 = n3;
                    if (n >= n6) {
                        return null;
                    }
                    String string6 = ((GitHubVersionConfig)object).getVersionName();
                    if (string6 == null && (string6 = ((GitHubVersionConfig)object).getLatestVersionName()) == null) {
                        string6 = String.valueOf(n6);
                    }
                    string2 = string6;
                    object11 = ((GitHubVersionConfig)object).getChangelog();
                    object9 = switch (SwitchBootstraps.typeSwitch("typeSwitch", new Object[]{JsonArray.class, JsonPrimitive.class}, (Object)object11, 0)) {
                        case 0 -> {
                            object10 = (Iterable)object11;
                            object11 = new ArrayList();
                            object9 = object10;
                            object8 = object9.iterator();
                            while (object8.hasNext()) {
                                Object v5 = object8.next();
                                object9 = v5;
                                object9 = v5;
                                object9 = (JsonElement)v5;
                                String v6 = JsonElementKt.getContentOrNull((JsonPrimitive)JsonElementKt.getJsonPrimitive((JsonElement)object9));
                                String v7 = v6 != null ? ((Object)StringsKt.trim((CharSequence)v6)).toString() : null;
                                if (v7 == null) continue;
                                object9 = v7;
                                object11.add(object9);
                            }
                            object10 = (List)object11;
                            object11 = new ArrayList();
                            object9 = object10.iterator();
                            while (object9.hasNext()) {
                                object10 = object9.next();
                                object8 = (String)object10;
                                if (!(((CharSequence)object8).length() > 0)) continue;
                                object11.add(object10);
                            }
                            yield (List)object11;
                        }
                        case 1 -> {
                            String v9 = JsonElementKt.getContentOrNull((JsonPrimitive)((JsonPrimitive)object11));
                            if (v9 == null) {
                                v9 = "";
                            }
                            object8 = v9;
                            Intrinsics.checkNotNullParameter((Object)v9, (String)"rawHtml");
                            if (StringsKt.isBlank((CharSequence)((CharSequence)object8))) {
                                yield CollectionsKt.emptyList();
                            }
                            object9 = (CharSequence)object8;
                            object11 = new Regex("(?i)</p>|<br\\s*/?>|</li>|</div>");
                            object10 = "\n";
                            object9 = object11.replace((CharSequence)object9, (String)object10);
                            object11 = new Regex("<[^>]*>");
                            object10 = "";
                            string4 = StringsKt.replace$default((String)StringsKt.replace$default((String)StringsKt.replace$default((String)StringsKt.replace$default((String)object11.replace((CharSequence)object9, (String)object10), (String)"&nbsp;", (String)" ", (boolean)false, (int)4, null), (String)"&amp;", (String)"&", (boolean)false, (int)4, null), (String)"&lt;", (String)"<", (boolean)false, (int)4, null), (String)"&gt;", (String)">", (boolean)false, (int)4, null);
                            object10 = object9 = (Iterable)StringsKt.lines((CharSequence)string4);
                            object9 = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)object9, (int)10));
                            object11 = object10.iterator();
                            while (object11.hasNext()) {
                                object10 = object11.next();
                                object8 = (String)object10;
                                object10 = object9;
                                object10.add(((Object)StringsKt.trim((CharSequence)StringsKt.removePrefix((String)StringsKt.removePrefix((String)StringsKt.removePrefix((String)((Object)StringsKt.trim((CharSequence)((CharSequence)object8))).toString(), (CharSequence)"\u2022"), (CharSequence)"-"), (CharSequence)"*"))).toString());
                            }
                            object10 = object9 = (Iterable)((List)object9);
                            object9 = new ArrayList();
                            object11 = object10.iterator();
                            while (object11.hasNext()) {
                                object10 = object11.next();
                                object8 = (String)object10;
                                if (!(((CharSequence)object8).length() > 0)) continue;
                                object9.add(object10);
                            }
                            yield (List)object9;
                        }
                        default -> CollectionsKt.emptyList();
                    };
                    switch (WhenMappings.$EnumSwitchMapping$0[object4.ordinal()]) {
                        case 1: {
                            if (bl) {
                                string5 = ((GitHubVersionConfig)object).getDownloadUrlBeta();
                                break;
                            }
                            string5 = ((GitHubVersionConfig)object).getDownloadUrlDirect();
                            break;
                        }
                        case 2: {
                            string5 = ((GitHubVersionConfig)object).getDownloadUrlWindows();
                            if (string5 != null) break;
                            string5 = ((GitHubVersionConfig)object).getDownloadUrlDirect();
                            break;
                        }
                        case 3: {
                            string5 = ((GitHubVersionConfig)object).getDownloadUrlMac();
                            if (string5 != null) break;
                            string5 = ((GitHubVersionConfig)object).getDownloadUrlDirect();
                            break;
                        }
                        case 4: {
                            string5 = ((GitHubVersionConfig)object).getDownloadUrlLinux();
                            if (string5 != null) break;
                            string5 = ((GitHubVersionConfig)object).getDownloadUrlDirect();
                            break;
                        }
                        case 5: {
                            string5 = ((GitHubVersionConfig)object).getDownloadUrlIos();
                            break;
                        }
                        default: {
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                    object11 = string5;
                    string3 = string5;
                    if (string5 == null) break block40;
                    String string7 = string3;
                    object10 = string3;
                    if ((string3 = !StringsKt.isBlank((CharSequence)string3) ? string7 : null) != null) break block41;
                }
                string3 = object3;
            }
            object10 = string3;
            object3 = object7 = string3;
            object8 = object4;
            Intrinsics.checkNotNullParameter((Object)object8, (String)"<this>");
            Intrinsics.checkNotNullParameter((Object)object3, (String)"url");
            String string8 = StringsKt.substringBefore$default((String)StringsKt.substringBefore$default((String)object3, (char)'?', null, (int)2, null), (char)'#', null, (int)2, null).toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue((Object)string8, (String)"toLowerCase(...)");
            string4 = string8;
            if ((object6 = (switch (UpdateInstallerKt.WhenMappings.$EnumSwitchMapping$0[((Enum)object8).ordinal()]) {
                case 1 -> StringsKt.endsWith$default((String)string4, (String)".apk", (boolean)false, (int)2, null);
                case 2, 3, 4 -> false;
                case 5 -> {
                    if (StringsKt.startsWith$default((String)object3, (String)"https://apps.apple.com/", (boolean)false, (int)2, null) || StringsKt.startsWith$default((String)object3, (String)"itms-apps://", (boolean)false, (int)2, null) || StringsKt.startsWith$default((String)object3, (String)"https://testflight.apple.com/", (boolean)false, (int)2, null)) {
                        yield true;
                    }
                    yield false;
                }
                default -> throw new NoWhenBranchMatchedException();
            }) ? object10 : null) == null) {
                object6 = "";
            }
            object3 = object6;
            Object object12 = object11;
            if (object12 != null) {
                object7 = object12;
                object10 = object12;
                UpdatePlatform[] updatePlatformArray = new UpdatePlatform[3];
                object8 = updatePlatformArray;
                updatePlatformArray[0] = UpdatePlatform.WINDOWS;
                object8[1] = UpdatePlatform.MACOS;
                object8[2] = UpdatePlatform.LINUX;
                object5 = SetsKt.setOf((Object[])object8).contains(object4) && StringsKt.isBlank((CharSequence)((CharSequence)object3)) && StringsKt.startsWith((String)object10, (String)"https://", (boolean)true) && !StringsKt.endsWith((String)StringsKt.substringBefore$default((String)StringsKt.substringBefore$default((String)object10, (char)'?', null, (int)2, null), (char)'#', null, (int)2, null), (String)".apk", (boolean)true) ? object7 : null;
            } else {
                object5 = null;
            }
            object10 = object5;
            Object object13 = string2;
            String string9 = object2;
            Object object14 = object3;
            Object object15 = object10;
            if (object15 == null) {
                Object object16;
                object10 = ((GitHubVersionConfig)object).getDownloadUrlWeb();
                if (object10 != null) {
                    object8 = object11 = object10;
                    object2 = object14;
                    string2 = string9;
                    object = object13;
                    boolean bl2 = !StringsKt.isBlank((CharSequence)((CharSequence)object8));
                    object13 = object;
                    string9 = string2;
                    object14 = object2;
                    object16 = bl2 ? object11 : null;
                } else {
                    object16 = object15 = null;
                }
                if (object16 == null) {
                    object15 = UpdateChecker.DOWNLOAD_WEB_URL;
                }
            }
            object = object9;
            string2 = CollectionsKt.joinToString$default((Iterable)((Iterable)object9), (CharSequence)"\n", null, null, (int)0, null, Companion::parseVersionConfig$lambda$5, (int)30, null);
            object9 = object15;
            object2 = object14;
            String string10 = string9;
            object4 = object13;
            return new UpdateInfo((String)object4, string10, (String)object2, (String)object9, string2, (List<String>)object, true);
        }

        private static final CharSequence parseVersionConfig$lambda$5(String it) {
            String string2;
            Intrinsics.checkNotNullParameter((Object)it, (String)"it");
            return "\u2022 " + string2;
        }

        public /* synthetic */ Companion(byte by) {
            this();
        }

        @Metadata(mv={2, 4, 0}, k=3, xi=1328)
        public static final class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] nArray = new int[UpdatePlatform.values().length];
                try {
                    nArray[UpdatePlatform.ANDROID.ordinal()] = 1;
                }
                catch (NoSuchFieldError noSuchFieldError) {}
                try {
                    nArray[UpdatePlatform.WINDOWS.ordinal()] = 2;
                }
                catch (NoSuchFieldError noSuchFieldError) {}
                try {
                    nArray[UpdatePlatform.MACOS.ordinal()] = 3;
                }
                catch (NoSuchFieldError noSuchFieldError) {}
                try {
                    nArray[UpdatePlatform.LINUX.ordinal()] = 4;
                }
                catch (NoSuchFieldError noSuchFieldError) {}
                try {
                    nArray[UpdatePlatform.IOS.ordinal()] = 5;
                }
                catch (NoSuchFieldError noSuchFieldError) {}
                $EnumSwitchMapping$0 = nArray;
            }
        }
    }
}

