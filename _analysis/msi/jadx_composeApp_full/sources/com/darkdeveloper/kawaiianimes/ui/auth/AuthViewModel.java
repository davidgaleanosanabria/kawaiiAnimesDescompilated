package com.darkdeveloper.kawaiianimes.ui.auth;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import co.touchlab.kermit.BaseLogger;
import co.touchlab.kermit.Logger;
import co.touchlab.kermit.Severity;
import com.darkdeveloper.kawaiianimes.data.remote.api.ApiErrorPolicyKt;
import com.darkdeveloper.kawaiianimes.data.remote.api.ApiException;
import com.darkdeveloper.kawaiianimes.data.session.SavedAccount;
import com.darkdeveloper.kawaiianimes.data.session.SavedAccountsManager;
import com.darkdeveloper.kawaiianimes.data.session.SessionManager;
import com.darkdeveloper.kawaiianimes.domain.model.PremiumDevice;
import com.darkdeveloper.kawaiianimes.domain.model.PremiumSessionStatus;
import com.darkdeveloper.kawaiianimes.domain.model.User;
import com.darkdeveloper.kawaiianimes.domain.repository.AuthRepository;
import com.darkdeveloper.kawaiianimes.domain.usecase.auth.LoginUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.auth.RegisterUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.auth.RequestPasswordCodeUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.auth.RestorePasswordUseCase;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: AuthViewModel.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/auth/AuthViewModel.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u0000 B2\u00020\u0001:\u0001BB?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\b\u0010$\u001a\u00020%H\u0014J\u0016\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020\u00162\u0006\u0010(\u001a\u00020\u0016J2\u0010)\u001a\u00020%2\u0006\u0010'\u001a\u00020\u00162\u0006\u0010(\u001a\u00020\u00162\u000e\b\u0002\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00160!2\b\b\u0002\u0010+\u001a\u00020,H\u0002J\u000e\u0010-\u001a\u00020%2\u0006\u0010.\u001a\u00020\u0016J\u0006\u0010/\u001a\u00020%J\u0006\u00100\u001a\u00020%J\b\u00101\u001a\u00020%H\u0002J\u000e\u00102\u001a\u00020%H\u0082@¢\u0006\u0002\u00103J\u0006\u00104\u001a\u00020%J\u0006\u00105\u001a\u00020%J\u0006\u00106\u001a\u00020%J\u000e\u00107\u001a\u00020%2\u0006\u0010'\u001a\u00020\u0016J\u000e\u00108\u001a\u00020%2\u0006\u0010'\u001a\u00020\u0016J\u001e\u00109\u001a\u00020%2\u0006\u0010:\u001a\u00020\u00162\u0006\u0010'\u001a\u00020\u00162\u0006\u0010(\u001a\u00020\u0016J\u000e\u0010;\u001a\u00020%2\u0006\u0010'\u001a\u00020\u0016J\u001e\u0010<\u001a\u00020%2\u0006\u0010'\u001a\u00020\u00162\u0006\u0010=\u001a\u00020\u00162\u0006\u0010>\u001a\u00020\u0016J\u0006\u0010?\u001a\u00020%J\u0006\u0010@\u001a\u00020%J\u0006\u0010A\u001a\u00020%R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001d¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u001d\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0!0\u001d¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001fÊ\u0001\f\bD\u0012\b\bE\u0012\u0004\b\u0003\u0010\u0000¨\u0006C"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/auth/AuthViewModel;", "Landroidx/lifecycle/ViewModel;", "loginUseCase", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/auth/LoginUseCase;", "registerUseCase", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/auth/RegisterUseCase;", "requestPasswordCodeUseCase", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/auth/RequestPasswordCodeUseCase;", "restorePasswordUseCase", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/auth/RestorePasswordUseCase;", "sessionManager", "Lcom/darkdeveloper/kawaiianimes/data/session/SessionManager;", "savedAccountsManager", "Lcom/darkdeveloper/kawaiianimes/data/session/SavedAccountsManager;", "authRepository", "Lcom/darkdeveloper/kawaiianimes/domain/repository/AuthRepository;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/domain/usecase/auth/LoginUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/auth/RegisterUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/auth/RequestPasswordCodeUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/auth/RestorePasswordUseCase;Lcom/darkdeveloper/kawaiianimes/data/session/SessionManager;Lcom/darkdeveloper/kawaiianimes/data/session/SavedAccountsManager;Lcom/darkdeveloper/kawaiianimes/domain/repository/AuthRepository;)V", "log", "Lco/touchlab/kermit/Logger;", "pendingLoginCredentials", "Lkotlin/Pair;", "", "deviceJson", "Lkotlinx/serialization/json/Json;", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/darkdeveloper/kawaiianimes/ui/auth/AuthUiState;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "savedAccounts", "", "Lcom/darkdeveloper/kawaiianimes/data/session/SavedAccount;", "getSavedAccounts", "onCleared", "", "login", "email", "password", "performLogin", "replaceDevices", "fromConflict", "", "toggleLoginDevice", "deviceId", "cancelDeviceReplacement", "confirmDeviceReplacement", "finishLogin", "checkPremiumAfterLogin", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "continueWithoutPremiumTransfer", "retryPremiumLoginCheck", "transferPremiumAfterLogin", "quickLogin", "removeSavedAccount", "register", "name", "requestPasswordCode", "restorePassword", "code", "newPassword", "clearError", "consumeNavigation", "resetRecovery", "Companion", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nAuthViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AuthViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/auth/AuthViewModel\n+ 2 Logger.kt\nco/touchlab/kermit/Logger\n+ 3 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n+ 4 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,363:1\n102#2,2:364\n104#2:375\n102#2,2:376\n104#2:387\n31#3,9:366\n31#3,9:378\n230#4,5:388\n230#4,5:393\n230#4,5:401\n230#4,5:406\n230#4,5:411\n230#4,5:416\n230#4,5:421\n230#4,5:426\n230#4,5:431\n230#4,5:436\n230#4,5:441\n230#4,5:446\n230#4,5:451\n230#4,5:456\n230#4,5:461\n230#4,5:466\n230#4,5:471\n3076#5,3:398\n*S KotlinDebug\n*F\n+ 1 AuthViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/auth/AuthViewModel\n*L\n81#1:364,2\n81#1:375\n93#1:376,2\n93#1:387\n81#1:366,9\n93#1:378,9\n105#1:388,5\n109#1:393,5\n159#1:401,5\n166#1:406,5\n177#1:411,5\n183#1:416,5\n190#1:421,5\n197#1:426,5\n251#1:431,5\n255#1:436,5\n259#1:441,5\n286#1:446,5\n307#1:451,5\n311#1:456,5\n333#1:461,5\n340#1:466,5\n344#1:471,5\n158#1:398,3\n*E\n"})
public final class AuthViewModel extends ViewModel {
    private static Companion Companion;
    private final LoginUseCase loginUseCase;
    private final RegisterUseCase registerUseCase;
    private final RequestPasswordCodeUseCase requestPasswordCodeUseCase;
    private final RestorePasswordUseCase restorePasswordUseCase;
    private final SessionManager sessionManager;
    private final SavedAccountsManager savedAccountsManager;
    private final AuthRepository authRepository;
    private final Logger log;
    private Pair<String, String> pendingLoginCredentials;
    private final Json deviceJson;
    private final MutableStateFlow<AuthUiState> _uiState;
    private final StateFlow<AuthUiState> uiState;
    private final StateFlow<List<SavedAccount>> savedAccounts;

    @JvmField
    public static final int $stable;

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.auth.AuthViewModel$checkPremiumAfterLogin$1, reason: invalid class name */
    /* JADX INFO: compiled from: AuthViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/auth/AuthViewModel$checkPremiumAfterLogin$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "AuthViewModel.kt", l = {182, 186}, nl = {183, 187}, i = {1}, s = {"L$1"}, n = {"status"}, m = "checkPremiumAfterLogin", c = "com.darkdeveloper.kawaiianimes.ui.auth.AuthViewModel", v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        /* synthetic */ Object result;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return AuthViewModel.this.checkPremiumAfterLogin((Continuation) this);
        }
    }

    static {
        new Companion((byte) 0);
        $stable = 8;
    }

    public AuthViewModel(LoginUseCase loginUseCase, RegisterUseCase registerUseCase, RequestPasswordCodeUseCase requestPasswordCodeUseCase, RestorePasswordUseCase restorePasswordUseCase, SessionManager sessionManager, SavedAccountsManager savedAccountsManager, AuthRepository authRepository) {
        Intrinsics.checkNotNullParameter(loginUseCase, "loginUseCase");
        Intrinsics.checkNotNullParameter(registerUseCase, "registerUseCase");
        Intrinsics.checkNotNullParameter(requestPasswordCodeUseCase, "requestPasswordCodeUseCase");
        Intrinsics.checkNotNullParameter(restorePasswordUseCase, "restorePasswordUseCase");
        Intrinsics.checkNotNullParameter(sessionManager, "sessionManager");
        Intrinsics.checkNotNullParameter(savedAccountsManager, "savedAccountsManager");
        Intrinsics.checkNotNullParameter(authRepository, "authRepository");
        this.loginUseCase = loginUseCase;
        this.registerUseCase = registerUseCase;
        this.requestPasswordCodeUseCase = requestPasswordCodeUseCase;
        this.restorePasswordUseCase = restorePasswordUseCase;
        this.sessionManager = sessionManager;
        this.savedAccountsManager = savedAccountsManager;
        this.authRepository = authRepository;
        this.log = Logger.Companion.withTag("AuthVM");
        this.deviceJson = JsonKt.Json$default((Json) null, AuthViewModel::deviceJson$lambda$0, 1, (Object) null);
        this._uiState = StateFlowKt.MutableStateFlow(new AuthUiState(false, null, null, null, false, null, null, null, null, 0, false, 2047));
        this.uiState = FlowKt.asStateFlow(this._uiState);
        this.savedAccounts = FlowKt.stateIn(this.savedAccountsManager.observeSavedAccounts(), ViewModelKt.getViewModelScope(this), SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 5000L, 0L, 2, (Object) null), CollectionsKt.emptyList());
        BaseLogger baseLogger = this.log;
        baseLogger.getTag();
        BaseLogger this_$iv$iv = baseLogger;
        this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Info);
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass2(null), 3, (Object) null);
    }

    private static final Unit deviceJson$lambda$0(JsonBuilder $this$Json) {
        Intrinsics.checkNotNullParameter($this$Json, "$this$Json");
        $this$Json.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }

    public final StateFlow<AuthUiState> getUiState() {
        return this.uiState;
    }

    public final StateFlow<List<SavedAccount>> getSavedAccounts() {
        return this.savedAccounts;
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.auth.AuthViewModel$2, reason: invalid class name */
    /* JADX INFO: compiled from: AuthViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/auth/AuthViewModel$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "AuthViewModel.kt", l = {84}, nl = {-1}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.auth.AuthViewModel$2", v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return AuthViewModel.this.new AnonymousClass2(continuation);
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
                    StateFlow<List<SavedAccount>> savedAccounts = AuthViewModel.this.getSavedAccounts();
                    final AuthViewModel authViewModel = AuthViewModel.this;
                    this.label = 1;
                    if (savedAccounts.collect(new FlowCollector() { // from class: com.darkdeveloper.kawaiianimes.ui.auth.AuthViewModel.2.1
                        private Object emit$b54a7a$2bfa0c9(List<SavedAccount> list) {
                            BaseLogger baseLogger = authViewModel.log;
                            baseLogger.getTag();
                            BaseLogger this_$iv$iv = baseLogger;
                            if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Debug) <= 0) {
                                int size = list.size();
                                List<SavedAccount> $this$map$iv = list;
                                Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                                for (Object item$iv$iv : $this$map$iv) {
                                    SavedAccount it = (SavedAccount) item$iv$iv;
                                    destination$iv$iv.add(it.getEmail());
                                }
                                String str = "QuickLogin: savedAccounts count = " + size + ", emails = " + ((List) destination$iv$iv);
                            }
                            return Unit.INSTANCE;
                        }

                        public final /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                            List list = (List) obj;
                            BaseLogger baseLogger = authViewModel.log;
                            baseLogger.getTag();
                            BaseLogger baseLogger2 = baseLogger;
                            if (baseLogger2.getConfig().getMinSeverity().compareTo(Severity.Debug) <= 0) {
                                int size = list.size();
                                List list2 = list;
                                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                                Iterator<T> it = list2.iterator();
                                while (it.hasNext()) {
                                    arrayList.add(((SavedAccount) it.next()).getEmail());
                                }
                                String str = "QuickLogin: savedAccounts count = " + size + ", emails = " + arrayList;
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

    protected final void onCleared() {
        this.pendingLoginCredentials = null;
        super.onCleared();
        BaseLogger baseLogger = this.log;
        baseLogger.getTag();
        BaseLogger this_$iv$iv = baseLogger;
        this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Info);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void performLogin(String email, String password, List<String> replaceDevices, boolean fromConflict) {
        Object prevValue$iv;
        Object nextValue$iv;
        Object prevValue$iv2;
        Object nextValue$iv2;
        if (((AuthUiState) this._uiState.getValue()).isLoading() || ((AuthUiState) this._uiState.getValue()).getPremiumLoginPrompt()) {
            return;
        }
        if (!(!((AuthUiState) this._uiState.getValue()).getLoginDevices().isEmpty()) || fromConflict) {
            if (StringsKt.isBlank(email) || StringsKt.isBlank(password)) {
                MutableStateFlow<AuthUiState> mutableStateFlow = this._uiState;
                do {
                    prevValue$iv = mutableStateFlow.getValue();
                    nextValue$iv = AuthUiState.copy$default$165b62d1((AuthUiState) prevValue$iv, false, "Completa todos los campos", null, null, false, null, null, null, null, 0, false, 2045);
                } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
                return;
            }
            AuthFormValidation authFormValidation = AuthFormValidation.INSTANCE;
            if (!AuthFormValidation.isValidEmail(email)) {
                MutableStateFlow<AuthUiState> mutableStateFlow2 = this._uiState;
                do {
                    prevValue$iv2 = mutableStateFlow2.getValue();
                    nextValue$iv2 = AuthUiState.copy$default$165b62d1((AuthUiState) prevValue$iv2, false, "Ingresa un correo válido", null, null, false, null, null, null, null, 0, false, 2045);
                } while (!mutableStateFlow2.compareAndSet(prevValue$iv2, nextValue$iv2));
                return;
            }
            BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass3(fromConflict, email, password, replaceDevices, null), 3, (Object) null);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.auth.AuthViewModel$performLogin$3, reason: invalid class name */
    /* JADX INFO: compiled from: AuthViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/auth/AuthViewModel$performLogin$3.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "AuthViewModel.kt", l = {115, 116, 124, 130, 132}, nl = {116, 115, 125, 131, 133}, i = {0, 1, 2, 2, 2, 3, 3, 3, 3, 4, 4, 4, 4}, s = {"L$0", "L$0", "L$0", "L$1", "L$6", "L$0", "L$1", "L$4", "L$5", "L$0", "L$1", "L$3", "L$4"}, n = {"$this$launch", "$this$launch", "$this$launch", "result", "user", "$this$launch", "result", "user", "token", "$this$launch", "result", "user", "token"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.auth.AuthViewModel$performLogin$3", v = 2)
    @SourceDebugExtension({"SMAP\nAuthViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AuthViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/auth/AuthViewModel$performLogin$3\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n+ 3 Logger.kt\nco/touchlab/kermit/Logger\n+ 4 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n+ 5 Json.kt\nkotlinx/serialization/json/JsonKt\n*L\n1#1,363:1\n230#2,5:364\n230#2,5:369\n230#2,5:399\n230#2,5:404\n230#2,5:409\n230#2,5:414\n71#3,2:374\n73#3:385\n102#3,2:386\n104#3:397\n31#4,9:376\n31#4,9:388\n335#5:398\n*S KotlinDebug\n*F\n+ 1 AuthViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/auth/AuthViewModel$performLogin$3\n*L\n114#1:364,5\n119#1:369,5\n144#1:399,5\n149#1:404,5\n151#1:409,5\n153#1:414,5\n129#1:374,2\n129#1:385\n131#1:386,2\n131#1:397\n129#1:376,9\n131#1:388,9\n139#1:398\n*E\n"})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private Object L$1;
        private Object L$2;
        private Object L$3;
        private Object L$4;
        private Object L$5;
        private User L$6$5f790d9c;
        private int label;
        private /* synthetic */ Object L$0;
        private /* synthetic */ boolean $fromConflict;
        private /* synthetic */ String $email;
        private /* synthetic */ String $password;
        private /* synthetic */ List<String> $replaceDevices;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(boolean $fromConflict, String $email, String $password, List<String> list, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$fromConflict = $fromConflict;
            this.$email = $email;
            this.$password = $password;
            this.$replaceDevices = list;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            Continuation<Unit> anonymousClass3 = AuthViewModel.this.new AnonymousClass3(this.$fromConflict, this.$email, this.$password, this.$replaceDevices, continuation);
            anonymousClass3.L$0 = value;
            return anonymousClass3;
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:102:0x052d  */
        /* JADX WARN: Code duplicated, block: B:114:0x03ae A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:22:0x011b  */
        /* JADX WARN: Code duplicated, block: B:27:0x01ae  */
        /* JADX WARN: Code duplicated, block: B:32:0x01ee  */
        /* JADX WARN: Code duplicated, block: B:35:0x0227  */
        /* JADX WARN: Code duplicated, block: B:38:0x028d  */
        /* JADX WARN: Code duplicated, block: B:43:0x02ed  */
        /* JADX WARN: Code duplicated, block: B:45:0x0327  */
        /* JADX WARN: Code duplicated, block: B:49:0x034c  */
        /* JADX WARN: Code duplicated, block: B:52:0x036c  */
        /* JADX WARN: Code duplicated, block: B:54:0x0377  */
        /* JADX WARN: Code duplicated, block: B:55:0x037e  */
        /* JADX WARN: Code duplicated, block: B:58:0x03a0  */
        /* JADX WARN: Code duplicated, block: B:59:0x03a6  */
        /* JADX WARN: Code duplicated, block: B:67:0x0419  */
        /* JADX WARN: Code duplicated, block: B:68:0x041e  */
        /* JADX WARN: Code duplicated, block: B:70:0x0426  */
        /* JADX WARN: Code duplicated, block: B:73:0x0436  */
        /* JADX WARN: Code duplicated, block: B:74:0x043a  */
        /* JADX WARN: Code duplicated, block: B:76:0x043e  */
        /* JADX WARN: Code duplicated, block: B:79:0x0472  */
        /* JADX WARN: Code duplicated, block: B:81:0x0479  */
        /* JADX WARN: Code duplicated, block: B:83:0x0485  */
        /* JADX WARN: Code duplicated, block: B:85:0x048c  */
        /* JADX WARN: Code duplicated, block: B:87:0x0493  */
        /* JADX WARN: Code duplicated, block: B:88:0x0499  */
        /* JADX WARN: Code duplicated, block: B:92:0x04cc  */
        /* JADX WARN: Code duplicated, block: B:94:0x04d2  */
        /* JADX WARN: Code duplicated, block: B:95:0x04d8  */
        /* JADX WARN: Code duplicated, block: B:98:0x04e2  */
        public final Object invokeSuspend(Object $result) {
            Object obj;
            String token;
            User user;
            AuthViewModel authViewModel;
            Object result;
            String str;
            String str2;
            Object token$72b156b5;
            Object objMo232replacePremiumDevicesBWLJW6A;
            AuthViewModel authViewModel2;
            String str3;
            String str4;
            Throwable e;
            MutableStateFlow $this$update$iv;
            Object prevValue$iv;
            Object nextValue$iv;
            ApiException apiException;
            ApiException conflict;
            Set of;
            String problemCode;
            Object obj2;
            Object obj3;
            List listEmptyList;
            Object obj4;
            List listEmptyList2;
            List devices;
            boolean z;
            String problemCode2;
            MutableStateFlow $this$update$iv2;
            Object prevValue$iv2;
            Object nextValue$iv2;
            MutableStateFlow $this$update$iv3;
            Object prevValue$iv3;
            Object nextValue$iv3;
            MutableStateFlow $this$update$iv4;
            Object prevValue$iv4;
            int iCoerceAtLeast;
            Object nextValue$iv4;
            JsonObject meta;
            JsonElement jsonElement;
            JsonPrimitive jsonPrimitive;
            Integer intOrNull;
            String str5;
            BaseLogger this_$iv$iv;
            MutableStateFlow $this$update$iv5;
            Object prevValue$iv5;
            Object nextValue$iv5;
            Object prevValue$iv6;
            Object nextValue$iv6;
            CoroutineScope $this$launch = (CoroutineScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    MutableStateFlow $this$update$iv6 = AuthViewModel.this._uiState;
                    do {
                        prevValue$iv6 = $this$update$iv6.getValue();
                        nextValue$iv6 = AuthUiState.copy$default$165b62d1((AuthUiState) prevValue$iv6, true, null, null, null, false, null, null, null, null, 0, false, 2044);
                    } while (!$this$update$iv6.compareAndSet(prevValue$iv6, nextValue$iv6));
                    if (this.$fromConflict) {
                        this.L$0 = $this$launch;
                        this.label = 2;
                        objMo232replacePremiumDevicesBWLJW6A = AuthViewModel.this.authRepository.mo232replacePremiumDevicesBWLJW6A(StringsKt.trim(this.$email).toString(), this.$password, this.$replaceDevices, (Continuation) this);
                        if (objMo232replacePremiumDevicesBWLJW6A == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        this.L$0 = $this$launch;
                        this.label = 1;
                        objMo232replacePremiumDevicesBWLJW6A = AuthViewModel.this.loginUseCase.m649invoke0E7RQCE(StringsKt.trim(this.$email).toString(), this.$password, (Continuation) this);
                        if (objMo232replacePremiumDevicesBWLJW6A == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    result = objMo232replacePremiumDevicesBWLJW6A;
                    obj = objMo232replacePremiumDevicesBWLJW6A;
                    authViewModel = AuthViewModel.this;
                    str2 = this.$email;
                    str = this.$password;
                    if (Result.isSuccess-impl(obj)) {
                        user = (User) obj;
                        authViewModel.pendingLoginCredentials = null;
                        $this$update$iv5 = authViewModel._uiState;
                        do {
                            prevValue$iv5 = $this$update$iv5.getValue();
                            nextValue$iv5 = AuthUiState.copy$default$165b62d1((AuthUiState) prevValue$iv5, false, null, null, null, false, null, null, CollectionsKt.emptyList(), SetsKt.emptySet(), 0, authViewModel.authRepository.consumeNetworkLoginNotice(), 639);
                        } while (!$this$update$iv5.compareAndSet(prevValue$iv5, nextValue$iv5));
                        AuthRepository authRepository = authViewModel.authRepository;
                        this.L$0 = $this$launch;
                        this.L$1 = SpillingKt.nullOutSpilledVariable(result);
                        this.L$2 = obj;
                        this.L$3 = authViewModel;
                        this.L$4 = str2;
                        this.L$5 = str;
                        this.L$6$5f790d9c = user;
                        this.label = 3;
                        token$72b156b5 = authRepository.getToken$72b156b5(this);
                        if (token$72b156b5 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        str5 = (String) token$72b156b5;
                        token = str5;
                        if (str5 != null) {
                            authViewModel.sessionManager.onLoginSuccess(user, token);
                        }
                        BaseLogger baseLogger = authViewModel.log;
                        baseLogger.getTag();
                        this_$iv$iv = baseLogger;
                        if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Debug) <= 0) {
                            String str6 = "QuickLogin: saving account " + StringsKt.substringBefore$default(StringsKt.trim(str2).toString(), "@", (String) null, 2, (Object) null) + "***";
                        }
                        this.L$0 = $this$launch;
                        this.L$1 = SpillingKt.nullOutSpilledVariable(result);
                        this.L$2 = obj;
                        this.L$3 = authViewModel;
                        this.L$4 = user;
                        this.L$5 = SpillingKt.nullOutSpilledVariable(token);
                        this.L$6$5f790d9c = null;
                        this.label = 4;
                        if (authViewModel.savedAccountsManager.saveAccount(StringsKt.trim(str2).toString(), str, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        BaseLogger baseLogger2 = authViewModel.log;
                        baseLogger2.getTag();
                        BaseLogger this_$iv$iv2 = baseLogger2;
                        this_$iv$iv2.getConfig().getMinSeverity().compareTo(Severity.Info);
                        if (user.isPremium() > 0) {
                            this.L$0 = $this$launch;
                            this.L$1 = SpillingKt.nullOutSpilledVariable(result);
                            this.L$2 = obj;
                            this.L$3 = SpillingKt.nullOutSpilledVariable(user);
                            this.L$4 = SpillingKt.nullOutSpilledVariable(token);
                            this.L$5 = null;
                            this.label = 5;
                            if (authViewModel.checkPremiumAfterLogin(this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            authViewModel.finishLogin();
                        }
                    }
                    authViewModel2 = AuthViewModel.this;
                    str3 = this.$email;
                    str4 = this.$password;
                    e = Result.exceptionOrNull-impl(obj);
                    if (e != null) {
                        if (e instanceof ApiException) {
                            apiException = (ApiException) e;
                        } else {
                            apiException = null;
                        }
                        conflict = apiException;
                        of = SetsKt.setOf(new String[]{"PREMIUM_DEVICE_LIMIT", "SESSION_SELECTION_CHANGED"});
                        if (conflict != null) {
                            problemCode = conflict.getProblemCode();
                        } else {
                            problemCode = null;
                        }
                        if (CollectionsKt.contains(of, problemCode)) {
                            try {
                                Result.Companion companion = Result.Companion;
                                Json $this$decodeFromJsonElement$iv = authViewModel2.deviceJson;
                                Intrinsics.checkNotNull(conflict);
                                Map meta2 = conflict.getMeta();
                                Intrinsics.checkNotNull(meta2);
                                JsonElement json$iv = (JsonElement) MapsKt.getValue(meta2, "devices");
                                $this$decodeFromJsonElement$iv.getSerializersModule();
                                obj2 = Result.constructor-impl((List) $this$decodeFromJsonElement$iv.decodeFromJsonElement(new ArrayListSerializer(PremiumDevice.INSTANCE.serializer()), json$iv));
                            } catch (Throwable th) {
                                Result.Companion companion2 = Result.Companion;
                                obj2 = Result.constructor-impl(ResultKt.createFailure(th));
                            }
                            obj3 = obj2;
                            listEmptyList = CollectionsKt.emptyList();
                            if (Result.isFailure-impl(obj3)) {
                                obj4 = listEmptyList;
                            } else {
                                obj4 = obj3;
                            }
                            listEmptyList2 = (List) obj4;
                        } else {
                            listEmptyList2 = CollectionsKt.emptyList();
                        }
                        devices = listEmptyList2;
                        if (listEmptyList2.isEmpty()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        if (z) {
                            authViewModel2.pendingLoginCredentials = TuplesKt.to(StringsKt.trim(str3).toString(), str4);
                            $this$update$iv4 = authViewModel2._uiState;
                            do {
                                prevValue$iv4 = $this$update$iv4.getValue();
                                AuthUiState it = (AuthUiState) prevValue$iv4;
                                Set setEmptySet = SetsKt.emptySet();
                                if (conflict != null) {
                                    meta = conflict.getMeta();
                                    if (meta != null) {
                                        jsonElement = (JsonElement) meta.get("required_replacements");
                                        if (jsonElement != null) {
                                            jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement);
                                            if (jsonPrimitive != null) {
                                                intOrNull = JsonElementKt.getIntOrNull(jsonPrimitive);
                                                if (intOrNull != null) {
                                                    iCoerceAtLeast = intOrNull.intValue();
                                                } else {
                                                    iCoerceAtLeast = RangesKt.coerceAtLeast(devices.size() - 1, 1);
                                                }
                                            } else {
                                                iCoerceAtLeast = RangesKt.coerceAtLeast(devices.size() - 1, 1);
                                            }
                                        } else {
                                            iCoerceAtLeast = RangesKt.coerceAtLeast(devices.size() - 1, 1);
                                        }
                                    } else {
                                        iCoerceAtLeast = RangesKt.coerceAtLeast(devices.size() - 1, 1);
                                    }
                                } else {
                                    iCoerceAtLeast = RangesKt.coerceAtLeast(devices.size() - 1, 1);
                                }
                                nextValue$iv4 = AuthUiState.copy$default$165b62d1(it, false, null, null, null, false, null, null, devices, setEmptySet, iCoerceAtLeast, false, 1149);
                            } while (!$this$update$iv4.compareAndSet(prevValue$iv4, nextValue$iv4));
                        } else {
                            if (conflict != null) {
                                problemCode2 = conflict.getProblemCode();
                            } else {
                                problemCode2 = null;
                            }
                            if (Intrinsics.areEqual(problemCode2, "SESSION_SELECTION_CHANGED")) {
                                authViewModel2.pendingLoginCredentials = null;
                                $this$update$iv3 = authViewModel2._uiState;
                                do {
                                    prevValue$iv3 = $this$update$iv3.getValue();
                                    AuthUiState it2 = (AuthUiState) prevValue$iv3;
                                    nextValue$iv3 = AuthUiState.copy$default$165b62d1(it2, false, "La lista de dispositivos cambió. Vuelve a iniciar sesión.", null, null, false, null, null, CollectionsKt.emptyList(), SetsKt.emptySet(), 0, false, 1661);
                                } while (!$this$update$iv3.compareAndSet(prevValue$iv3, nextValue$iv3));
                            } else {
                                $this$update$iv2 = authViewModel2._uiState;
                                do {
                                    prevValue$iv2 = $this$update$iv2.getValue();
                                    nextValue$iv2 = AuthUiState.copy$default$165b62d1((AuthUiState) prevValue$iv2, false, ApiErrorPolicyKt.toLoginUserFacingMessage(e), null, null, false, null, null, null, null, 0, false, 2045);
                                } while (!$this$update$iv2.compareAndSet(prevValue$iv2, nextValue$iv2));
                            }
                        }
                        break;
                    }
                    $this$update$iv = AuthViewModel.this._uiState;
                    do {
                        prevValue$iv = $this$update$iv.getValue();
                        nextValue$iv = AuthUiState.copy$default$165b62d1((AuthUiState) prevValue$iv, false, null, null, null, false, null, null, null, null, 0, false, 2046);
                    } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
                    return Unit.INSTANCE;
                case 1:
                    ResultKt.throwOnFailure($result);
                    objMo232replacePremiumDevicesBWLJW6A = ((Result) $result).unbox-impl();
                    result = objMo232replacePremiumDevicesBWLJW6A;
                    obj = objMo232replacePremiumDevicesBWLJW6A;
                    authViewModel = AuthViewModel.this;
                    str2 = this.$email;
                    str = this.$password;
                    if (Result.isSuccess-impl(obj)) {
                        user = (User) obj;
                        authViewModel.pendingLoginCredentials = null;
                        $this$update$iv5 = authViewModel._uiState;
                        do {
                            prevValue$iv5 = $this$update$iv5.getValue();
                            nextValue$iv5 = AuthUiState.copy$default$165b62d1((AuthUiState) prevValue$iv5, false, null, null, null, false, null, null, CollectionsKt.emptyList(), SetsKt.emptySet(), 0, authViewModel.authRepository.consumeNetworkLoginNotice(), 639);
                        } while (!$this$update$iv5.compareAndSet(prevValue$iv5, nextValue$iv5));
                        AuthRepository authRepository2 = authViewModel.authRepository;
                        this.L$0 = $this$launch;
                        this.L$1 = SpillingKt.nullOutSpilledVariable(result);
                        this.L$2 = obj;
                        this.L$3 = authViewModel;
                        this.L$4 = str2;
                        this.L$5 = str;
                        this.L$6$5f790d9c = user;
                        this.label = 3;
                        token$72b156b5 = authRepository2.getToken$72b156b5(this);
                        if (token$72b156b5 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        str5 = (String) token$72b156b5;
                        token = str5;
                        if (str5 != null) {
                            authViewModel.sessionManager.onLoginSuccess(user, token);
                        }
                        BaseLogger baseLogger3 = authViewModel.log;
                        baseLogger3.getTag();
                        this_$iv$iv = baseLogger3;
                        if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Debug) <= 0) {
                            String str7 = "QuickLogin: saving account " + StringsKt.substringBefore$default(StringsKt.trim(str2).toString(), "@", (String) null, 2, (Object) null) + "***";
                        }
                        this.L$0 = $this$launch;
                        this.L$1 = SpillingKt.nullOutSpilledVariable(result);
                        this.L$2 = obj;
                        this.L$3 = authViewModel;
                        this.L$4 = user;
                        this.L$5 = SpillingKt.nullOutSpilledVariable(token);
                        this.L$6$5f790d9c = null;
                        this.label = 4;
                        if (authViewModel.savedAccountsManager.saveAccount(StringsKt.trim(str2).toString(), str, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        BaseLogger baseLogger4 = authViewModel.log;
                        baseLogger4.getTag();
                        BaseLogger this_$iv$iv3 = baseLogger4;
                        this_$iv$iv3.getConfig().getMinSeverity().compareTo(Severity.Info);
                        if (user.isPremium() > 0) {
                            this.L$0 = $this$launch;
                            this.L$1 = SpillingKt.nullOutSpilledVariable(result);
                            this.L$2 = obj;
                            this.L$3 = SpillingKt.nullOutSpilledVariable(user);
                            this.L$4 = SpillingKt.nullOutSpilledVariable(token);
                            this.L$5 = null;
                            this.label = 5;
                            if (authViewModel.checkPremiumAfterLogin(this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            authViewModel.finishLogin();
                        }
                    }
                    authViewModel2 = AuthViewModel.this;
                    str3 = this.$email;
                    str4 = this.$password;
                    e = Result.exceptionOrNull-impl(obj);
                    if (e != null) {
                        if (e instanceof ApiException) {
                            apiException = (ApiException) e;
                        } else {
                            apiException = null;
                        }
                        conflict = apiException;
                        of = SetsKt.setOf(new String[]{"PREMIUM_DEVICE_LIMIT", "SESSION_SELECTION_CHANGED"});
                        if (conflict != null) {
                            problemCode = conflict.getProblemCode();
                        } else {
                            problemCode = null;
                        }
                        if (CollectionsKt.contains(of, problemCode)) {
                            Result.Companion companion3 = Result.Companion;
                            Json $this$decodeFromJsonElement$iv2 = authViewModel2.deviceJson;
                            Intrinsics.checkNotNull(conflict);
                            Map meta3 = conflict.getMeta();
                            Intrinsics.checkNotNull(meta3);
                            JsonElement json$iv2 = (JsonElement) MapsKt.getValue(meta3, "devices");
                            $this$decodeFromJsonElement$iv2.getSerializersModule();
                            obj2 = Result.constructor-impl((List) $this$decodeFromJsonElement$iv2.decodeFromJsonElement(new ArrayListSerializer(PremiumDevice.INSTANCE.serializer()), json$iv2));
                            obj3 = obj2;
                            listEmptyList = CollectionsKt.emptyList();
                            if (Result.isFailure-impl(obj3)) {
                                obj4 = listEmptyList;
                            } else {
                                obj4 = obj3;
                            }
                            listEmptyList2 = (List) obj4;
                        } else {
                            listEmptyList2 = CollectionsKt.emptyList();
                        }
                        devices = listEmptyList2;
                        if (listEmptyList2.isEmpty()) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            authViewModel2.pendingLoginCredentials = TuplesKt.to(StringsKt.trim(str3).toString(), str4);
                            $this$update$iv4 = authViewModel2._uiState;
                            do {
                                prevValue$iv4 = $this$update$iv4.getValue();
                                AuthUiState it3 = (AuthUiState) prevValue$iv4;
                                Set setEmptySet2 = SetsKt.emptySet();
                                if (conflict != null) {
                                    meta = conflict.getMeta();
                                    if (meta != null) {
                                        jsonElement = (JsonElement) meta.get("required_replacements");
                                        if (jsonElement != null) {
                                            jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement);
                                            if (jsonPrimitive != null) {
                                                intOrNull = JsonElementKt.getIntOrNull(jsonPrimitive);
                                                if (intOrNull != null) {
                                                    iCoerceAtLeast = intOrNull.intValue();
                                                } else {
                                                    iCoerceAtLeast = RangesKt.coerceAtLeast(devices.size() - 1, 1);
                                                }
                                            } else {
                                                iCoerceAtLeast = RangesKt.coerceAtLeast(devices.size() - 1, 1);
                                            }
                                        } else {
                                            iCoerceAtLeast = RangesKt.coerceAtLeast(devices.size() - 1, 1);
                                        }
                                    } else {
                                        iCoerceAtLeast = RangesKt.coerceAtLeast(devices.size() - 1, 1);
                                    }
                                } else {
                                    iCoerceAtLeast = RangesKt.coerceAtLeast(devices.size() - 1, 1);
                                }
                                nextValue$iv4 = AuthUiState.copy$default$165b62d1(it3, false, null, null, null, false, null, null, devices, setEmptySet2, iCoerceAtLeast, false, 1149);
                            } while (!$this$update$iv4.compareAndSet(prevValue$iv4, nextValue$iv4));
                        } else {
                            if (conflict != null) {
                                problemCode2 = conflict.getProblemCode();
                            } else {
                                problemCode2 = null;
                            }
                            if (Intrinsics.areEqual(problemCode2, "SESSION_SELECTION_CHANGED")) {
                                authViewModel2.pendingLoginCredentials = null;
                                $this$update$iv3 = authViewModel2._uiState;
                                do {
                                    prevValue$iv3 = $this$update$iv3.getValue();
                                    AuthUiState it4 = (AuthUiState) prevValue$iv3;
                                    nextValue$iv3 = AuthUiState.copy$default$165b62d1(it4, false, "La lista de dispositivos cambió. Vuelve a iniciar sesión.", null, null, false, null, null, CollectionsKt.emptyList(), SetsKt.emptySet(), 0, false, 1661);
                                } while (!$this$update$iv3.compareAndSet(prevValue$iv3, nextValue$iv3));
                            } else {
                                $this$update$iv2 = authViewModel2._uiState;
                                do {
                                    prevValue$iv2 = $this$update$iv2.getValue();
                                    nextValue$iv2 = AuthUiState.copy$default$165b62d1((AuthUiState) prevValue$iv2, false, ApiErrorPolicyKt.toLoginUserFacingMessage(e), null, null, false, null, null, null, null, 0, false, 2045);
                                } while (!$this$update$iv2.compareAndSet(prevValue$iv2, nextValue$iv2));
                            }
                        }
                    }
                    $this$update$iv = AuthViewModel.this._uiState;
                    do {
                        prevValue$iv = $this$update$iv.getValue();
                        nextValue$iv = AuthUiState.copy$default$165b62d1((AuthUiState) prevValue$iv, false, null, null, null, false, null, null, null, null, 0, false, 2046);
                    } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
                    return Unit.INSTANCE;
                case 2:
                    ResultKt.throwOnFailure($result);
                    objMo232replacePremiumDevicesBWLJW6A = ((Result) $result).unbox-impl();
                    result = objMo232replacePremiumDevicesBWLJW6A;
                    obj = objMo232replacePremiumDevicesBWLJW6A;
                    authViewModel = AuthViewModel.this;
                    str2 = this.$email;
                    str = this.$password;
                    if (Result.isSuccess-impl(obj)) {
                        user = (User) obj;
                        authViewModel.pendingLoginCredentials = null;
                        $this$update$iv5 = authViewModel._uiState;
                        do {
                            prevValue$iv5 = $this$update$iv5.getValue();
                            nextValue$iv5 = AuthUiState.copy$default$165b62d1((AuthUiState) prevValue$iv5, false, null, null, null, false, null, null, CollectionsKt.emptyList(), SetsKt.emptySet(), 0, authViewModel.authRepository.consumeNetworkLoginNotice(), 639);
                        } while (!$this$update$iv5.compareAndSet(prevValue$iv5, nextValue$iv5));
                        AuthRepository authRepository3 = authViewModel.authRepository;
                        this.L$0 = $this$launch;
                        this.L$1 = SpillingKt.nullOutSpilledVariable(result);
                        this.L$2 = obj;
                        this.L$3 = authViewModel;
                        this.L$4 = str2;
                        this.L$5 = str;
                        this.L$6$5f790d9c = user;
                        this.label = 3;
                        token$72b156b5 = authRepository3.getToken$72b156b5(this);
                        if (token$72b156b5 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        str5 = (String) token$72b156b5;
                        token = str5;
                        if (str5 != null) {
                            authViewModel.sessionManager.onLoginSuccess(user, token);
                        }
                        BaseLogger baseLogger5 = authViewModel.log;
                        baseLogger5.getTag();
                        this_$iv$iv = baseLogger5;
                        if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Debug) <= 0) {
                            String str8 = "QuickLogin: saving account " + StringsKt.substringBefore$default(StringsKt.trim(str2).toString(), "@", (String) null, 2, (Object) null) + "***";
                        }
                        this.L$0 = $this$launch;
                        this.L$1 = SpillingKt.nullOutSpilledVariable(result);
                        this.L$2 = obj;
                        this.L$3 = authViewModel;
                        this.L$4 = user;
                        this.L$5 = SpillingKt.nullOutSpilledVariable(token);
                        this.L$6$5f790d9c = null;
                        this.label = 4;
                        if (authViewModel.savedAccountsManager.saveAccount(StringsKt.trim(str2).toString(), str, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        BaseLogger baseLogger6 = authViewModel.log;
                        baseLogger6.getTag();
                        BaseLogger this_$iv$iv4 = baseLogger6;
                        this_$iv$iv4.getConfig().getMinSeverity().compareTo(Severity.Info);
                        if (user.isPremium() > 0) {
                            this.L$0 = $this$launch;
                            this.L$1 = SpillingKt.nullOutSpilledVariable(result);
                            this.L$2 = obj;
                            this.L$3 = SpillingKt.nullOutSpilledVariable(user);
                            this.L$4 = SpillingKt.nullOutSpilledVariable(token);
                            this.L$5 = null;
                            this.label = 5;
                            if (authViewModel.checkPremiumAfterLogin(this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            authViewModel.finishLogin();
                        }
                    }
                    authViewModel2 = AuthViewModel.this;
                    str3 = this.$email;
                    str4 = this.$password;
                    e = Result.exceptionOrNull-impl(obj);
                    if (e != null) {
                        if (e instanceof ApiException) {
                            apiException = (ApiException) e;
                        } else {
                            apiException = null;
                        }
                        conflict = apiException;
                        of = SetsKt.setOf(new String[]{"PREMIUM_DEVICE_LIMIT", "SESSION_SELECTION_CHANGED"});
                        if (conflict != null) {
                            problemCode = conflict.getProblemCode();
                        } else {
                            problemCode = null;
                        }
                        if (CollectionsKt.contains(of, problemCode)) {
                            Result.Companion companion4 = Result.Companion;
                            Json $this$decodeFromJsonElement$iv3 = authViewModel2.deviceJson;
                            Intrinsics.checkNotNull(conflict);
                            Map meta4 = conflict.getMeta();
                            Intrinsics.checkNotNull(meta4);
                            JsonElement json$iv3 = (JsonElement) MapsKt.getValue(meta4, "devices");
                            $this$decodeFromJsonElement$iv3.getSerializersModule();
                            obj2 = Result.constructor-impl((List) $this$decodeFromJsonElement$iv3.decodeFromJsonElement(new ArrayListSerializer(PremiumDevice.INSTANCE.serializer()), json$iv3));
                            obj3 = obj2;
                            listEmptyList = CollectionsKt.emptyList();
                            if (Result.isFailure-impl(obj3)) {
                                obj4 = listEmptyList;
                            } else {
                                obj4 = obj3;
                            }
                            listEmptyList2 = (List) obj4;
                        } else {
                            listEmptyList2 = CollectionsKt.emptyList();
                        }
                        devices = listEmptyList2;
                        if (listEmptyList2.isEmpty()) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            authViewModel2.pendingLoginCredentials = TuplesKt.to(StringsKt.trim(str3).toString(), str4);
                            $this$update$iv4 = authViewModel2._uiState;
                            do {
                                prevValue$iv4 = $this$update$iv4.getValue();
                                AuthUiState it5 = (AuthUiState) prevValue$iv4;
                                Set setEmptySet3 = SetsKt.emptySet();
                                if (conflict != null) {
                                    meta = conflict.getMeta();
                                    if (meta != null) {
                                        jsonElement = (JsonElement) meta.get("required_replacements");
                                        if (jsonElement != null) {
                                            jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement);
                                            if (jsonPrimitive != null) {
                                                intOrNull = JsonElementKt.getIntOrNull(jsonPrimitive);
                                                if (intOrNull != null) {
                                                    iCoerceAtLeast = intOrNull.intValue();
                                                } else {
                                                    iCoerceAtLeast = RangesKt.coerceAtLeast(devices.size() - 1, 1);
                                                }
                                            } else {
                                                iCoerceAtLeast = RangesKt.coerceAtLeast(devices.size() - 1, 1);
                                            }
                                        } else {
                                            iCoerceAtLeast = RangesKt.coerceAtLeast(devices.size() - 1, 1);
                                        }
                                    } else {
                                        iCoerceAtLeast = RangesKt.coerceAtLeast(devices.size() - 1, 1);
                                    }
                                } else {
                                    iCoerceAtLeast = RangesKt.coerceAtLeast(devices.size() - 1, 1);
                                }
                                nextValue$iv4 = AuthUiState.copy$default$165b62d1(it5, false, null, null, null, false, null, null, devices, setEmptySet3, iCoerceAtLeast, false, 1149);
                            } while (!$this$update$iv4.compareAndSet(prevValue$iv4, nextValue$iv4));
                        } else {
                            if (conflict != null) {
                                problemCode2 = conflict.getProblemCode();
                            } else {
                                problemCode2 = null;
                            }
                            if (Intrinsics.areEqual(problemCode2, "SESSION_SELECTION_CHANGED")) {
                                authViewModel2.pendingLoginCredentials = null;
                                $this$update$iv3 = authViewModel2._uiState;
                                do {
                                    prevValue$iv3 = $this$update$iv3.getValue();
                                    AuthUiState it6 = (AuthUiState) prevValue$iv3;
                                    nextValue$iv3 = AuthUiState.copy$default$165b62d1(it6, false, "La lista de dispositivos cambió. Vuelve a iniciar sesión.", null, null, false, null, null, CollectionsKt.emptyList(), SetsKt.emptySet(), 0, false, 1661);
                                } while (!$this$update$iv3.compareAndSet(prevValue$iv3, nextValue$iv3));
                            } else {
                                $this$update$iv2 = authViewModel2._uiState;
                                do {
                                    prevValue$iv2 = $this$update$iv2.getValue();
                                    nextValue$iv2 = AuthUiState.copy$default$165b62d1((AuthUiState) prevValue$iv2, false, ApiErrorPolicyKt.toLoginUserFacingMessage(e), null, null, false, null, null, null, null, 0, false, 2045);
                                } while (!$this$update$iv2.compareAndSet(prevValue$iv2, nextValue$iv2));
                            }
                        }
                    }
                    $this$update$iv = AuthViewModel.this._uiState;
                    do {
                        prevValue$iv = $this$update$iv.getValue();
                        nextValue$iv = AuthUiState.copy$default$165b62d1((AuthUiState) prevValue$iv, false, null, null, null, false, null, null, null, null, 0, false, 2046);
                    } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
                    return Unit.INSTANCE;
                case 3:
                    user = this.L$6$5f790d9c;
                    str = (String) this.L$5;
                    str2 = (String) this.L$4;
                    authViewModel = (AuthViewModel) this.L$3;
                    obj = this.L$2;
                    result = this.L$1;
                    ResultKt.throwOnFailure($result);
                    token$72b156b5 = $result;
                    str5 = (String) token$72b156b5;
                    token = str5;
                    if (str5 != null) {
                        authViewModel.sessionManager.onLoginSuccess(user, token);
                    }
                    BaseLogger baseLogger7 = authViewModel.log;
                    baseLogger7.getTag();
                    this_$iv$iv = baseLogger7;
                    if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Debug) <= 0) {
                        String str9 = "QuickLogin: saving account " + StringsKt.substringBefore$default(StringsKt.trim(str2).toString(), "@", (String) null, 2, (Object) null) + "***";
                    }
                    this.L$0 = $this$launch;
                    this.L$1 = SpillingKt.nullOutSpilledVariable(result);
                    this.L$2 = obj;
                    this.L$3 = authViewModel;
                    this.L$4 = user;
                    this.L$5 = SpillingKt.nullOutSpilledVariable(token);
                    this.L$6$5f790d9c = null;
                    this.label = 4;
                    if (authViewModel.savedAccountsManager.saveAccount(StringsKt.trim(str2).toString(), str, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    BaseLogger baseLogger8 = authViewModel.log;
                    baseLogger8.getTag();
                    BaseLogger this_$iv$iv5 = baseLogger8;
                    this_$iv$iv5.getConfig().getMinSeverity().compareTo(Severity.Info);
                    if (user.isPremium() > 0) {
                        this.L$0 = $this$launch;
                        this.L$1 = SpillingKt.nullOutSpilledVariable(result);
                        this.L$2 = obj;
                        this.L$3 = SpillingKt.nullOutSpilledVariable(user);
                        this.L$4 = SpillingKt.nullOutSpilledVariable(token);
                        this.L$5 = null;
                        this.label = 5;
                        if (authViewModel.checkPremiumAfterLogin(this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        authViewModel.finishLogin();
                    }
                    authViewModel2 = AuthViewModel.this;
                    str3 = this.$email;
                    str4 = this.$password;
                    e = Result.exceptionOrNull-impl(obj);
                    if (e != null) {
                        if (e instanceof ApiException) {
                            apiException = (ApiException) e;
                        } else {
                            apiException = null;
                        }
                        conflict = apiException;
                        of = SetsKt.setOf(new String[]{"PREMIUM_DEVICE_LIMIT", "SESSION_SELECTION_CHANGED"});
                        if (conflict != null) {
                            problemCode = conflict.getProblemCode();
                        } else {
                            problemCode = null;
                        }
                        if (CollectionsKt.contains(of, problemCode)) {
                            Result.Companion companion5 = Result.Companion;
                            Json $this$decodeFromJsonElement$iv4 = authViewModel2.deviceJson;
                            Intrinsics.checkNotNull(conflict);
                            Map meta5 = conflict.getMeta();
                            Intrinsics.checkNotNull(meta5);
                            JsonElement json$iv4 = (JsonElement) MapsKt.getValue(meta5, "devices");
                            $this$decodeFromJsonElement$iv4.getSerializersModule();
                            obj2 = Result.constructor-impl((List) $this$decodeFromJsonElement$iv4.decodeFromJsonElement(new ArrayListSerializer(PremiumDevice.INSTANCE.serializer()), json$iv4));
                            obj3 = obj2;
                            listEmptyList = CollectionsKt.emptyList();
                            if (Result.isFailure-impl(obj3)) {
                                obj4 = listEmptyList;
                            } else {
                                obj4 = obj3;
                            }
                            listEmptyList2 = (List) obj4;
                        } else {
                            listEmptyList2 = CollectionsKt.emptyList();
                        }
                        devices = listEmptyList2;
                        if (listEmptyList2.isEmpty()) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            authViewModel2.pendingLoginCredentials = TuplesKt.to(StringsKt.trim(str3).toString(), str4);
                            $this$update$iv4 = authViewModel2._uiState;
                            do {
                                prevValue$iv4 = $this$update$iv4.getValue();
                                AuthUiState it7 = (AuthUiState) prevValue$iv4;
                                Set setEmptySet4 = SetsKt.emptySet();
                                if (conflict != null) {
                                    meta = conflict.getMeta();
                                    if (meta != null) {
                                        jsonElement = (JsonElement) meta.get("required_replacements");
                                        if (jsonElement != null) {
                                            jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement);
                                            if (jsonPrimitive != null) {
                                                intOrNull = JsonElementKt.getIntOrNull(jsonPrimitive);
                                                if (intOrNull != null) {
                                                    iCoerceAtLeast = intOrNull.intValue();
                                                } else {
                                                    iCoerceAtLeast = RangesKt.coerceAtLeast(devices.size() - 1, 1);
                                                }
                                            } else {
                                                iCoerceAtLeast = RangesKt.coerceAtLeast(devices.size() - 1, 1);
                                            }
                                        } else {
                                            iCoerceAtLeast = RangesKt.coerceAtLeast(devices.size() - 1, 1);
                                        }
                                    } else {
                                        iCoerceAtLeast = RangesKt.coerceAtLeast(devices.size() - 1, 1);
                                    }
                                } else {
                                    iCoerceAtLeast = RangesKt.coerceAtLeast(devices.size() - 1, 1);
                                }
                                nextValue$iv4 = AuthUiState.copy$default$165b62d1(it7, false, null, null, null, false, null, null, devices, setEmptySet4, iCoerceAtLeast, false, 1149);
                            } while (!$this$update$iv4.compareAndSet(prevValue$iv4, nextValue$iv4));
                        } else {
                            if (conflict != null) {
                                problemCode2 = conflict.getProblemCode();
                            } else {
                                problemCode2 = null;
                            }
                            if (Intrinsics.areEqual(problemCode2, "SESSION_SELECTION_CHANGED")) {
                                authViewModel2.pendingLoginCredentials = null;
                                $this$update$iv3 = authViewModel2._uiState;
                                do {
                                    prevValue$iv3 = $this$update$iv3.getValue();
                                    AuthUiState it8 = (AuthUiState) prevValue$iv3;
                                    nextValue$iv3 = AuthUiState.copy$default$165b62d1(it8, false, "La lista de dispositivos cambió. Vuelve a iniciar sesión.", null, null, false, null, null, CollectionsKt.emptyList(), SetsKt.emptySet(), 0, false, 1661);
                                } while (!$this$update$iv3.compareAndSet(prevValue$iv3, nextValue$iv3));
                            } else {
                                $this$update$iv2 = authViewModel2._uiState;
                                do {
                                    prevValue$iv2 = $this$update$iv2.getValue();
                                    nextValue$iv2 = AuthUiState.copy$default$165b62d1((AuthUiState) prevValue$iv2, false, ApiErrorPolicyKt.toLoginUserFacingMessage(e), null, null, false, null, null, null, null, 0, false, 2045);
                                } while (!$this$update$iv2.compareAndSet(prevValue$iv2, nextValue$iv2));
                            }
                        }
                    }
                    $this$update$iv = AuthViewModel.this._uiState;
                    do {
                        prevValue$iv = $this$update$iv.getValue();
                        nextValue$iv = AuthUiState.copy$default$165b62d1((AuthUiState) prevValue$iv, false, null, null, null, false, null, null, null, null, 0, false, 2046);
                    } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
                    return Unit.INSTANCE;
                case 4:
                    token = (String) this.L$5;
                    user = (User) this.L$4;
                    authViewModel = (AuthViewModel) this.L$3;
                    obj = this.L$2;
                    result = this.L$1;
                    ResultKt.throwOnFailure($result);
                    BaseLogger baseLogger9 = authViewModel.log;
                    baseLogger9.getTag();
                    BaseLogger this_$iv$iv6 = baseLogger9;
                    this_$iv$iv6.getConfig().getMinSeverity().compareTo(Severity.Info);
                    if (user.isPremium() > 0) {
                        this.L$0 = $this$launch;
                        this.L$1 = SpillingKt.nullOutSpilledVariable(result);
                        this.L$2 = obj;
                        this.L$3 = SpillingKt.nullOutSpilledVariable(user);
                        this.L$4 = SpillingKt.nullOutSpilledVariable(token);
                        this.L$5 = null;
                        this.label = 5;
                        if (authViewModel.checkPremiumAfterLogin(this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        authViewModel.finishLogin();
                    }
                    authViewModel2 = AuthViewModel.this;
                    str3 = this.$email;
                    str4 = this.$password;
                    e = Result.exceptionOrNull-impl(obj);
                    if (e != null) {
                        if (e instanceof ApiException) {
                            apiException = (ApiException) e;
                        } else {
                            apiException = null;
                        }
                        conflict = apiException;
                        of = SetsKt.setOf(new String[]{"PREMIUM_DEVICE_LIMIT", "SESSION_SELECTION_CHANGED"});
                        if (conflict != null) {
                            problemCode = conflict.getProblemCode();
                        } else {
                            problemCode = null;
                        }
                        if (CollectionsKt.contains(of, problemCode)) {
                            Result.Companion companion6 = Result.Companion;
                            Json $this$decodeFromJsonElement$iv5 = authViewModel2.deviceJson;
                            Intrinsics.checkNotNull(conflict);
                            Map meta6 = conflict.getMeta();
                            Intrinsics.checkNotNull(meta6);
                            JsonElement json$iv5 = (JsonElement) MapsKt.getValue(meta6, "devices");
                            $this$decodeFromJsonElement$iv5.getSerializersModule();
                            obj2 = Result.constructor-impl((List) $this$decodeFromJsonElement$iv5.decodeFromJsonElement(new ArrayListSerializer(PremiumDevice.INSTANCE.serializer()), json$iv5));
                            obj3 = obj2;
                            listEmptyList = CollectionsKt.emptyList();
                            if (Result.isFailure-impl(obj3)) {
                                obj4 = listEmptyList;
                            } else {
                                obj4 = obj3;
                            }
                            listEmptyList2 = (List) obj4;
                        } else {
                            listEmptyList2 = CollectionsKt.emptyList();
                        }
                        devices = listEmptyList2;
                        if (listEmptyList2.isEmpty()) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            authViewModel2.pendingLoginCredentials = TuplesKt.to(StringsKt.trim(str3).toString(), str4);
                            $this$update$iv4 = authViewModel2._uiState;
                            do {
                                prevValue$iv4 = $this$update$iv4.getValue();
                                AuthUiState it9 = (AuthUiState) prevValue$iv4;
                                Set setEmptySet5 = SetsKt.emptySet();
                                if (conflict != null) {
                                    meta = conflict.getMeta();
                                    if (meta != null) {
                                        jsonElement = (JsonElement) meta.get("required_replacements");
                                        if (jsonElement != null) {
                                            jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement);
                                            if (jsonPrimitive != null) {
                                                intOrNull = JsonElementKt.getIntOrNull(jsonPrimitive);
                                                if (intOrNull != null) {
                                                    iCoerceAtLeast = intOrNull.intValue();
                                                } else {
                                                    iCoerceAtLeast = RangesKt.coerceAtLeast(devices.size() - 1, 1);
                                                }
                                            } else {
                                                iCoerceAtLeast = RangesKt.coerceAtLeast(devices.size() - 1, 1);
                                            }
                                        } else {
                                            iCoerceAtLeast = RangesKt.coerceAtLeast(devices.size() - 1, 1);
                                        }
                                    } else {
                                        iCoerceAtLeast = RangesKt.coerceAtLeast(devices.size() - 1, 1);
                                    }
                                } else {
                                    iCoerceAtLeast = RangesKt.coerceAtLeast(devices.size() - 1, 1);
                                }
                                nextValue$iv4 = AuthUiState.copy$default$165b62d1(it9, false, null, null, null, false, null, null, devices, setEmptySet5, iCoerceAtLeast, false, 1149);
                            } while (!$this$update$iv4.compareAndSet(prevValue$iv4, nextValue$iv4));
                        } else {
                            if (conflict != null) {
                                problemCode2 = conflict.getProblemCode();
                            } else {
                                problemCode2 = null;
                            }
                            if (Intrinsics.areEqual(problemCode2, "SESSION_SELECTION_CHANGED")) {
                                authViewModel2.pendingLoginCredentials = null;
                                $this$update$iv3 = authViewModel2._uiState;
                                do {
                                    prevValue$iv3 = $this$update$iv3.getValue();
                                    AuthUiState it10 = (AuthUiState) prevValue$iv3;
                                    nextValue$iv3 = AuthUiState.copy$default$165b62d1(it10, false, "La lista de dispositivos cambió. Vuelve a iniciar sesión.", null, null, false, null, null, CollectionsKt.emptyList(), SetsKt.emptySet(), 0, false, 1661);
                                } while (!$this$update$iv3.compareAndSet(prevValue$iv3, nextValue$iv3));
                            } else {
                                $this$update$iv2 = authViewModel2._uiState;
                                do {
                                    prevValue$iv2 = $this$update$iv2.getValue();
                                    nextValue$iv2 = AuthUiState.copy$default$165b62d1((AuthUiState) prevValue$iv2, false, ApiErrorPolicyKt.toLoginUserFacingMessage(e), null, null, false, null, null, null, null, 0, false, 2045);
                                } while (!$this$update$iv2.compareAndSet(prevValue$iv2, nextValue$iv2));
                            }
                        }
                    }
                    $this$update$iv = AuthViewModel.this._uiState;
                    do {
                        prevValue$iv = $this$update$iv.getValue();
                        nextValue$iv = AuthUiState.copy$default$165b62d1((AuthUiState) prevValue$iv, false, null, null, null, false, null, null, null, null, 0, false, 2046);
                    } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
                    return Unit.INSTANCE;
                case 5:
                    obj = this.L$2;
                    Object obj5 = this.L$1;
                    ResultKt.throwOnFailure($result);
                    authViewModel2 = AuthViewModel.this;
                    str3 = this.$email;
                    str4 = this.$password;
                    e = Result.exceptionOrNull-impl(obj);
                    if (e != null) {
                        if (e instanceof ApiException) {
                            apiException = (ApiException) e;
                        } else {
                            apiException = null;
                        }
                        conflict = apiException;
                        of = SetsKt.setOf(new String[]{"PREMIUM_DEVICE_LIMIT", "SESSION_SELECTION_CHANGED"});
                        if (conflict != null) {
                            problemCode = conflict.getProblemCode();
                        } else {
                            problemCode = null;
                        }
                        if (CollectionsKt.contains(of, problemCode)) {
                            Result.Companion companion7 = Result.Companion;
                            Json $this$decodeFromJsonElement$iv6 = authViewModel2.deviceJson;
                            Intrinsics.checkNotNull(conflict);
                            Map meta7 = conflict.getMeta();
                            Intrinsics.checkNotNull(meta7);
                            JsonElement json$iv6 = (JsonElement) MapsKt.getValue(meta7, "devices");
                            $this$decodeFromJsonElement$iv6.getSerializersModule();
                            obj2 = Result.constructor-impl((List) $this$decodeFromJsonElement$iv6.decodeFromJsonElement(new ArrayListSerializer(PremiumDevice.INSTANCE.serializer()), json$iv6));
                            obj3 = obj2;
                            listEmptyList = CollectionsKt.emptyList();
                            if (Result.isFailure-impl(obj3)) {
                                obj4 = listEmptyList;
                            } else {
                                obj4 = obj3;
                            }
                            listEmptyList2 = (List) obj4;
                        } else {
                            listEmptyList2 = CollectionsKt.emptyList();
                        }
                        devices = listEmptyList2;
                        if (listEmptyList2.isEmpty()) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            authViewModel2.pendingLoginCredentials = TuplesKt.to(StringsKt.trim(str3).toString(), str4);
                            $this$update$iv4 = authViewModel2._uiState;
                            do {
                                prevValue$iv4 = $this$update$iv4.getValue();
                                AuthUiState it11 = (AuthUiState) prevValue$iv4;
                                Set setEmptySet6 = SetsKt.emptySet();
                                if (conflict != null) {
                                    meta = conflict.getMeta();
                                    if (meta != null) {
                                        jsonElement = (JsonElement) meta.get("required_replacements");
                                        if (jsonElement != null) {
                                            jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement);
                                            if (jsonPrimitive != null) {
                                                intOrNull = JsonElementKt.getIntOrNull(jsonPrimitive);
                                                if (intOrNull != null) {
                                                    iCoerceAtLeast = intOrNull.intValue();
                                                } else {
                                                    iCoerceAtLeast = RangesKt.coerceAtLeast(devices.size() - 1, 1);
                                                }
                                            } else {
                                                iCoerceAtLeast = RangesKt.coerceAtLeast(devices.size() - 1, 1);
                                            }
                                        } else {
                                            iCoerceAtLeast = RangesKt.coerceAtLeast(devices.size() - 1, 1);
                                        }
                                    } else {
                                        iCoerceAtLeast = RangesKt.coerceAtLeast(devices.size() - 1, 1);
                                    }
                                } else {
                                    iCoerceAtLeast = RangesKt.coerceAtLeast(devices.size() - 1, 1);
                                }
                                nextValue$iv4 = AuthUiState.copy$default$165b62d1(it11, false, null, null, null, false, null, null, devices, setEmptySet6, iCoerceAtLeast, false, 1149);
                            } while (!$this$update$iv4.compareAndSet(prevValue$iv4, nextValue$iv4));
                        } else {
                            if (conflict != null) {
                                problemCode2 = conflict.getProblemCode();
                            } else {
                                problemCode2 = null;
                            }
                            if (Intrinsics.areEqual(problemCode2, "SESSION_SELECTION_CHANGED")) {
                                authViewModel2.pendingLoginCredentials = null;
                                $this$update$iv3 = authViewModel2._uiState;
                                do {
                                    prevValue$iv3 = $this$update$iv3.getValue();
                                    AuthUiState it12 = (AuthUiState) prevValue$iv3;
                                    nextValue$iv3 = AuthUiState.copy$default$165b62d1(it12, false, "La lista de dispositivos cambió. Vuelve a iniciar sesión.", null, null, false, null, null, CollectionsKt.emptyList(), SetsKt.emptySet(), 0, false, 1661);
                                } while (!$this$update$iv3.compareAndSet(prevValue$iv3, nextValue$iv3));
                            } else {
                                $this$update$iv2 = authViewModel2._uiState;
                                do {
                                    prevValue$iv2 = $this$update$iv2.getValue();
                                    nextValue$iv2 = AuthUiState.copy$default$165b62d1((AuthUiState) prevValue$iv2, false, ApiErrorPolicyKt.toLoginUserFacingMessage(e), null, null, false, null, null, null, null, 0, false, 2045);
                                } while (!$this$update$iv2.compareAndSet(prevValue$iv2, nextValue$iv2));
                            }
                        }
                    }
                    $this$update$iv = AuthViewModel.this._uiState;
                    do {
                        prevValue$iv = $this$update$iv.getValue();
                        nextValue$iv = AuthUiState.copy$default$165b62d1((AuthUiState) prevValue$iv, false, null, null, null, false, null, null, null, null, 0, false, 2046);
                    } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final void toggleLoginDevice(String deviceId) {
        boolean z;
        Object prevValue$iv;
        Set setPlus;
        Object nextValue$iv;
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        if (((AuthUiState) this._uiState.getValue()).isLoading()) {
            return;
        }
        Iterable $this$none$iv = ((AuthUiState) this._uiState.getValue()).getLoginDevices();
        if (!($this$none$iv instanceof Collection) || !((Collection) $this$none$iv).isEmpty()) {
            Iterator it = $this$none$iv.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (Intrinsics.areEqual(((PremiumDevice) it.next()).getDeviceId(), deviceId)) {
                        z = false;
                        break;
                    }
                } else {
                    z = true;
                    break;
                }
            }
        } else {
            z = true;
            break;
        }
        if (z) {
            return;
        }
        MutableStateFlow<AuthUiState> mutableStateFlow = this._uiState;
        do {
            prevValue$iv = mutableStateFlow.getValue();
            AuthUiState it2 = (AuthUiState) prevValue$iv;
            if (!it2.getSelectedLoginDevices().contains(deviceId)) {
                setPlus = SetsKt.plus(it2.getSelectedLoginDevices(), deviceId);
            } else {
                setPlus = SetsKt.minus(it2.getSelectedLoginDevices(), deviceId);
            }
            nextValue$iv = AuthUiState.copy$default$165b62d1(it2, false, null, null, null, false, null, null, null, setPlus, 0, false, 1791);
        } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
    }

    public final void cancelDeviceReplacement() {
        Object prevValue$iv;
        Object nextValue$iv;
        if (((AuthUiState) this._uiState.getValue()).isLoading()) {
            return;
        }
        this.pendingLoginCredentials = null;
        MutableStateFlow<AuthUiState> mutableStateFlow = this._uiState;
        do {
            prevValue$iv = mutableStateFlow.getValue();
            AuthUiState it = (AuthUiState) prevValue$iv;
            nextValue$iv = AuthUiState.copy$default$165b62d1(it, false, null, null, null, false, null, null, CollectionsKt.emptyList(), SetsKt.emptySet(), 0, false, 1661);
        } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
    }

    public final void confirmDeviceReplacement() {
        Pair<String, String> pair;
        AuthUiState state = (AuthUiState) this._uiState.getValue();
        if (state.isLoading() || state.getSelectedLoginDevices().size() != state.getRequiredReplacements() || (pair = this.pendingLoginCredentials) == null) {
            return;
        }
        performLogin((String) pair.getFirst(), (String) pair.getSecond(), CollectionsKt.toList(state.getSelectedLoginDevices()), true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void finishLogin() {
        Object prevValue$iv;
        Object nextValue$iv;
        MutableStateFlow<AuthUiState> mutableStateFlow = this._uiState;
        do {
            prevValue$iv = mutableStateFlow.getValue();
            AuthUiState it = (AuthUiState) prevValue$iv;
            nextValue$iv = AuthUiState.copy$default$165b62d1(it, false, null, null, it.getLoginNetworkNotice() ? null : AuthNavEvent.LoginSuccess.INSTANCE, it.getLoginNetworkNotice(), null, null, null, null, 0, false, 1958);
        } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x0087  */
    /* JADX WARN: Code duplicated, block: B:27:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:29:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:35:0x0121  */
    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    public final Object checkPremiumAfterLogin(Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        Object obj;
        Object objMo250getPremiumSessionIoAF18A;
        Throwable error;
        MutableStateFlow<AuthUiState> mutableStateFlow;
        Object prevValue$iv;
        Object nextValue$iv;
        PremiumSessionStatus status;
        AuthRepository authRepository;
        AnonymousClass1 anonymousClass2;
        Object prevValue$iv2;
        Object nextValue$iv2;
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
        switch (anonymousClass1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                AuthRepository authRepository2 = this.authRepository;
                AnonymousClass1 anonymousClass4 = anonymousClass1;
                anonymousClass4.label = 1;
                objMo250getPremiumSessionIoAF18A = authRepository2.mo250getPremiumSessionIoAF18A(anonymousClass4);
                if (objMo250getPremiumSessionIoAF18A == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objMo250getPremiumSessionIoAF18A;
                if (Result.isSuccess-impl(objMo250getPremiumSessionIoAF18A)) {
                    status = (PremiumSessionStatus) obj;
                    if (status.getActiveElsewhere() || status.getActiveHere()) {
                        if (status.getActiveHere()) {
                            authRepository = this.authRepository;
                            anonymousClass2 = anonymousClass1;
                            anonymousClass2.L$0 = obj;
                            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(status);
                            anonymousClass1.label = 2;
                            if (authRepository.mo245renewPremiumEntitlementIoAF18A(anonymousClass2) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        finishLogin();
                    } else {
                        MutableStateFlow<AuthUiState> mutableStateFlow2 = this._uiState;
                        do {
                            prevValue$iv2 = mutableStateFlow2.getValue();
                            nextValue$iv2 = AuthUiState.copy$default$165b62d1((AuthUiState) prevValue$iv2, false, null, null, null, true, status, null, null, null, 0, false, 1935);
                        } while (!mutableStateFlow2.compareAndSet(prevValue$iv2, nextValue$iv2));
                    }
                }
                error = Result.exceptionOrNull-impl(obj);
                if (error != null) {
                    mutableStateFlow = this._uiState;
                    do {
                        prevValue$iv = mutableStateFlow.getValue();
                        nextValue$iv = AuthUiState.copy$default$165b62d1((AuthUiState) prevValue$iv, false, null, null, null, true, null, ApiErrorPolicyKt.toUserFacingMessage(error, "No se pudo consultar el otro dispositivo"), null, null, 0, false, 1935);
                    } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
                }
                return Unit.INSTANCE;
            case 1:
                ResultKt.throwOnFailure($result);
                objMo250getPremiumSessionIoAF18A = ((Result) $result).unbox-impl();
                obj = objMo250getPremiumSessionIoAF18A;
                if (Result.isSuccess-impl(objMo250getPremiumSessionIoAF18A)) {
                    status = (PremiumSessionStatus) obj;
                    if (status.getActiveElsewhere()) {
                    }
                    if (status.getActiveHere()) {
                        authRepository = this.authRepository;
                        anonymousClass2 = anonymousClass1;
                        anonymousClass2.L$0 = obj;
                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(status);
                        anonymousClass1.label = 2;
                        if (authRepository.mo245renewPremiumEntitlementIoAF18A(anonymousClass2) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    finishLogin();
                    break;
                }
                error = Result.exceptionOrNull-impl(obj);
                if (error != null) {
                    mutableStateFlow = this._uiState;
                    do {
                        prevValue$iv = mutableStateFlow.getValue();
                        nextValue$iv = AuthUiState.copy$default$165b62d1((AuthUiState) prevValue$iv, false, null, null, null, true, null, ApiErrorPolicyKt.toUserFacingMessage(error, "No se pudo consultar el otro dispositivo"), null, null, 0, false, 1935);
                    } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
                }
                return Unit.INSTANCE;
            case 2:
                obj = anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                ((Result) $result).unbox-impl();
                finishLogin();
                error = Result.exceptionOrNull-impl(obj);
                if (error != null) {
                    mutableStateFlow = this._uiState;
                    do {
                        prevValue$iv = mutableStateFlow.getValue();
                        nextValue$iv = AuthUiState.copy$default$165b62d1((AuthUiState) prevValue$iv, false, null, null, null, true, null, ApiErrorPolicyKt.toUserFacingMessage(error, "No se pudo consultar el otro dispositivo"), null, null, 0, false, 1935);
                    } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
                }
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final void continueWithoutPremiumTransfer() {
        Object prevValue$iv;
        Object nextValue$iv;
        if (((AuthUiState) this._uiState.getValue()).getPremiumLoginPrompt() && !((AuthUiState) this._uiState.getValue()).isLoading()) {
            MutableStateFlow<AuthUiState> mutableStateFlow = this._uiState;
            do {
                prevValue$iv = mutableStateFlow.getValue();
                nextValue$iv = AuthUiState.copy$default$165b62d1((AuthUiState) prevValue$iv, false, null, null, null, false, null, null, null, null, 0, false, 1023);
            } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
            finishLogin();
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.auth.AuthViewModel$retryPremiumLoginCheck$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AuthViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/auth/AuthViewModel$retryPremiumLoginCheck$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "AuthViewModel.kt", l = {206}, nl = {207}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.auth.AuthViewModel$retryPremiumLoginCheck$1", v = 2)
    @SourceDebugExtension({"SMAP\nAuthViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AuthViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/auth/AuthViewModel$retryPremiumLoginCheck$1\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,363:1\n230#2,5:364\n230#2,5:369\n*S KotlinDebug\n*F\n+ 1 AuthViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/auth/AuthViewModel$retryPremiumLoginCheck$1\n*L\n205#1:364,5\n207#1:369,5\n*E\n"})
    static final class C03741 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;

        C03741(Continuation<? super C03741> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return AuthViewModel.this.new C03741(continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Object prevValue$iv;
            Object nextValue$iv;
            Object prevValue$iv2;
            Object nextValue$iv2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    MutableStateFlow $this$update$iv = AuthViewModel.this._uiState;
                    do {
                        prevValue$iv2 = $this$update$iv.getValue();
                        nextValue$iv2 = AuthUiState.copy$default$165b62d1((AuthUiState) prevValue$iv2, true, null, null, null, false, null, null, null, null, 0, false, 2046);
                    } while (!$this$update$iv.compareAndSet(prevValue$iv2, nextValue$iv2));
                    this.label = 1;
                    if (AuthViewModel.this.checkPremiumAfterLogin((Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            MutableStateFlow $this$update$iv2 = AuthViewModel.this._uiState;
            do {
                prevValue$iv = $this$update$iv2.getValue();
                nextValue$iv = AuthUiState.copy$default$165b62d1((AuthUiState) prevValue$iv, false, null, null, null, false, null, null, null, null, 0, false, 2046);
            } while (!$this$update$iv2.compareAndSet(prevValue$iv, nextValue$iv));
            return Unit.INSTANCE;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final void retryPremiumLoginCheck() {
        if (((AuthUiState) this._uiState.getValue()).isLoading() || !((AuthUiState) this._uiState.getValue()).getPremiumLoginPrompt()) {
            return;
        }
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new C03741(null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.auth.AuthViewModel$transferPremiumAfterLogin$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AuthViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/auth/AuthViewModel$transferPremiumAfterLogin$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "AuthViewModel.kt", l = {215}, nl = {369}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.auth.AuthViewModel$transferPremiumAfterLogin$1", v = 2)
    @SourceDebugExtension({"SMAP\nAuthViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AuthViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/auth/AuthViewModel$transferPremiumAfterLogin$1\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,363:1\n230#2,5:364\n230#2,5:370\n1#3:369\n*S KotlinDebug\n*F\n+ 1 AuthViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/auth/AuthViewModel$transferPremiumAfterLogin$1\n*L\n214#1:364,5\n216#1:370,5\n*E\n"})
    static final class C03751 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;

        C03751(Continuation<? super C03751> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return AuthViewModel.this.new C03751(continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Object objMo251activatePremiumSessionIoAF18A;
            Object prevValue$iv;
            Object nextValue$iv;
            Object prevValue$iv2;
            Object nextValue$iv2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    MutableStateFlow $this$update$iv = AuthViewModel.this._uiState;
                    do {
                        prevValue$iv2 = $this$update$iv.getValue();
                        nextValue$iv2 = AuthUiState.copy$default$165b62d1((AuthUiState) prevValue$iv2, true, null, null, null, false, null, null, null, null, 0, false, 1982);
                    } while (!$this$update$iv.compareAndSet(prevValue$iv2, nextValue$iv2));
                    this.label = 1;
                    objMo251activatePremiumSessionIoAF18A = AuthViewModel.this.authRepository.mo251activatePremiumSessionIoAF18A((Continuation) this);
                    if (objMo251activatePremiumSessionIoAF18A == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    objMo251activatePremiumSessionIoAF18A = ((Result) $result).unbox-impl();
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj = objMo251activatePremiumSessionIoAF18A;
            AuthViewModel authViewModel = AuthViewModel.this;
            if (Result.isSuccess-impl(obj)) {
                authViewModel.finishLogin();
            }
            AuthViewModel authViewModel2 = AuthViewModel.this;
            Throwable error = Result.exceptionOrNull-impl(obj);
            if (error != null) {
                MutableStateFlow $this$update$iv2 = authViewModel2._uiState;
                do {
                    prevValue$iv = $this$update$iv2.getValue();
                    nextValue$iv = AuthUiState.copy$default$165b62d1((AuthUiState) prevValue$iv, false, null, null, null, false, null, ApiErrorPolicyKt.toUserFacingMessage(error, "No se pudo trasladar Premium"), null, null, 0, false, 1982);
                } while (!$this$update$iv2.compareAndSet(prevValue$iv, nextValue$iv));
            }
            return Unit.INSTANCE;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final void transferPremiumAfterLogin() {
        if (((AuthUiState) this._uiState.getValue()).isLoading() || !((AuthUiState) this._uiState.getValue()).getPremiumLoginPrompt()) {
            return;
        }
        PremiumSessionStatus premiumLoginStatus = ((AuthUiState) this._uiState.getValue()).getPremiumLoginStatus();
        boolean z = premiumLoginStatus != null && premiumLoginStatus.getActiveElsewhere();
        if (z) {
            BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new C03751(null), 3, (Object) null);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.auth.AuthViewModel$quickLogin$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AuthViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/auth/AuthViewModel$quickLogin$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "AuthViewModel.kt", l = {228}, nl = {229}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.auth.AuthViewModel$quickLogin$1", v = 2)
    @SourceDebugExtension({"SMAP\nAuthViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AuthViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/auth/AuthViewModel$quickLogin$1\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,363:1\n230#2,5:364\n*S KotlinDebug\n*F\n+ 1 AuthViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/auth/AuthViewModel$quickLogin$1\n*L\n232#1:364,5\n*E\n"})
    static final class C03701 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ String $email;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03701(String $email, Continuation<? super C03701> continuation) {
            super(2, continuation);
            this.$email = $email;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return AuthViewModel.this.new C03701(this.$email, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Object credentials;
            Object prevValue$iv;
            Object nextValue$iv;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    credentials = AuthViewModel.this.savedAccountsManager.getCredentials(this.$email, (Continuation) this);
                    if (credentials == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    credentials = $result;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Pair credentials2 = (Pair) credentials;
            if (credentials2 == null) {
                MutableStateFlow $this$update$iv = AuthViewModel.this._uiState;
                do {
                    prevValue$iv = $this$update$iv.getValue();
                    nextValue$iv = AuthUiState.copy$default$165b62d1((AuthUiState) prevValue$iv, false, "Cuenta no encontrada", null, null, false, null, null, null, null, 0, false, 2045);
                } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
            } else {
                AuthViewModel.this.login((String) credentials2.getFirst(), (String) credentials2.getSecond());
            }
            return Unit.INSTANCE;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final void quickLogin(String email) {
        Intrinsics.checkNotNullParameter(email, "email");
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new C03701(email, null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.auth.AuthViewModel$removeSavedAccount$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AuthViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/auth/AuthViewModel$removeSavedAccount$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "AuthViewModel.kt", l = {242}, nl = {243}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.auth.AuthViewModel$removeSavedAccount$1", v = 2)
    static final class C03711 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ String $email;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03711(String $email, Continuation<? super C03711> continuation) {
            super(2, continuation);
            this.$email = $email;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return AuthViewModel.this.new C03711(this.$email, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (AuthViewModel.this.savedAccountsManager.removeAccount(this.$email, (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final void removeSavedAccount(String email) {
        Intrinsics.checkNotNullParameter(email, "email");
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new C03711(email, null), 3, (Object) null);
    }

    public final void register(String name, String email, String password) {
        Object prevValue$iv;
        Object nextValue$iv;
        Object prevValue$iv2;
        Object nextValue$iv2;
        Object prevValue$iv3;
        Object nextValue$iv3;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(password, "password");
        if (StringsKt.isBlank(name) || StringsKt.isBlank(email) || StringsKt.isBlank(password)) {
            MutableStateFlow<AuthUiState> mutableStateFlow = this._uiState;
            do {
                prevValue$iv = mutableStateFlow.getValue();
                nextValue$iv = AuthUiState.copy$default$165b62d1((AuthUiState) prevValue$iv, false, "Completa todos los campos", null, null, false, null, null, null, null, 0, false, 2045);
            } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
            return;
        }
        AuthFormValidation authFormValidation = AuthFormValidation.INSTANCE;
        if (!AuthFormValidation.isValidPassword(password)) {
            MutableStateFlow<AuthUiState> mutableStateFlow2 = this._uiState;
            do {
                prevValue$iv3 = mutableStateFlow2.getValue();
                nextValue$iv3 = AuthUiState.copy$default$165b62d1((AuthUiState) prevValue$iv3, false, "La contraseña debe tener al menos 7 caracteres", null, null, false, null, null, null, null, 0, false, 2045);
            } while (!mutableStateFlow2.compareAndSet(prevValue$iv3, nextValue$iv3));
            return;
        }
        AuthFormValidation authFormValidation2 = AuthFormValidation.INSTANCE;
        if (!AuthFormValidation.isValidEmail(email)) {
            MutableStateFlow<AuthUiState> mutableStateFlow3 = this._uiState;
            do {
                prevValue$iv2 = mutableStateFlow3.getValue();
                nextValue$iv2 = AuthUiState.copy$default$165b62d1((AuthUiState) prevValue$iv2, false, "Ingresa un correo válido", null, null, false, null, null, null, null, 0, false, 2045);
            } while (!mutableStateFlow3.compareAndSet(prevValue$iv2, nextValue$iv2));
            return;
        }
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass4(name, email, password, null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.auth.AuthViewModel$register$4, reason: invalid class name */
    /* JADX INFO: compiled from: AuthViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/auth/AuthViewModel$register$4.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "AuthViewModel.kt", l = {265, 267}, nl = {266, 268}, i = {1}, s = {"L$2"}, n = {"user"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.auth.AuthViewModel$register$4", v = 2)
    @SourceDebugExtension({"SMAP\nAuthViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AuthViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/auth/AuthViewModel$register$4\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,363:1\n230#2,5:364\n230#2,5:369\n230#2,5:374\n230#2,5:379\n*S KotlinDebug\n*F\n+ 1 AuthViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/auth/AuthViewModel$register$4\n*L\n264#1:364,5\n271#1:369,5\n274#1:374,5\n278#1:379,5\n*E\n"})
    static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private Object L$0;
        private AuthViewModel L$1$5f790d9c;
        private User L$2$5f790d9c;
        private int label;
        private /* synthetic */ String $name;
        private /* synthetic */ String $email;
        private /* synthetic */ String $password;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass4(String $name, String $email, String $password, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.$name = $name;
            this.$email = $email;
            this.$password = $password;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return AuthViewModel.this.new AnonymousClass4(this.$name, this.$email, this.$password, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x00ae  */
        /* JADX WARN: Code duplicated, block: B:16:0x00d9  */
        /* JADX WARN: Code duplicated, block: B:21:0x00ff  */
        /* JADX WARN: Code duplicated, block: B:27:0x014f  */
        public final Object invokeSuspend(Object $result) {
            User user;
            AuthViewModel authViewModel;
            Object obj;
            Object token$72b156b5;
            Object objM654invokeBWLJW6A;
            AuthViewModel authViewModel2;
            Throwable e;
            MutableStateFlow $this$update$iv;
            Object prevValue$iv;
            Object nextValue$iv;
            MutableStateFlow $this$update$iv2;
            Object prevValue$iv2;
            Object nextValue$iv2;
            String token;
            MutableStateFlow $this$update$iv3;
            Object prevValue$iv3;
            Object nextValue$iv3;
            Object prevValue$iv4;
            Object nextValue$iv4;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    MutableStateFlow $this$update$iv4 = AuthViewModel.this._uiState;
                    do {
                        prevValue$iv4 = $this$update$iv4.getValue();
                        nextValue$iv4 = AuthUiState.copy$default$165b62d1((AuthUiState) prevValue$iv4, true, null, null, null, false, null, null, null, null, 0, false, 2044);
                    } while (!$this$update$iv4.compareAndSet(prevValue$iv4, nextValue$iv4));
                    this.label = 1;
                    objM654invokeBWLJW6A = AuthViewModel.this.registerUseCase.m654invokeBWLJW6A(StringsKt.trim(this.$name).toString(), StringsKt.trim(this.$email).toString(), this.$password, (Continuation) this);
                    if (objM654invokeBWLJW6A == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj = objM654invokeBWLJW6A;
                    authViewModel = AuthViewModel.this;
                    if (Result.isSuccess-impl(obj)) {
                        user = (User) obj;
                        AuthRepository authRepository = authViewModel.authRepository;
                        this.L$0 = obj;
                        this.L$1$5f790d9c = authViewModel;
                        this.L$2$5f790d9c = user;
                        this.label = 2;
                        token$72b156b5 = authRepository.getToken$72b156b5(this);
                        if (token$72b156b5 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        token = (String) token$72b156b5;
                        if (token != null) {
                            authViewModel.sessionManager.onLoginSuccess(user, token);
                        }
                        $this$update$iv3 = authViewModel._uiState;
                        do {
                            prevValue$iv3 = $this$update$iv3.getValue();
                            nextValue$iv3 = AuthUiState.copy$default$165b62d1((AuthUiState) prevValue$iv3, false, null, null, AuthNavEvent.RegisterSuccess.INSTANCE, false, null, null, null, null, 0, false, 2039);
                        } while (!$this$update$iv3.compareAndSet(prevValue$iv3, nextValue$iv3));
                    }
                    authViewModel2 = AuthViewModel.this;
                    e = Result.exceptionOrNull-impl(obj);
                    if (e != null) {
                        $this$update$iv2 = authViewModel2._uiState;
                        do {
                            prevValue$iv2 = $this$update$iv2.getValue();
                            nextValue$iv2 = AuthUiState.copy$default$165b62d1((AuthUiState) prevValue$iv2, false, ApiErrorPolicyKt.toUserFacingMessage(e, "No se pudo crear la cuenta"), null, null, false, null, null, null, null, 0, false, 2045);
                        } while (!$this$update$iv2.compareAndSet(prevValue$iv2, nextValue$iv2));
                    }
                    $this$update$iv = AuthViewModel.this._uiState;
                    do {
                        prevValue$iv = $this$update$iv.getValue();
                        nextValue$iv = AuthUiState.copy$default$165b62d1((AuthUiState) prevValue$iv, false, null, null, null, false, null, null, null, null, 0, false, 2046);
                    } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
                    return Unit.INSTANCE;
                case 1:
                    ResultKt.throwOnFailure($result);
                    objM654invokeBWLJW6A = ((Result) $result).unbox-impl();
                    obj = objM654invokeBWLJW6A;
                    authViewModel = AuthViewModel.this;
                    if (Result.isSuccess-impl(obj)) {
                        user = (User) obj;
                        AuthRepository authRepository2 = authViewModel.authRepository;
                        this.L$0 = obj;
                        this.L$1$5f790d9c = authViewModel;
                        this.L$2$5f790d9c = user;
                        this.label = 2;
                        token$72b156b5 = authRepository2.getToken$72b156b5(this);
                        if (token$72b156b5 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        token = (String) token$72b156b5;
                        if (token != null) {
                            authViewModel.sessionManager.onLoginSuccess(user, token);
                        }
                        $this$update$iv3 = authViewModel._uiState;
                        do {
                            prevValue$iv3 = $this$update$iv3.getValue();
                            nextValue$iv3 = AuthUiState.copy$default$165b62d1((AuthUiState) prevValue$iv3, false, null, null, AuthNavEvent.RegisterSuccess.INSTANCE, false, null, null, null, null, 0, false, 2039);
                        } while (!$this$update$iv3.compareAndSet(prevValue$iv3, nextValue$iv3));
                    }
                    authViewModel2 = AuthViewModel.this;
                    e = Result.exceptionOrNull-impl(obj);
                    if (e != null) {
                        $this$update$iv2 = authViewModel2._uiState;
                        do {
                            prevValue$iv2 = $this$update$iv2.getValue();
                            nextValue$iv2 = AuthUiState.copy$default$165b62d1((AuthUiState) prevValue$iv2, false, ApiErrorPolicyKt.toUserFacingMessage(e, "No se pudo crear la cuenta"), null, null, false, null, null, null, null, 0, false, 2045);
                        } while (!$this$update$iv2.compareAndSet(prevValue$iv2, nextValue$iv2));
                    }
                    $this$update$iv = AuthViewModel.this._uiState;
                    do {
                        prevValue$iv = $this$update$iv.getValue();
                        nextValue$iv = AuthUiState.copy$default$165b62d1((AuthUiState) prevValue$iv, false, null, null, null, false, null, null, null, null, 0, false, 2046);
                    } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
                    return Unit.INSTANCE;
                case 2:
                    user = this.L$2$5f790d9c;
                    authViewModel = this.L$1$5f790d9c;
                    obj = this.L$0;
                    ResultKt.throwOnFailure($result);
                    token$72b156b5 = $result;
                    token = (String) token$72b156b5;
                    if (token != null) {
                        authViewModel.sessionManager.onLoginSuccess(user, token);
                    }
                    $this$update$iv3 = authViewModel._uiState;
                    do {
                        prevValue$iv3 = $this$update$iv3.getValue();
                        nextValue$iv3 = AuthUiState.copy$default$165b62d1((AuthUiState) prevValue$iv3, false, null, null, AuthNavEvent.RegisterSuccess.INSTANCE, false, null, null, null, null, 0, false, 2039);
                    } while (!$this$update$iv3.compareAndSet(prevValue$iv3, nextValue$iv3));
                    authViewModel2 = AuthViewModel.this;
                    e = Result.exceptionOrNull-impl(obj);
                    if (e != null) {
                        $this$update$iv2 = authViewModel2._uiState;
                        do {
                            prevValue$iv2 = $this$update$iv2.getValue();
                            nextValue$iv2 = AuthUiState.copy$default$165b62d1((AuthUiState) prevValue$iv2, false, ApiErrorPolicyKt.toUserFacingMessage(e, "No se pudo crear la cuenta"), null, null, false, null, null, null, null, 0, false, 2045);
                        } while (!$this$update$iv2.compareAndSet(prevValue$iv2, nextValue$iv2));
                    }
                    $this$update$iv = AuthViewModel.this._uiState;
                    do {
                        prevValue$iv = $this$update$iv.getValue();
                        nextValue$iv = AuthUiState.copy$default$165b62d1((AuthUiState) prevValue$iv, false, null, null, null, false, null, null, null, null, 0, false, 2046);
                    } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final void requestPasswordCode(String email) {
        Object prevValue$iv;
        Object nextValue$iv;
        Intrinsics.checkNotNullParameter(email, "email");
        if (StringsKt.isBlank(email)) {
            MutableStateFlow<AuthUiState> mutableStateFlow = this._uiState;
            do {
                prevValue$iv = mutableStateFlow.getValue();
                nextValue$iv = AuthUiState.copy$default$165b62d1((AuthUiState) prevValue$iv, false, "Ingresa tu email", null, null, false, null, null, null, null, 0, false, 2045);
            } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
            return;
        }
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new C03722(email, null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.auth.AuthViewModel$requestPasswordCode$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AuthViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/auth/AuthViewModel$requestPasswordCode$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "AuthViewModel.kt", l = {291}, nl = {292}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.auth.AuthViewModel$requestPasswordCode$2", v = 2)
    @SourceDebugExtension({"SMAP\nAuthViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AuthViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/auth/AuthViewModel$requestPasswordCode$2\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,363:1\n230#2,5:364\n230#2,5:369\n230#2,5:374\n230#2,5:379\n*S KotlinDebug\n*F\n+ 1 AuthViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/auth/AuthViewModel$requestPasswordCode$2\n*L\n290#1:364,5\n293#1:369,5\n296#1:374,5\n300#1:379,5\n*E\n"})
    static final class C03722 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ String $email;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03722(String $email, Continuation<? super C03722> continuation) {
            super(2, continuation);
            this.$email = $email;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return AuthViewModel.this.new C03722(this.$email, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Object objM656invokegIAlus;
            Object prevValue$iv;
            Object nextValue$iv;
            Object prevValue$iv2;
            Object nextValue$iv2;
            Object prevValue$iv3;
            Object nextValue$iv3;
            Object prevValue$iv4;
            Object nextValue$iv4;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    MutableStateFlow $this$update$iv = AuthViewModel.this._uiState;
                    do {
                        prevValue$iv4 = $this$update$iv.getValue();
                        nextValue$iv4 = AuthUiState.copy$default$165b62d1((AuthUiState) prevValue$iv4, true, null, null, null, false, null, null, null, null, 0, false, 2044);
                    } while (!$this$update$iv.compareAndSet(prevValue$iv4, nextValue$iv4));
                    this.label = 1;
                    objM656invokegIAlus = AuthViewModel.this.requestPasswordCodeUseCase.m656invokegIAlus(StringsKt.trim(this.$email).toString(), (Continuation) this);
                    if (objM656invokegIAlus == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    objM656invokegIAlus = ((Result) $result).unbox-impl();
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj = objM656invokegIAlus;
            AuthViewModel authViewModel = AuthViewModel.this;
            if (Result.isSuccess-impl(obj)) {
                MutableStateFlow $this$update$iv2 = authViewModel._uiState;
                do {
                    prevValue$iv3 = $this$update$iv2.getValue();
                    nextValue$iv3 = AuthUiState.copy$default$165b62d1((AuthUiState) prevValue$iv3, false, null, RecoveryStep.CODE, null, false, null, null, null, null, 0, false, 2043);
                } while (!$this$update$iv2.compareAndSet(prevValue$iv3, nextValue$iv3));
            }
            AuthViewModel authViewModel2 = AuthViewModel.this;
            Throwable e = Result.exceptionOrNull-impl(obj);
            if (e != null) {
                MutableStateFlow $this$update$iv3 = authViewModel2._uiState;
                do {
                    prevValue$iv2 = $this$update$iv3.getValue();
                    nextValue$iv2 = AuthUiState.copy$default$165b62d1((AuthUiState) prevValue$iv2, false, ApiErrorPolicyKt.toUserFacingMessage(e, "No se pudo enviar el código"), null, null, false, null, null, null, null, 0, false, 2045);
                } while (!$this$update$iv3.compareAndSet(prevValue$iv2, nextValue$iv2));
            }
            MutableStateFlow $this$update$iv4 = AuthViewModel.this._uiState;
            do {
                prevValue$iv = $this$update$iv4.getValue();
                nextValue$iv = AuthUiState.copy$default$165b62d1((AuthUiState) prevValue$iv, false, null, null, null, false, null, null, null, null, 0, false, 2046);
            } while (!$this$update$iv4.compareAndSet(prevValue$iv, nextValue$iv));
            return Unit.INSTANCE;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final void restorePassword(String email, String code, String newPassword) {
        Object prevValue$iv;
        Object nextValue$iv;
        Object prevValue$iv2;
        Object nextValue$iv2;
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(newPassword, "newPassword");
        if (StringsKt.isBlank(code) || StringsKt.isBlank(newPassword)) {
            MutableStateFlow<AuthUiState> mutableStateFlow = this._uiState;
            do {
                prevValue$iv = mutableStateFlow.getValue();
                nextValue$iv = AuthUiState.copy$default$165b62d1((AuthUiState) prevValue$iv, false, "Completa todos los campos", null, null, false, null, null, null, null, 0, false, 2045);
            } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
            return;
        }
        AuthFormValidation authFormValidation = AuthFormValidation.INSTANCE;
        if (!AuthFormValidation.isValidPassword(newPassword)) {
            MutableStateFlow<AuthUiState> mutableStateFlow2 = this._uiState;
            do {
                prevValue$iv2 = mutableStateFlow2.getValue();
                nextValue$iv2 = AuthUiState.copy$default$165b62d1((AuthUiState) prevValue$iv2, false, "La contraseña debe tener al menos 7 caracteres", null, null, false, null, null, null, null, 0, false, 2045);
            } while (!mutableStateFlow2.compareAndSet(prevValue$iv2, nextValue$iv2));
            return;
        }
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new C03733(email, code, newPassword, null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.auth.AuthViewModel$restorePassword$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AuthViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/auth/AuthViewModel$restorePassword$3.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "AuthViewModel.kt", l = {317}, nl = {318}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.auth.AuthViewModel$restorePassword$3", v = 2)
    @SourceDebugExtension({"SMAP\nAuthViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AuthViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/auth/AuthViewModel$restorePassword$3\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,363:1\n230#2,5:364\n230#2,5:369\n230#2,5:374\n230#2,5:379\n*S KotlinDebug\n*F\n+ 1 AuthViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/auth/AuthViewModel$restorePassword$3\n*L\n316#1:364,5\n319#1:369,5\n322#1:374,5\n326#1:379,5\n*E\n"})
    static final class C03733 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ String $email;
        private /* synthetic */ String $code;
        private /* synthetic */ String $newPassword;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03733(String $email, String $code, String $newPassword, Continuation<? super C03733> continuation) {
            super(2, continuation);
            this.$email = $email;
            this.$code = $code;
            this.$newPassword = $newPassword;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return AuthViewModel.this.new C03733(this.$email, this.$code, this.$newPassword, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Object objM658invokeBWLJW6A;
            Object prevValue$iv;
            Object nextValue$iv;
            Object prevValue$iv2;
            Object nextValue$iv2;
            Object prevValue$iv3;
            Object nextValue$iv3;
            Object prevValue$iv4;
            Object nextValue$iv4;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    MutableStateFlow $this$update$iv = AuthViewModel.this._uiState;
                    do {
                        prevValue$iv4 = $this$update$iv.getValue();
                        nextValue$iv4 = AuthUiState.copy$default$165b62d1((AuthUiState) prevValue$iv4, true, null, null, null, false, null, null, null, null, 0, false, 2044);
                    } while (!$this$update$iv.compareAndSet(prevValue$iv4, nextValue$iv4));
                    this.label = 1;
                    objM658invokeBWLJW6A = AuthViewModel.this.restorePasswordUseCase.m658invokeBWLJW6A(StringsKt.trim(this.$email).toString(), StringsKt.trim(this.$code).toString(), this.$newPassword, (Continuation) this);
                    if (objM658invokeBWLJW6A == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    objM658invokeBWLJW6A = ((Result) $result).unbox-impl();
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj = objM658invokeBWLJW6A;
            AuthViewModel authViewModel = AuthViewModel.this;
            if (Result.isSuccess-impl(obj)) {
                MutableStateFlow $this$update$iv2 = authViewModel._uiState;
                do {
                    prevValue$iv3 = $this$update$iv2.getValue();
                    nextValue$iv3 = AuthUiState.copy$default$165b62d1((AuthUiState) prevValue$iv3, false, null, RecoveryStep.SUCCESS, null, false, null, null, null, null, 0, false, 2043);
                } while (!$this$update$iv2.compareAndSet(prevValue$iv3, nextValue$iv3));
            }
            AuthViewModel authViewModel2 = AuthViewModel.this;
            Throwable e = Result.exceptionOrNull-impl(obj);
            if (e != null) {
                MutableStateFlow $this$update$iv3 = authViewModel2._uiState;
                do {
                    prevValue$iv2 = $this$update$iv3.getValue();
                    nextValue$iv2 = AuthUiState.copy$default$165b62d1((AuthUiState) prevValue$iv2, false, ApiErrorPolicyKt.toUserFacingMessage(e, "No se pudo restaurar la contraseña"), null, null, false, null, null, null, null, 0, false, 2045);
                } while (!$this$update$iv3.compareAndSet(prevValue$iv2, nextValue$iv2));
            }
            MutableStateFlow $this$update$iv4 = AuthViewModel.this._uiState;
            do {
                prevValue$iv = $this$update$iv4.getValue();
                nextValue$iv = AuthUiState.copy$default$165b62d1((AuthUiState) prevValue$iv, false, null, null, null, false, null, null, null, null, 0, false, 2046);
            } while (!$this$update$iv4.compareAndSet(prevValue$iv, nextValue$iv));
            return Unit.INSTANCE;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final void clearError() {
        Object prevValue$iv;
        Object nextValue$iv;
        MutableStateFlow<AuthUiState> mutableStateFlow = this._uiState;
        do {
            prevValue$iv = mutableStateFlow.getValue();
            AuthUiState state = (AuthUiState) prevValue$iv;
            nextValue$iv = state.getError() == null ? state : AuthUiState.copy$default$165b62d1(state, false, null, null, null, false, null, null, null, null, 0, false, 2045);
        } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
    }

    public final void consumeNavigation() {
        Object prevValue$iv;
        Object nextValue$iv;
        MutableStateFlow<AuthUiState> mutableStateFlow = this._uiState;
        do {
            prevValue$iv = mutableStateFlow.getValue();
            nextValue$iv = AuthUiState.copy$default$165b62d1((AuthUiState) prevValue$iv, false, null, null, null, false, null, null, null, null, 0, false, 2039);
        } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
    }

    public final void resetRecovery() {
        Object prevValue$iv;
        Object nextValue$iv;
        MutableStateFlow<AuthUiState> mutableStateFlow = this._uiState;
        do {
            prevValue$iv = mutableStateFlow.getValue();
            AuthUiState it = (AuthUiState) prevValue$iv;
            nextValue$iv = AuthUiState.copy$default$165b62d1(it, false, null, RecoveryStep.EMAIL, null, false, null, null, null, null, 0, false, 2041);
        } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
    }

    /* JADX INFO: compiled from: AuthViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/auth/AuthViewModel$Companion.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0007¨\u0006\n"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/auth/AuthViewModel$Companion;", "", "<init>", "()V", "isValidEmail", "", "email", "", "isValidPassword", "password", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        public /* synthetic */ Companion(byte b) {
            this();
        }

        private Companion() {
        }

        private static boolean isValidEmail(String email) {
            Intrinsics.checkNotNullParameter(email, "email");
            AuthFormValidation authFormValidation = AuthFormValidation.INSTANCE;
            return AuthFormValidation.isValidEmail(email);
        }

        private static boolean isValidPassword(String password) {
            Intrinsics.checkNotNullParameter(password, "password");
            AuthFormValidation authFormValidation = AuthFormValidation.INSTANCE;
            return AuthFormValidation.isValidPassword(password);
        }
    }

    public final void login(String email, String password) {
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(password, "password");
        performLogin(email, password, CollectionsKt.emptyList(), false);
    }
}
