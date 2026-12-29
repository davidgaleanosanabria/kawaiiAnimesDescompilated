package com.darkdeveloper.kawaiianimes.ui.navigation;

import androidx.compose.runtime.MutableState;
import com.darkdeveloper.kawaiianimes.data.session.LogoutReason;
import com.darkdeveloper.kawaiianimes.data.session.SessionManager;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.SharedFlow;

/* JADX INFO: compiled from: AppNavigation.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/navigation/AppNavigationKt$AppNavigation$4$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "AppNavigation.kt", l = {163}, nl = {-1}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigationKt$AppNavigation$4$1", v = 2)
final class AppNavigationKt$AppNavigation$4$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int label;
    private /* synthetic */ SessionManager $sessionManager;
    private /* synthetic */ AppNavigator $navigator;
    private /* synthetic */ MutableState<Boolean> $showSessionExpiredDialog$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AppNavigationKt$AppNavigation$4$1(SessionManager $sessionManager, AppNavigator $navigator, MutableState<Boolean> mutableState, Continuation<? super AppNavigationKt$AppNavigation$4$1> continuation) {
        super(2, continuation);
        this.$sessionManager = $sessionManager;
        this.$navigator = $navigator;
        this.$showSessionExpiredDialog$delegate = mutableState;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new AppNavigationKt$AppNavigation$4$1(this.$sessionManager, this.$navigator, this.$showSessionExpiredDialog$delegate, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    public final Object invokeSuspend(Object $result) throws KotlinNothingValueException {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                SharedFlow<LogoutReason> logoutEvents = this.$sessionManager.getLogoutEvents();
                final AppNavigator appNavigator = this.$navigator;
                final MutableState<Boolean> mutableState = this.$showSessionExpiredDialog$delegate;
                this.label = 1;
                if (logoutEvents.collect(new FlowCollector() { // from class: com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigationKt$AppNavigation$4$1.1

                    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$WhenMappings */
                    /* JADX INFO: compiled from: AppNavigation.kt */
                    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/navigation/AppNavigationKt$AppNavigation$4$1$1$WhenMappings.class */
                    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
                    public static final /* synthetic */ class WhenMappings {
                        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                        static {
                            int[] iArr = new int[LogoutReason.values().length];
                            try {
                                iArr[LogoutReason.SESSION_EXPIRED.ordinal()] = 1;
                            } catch (NoSuchFieldError unused) {
                            }
                            try {
                                iArr[LogoutReason.USER_INITIATED.ordinal()] = 2;
                            } catch (NoSuchFieldError unused2) {
                            }
                            $EnumSwitchMapping$0 = iArr;
                        }
                    }

                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                    private Object emit$3356b301$69c81b0(LogoutReason reason) throws NoWhenBranchMatchedException {
                        switch (WhenMappings.$EnumSwitchMapping$0[reason.ordinal()]) {
                            case 1:
                                appNavigator.resetTo(HomeKey.INSTANCE);
                                AppNavigationKt.AppNavigation$lambda$7(mutableState, true);
                                break;
                            case 2:
                                break;
                            default:
                                throw new NoWhenBranchMatchedException();
                        }
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                    public final /* bridge */ /* synthetic */ Object emit(Object value, Continuation $completion) throws NoWhenBranchMatchedException {
                        switch (WhenMappings.$EnumSwitchMapping$0[((LogoutReason) value).ordinal()]) {
                            case 1:
                                appNavigator.resetTo(HomeKey.INSTANCE);
                                AppNavigationKt.AppNavigation$lambda$7(mutableState, true);
                                break;
                            case 2:
                                break;
                            default:
                                throw new NoWhenBranchMatchedException();
                        }
                        return Unit.INSTANCE;
                    }
                }, (Continuation) this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        throw new KotlinNothingValueException();
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
