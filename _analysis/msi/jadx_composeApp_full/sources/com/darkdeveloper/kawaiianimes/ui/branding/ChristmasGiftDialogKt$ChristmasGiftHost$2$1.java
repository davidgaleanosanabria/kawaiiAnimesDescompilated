package com.darkdeveloper.kawaiianimes.ui.branding;

import androidx.compose.runtime.MutableState;
import com.darkdeveloper.kawaiianimes.data.ads.ChristmasGiftWindow;
import com.darkdeveloper.kawaiianimes.domain.repository.AppSettingsRepository;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ChristmasGiftDialog.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/branding/ChristmasGiftDialogKt$ChristmasGiftHost$2$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "ChristmasGiftDialog.kt", l = {99, 101, 102}, nl = {100, 102, 104}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.branding.ChristmasGiftDialogKt$ChristmasGiftHost$2$1", v = 2)
final class ChristmasGiftDialogKt$ChristmasGiftHost$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int label;
    private /* synthetic */ AppSettingsRepository $settings;
    private /* synthetic */ String $key;
    private /* synthetic */ boolean $isReminder;
    private /* synthetic */ Function2<String, Continuation<? super Unit>, Object> $onReminder;
    private /* synthetic */ ChristmasGiftWindow $window;
    private /* synthetic */ MutableState<Boolean> $visible$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    ChristmasGiftDialogKt$ChristmasGiftHost$2$1(AppSettingsRepository $settings, String $key, boolean $isReminder, Function2<? super String, ? super Continuation<? super Unit>, ? extends Object> function2, ChristmasGiftWindow $window, MutableState<Boolean> mutableState, Continuation<? super ChristmasGiftDialogKt$ChristmasGiftHost$2$1> continuation) {
        super(2, continuation);
        this.$settings = $settings;
        this.$key = $key;
        this.$isReminder = $isReminder;
        this.$onReminder = function2;
        this.$window = $window;
        this.$visible$delegate = mutableState;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new ChristmasGiftDialogKt$ChristmasGiftHost$2$1(this.$settings, this.$key, this.$isReminder, this.$onReminder, this.$window, this.$visible$delegate, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0057  */
    /* JADX WARN: Code duplicated, block: B:13:0x005b  */
    /* JADX WARN: Code duplicated, block: B:15:0x0062  */
    /* JADX WARN: Code duplicated, block: B:17:0x007c  */
    /* JADX WARN: Code duplicated, block: B:22:0x008a  */
    /* JADX WARN: Code duplicated, block: B:24:0x00af  */
    /* JADX WARN: Code duplicated, block: B:29:0x00bc  */
    public final Object invokeSuspend(Object $result) {
        Object objHasSeenChristmasGiftNotice;
        Function2<String, Continuation<? super Unit>, Object> function2;
        String str;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                objHasSeenChristmasGiftNotice = this.$settings.hasSeenChristmasGiftNotice(this.$key, (Continuation) this);
                if (objHasSeenChristmasGiftNotice == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (((Boolean) objHasSeenChristmasGiftNotice).booleanValue()) {
                    return Unit.INSTANCE;
                }
                if (this.$isReminder) {
                    this.label = 2;
                    if (this.$settings.markChristmasGiftNoticeSeen(this.$key, (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    function2 = this.$onReminder;
                    if (function2 != null) {
                        str = "Tu regalo empieza a las " + ChristmasGiftDialogKt.utcHour(this.$window.getStartsAtMs()) + " UTC. Disfruta " + this.$window.getDurationHours() + " horas de anime sin anuncios.";
                        this.label = 3;
                        if (function2.invoke(str, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                } else {
                    ChristmasGiftDialogKt.ChristmasGiftHost$lambda$4(this.$visible$delegate, true);
                }
                return Unit.INSTANCE;
            case 1:
                ResultKt.throwOnFailure($result);
                objHasSeenChristmasGiftNotice = $result;
                if (((Boolean) objHasSeenChristmasGiftNotice).booleanValue()) {
                    return Unit.INSTANCE;
                }
                if (this.$isReminder) {
                    this.label = 2;
                    if (this.$settings.markChristmasGiftNoticeSeen(this.$key, (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    function2 = this.$onReminder;
                    if (function2 != null) {
                        str = "Tu regalo empieza a las " + ChristmasGiftDialogKt.utcHour(this.$window.getStartsAtMs()) + " UTC. Disfruta " + this.$window.getDurationHours() + " horas de anime sin anuncios.";
                        this.label = 3;
                        if (function2.invoke(str, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                } else {
                    ChristmasGiftDialogKt.ChristmasGiftHost$lambda$4(this.$visible$delegate, true);
                }
                return Unit.INSTANCE;
            case 2:
                ResultKt.throwOnFailure($result);
                function2 = this.$onReminder;
                if (function2 != null) {
                    str = "Tu regalo empieza a las " + ChristmasGiftDialogKt.utcHour(this.$window.getStartsAtMs()) + " UTC. Disfruta " + this.$window.getDurationHours() + " horas de anime sin anuncios.";
                    this.label = 3;
                    if (function2.invoke(str, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            case 3:
                ResultKt.throwOnFailure($result);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
