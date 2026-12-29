package com.darkdeveloper.kawaiianimes.data.security;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.data.local.DesktopPublisherSettingsKt;
import com.darkdeveloper.kawaiianimes.utils.DesktopOperatingSystem;
import com.darkdeveloper.kawaiianimes.utils.DesktopPlatform;
import io.ktor.client.HttpClient;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: DesktopCatalogRequestSecurity.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/security/DesktopCatalogRequestSecurity.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\nH\u0016J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\u0016\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\nH\u0096@¢\u0006\u0002\u0010\u0018JB\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u001a2\u0006\u0010\u0017\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\nH\u0096@¢\u0006\u0002\u0010\u001fJ$\u0010 \u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\n2\b\u0010!\u001a\u0004\u0018\u00010\n2\b\u0010\"\u001a\u0004\u0018\u00010\nH\u0016J\b\u0010#\u001a\u00020\nH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000Ê\u0001\f\b%\u0012\b\b&\u0012\u0004\b\u0003\u0010\u0000¨\u0006$"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/security/DesktopCatalogRequestSecurity;", "Lcom/darkdeveloper/kawaiianimes/data/security/CatalogRequestSecurity;", "client", "Lio/ktor/client/HttpClient;", "secureTokenStore", "Lcom/darkdeveloper/kawaiianimes/data/security/SecureTokenStore;", "operatingSystem", "Lcom/darkdeveloper/kawaiianimes/utils/DesktopOperatingSystem;", "installationIdFactory", "Lkotlin/Function0;", "", "<init>", "(Lio/ktor/client/HttpClient;Lcom/darkdeveloper/kawaiianimes/data/security/SecureTokenStore;Lcom/darkdeveloper/kawaiianimes/utils/DesktopOperatingSystem;Lkotlin/jvm/functions/Function0;)V", "mutex", "Lkotlinx/coroutines/sync/Mutex;", "deviceId", "catalogBaseUrl", "protectedBaseUrl", "legacyBaseUrl", "requiresResponseVerification", "", "clientDevice", "Lcom/darkdeveloper/kawaiianimes/data/security/ClientDeviceIdentity;", "baseUrl", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "headers", "", "method", "path", "query", "body", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "verifyResponse", "keyId", "mac", "platformName", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nDesktopCatalogRequestSecurity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopCatalogRequestSecurity.kt\ncom/darkdeveloper/kawaiianimes/data/security/DesktopCatalogRequestSecurity\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,55:1\n117#2,10:56\n1#3:66\n*S KotlinDebug\n*F\n+ 1 DesktopCatalogRequestSecurity.kt\ncom/darkdeveloper/kawaiianimes/data/security/DesktopCatalogRequestSecurity\n*L\n26#1:56,10\n*E\n"})
public final class DesktopCatalogRequestSecurity implements CatalogRequestSecurity {
    private final SecureTokenStore secureTokenStore;
    private final DesktopOperatingSystem operatingSystem;
    private final Function0<String> installationIdFactory;
    private final Mutex mutex;
    private String deviceId;

    @JvmField
    private static int $stable;

    /* JADX INFO: compiled from: DesktopCatalogRequestSecurity.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/security/DesktopCatalogRequestSecurity$WhenMappings.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DesktopOperatingSystem.values().length];
            try {
                iArr[DesktopOperatingSystem.WINDOWS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DesktopOperatingSystem.MACOS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.security.DesktopCatalogRequestSecurity$clientDevice$1, reason: invalid class name */
    /* JADX INFO: compiled from: DesktopCatalogRequestSecurity.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/security/DesktopCatalogRequestSecurity$clientDevice$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "DesktopCatalogRequestSecurity.kt", l = {60, 28, 30, 36}, nl = {61, 29, 31, 37}, i = {0, 0, 1, 1, 2, 2, 2, 3, 3, 3}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1", "L$3"}, n = {"baseUrl", "$this$withLock_u24default$iv", "baseUrl", "$this$withLock_u24default$iv", "baseUrl", "$this$withLock_u24default$iv", "$this$clientDevice_u24lambda_u240_u240", "baseUrl", "$this$withLock_u24default$iv", "it"}, m = "clientDevice", c = "com.darkdeveloper.kawaiianimes.data.security.DesktopCatalogRequestSecurity", v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Mutex L$1$5f790d9c;
        Object L$2;
        Object L$3;
        /* synthetic */ Object result;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return DesktopCatalogRequestSecurity.this.clientDevice(null, (Continuation) this);
        }
    }

    private DesktopCatalogRequestSecurity(HttpClient client, SecureTokenStore secureTokenStore, DesktopOperatingSystem operatingSystem, Function0<String> function0) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(secureTokenStore, "secureTokenStore");
        Intrinsics.checkNotNullParameter(operatingSystem, "operatingSystem");
        Intrinsics.checkNotNullParameter(function0, "installationIdFactory");
        this.secureTokenStore = secureTokenStore;
        this.operatingSystem = operatingSystem;
        this.installationIdFactory = function0;
        this.mutex = MutexKt.Mutex$default(false, 1, (Object) null);
    }

    @Override // com.darkdeveloper.kawaiianimes.data.security.CatalogRequestSecurity
    public final /* bridge */ Object prepareCatalog(String baseUrl, Continuation<? super Unit> continuation) {
        return super.prepareCatalog(baseUrl, continuation);
    }

    @Override // com.darkdeveloper.kawaiianimes.data.security.CatalogRequestSecurity
    public final /* bridge */ boolean requiresStartupPreparation() {
        return super.requiresStartupPreparation();
    }

    @Override // com.darkdeveloper.kawaiianimes.data.security.CatalogRequestSecurity
    public final /* bridge */ String startupDiagnosticCode() {
        return super.startupDiagnosticCode();
    }

    @Override // com.darkdeveloper.kawaiianimes.data.security.CatalogRequestSecurity
    public final /* bridge */ Object restoreStartup(String baseUrl, Continuation<? super CatalogStartupDecision> continuation) {
        return super.restoreStartup(baseUrl, continuation);
    }

    @Override // com.darkdeveloper.kawaiianimes.data.security.CatalogRequestSecurity
    public final /* bridge */ Object prepareStartup(String baseUrl, Continuation<? super CatalogStartupDecision> continuation) {
        return super.prepareStartup(baseUrl, continuation);
    }

    @Override // com.darkdeveloper.kawaiianimes.data.security.CatalogRequestSecurity
    public final /* bridge */ boolean acceptsUnverifiedCatalog() {
        return super.acceptsUnverifiedCatalog();
    }

    @Override // com.darkdeveloper.kawaiianimes.data.security.CatalogRequestSecurity
    public final /* bridge */ boolean playbackIsVerified() {
        return super.playbackIsVerified();
    }

    @Override // com.darkdeveloper.kawaiianimes.data.security.CatalogRequestSecurity
    public final /* bridge */ void invalidateEnrollment() {
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ DesktopCatalogRequestSecurity(HttpClient httpClient, SecureTokenStore secureTokenStore, DesktopOperatingSystem desktopOperatingSystem, Function0 function0, int i) {
        this(httpClient, secureTokenStore, DesktopPlatform.getOperatingSystem(), DesktopCatalogRequestSecurity::_init_$lambda$0);
        DesktopPlatform desktopPlatform = DesktopPlatform.INSTANCE;
    }

    private static final String _init_$lambda$0() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Override // com.darkdeveloper.kawaiianimes.data.security.CatalogRequestSecurity
    public final String catalogBaseUrl(String protectedBaseUrl, String legacyBaseUrl) {
        Intrinsics.checkNotNullParameter(protectedBaseUrl, "protectedBaseUrl");
        Intrinsics.checkNotNullParameter(legacyBaseUrl, "legacyBaseUrl");
        return protectedBaseUrl;
    }

    @Override // com.darkdeveloper.kawaiianimes.data.security.CatalogRequestSecurity
    public final boolean requiresResponseVerification() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x00b3 A[Catch: all -> 0x0254, TRY_LEAVE, TryCatch #0 {all -> 0x0254, blocks: (B:15:0x00aa, B:17:0x00b3, B:24:0x00f6, B:27:0x0100, B:34:0x015e, B:36:0x0165, B:38:0x017c, B:40:0x0183, B:43:0x0190, B:46:0x01a4, B:50:0x01b2, B:52:0x01ba, B:45:0x0198, B:53:0x01c6, B:59:0x022c, B:60:0x0233, B:23:0x00ef, B:33:0x0157, B:58:0x0227), top: B:69:0x0042, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:20:0x00da  */
    /* JADX WARN: Code duplicated, block: B:26:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:30:0x0139  */
    /* JADX WARN: Code duplicated, block: B:36:0x0165 A[Catch: Throwable -> 0x0197, all -> 0x0254, TryCatch #1 {Throwable -> 0x0197, blocks: (B:27:0x0100, B:34:0x015e, B:36:0x0165, B:38:0x017c, B:40:0x0183, B:43:0x0190, B:33:0x0157), top: B:69:0x0042, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x017c A[Catch: Throwable -> 0x0197, all -> 0x0254, TryCatch #1 {Throwable -> 0x0197, blocks: (B:27:0x0100, B:34:0x015e, B:36:0x0165, B:38:0x017c, B:40:0x0183, B:43:0x0190, B:33:0x0157), top: B:69:0x0042, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x0183 A[Catch: Throwable -> 0x0197, all -> 0x0254, TryCatch #1 {Throwable -> 0x0197, blocks: (B:27:0x0100, B:34:0x015e, B:36:0x0165, B:38:0x017c, B:40:0x0183, B:43:0x0190, B:33:0x0157), top: B:69:0x0042, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x0189  */
    /* JADX WARN: Code duplicated, block: B:42:0x018e  */
    /* JADX WARN: Code duplicated, block: B:48:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:49:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:52:0x01ba A[Catch: all -> 0x0254, TryCatch #0 {all -> 0x0254, blocks: (B:15:0x00aa, B:17:0x00b3, B:24:0x00f6, B:27:0x0100, B:34:0x015e, B:36:0x0165, B:38:0x017c, B:40:0x0183, B:43:0x0190, B:46:0x01a4, B:50:0x01b2, B:52:0x01ba, B:45:0x0198, B:53:0x01c6, B:59:0x022c, B:60:0x0233, B:23:0x00ef, B:33:0x0157, B:58:0x0227), top: B:69:0x0042, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    @Override // com.darkdeveloper.kawaiianimes.data.security.CatalogRequestSecurity
    public final Object clientDevice(String baseUrl, Continuation<? super ClientDeviceIdentity> continuation) {
        AnonymousClass1 anonymousClass1;
        Object obj;
        String str;
        String it;
        String str2;
        String str3;
        SecureTokenStore secureTokenStore;
        AnonymousClass1 anonymousClass2;
        Object obj2;
        Object obj3;
        Object secret$176a1fff;
        Object secret$176a1fff2;
        String it2;
        String content;
        JsonElement jsonElement;
        JsonPrimitive jsonPrimitive;
        if (continuation instanceof AnonymousClass1) {
            AnonymousClass1 anonymousClass3 = (AnonymousClass1) continuation;
            anonymousClass1 = anonymousClass3;
            if ((anonymousClass3.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object $result = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            try {
                switch (anonymousClass1.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        Continuation<? super ClientDeviceIdentity> continuation2 = this.mutex;
                        continuation = continuation2;
                        AnonymousClass1 anonymousClass4 = anonymousClass1;
                        anonymousClass4.L$0 = SpillingKt.nullOutSpilledVariable(baseUrl);
                        anonymousClass1.L$1$5f790d9c = continuation;
                        anonymousClass1.label = 1;
                        if (continuation2.lock((Object) null, anonymousClass4) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        str = this.deviceId;
                        if (str == null) {
                            SecureTokenStore secureTokenStore2 = this.secureTokenStore;
                            AnonymousClass1 anonymousClass5 = anonymousClass1;
                            anonymousClass5.L$0 = SpillingKt.nullOutSpilledVariable(baseUrl);
                            anonymousClass1.L$1$5f790d9c = continuation;
                            anonymousClass1.label = 2;
                            secret$176a1fff2 = secureTokenStore2.getSecret$176a1fff("catalog_device_id", anonymousClass5);
                            if (secret$176a1fff2 == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            str3 = (String) secret$176a1fff2;
                            if (str3 == null) {
                                Result.Companion companion = Result.Companion;
                                DesktopCatalogRequestSecurity $this$clientDevice_u24lambda_u240_u240 = this;
                                SecureTokenStore secureTokenStore3 = $this$clientDevice_u24lambda_u240_u240.secureTokenStore;
                                AnonymousClass1 anonymousClass6 = anonymousClass1;
                                anonymousClass6.L$0 = SpillingKt.nullOutSpilledVariable(baseUrl);
                                anonymousClass1.L$1$5f790d9c = continuation;
                                anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable($this$clientDevice_u24lambda_u240_u240);
                                anonymousClass1.label = 3;
                                secret$176a1fff = secureTokenStore3.getSecret$176a1fff("catalog_installation_v2", anonymousClass6);
                                if (secret$176a1fff == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                it2 = (String) secret$176a1fff;
                                if (it2 != null) {
                                    jsonElement = (JsonElement) JsonElementKt.getJsonObject(Json.Default.parseToJsonElement(it2)).get("installation_id");
                                    if (jsonElement != null) {
                                        jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement);
                                        if (jsonPrimitive != null) {
                                            content = jsonPrimitive.getContent();
                                        } else {
                                            content = null;
                                        }
                                    } else {
                                        content = null;
                                    }
                                } else {
                                    content = null;
                                }
                                obj = Result.constructor-impl(content);
                                obj2 = obj;
                                if (Result.isFailure-impl(obj2)) {
                                    obj3 = null;
                                } else {
                                    obj3 = obj2;
                                }
                                str3 = (String) obj3;
                                if (str3 == null) {
                                    str3 = (String) this.installationIdFactory.invoke();
                                }
                            }
                            str2 = str3;
                            it = str3;
                            secureTokenStore = this.secureTokenStore;
                            anonymousClass2 = anonymousClass1;
                            anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(baseUrl);
                            anonymousClass1.L$1$5f790d9c = continuation;
                            anonymousClass1.L$2 = str2;
                            anonymousClass1.L$3 = it;
                            anonymousClass1.label = 4;
                            if (secureTokenStore.saveSecret("catalog_device_id", it, anonymousClass2) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            this.deviceId = it;
                            str = str2;
                        }
                        String id = str;
                        ClientDeviceIdentity clientDeviceIdentity = new ClientDeviceIdentity(id, "Kawaii Animes " + platformName(), platformName());
                        continuation.unlock((Object) null);
                        return clientDeviceIdentity;
                    case 1:
                        continuation = anonymousClass1.L$1$5f790d9c;
                        baseUrl = (String) anonymousClass1.L$0;
                        ResultKt.throwOnFailure($result);
                        str = this.deviceId;
                        if (str == null) {
                            SecureTokenStore secureTokenStore4 = this.secureTokenStore;
                            AnonymousClass1 anonymousClass7 = anonymousClass1;
                            anonymousClass7.L$0 = SpillingKt.nullOutSpilledVariable(baseUrl);
                            anonymousClass1.L$1$5f790d9c = continuation;
                            anonymousClass1.label = 2;
                            secret$176a1fff2 = secureTokenStore4.getSecret$176a1fff("catalog_device_id", anonymousClass7);
                            if (secret$176a1fff2 == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            str3 = (String) secret$176a1fff2;
                            if (str3 == null) {
                                Result.Companion companion2 = Result.Companion;
                                DesktopCatalogRequestSecurity $this$clientDevice_u24lambda_u240_u241 = this;
                                SecureTokenStore secureTokenStore5 = $this$clientDevice_u24lambda_u240_u241.secureTokenStore;
                                AnonymousClass1 anonymousClass8 = anonymousClass1;
                                anonymousClass8.L$0 = SpillingKt.nullOutSpilledVariable(baseUrl);
                                anonymousClass1.L$1$5f790d9c = continuation;
                                anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable($this$clientDevice_u24lambda_u240_u241);
                                anonymousClass1.label = 3;
                                secret$176a1fff = secureTokenStore5.getSecret$176a1fff("catalog_installation_v2", anonymousClass8);
                                if (secret$176a1fff == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                it2 = (String) secret$176a1fff;
                                if (it2 != null) {
                                    jsonElement = (JsonElement) JsonElementKt.getJsonObject(Json.Default.parseToJsonElement(it2)).get("installation_id");
                                    if (jsonElement != null) {
                                        jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement);
                                        if (jsonPrimitive != null) {
                                            content = jsonPrimitive.getContent();
                                        } else {
                                            content = null;
                                        }
                                    } else {
                                        content = null;
                                    }
                                } else {
                                    content = null;
                                }
                                obj = Result.constructor-impl(content);
                                obj2 = obj;
                                if (Result.isFailure-impl(obj2)) {
                                    obj3 = null;
                                } else {
                                    obj3 = obj2;
                                }
                                str3 = (String) obj3;
                                if (str3 == null) {
                                    str3 = (String) this.installationIdFactory.invoke();
                                }
                            }
                            str2 = str3;
                            it = str3;
                            secureTokenStore = this.secureTokenStore;
                            anonymousClass2 = anonymousClass1;
                            anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(baseUrl);
                            anonymousClass1.L$1$5f790d9c = continuation;
                            anonymousClass1.L$2 = str2;
                            anonymousClass1.L$3 = it;
                            anonymousClass1.label = 4;
                            if (secureTokenStore.saveSecret("catalog_device_id", it, anonymousClass2) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            this.deviceId = it;
                            str = str2;
                        }
                        String id2 = str;
                        ClientDeviceIdentity clientDeviceIdentity2 = new ClientDeviceIdentity(id2, "Kawaii Animes " + platformName(), platformName());
                        continuation.unlock((Object) null);
                        return clientDeviceIdentity2;
                    case 2:
                        continuation = anonymousClass1.L$1$5f790d9c;
                        baseUrl = (String) anonymousClass1.L$0;
                        ResultKt.throwOnFailure($result);
                        secret$176a1fff2 = $result;
                        str3 = (String) secret$176a1fff2;
                        if (str3 == null) {
                            Result.Companion companion3 = Result.Companion;
                            DesktopCatalogRequestSecurity $this$clientDevice_u24lambda_u240_u242 = this;
                            SecureTokenStore secureTokenStore6 = $this$clientDevice_u24lambda_u240_u242.secureTokenStore;
                            AnonymousClass1 anonymousClass9 = anonymousClass1;
                            anonymousClass9.L$0 = SpillingKt.nullOutSpilledVariable(baseUrl);
                            anonymousClass1.L$1$5f790d9c = continuation;
                            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable($this$clientDevice_u24lambda_u240_u242);
                            anonymousClass1.label = 3;
                            secret$176a1fff = secureTokenStore6.getSecret$176a1fff("catalog_installation_v2", anonymousClass9);
                            if (secret$176a1fff == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            it2 = (String) secret$176a1fff;
                            if (it2 != null) {
                                jsonElement = (JsonElement) JsonElementKt.getJsonObject(Json.Default.parseToJsonElement(it2)).get("installation_id");
                                if (jsonElement != null) {
                                    jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement);
                                    if (jsonPrimitive != null) {
                                        content = jsonPrimitive.getContent();
                                    } else {
                                        content = null;
                                    }
                                } else {
                                    content = null;
                                }
                            } else {
                                content = null;
                            }
                            obj = Result.constructor-impl(content);
                            obj2 = obj;
                            if (Result.isFailure-impl(obj2)) {
                                obj3 = null;
                            } else {
                                obj3 = obj2;
                            }
                            str3 = (String) obj3;
                            if (str3 == null) {
                                str3 = (String) this.installationIdFactory.invoke();
                            }
                        }
                        str2 = str3;
                        it = str3;
                        secureTokenStore = this.secureTokenStore;
                        anonymousClass2 = anonymousClass1;
                        anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(baseUrl);
                        anonymousClass1.L$1$5f790d9c = continuation;
                        anonymousClass1.L$2 = str2;
                        anonymousClass1.L$3 = it;
                        anonymousClass1.label = 4;
                        if (secureTokenStore.saveSecret("catalog_device_id", it, anonymousClass2) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        this.deviceId = it;
                        str = str2;
                        String id3 = str;
                        ClientDeviceIdentity clientDeviceIdentity3 = new ClientDeviceIdentity(id3, "Kawaii Animes " + platformName(), platformName());
                        continuation.unlock((Object) null);
                        return clientDeviceIdentity3;
                    case 3:
                        continuation = anonymousClass1.L$1$5f790d9c;
                        baseUrl = (String) anonymousClass1.L$0;
                        ResultKt.throwOnFailure($result);
                        secret$176a1fff = $result;
                        it2 = (String) secret$176a1fff;
                        if (it2 != null) {
                            jsonElement = (JsonElement) JsonElementKt.getJsonObject(Json.Default.parseToJsonElement(it2)).get("installation_id");
                            if (jsonElement != null) {
                                jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement);
                                if (jsonPrimitive != null) {
                                    content = jsonPrimitive.getContent();
                                } else {
                                    content = null;
                                }
                            } else {
                                content = null;
                            }
                        } else {
                            content = null;
                        }
                        obj = Result.constructor-impl(content);
                        obj2 = obj;
                        if (Result.isFailure-impl(obj2)) {
                            obj3 = null;
                        } else {
                            obj3 = obj2;
                        }
                        str3 = (String) obj3;
                        if (str3 == null) {
                            str3 = (String) this.installationIdFactory.invoke();
                        }
                        str2 = str3;
                        it = str3;
                        secureTokenStore = this.secureTokenStore;
                        anonymousClass2 = anonymousClass1;
                        anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(baseUrl);
                        anonymousClass1.L$1$5f790d9c = continuation;
                        anonymousClass1.L$2 = str2;
                        anonymousClass1.L$3 = it;
                        anonymousClass1.label = 4;
                        if (secureTokenStore.saveSecret("catalog_device_id", it, anonymousClass2) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        this.deviceId = it;
                        str = str2;
                        String id4 = str;
                        ClientDeviceIdentity clientDeviceIdentity4 = new ClientDeviceIdentity(id4, "Kawaii Animes " + platformName(), platformName());
                        continuation.unlock((Object) null);
                        return clientDeviceIdentity4;
                    case 4:
                        it = (String) anonymousClass1.L$3;
                        str2 = (String) anonymousClass1.L$2;
                        continuation = anonymousClass1.L$1$5f790d9c;
                        ResultKt.throwOnFailure($result);
                        this.deviceId = it;
                        str = str2;
                        String id5 = str;
                        ClientDeviceIdentity clientDeviceIdentity5 = new ClientDeviceIdentity(id5, "Kawaii Animes " + platformName(), platformName());
                        continuation.unlock((Object) null);
                        return clientDeviceIdentity5;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Throwable th) {
                Result.Companion companion4 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
        } catch (Throwable th2) {
            continuation.unlock((Object) null);
            throw th2;
        }
    }

    @Override // com.darkdeveloper.kawaiianimes.data.security.CatalogRequestSecurity
    public final Object headers$9006bd9() {
        DesktopPublisherSettingsKt.desktopPublisherSetting("CATALOG_PUBLISHER_TOKEN");
        return MapsKt.mapOf(new Pair[]{TuplesKt.to("X-Kawaii-Catalog-Format", "2"), TuplesKt.to("X-Kawaii-Catalog-Platform", platformName())});
    }

    @Override // com.darkdeveloper.kawaiianimes.data.security.CatalogRequestSecurity
    public final boolean verifyResponse$14e1ec69(String body) {
        Intrinsics.checkNotNullParameter(body, "body");
        return false;
    }

    private final String platformName() {
        switch (WhenMappings.$EnumSwitchMapping$0[this.operatingSystem.ordinal()]) {
            case 1:
                return "windows";
            case 2:
                return "macos";
            default:
                return "linux";
        }
    }
}
