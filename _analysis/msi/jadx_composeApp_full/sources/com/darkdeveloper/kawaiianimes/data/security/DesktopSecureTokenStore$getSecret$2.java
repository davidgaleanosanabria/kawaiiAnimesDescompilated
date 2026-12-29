package com.darkdeveloper.kawaiianimes.data.security;

import co.touchlab.kermit.BaseLogger;
import co.touchlab.kermit.Severity;
import com.darkdeveloper.kawaiianimes.utils.DesktopOperatingSystem;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: DesktopSecureTokenStore.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/security/DesktopSecureTokenStore$getSecret$2.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "DesktopSecureTokenStore.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.security.DesktopSecureTokenStore$getSecret$2", v = 2)
@SourceDebugExtension({"SMAP\nDesktopSecureTokenStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopSecureTokenStore.kt\ncom/darkdeveloper/kawaiianimes/data/security/DesktopSecureTokenStore$getSecret$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Logger.kt\nco/touchlab/kermit/Logger\n+ 4 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n*L\n1#1,576:1\n1#2:577\n133#3,2:578\n135#3:589\n31#4,9:580\n*S KotlinDebug\n*F\n+ 1 DesktopSecureTokenStore.kt\ncom/darkdeveloper/kawaiianimes/data/security/DesktopSecureTokenStore$getSecret$2\n*L\n144#1:578,2\n144#1:589\n144#1:580,9\n*E\n"})
final class DesktopSecureTokenStore$getSecret$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    private int label;
    private /* synthetic */ Object L$0;
    private /* synthetic */ DesktopSecureTokenStore this$0;
    private /* synthetic */ String $key;

    /* JADX INFO: compiled from: DesktopSecureTokenStore.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/security/DesktopSecureTokenStore$getSecret$2$WhenMappings.class */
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
            try {
                iArr[DesktopOperatingSystem.LINUX.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[DesktopOperatingSystem.UNKNOWN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DesktopSecureTokenStore$getSecret$2(DesktopSecureTokenStore $receiver, String $key, Continuation<? super DesktopSecureTokenStore$getSecret$2> continuation) {
        super(2, continuation);
        this.this$0 = $receiver;
        this.$key = $key;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        Continuation<Unit> desktopSecureTokenStore$getSecret$2 = new DesktopSecureTokenStore$getSecret$2(this.this$0, this.$key, continuation);
        desktopSecureTokenStore$getSecret$2.L$0 = value;
        return desktopSecureTokenStore$getSecret$2;
    }

    private Object invoke(CoroutineScope p1, Continuation<? super String> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        String str;
        Object obj;
        String withLinuxFallback;
        String withMacKeychain;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        ResultKt.throwOnFailure($result);
        Object obj2 = this.this$0.lock;
        DesktopSecureTokenStore desktopSecureTokenStore = this.this$0;
        String str2 = this.$key;
        synchronized (obj2) {
            str = (String) desktopSecureTokenStore.memoryCache.get(str2);
        }
        if (str != null) {
            return str;
        }
        switch (WhenMappings.$EnumSwitchMapping$0[this.this$0.operatingSystem.ordinal()]) {
            case 3:
            case 4:
                withLinuxFallback = this.this$0.readWithLinuxFallback(this.$key);
                break;
            default:
                DesktopSecureTokenStore desktopSecureTokenStore2 = this.this$0;
                String str3 = this.$key;
                try {
                    Result.Companion companion = Result.Companion;
                    switch (WhenMappings.$EnumSwitchMapping$0[desktopSecureTokenStore2.operatingSystem.ordinal()]) {
                        case 1:
                            withMacKeychain = DesktopSecureTokenStore.access$readWithDpapi(desktopSecureTokenStore2, str3);
                            break;
                        case 2:
                            withMacKeychain = desktopSecureTokenStore2.readWithMacKeychain(str3);
                            break;
                        case 3:
                        case 4:
                            withMacKeychain = null;
                            break;
                        default:
                            throw new NoWhenBranchMatchedException();
                    }
                    obj = Result.constructor-impl(withMacKeychain);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.constructor-impl(ResultKt.createFailure(th));
                }
                Object obj3 = obj;
                DesktopSecureTokenStore desktopSecureTokenStore3 = this.this$0;
                String str4 = this.$key;
                Throwable error = Result.exceptionOrNull-impl(obj3);
                if (error != null) {
                    BaseLogger baseLogger = desktopSecureTokenStore3.log;
                    baseLogger.getTag();
                    BaseLogger this_$iv$iv = baseLogger;
                    if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Warn) <= 0) {
                        String str5 = "No se pudo leer '" + str4 + "' del almacén seguro: " + error.getMessage();
                    }
                }
                withLinuxFallback = (String) (Result.isFailure-impl(obj3) ? null : obj3);
                break;
        }
        String stored = withLinuxFallback;
        if (withLinuxFallback != null) {
            Object obj4 = this.this$0.lock;
            DesktopSecureTokenStore desktopSecureTokenStore4 = this.this$0;
            String str6 = this.$key;
            synchronized (obj4) {
                desktopSecureTokenStore4.memoryCache.put(str6, stored);
                Unit unit = Unit.INSTANCE;
            }
        }
        return stored;
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
