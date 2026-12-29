package com.darkdeveloper.kawaiianimes.data.security;

import co.touchlab.kermit.BaseLogger;
import co.touchlab.kermit.Severity;
import com.darkdeveloper.kawaiianimes.utils.DesktopOperatingSystem;
import java.io.File;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: compiled from: DesktopSecureTokenStore.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/security/DesktopSecureTokenStore$clearSecret$2.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "DesktopSecureTokenStore.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.security.DesktopSecureTokenStore$clearSecret$2", v = 2)
@SourceDebugExtension({"SMAP\nDesktopSecureTokenStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopSecureTokenStore.kt\ncom/darkdeveloper/kawaiianimes/data/security/DesktopSecureTokenStore$clearSecret$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,576:1\n1#2:577\n*E\n"})
final class DesktopSecureTokenStore$clearSecret$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int label;
    private /* synthetic */ DesktopSecureTokenStore this$0;
    private /* synthetic */ String $key;

    /* JADX INFO: compiled from: DesktopSecureTokenStore.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/security/DesktopSecureTokenStore$clearSecret$2$WhenMappings.class */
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
    DesktopSecureTokenStore$clearSecret$2(DesktopSecureTokenStore $receiver, String $key, Continuation<? super DesktopSecureTokenStore$clearSecret$2> continuation) {
        super(2, continuation);
        this.this$0 = $receiver;
        this.$key = $key;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new DesktopSecureTokenStore$clearSecret$2(this.this$0, this.$key, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final Object invokeSuspend(Object $result) throws NoWhenBranchMatchedException, IOException {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        ResultKt.throwOnFailure($result);
        Object obj = this.this$0.lock;
        DesktopSecureTokenStore desktopSecureTokenStore = this.this$0;
        String str = this.$key;
        synchronized (obj) {
        }
        switch (WhenMappings.$EnumSwitchMapping$0[this.this$0.operatingSystem.ordinal()]) {
            case 1:
                File file = this.this$0.dpapiFile(this.$key);
                if (!(!file.exists() || file.delete())) {
                    throw new IllegalStateException("DPAPI no pudo eliminar el secreto".toString());
                }
                break;
            case 2:
                DesktopSecureTokenStore.access$clearMacKeychain(this.this$0, this.$key);
                break;
            case 3:
            case 4:
                DesktopSecureTokenStore.access$writeDeletionMarker(this.this$0, this.$key);
                DesktopSecureTokenStore.access$clearLocalFallback(this.this$0, this.$key);
                if (this.this$0.secretToolInstalled) {
                    BuildersKt.launch$default(this.this$0.backgroundScope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass3(this.this$0, this.$key, null), 3, (Object) null);
                }
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.security.DesktopSecureTokenStore$clearSecret$2$3, reason: invalid class name */
    /* JADX INFO: compiled from: DesktopSecureTokenStore.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/security/DesktopSecureTokenStore$clearSecret$2$3.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "DesktopSecureTokenStore.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.security.DesktopSecureTokenStore$clearSecret$2$3", v = 2)
    @SourceDebugExtension({"SMAP\nDesktopSecureTokenStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopSecureTokenStore.kt\ncom/darkdeveloper/kawaiianimes/data/security/DesktopSecureTokenStore$clearSecret$2$3\n+ 2 Logger.kt\nco/touchlab/kermit/Logger\n+ 3 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n*L\n1#1,576:1\n133#2,2:577\n135#2:588\n31#3,9:579\n*S KotlinDebug\n*F\n+ 1 DesktopSecureTokenStore.kt\ncom/darkdeveloper/kawaiianimes/data/security/DesktopSecureTokenStore$clearSecret$2$3\n*L\n178#1:577,2\n178#1:588\n178#1:579,9\n*E\n"})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ Object L$0;
        private /* synthetic */ DesktopSecureTokenStore this$0;
        private /* synthetic */ String $key;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(DesktopSecureTokenStore $receiver, String $key, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.this$0 = $receiver;
            this.$key = $key;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            Continuation<Unit> anonymousClass3 = new AnonymousClass3(this.this$0, this.$key, continuation);
            anonymousClass3.L$0 = value;
            return anonymousClass3;
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Object obj;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            ResultKt.throwOnFailure($result);
            DesktopSecureTokenStore desktopSecureTokenStore = this.this$0;
            String str = this.$key;
            try {
                Result.Companion companion = Result.Companion;
                DesktopSecureTokenStore.ProcessResult result = desktopSecureTokenStore.runProcess(CollectionsKt.listOf(new String[]{desktopSecureTokenStore.secretToolExecutable, "clear", "service", desktopSecureTokenStore.serviceName, "account", str}), null);
                if (result.getExitCode() == 0) {
                    obj = Result.constructor-impl(Unit.INSTANCE);
                    Object obj2 = obj;
                    DesktopSecureTokenStore desktopSecureTokenStore2 = this.this$0;
                    if (Result.isSuccess-impl(obj2)) {
                        desktopSecureTokenStore2._linuxStorageStatus.setValue(LinuxSecureStorageStatus.KEYRING_AVAILABLE);
                    }
                    DesktopSecureTokenStore desktopSecureTokenStore3 = this.this$0;
                    String str2 = this.$key;
                    Throwable error = Result.exceptionOrNull-impl(obj2);
                    if (error != null) {
                        desktopSecureTokenStore3._linuxStorageStatus.setValue(LinuxSecureStorageStatus.USING_LOCAL_FALLBACK);
                        BaseLogger baseLogger = desktopSecureTokenStore3.log;
                        baseLogger.getTag();
                        BaseLogger this_$iv$iv = baseLogger;
                        if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Warn) <= 0) {
                            String str3 = "No se pudo eliminar '" + str2 + "' de Secret Service: " + error.getMessage();
                        }
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException(("Secret Service rechazó la eliminación (" + result.getExitCode() + ")").toString());
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
