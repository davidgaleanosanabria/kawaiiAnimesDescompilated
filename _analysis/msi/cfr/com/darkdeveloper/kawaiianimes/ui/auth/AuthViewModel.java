/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  androidx.lifecycle.ViewModel
 *  androidx.lifecycle.ViewModelKt
 *  co.touchlab.kermit.BaseLogger
 *  co.touchlab.kermit.Logger
 *  co.touchlab.kermit.Severity
 *  kotlin.KotlinNothingValueException
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.TuplesKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
 *  kotlin.collections.SetsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.coroutines.jvm.internal.SpillingKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 *  kotlin.text.StringsKt
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.flow.FlowCollector
 *  kotlinx.coroutines.flow.FlowKt
 *  kotlinx.coroutines.flow.MutableStateFlow
 *  kotlinx.coroutines.flow.SharingStarted
 *  kotlinx.coroutines.flow.SharingStarted$Companion
 *  kotlinx.coroutines.flow.StateFlow
 *  kotlinx.coroutines.flow.StateFlowKt
 *  kotlinx.serialization.DeserializationStrategy
 *  kotlinx.serialization.internal.ArrayListSerializer
 *  kotlinx.serialization.json.Json
 *  kotlinx.serialization.json.JsonBuilder
 *  kotlinx.serialization.json.JsonElement
 *  kotlinx.serialization.json.JsonElementKt
 *  kotlinx.serialization.json.JsonKt
 *  kotlinx.serialization.json.JsonPrimitive
 */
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
import com.darkdeveloper.kawaiianimes.ui.auth.AuthFormValidation;
import com.darkdeveloper.kawaiianimes.ui.auth.AuthNavEvent;
import com.darkdeveloper.kawaiianimes.ui.auth.AuthUiState;
import com.darkdeveloper.kawaiianimes.ui.auth.AuthViewModel;
import com.darkdeveloper.kawaiianimes.ui.auth.RecoveryStep;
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
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.json.JsonPrimitive;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u0000 B2\u00020\u0001:\u0001BB?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u00a2\u0006\u0004\b\u0010\u0010\u0011J\b\u0010$\u001a\u00020%H\u0014J\u0016\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020\u00162\u0006\u0010(\u001a\u00020\u0016J2\u0010)\u001a\u00020%2\u0006\u0010'\u001a\u00020\u00162\u0006\u0010(\u001a\u00020\u00162\u000e\b\u0002\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00160!2\b\b\u0002\u0010+\u001a\u00020,H\u0002J\u000e\u0010-\u001a\u00020%2\u0006\u0010.\u001a\u00020\u0016J\u0006\u0010/\u001a\u00020%J\u0006\u00100\u001a\u00020%J\b\u00101\u001a\u00020%H\u0002J\u000e\u00102\u001a\u00020%H\u0082@\u00a2\u0006\u0002\u00103J\u0006\u00104\u001a\u00020%J\u0006\u00105\u001a\u00020%J\u0006\u00106\u001a\u00020%J\u000e\u00107\u001a\u00020%2\u0006\u0010'\u001a\u00020\u0016J\u000e\u00108\u001a\u00020%2\u0006\u0010'\u001a\u00020\u0016J\u001e\u00109\u001a\u00020%2\u0006\u0010:\u001a\u00020\u00162\u0006\u0010'\u001a\u00020\u00162\u0006\u0010(\u001a\u00020\u0016J\u000e\u0010;\u001a\u00020%2\u0006\u0010'\u001a\u00020\u0016J\u001e\u0010<\u001a\u00020%2\u0006\u0010'\u001a\u00020\u00162\u0006\u0010=\u001a\u00020\u00162\u0006\u0010>\u001a\u00020\u0016J\u0006\u0010?\u001a\u00020%J\u0006\u0010@\u001a\u00020%J\u0006\u0010A\u001a\u00020%R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001c\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001d\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u001d\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0!0\u001d\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001f\u00ca\u0001\f\bD\u0012\b\bE\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006C"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/auth/AuthViewModel;", "Landroidx/lifecycle/ViewModel;", "loginUseCase", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/auth/LoginUseCase;", "registerUseCase", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/auth/RegisterUseCase;", "requestPasswordCodeUseCase", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/auth/RequestPasswordCodeUseCase;", "restorePasswordUseCase", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/auth/RestorePasswordUseCase;", "sessionManager", "Lcom/darkdeveloper/kawaiianimes/data/session/SessionManager;", "savedAccountsManager", "Lcom/darkdeveloper/kawaiianimes/data/session/SavedAccountsManager;", "authRepository", "Lcom/darkdeveloper/kawaiianimes/domain/repository/AuthRepository;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/domain/usecase/auth/LoginUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/auth/RegisterUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/auth/RequestPasswordCodeUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/auth/RestorePasswordUseCase;Lcom/darkdeveloper/kawaiianimes/data/session/SessionManager;Lcom/darkdeveloper/kawaiianimes/data/session/SavedAccountsManager;Lcom/darkdeveloper/kawaiianimes/domain/repository/AuthRepository;)V", "log", "Lco/touchlab/kermit/Logger;", "pendingLoginCredentials", "Lkotlin/Pair;", "", "deviceJson", "Lkotlinx/serialization/json/Json;", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/darkdeveloper/kawaiianimes/ui/auth/AuthUiState;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "savedAccounts", "", "Lcom/darkdeveloper/kawaiianimes/data/session/SavedAccount;", "getSavedAccounts", "onCleared", "", "login", "email", "password", "performLogin", "replaceDevices", "fromConflict", "", "toggleLoginDevice", "deviceId", "cancelDeviceReplacement", "confirmDeviceReplacement", "finishLogin", "checkPremiumAfterLogin", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "continueWithoutPremiumTransfer", "retryPremiumLoginCheck", "transferPremiumAfterLogin", "quickLogin", "removeSavedAccount", "register", "name", "requestPasswordCode", "restorePassword", "code", "newPassword", "clearError", "consumeNavigation", "resetRecovery", "Companion", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
@SourceDebugExtension(value={"SMAP\nAuthViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AuthViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/auth/AuthViewModel\n+ 2 Logger.kt\nco/touchlab/kermit/Logger\n+ 3 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n+ 4 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,363:1\n102#2,2:364\n104#2:375\n102#2,2:376\n104#2:387\n31#3,9:366\n31#3,9:378\n230#4,5:388\n230#4,5:393\n230#4,5:401\n230#4,5:406\n230#4,5:411\n230#4,5:416\n230#4,5:421\n230#4,5:426\n230#4,5:431\n230#4,5:436\n230#4,5:441\n230#4,5:446\n230#4,5:451\n230#4,5:456\n230#4,5:461\n230#4,5:466\n230#4,5:471\n3076#5,3:398\n*S KotlinDebug\n*F\n+ 1 AuthViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/auth/AuthViewModel\n*L\n81#1:364,2\n81#1:375\n93#1:376,2\n93#1:387\n81#1:366,9\n93#1:378,9\n105#1:388,5\n109#1:393,5\n159#1:401,5\n166#1:406,5\n177#1:411,5\n183#1:416,5\n190#1:421,5\n197#1:426,5\n251#1:431,5\n255#1:436,5\n259#1:441,5\n286#1:446,5\n307#1:451,5\n311#1:456,5\n333#1:461,5\n340#1:466,5\n344#1:471,5\n158#1:398,3\n*E\n"})
public final class AuthViewModel
extends ViewModel {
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

    /*
     * WARNING - void declaration
     */
    public AuthViewModel(LoginUseCase loginUseCase, RegisterUseCase registerUseCase, RequestPasswordCodeUseCase requestPasswordCodeUseCase, RestorePasswordUseCase restorePasswordUseCase, SessionManager sessionManager, SavedAccountsManager savedAccountsManager, AuthRepository authRepository) {
        void var2_2;
        void var1_1;
        void var3_3;
        Intrinsics.checkNotNullParameter((Object)loginUseCase, (String)"loginUseCase");
        Intrinsics.checkNotNullParameter((Object)registerUseCase, (String)"registerUseCase");
        Intrinsics.checkNotNullParameter((Object)requestPasswordCodeUseCase, (String)"requestPasswordCodeUseCase");
        Intrinsics.checkNotNullParameter((Object)restorePasswordUseCase, (String)"restorePasswordUseCase");
        Intrinsics.checkNotNullParameter((Object)sessionManager, (String)"sessionManager");
        Intrinsics.checkNotNullParameter((Object)savedAccountsManager, (String)"savedAccountsManager");
        Intrinsics.checkNotNullParameter((Object)authRepository, (String)"authRepository");
        this.loginUseCase = loginUseCase;
        this.registerUseCase = registerUseCase;
        this.requestPasswordCodeUseCase = var3_3;
        this.restorePasswordUseCase = restorePasswordUseCase;
        this.sessionManager = sessionManager;
        this.savedAccountsManager = savedAccountsManager;
        this.authRepository = authRepository;
        this.log = Logger.Companion.withTag("AuthVM");
        this.deviceJson = JsonKt.Json$default(null, AuthViewModel::deviceJson$lambda$0, (int)1, null);
        this._uiState = StateFlowKt.MutableStateFlow((Object)new AuthUiState(false, null, null, null, false, null, null, null, null, 0, false, 2047));
        this.uiState = FlowKt.asStateFlow(this._uiState);
        this.savedAccounts = FlowKt.stateIn(this.savedAccountsManager.observeSavedAccounts(), (CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), (SharingStarted)SharingStarted.Companion.WhileSubscribed$default((SharingStarted.Companion)SharingStarted.Companion, (long)5000L, (long)0L, (int)2, null), (Object)CollectionsKt.emptyList());
        Logger $this$iv = this.log;
        $this$iv.getTag();
        $this$iv = (BaseLogger)$this$iv;
        Severity severity$iv$iv = Severity.Info;
        var1_1.getConfig().getMinSeverity().compareTo((Enum)var2_2);
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, null){
            private int label;
            private /* synthetic */ AuthViewModel this$0;
            {
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                super(2, (Continuation)var2_2);
            }

            /*
             * WARNING - void declaration
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object $result) {
                Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        this.label = 1;
                        if (this.this$0.getSavedAccounts().collect(new FlowCollector(this.this$0){
                            private /* synthetic */ AuthViewModel this$0;
                            {
                                void var1_1;
                                this.this$0 = var1_1;
                            }

                            /*
                             * WARNING - void declaration
                             */
                            private Object emit$b54a7a$2bfa0c9(List<SavedAccount> accounts) {
                                void var2_2;
                                Logger $this$iv = this.this$0.log;
                                $this$iv.getTag();
                                $this$iv = (BaseLogger)$this$iv;
                                Object severity$iv$iv = Severity.Debug;
                                if (var2_2.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                                    void var1_1;
                                    Collection<String> collection;
                                    Iterator iterator;
                                    Iterable $this$map$iv = accounts;
                                    int n = accounts.size();
                                    severity$iv$iv = $this$map$iv;
                                    Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                                    iterator = iterator.iterator();
                                    while (iterator.hasNext()) {
                                        void it;
                                        Object item$iv$iv = iterator.next();
                                        item$iv$iv = (SavedAccount)item$iv$iv;
                                        collection = destination$iv$iv;
                                        collection.add(it.getEmail());
                                    }
                                    collection = (List)var1_1;
                                    String cfr_ignored_0 = "QuickLogin: savedAccounts count = " + n + ", emails = " + (List)collection;
                                }
                                return Unit.INSTANCE;
                            }
                        }, (Continuation)this) != object) throw new KotlinNothingValueException();
                        return object;
                    }
                    case 1: {
                        void var1_1;
                        ResultKt.throwOnFailure((Object)var1_1);
                        throw new KotlinNothingValueException();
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
            private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                void var2_2;
                void var1_1;
                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (int)3, null);
    }

    public final StateFlow<AuthUiState> getUiState() {
        return this.uiState;
    }

    public final StateFlow<List<SavedAccount>> getSavedAccounts() {
        return this.savedAccounts;
    }

    /*
     * WARNING - void declaration
     */
    protected final void onCleared() {
        void var2_2;
        void var1_1;
        this.pendingLoginCredentials = null;
        super.onCleared();
        Logger $this$iv = this.log;
        $this$iv.getTag();
        $this$iv = (BaseLogger)$this$iv;
        Severity severity$iv$iv = Severity.Info;
        var1_1.getConfig().getMinSeverity().compareTo((Enum)var2_2);
    }

    /*
     * WARNING - void declaration
     */
    public final void login(String email, String password) {
        void var1_1;
        void var2_4;
        Intrinsics.checkNotNullParameter((Object)email, (String)"email");
        Intrinsics.checkNotNullParameter((Object)password, (String)"password");
        int n = 12;
        n = 0;
        List list = null;
        void var3_6 = var2_4;
        var2_4 = var1_1;
        AuthViewModel authViewModel = this;
        list = CollectionsKt.emptyList();
        authViewModel.performLogin((String)var2_4, (String)var3_6, list, false);
    }

    /*
     * WARNING - void declaration
     */
    private final void performLogin(String email, String password, List<String> replaceDevices, boolean fromConflict) {
        void var1_1;
        void var3_3;
        void var2_2;
        AuthUiState nextValue$iv;
        Object prevValue$iv;
        MutableStateFlow<AuthUiState> $this$update$iv;
        if (((AuthUiState)this._uiState.getValue()).isLoading() || ((AuthUiState)this._uiState.getValue()).getPremiumLoginPrompt() || !((Collection)((AuthUiState)this._uiState.getValue()).getLoginDevices()).isEmpty() && !fromConflict) {
            return;
        }
        if (StringsKt.isBlank((CharSequence)email) || StringsKt.isBlank((CharSequence)password)) {
            $this$update$iv = this._uiState;
            while (!$this$update$iv.compareAndSet(prevValue$iv = $this$update$iv.getValue(), (Object)(nextValue$iv = AuthUiState.copy$default$165b62d1((AuthUiState)(replaceDevices = (AuthUiState)prevValue$iv), false, "Completa todos los campos", null, null, false, null, null, null, null, 0, false, 2045)))) {
            }
            return;
        }
        if (!AuthFormValidation.isValidEmail($this$update$iv)) {
            $this$update$iv = this._uiState;
            do {
                prevValue$iv = $this$update$iv.getValue();
                nextValue$iv = (AuthUiState)prevValue$iv;
                nextValue$iv = AuthUiState.copy$default$165b62d1(nextValue$iv, false, "Ingresa un correo v\u00e1lido", null, null, false, null, null, null, null, 0, false, 2045);
            } while (!$this$update$iv.compareAndSet((Object)var2_2, (Object)var3_3));
            return;
        }
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, fromConflict, (String)var1_1, (String)var2_2, (List<String>)var3_3, null){
            private Object L$1;
            private Object L$2;
            private Object L$3;
            private Object L$4;
            private Object L$5;
            private User L$6$5f790d9c;
            private int label;
            private /* synthetic */ Object L$0;
            private /* synthetic */ AuthViewModel this$0;
            private /* synthetic */ boolean $fromConflict;
            private /* synthetic */ String $email;
            private /* synthetic */ String $password;
            private /* synthetic */ List<String> $replaceDevices;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                this.$fromConflict = var2_2;
                this.$email = var3_3;
                this.$password = $password;
                this.$replaceDevices = $replaceDevices;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             * Could not resolve type clashes
             */
            public final Object invokeSuspend(Object $result) {
                block30: {
                    var2_2 = (CoroutineScope)this.L$0;
                    var13_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    switch (this.label) {
                        case 0: {
                            ResultKt.throwOnFailure((Object)$result);
                            $this$update$iv = AuthViewModel.access$get_uiState$p(this.this$0);
                            while (!$this$update$iv.compareAndSet(prevValue$iv = $this$update$iv.getValue(), nextValue$iv = AuthUiState.copy$default$165b62d1(var6_7 = (AuthUiState)prevValue$iv, true, null, null, null, false, null, null, null, null, 0, false, 2044))) {
                            }
                            if (this.$fromConflict) break;
                            this.L$0 = $this$launch;
                            this.label = 1;
                            v0 = AuthViewModel.access$getLoginUseCase$p(this.this$0).invoke-0E7RQCE(StringsKt.trim((CharSequence)this.$email).toString(), this.$password, (Continuation<? super Result<User>>)((Continuation)this));
                            if (v0 == var13_4) {
                                return var13_4;
                            }
                            ** GOTO lbl29
                        }
                        case 1: {
                            ResultKt.throwOnFailure((Object)$result);
                            v0 = ((Result)$result).unbox-impl();
                            ** GOTO lbl29
                        }
                    }
                    this.L$0 = $this$launch;
                    this.label = 2;
                    v0 = AuthViewModel.access$getAuthRepository$p(this.this$0).replacePremiumDevices-BWLJW6A(StringsKt.trim((CharSequence)this.$email).toString(), this.$password, this.$replaceDevices, (Continuation<? super Result<User>>)((Continuation)this));
                    if (v0 == var13_4) {
                        return var13_4;
                    }
                    ** GOTO lbl29
                    {
                        case 2: {
                            ResultKt.throwOnFailure((Object)$result);
                            v0 = ((Result)$result).unbox-impl();
lbl29:
                            // 4 sources

                            result = v0;
                            var4_8 = v0;
                            var5_6 = this.this$0;
                            nextValue$iv = this.$email;
                            var7_11 = this.$password;
                            if (!Result.isSuccess-impl((Object)var4_8)) break block30;
                            user = (User)var4_8;
                            AuthViewModel.access$setPendingLoginCredentials$p(var5_6, null);
                            $this$update$iv = AuthViewModel.access$get_uiState$p(var5_6);
                            while (!$this$update$iv.compareAndSet(prevValue$iv = $this$update$iv.getValue(), (Object)(nextValue$iv /* !! */  = AuthUiState.copy$default$165b62d1(var12_15 = (AuthUiState)prevValue$iv, false, null, null, null, false, null, null, CollectionsKt.emptyList(), SetsKt.emptySet(), 0, AuthViewModel.access$getAuthRepository$p(var5_6).consumeNetworkLoginNotice(), 639)))) {
                            }
                            this.L$0 = $this$launch;
                            this.L$1 = SpillingKt.nullOutSpilledVariable((Object)result);
                            this.L$2 = var4_8;
                            this.L$3 = var5_6;
                            this.L$4 = nextValue$iv;
                            this.L$5 = var7_11;
                            this.L$6$5f790d9c = user;
                            this.label = 3;
                            v1 = AuthViewModel.access$getAuthRepository$p(var5_6).getToken$72b156b5((ContinuationImpl)this);
                            if (v1 == var13_4) {
                                return var13_4;
                            }
                            ** GOTO lbl61
                        }
                        case 3: {
                            user = this.L$6$5f790d9c;
                            var7_11 = (String)this.L$5;
                            nextValue$iv = (String)this.L$4;
                            var5_6 = (AuthViewModel)this.L$3;
                            var4_8 = this.L$2;
                            result = this.L$1;
                            ResultKt.throwOnFailure((Object)$result);
                            v1 = $result;
lbl61:
                            // 2 sources

                            if ((token = (String)v1) != null) {
                                AuthViewModel.access$getSessionManager$p(var5_6).onLoginSuccess(user, token);
                            }
                            $this$iv = AuthViewModel.access$getLog$p(var5_6);
                            $this$iv.getTag();
                            nextValue$iv /* !! */  = (BaseLogger)$this$iv;
                            severity$iv$iv = Severity.Debug;
                            if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                                "QuickLogin: saving account " + StringsKt.substringBefore$default((String)StringsKt.trim((CharSequence)((CharSequence)nextValue$iv)).toString(), (String)"@", null, (int)2, null) + "***";
                            }
                            this.L$0 = $this$launch;
                            this.L$1 = SpillingKt.nullOutSpilledVariable((Object)result);
                            this.L$2 = var4_8;
                            this.L$3 = var5_6;
                            this.L$4 = user;
                            this.L$5 = SpillingKt.nullOutSpilledVariable((Object)token);
                            this.L$6$5f790d9c = null;
                            this.label = 4;
                            if (AuthViewModel.access$getSavedAccountsManager$p(var5_6).saveAccount(StringsKt.trim((CharSequence)((CharSequence)nextValue$iv)).toString(), (String)var7_11, (Continuation<? super Unit>)this) == var13_4) {
                                return var13_4;
                            }
                            ** GOTO lbl89
                        }
                        case 4: {
                            token = (String)this.L$5;
                            user = (User)this.L$4;
                            var5_6 = (AuthViewModel)this.L$3;
                            var4_8 = this.L$2;
                            result = this.L$1;
                            ResultKt.throwOnFailure((Object)$result);
lbl89:
                            // 2 sources

                            $this$iv = AuthViewModel.access$getLog$p(var5_6);
                            $this$iv.getTag();
                            this_$iv$iv = (BaseLogger)$this$iv;
                            severity$iv$iv = Severity.Info;
                            this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv);
                            if (user.isPremium() <= 0) break;
                            this.L$0 = $this$launch;
                            this.L$1 = SpillingKt.nullOutSpilledVariable((Object)result);
                            this.L$2 = var4_8;
                            this.L$3 = SpillingKt.nullOutSpilledVariable((Object)user);
                            this.L$4 = SpillingKt.nullOutSpilledVariable((Object)token);
                            this.L$5 = null;
                            this.label = 5;
                            if (AuthViewModel.access$checkPremiumAfterLogin(var5_6, (Continuation)this) == var13_4) {
                                return var13_4;
                            }
                            break block30;
                        }
                        case 5: {
                            (String)this.L$4;
                            (User)this.L$3;
                            var4_8 = this.L$2;
                            ResultKt.throwOnFailure((Object)$result);
                            break block30;
                        }
                    }
                    AuthViewModel.access$finishLogin(var5_6);
                }
                var5_6 = this.this$0;
                nextValue$iv = this.$email;
                var7_11 = this.$password;
                v2 = Result.exceptionOrNull-impl((Object)var4_8);
                if (v2 != null) {
                    var8_12 = v2;
                    e = v2;
                    conflict = v2 instanceof ApiException != false ? (ApiException)e : null;
                    v3 = new String[2];
                    severity$iv$iv = v3;
                    v3[0] = "PREMIUM_DEVICE_LIMIT";
                    severity$iv$iv[1] = "SESSION_SELECTION_CHANGED";
                    v4 = conflict;
                    if (CollectionsKt.contains((Iterable)SetsKt.setOf((Object[])severity$iv$iv), (Object)(v4 != null ? v4.getProblemCode() : null))) {
                        try {
                            this_$iv$iv = AuthViewModel.access$getDeviceJson$p(var5_6);
                            v5 = conflict;
                            Intrinsics.checkNotNull((Object)v5);
                            v6 = v5.getMeta();
                            Intrinsics.checkNotNull((Object)v6);
                            json$iv = (JsonElement)MapsKt.getValue((Map)((Map)v6), (Object)"devices");
                            v7 = $this$decodeFromJsonElement$iv;
                            v7.getSerializersModule();
                            $this$decodeFromJsonElement$iv = Result.constructor-impl((Object)((List)v7.decodeFromJsonElement((DeserializationStrategy)new ArrayListSerializer(PremiumDevice.Companion.serializer()), (JsonElement)json$iv)));
                        }
                        catch (Throwable $this$launch) {
                            $this$decodeFromJsonElement$iv = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)$this$launch));
                        }
                        json$iv = $this$decodeFromJsonElement$iv;
                        $this$decodeFromJsonElement$iv = CollectionsKt.emptyList();
                        v8 = (List)(Result.isFailure-impl((Object)json$iv) != false ? $this$decodeFromJsonElement$iv : json$iv);
                    } else {
                        v8 = devices = CollectionsKt.emptyList();
                    }
                    if (((Collection)v8).isEmpty() == false) {
                        AuthViewModel.access$setPendingLoginCredentials$p(var5_6, TuplesKt.to((Object)StringsKt.trim((CharSequence)((CharSequence)nextValue$iv)).toString(), (Object)var7_11));
                        $this$update$iv = AuthViewModel.access$get_uiState$p(var5_6);
                        do {
                            prevValue$iv = $this$update$iv.getValue();
                            it = (AuthUiState)prevValue$iv;
                            e = SetsKt.emptySet();
                            v9 = conflict;
                            var4_9 = v9 != null && (v9 = v9.getMeta()) != null && (v9 = (JsonElement)v9.get("required_replacements")) != null && (v9 = JsonElementKt.getJsonPrimitive((JsonElement)v9)) != null && (v9 = JsonElementKt.getIntOrNull((JsonPrimitive)v9)) != null ? v9.intValue() : RangesKt.coerceAtLeast((int)(devices.size() - 1), (int)1);
                            nextValue$iv = AuthUiState.copy$default$165b62d1(it, false, null, null, null, false, null, null, devices, (Set)e, var4_9, false, 1149);
                        } while (!$this$update$iv.compareAndSet(prevValue$iv, (Object)var1_1));
                    } else {
                        v10 = conflict;
                        if (Intrinsics.areEqual((Object)(v10 != null ? v10.getProblemCode() : null), (Object)"SESSION_SELECTION_CHANGED")) {
                            AuthViewModel.access$setPendingLoginCredentials$p(var5_6, null);
                            $this$update$iv = AuthViewModel.access$get_uiState$p(var5_6);
                            while (!$this$update$iv.compareAndSet(prevValue$iv = $this$update$iv.getValue(), (Object)(nextValue$iv /* !! */  = AuthUiState.copy$default$165b62d1(it = (AuthUiState)prevValue$iv, false, "La lista de dispositivos cambi\u00f3. Vuelve a iniciar sesi\u00f3n.", null, null, false, null, null, var1_1 = CollectionsKt.emptyList(), (Set)(var4_8 = SetsKt.emptySet()), 0, false, 1661)))) {
                            }
                        } else {
                            $this$update$iv = AuthViewModel.access$get_uiState$p(var5_6);
                            do {
                                prevValue$iv = $this$update$iv.getValue();
                                nextValue$iv /* !! */  = (AuthUiState)prevValue$iv;
                            } while (!$this$update$iv.compareAndSet((Object)var2_2, (Object)(nextValue$iv /* !! */  = AuthUiState.copy$default$165b62d1((AuthUiState)nextValue$iv /* !! */ , false, ApiErrorPolicyKt.toLoginUserFacingMessage((Throwable)var1_1), null, null, false, null, null, null, null, 0, false, 2045))));
                        }
                    }
                }
                $this$update$iv = AuthViewModel.access$get_uiState$p(this.this$0);
                while (!$this$update$iv.compareAndSet(prevValue$iv = $this$update$iv.getValue(), (Object)(nextValue$iv = AuthUiState.copy$default$165b62d1((AuthUiState)(var7_11 = (AuthUiState)prevValue$iv), false, null, null, null, false, null, null, null, null, 0, false, 2046)))) {
                }
                return Unit.INSTANCE;
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            /*
             * WARNING - void declaration
             */
            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                void var1_1;
                performLogin.3 var2_2;
                var2_2 = new /* invalid duplicate definition of identical inner class */;
                v0.L$0 = var1_1;
                return (Continuation)var2_2;
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                void var2_2;
                void var1_1;
                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (int)3, null);
    }

    private static /* synthetic */ void performLogin$default$546c8bd5(AuthViewModel authViewModel, String string2, String string3, List list, boolean bl, int n) {
        list = CollectionsKt.emptyList();
        authViewModel.performLogin(string2, string3, list, false);
    }

    public final void toggleLoginDevice(String deviceId) {
        Object prevValue$iv;
        AuthUiState it;
        AuthUiState nextValue$iv;
        Iterator iterator;
        block8: {
            block7: {
                boolean bl;
                Intrinsics.checkNotNullParameter((Object)deviceId, (String)"deviceId");
                if (((AuthUiState)this._uiState.getValue()).isLoading()) break block7;
                Object $this$none$iv = ((AuthUiState)this._uiState.getValue()).getLoginDevices();
                if (!($this$none$iv instanceof Collection) || !((Collection)$this$none$iv).isEmpty()) {
                    iterator = $this$none$iv.iterator();
                    while (iterator.hasNext()) {
                        Object t = iterator.next();
                        $this$none$iv = (PremiumDevice)t;
                        if (!Intrinsics.areEqual((Object)((PremiumDevice)$this$none$iv).getDeviceId(), (Object)deviceId)) continue;
                        bl = false;
                        break;
                    }
                } else {
                    bl = true;
                }
                if (!bl) break block8;
            }
            return;
        }
        MutableStateFlow<AuthUiState> $this$update$iv = this._uiState;
        while (!$this$update$iv.compareAndSet(iterator, (Object)(nextValue$iv = AuthUiState.copy$default$165b62d1(it, false, null, null, null, false, null, null, null, (it = (AuthUiState)(prevValue$iv = $this$update$iv.getValue())).getSelectedLoginDevices().contains(deviceId) ? SetsKt.minus(it.getSelectedLoginDevices(), (Object)deviceId) : SetsKt.plus(it.getSelectedLoginDevices(), (Object)deviceId), 0, false, 1791)))) {
        }
    }

    /*
     * WARNING - void declaration
     */
    public final void cancelDeviceReplacement() {
        void var3_3;
        void var2_2;
        if (((AuthUiState)this._uiState.getValue()).isLoading()) {
            return;
        }
        this.pendingLoginCredentials = null;
        MutableStateFlow<AuthUiState> $this$update$iv = this._uiState;
        do {
            Object prevValue$iv = $this$update$iv.getValue();
            AuthUiState it = (AuthUiState)prevValue$iv;
            List list = CollectionsKt.emptyList();
            Set set = SetsKt.emptySet();
            AuthUiState nextValue$iv = AuthUiState.copy$default$165b62d1(it, false, null, null, null, false, null, null, list, set, 0, false, 1661);
        } while (!$this$update$iv.compareAndSet((Object)var2_2, (Object)var3_3));
    }

    /*
     * WARNING - void declaration
     */
    public final void confirmDeviceReplacement() {
        void var1_1;
        void var2_2;
        AuthUiState state2 = (AuthUiState)this._uiState.getValue();
        if (state2.isLoading() || state2.getSelectedLoginDevices().size() != state2.getRequiredReplacements()) {
            return;
        }
        Pair<String, String> pair = this.pendingLoginCredentials;
        if (pair == null) {
            return;
        }
        Pair<String, String> credentials = pair;
        this.performLogin((String)credentials.getFirst(), (String)var2_2.getSecond(), CollectionsKt.toList((Iterable)var1_1.getSelectedLoginDevices()), true);
    }

    /*
     * WARNING - void declaration
     */
    private final void finishLogin() {
        void var3_3;
        void var2_2;
        MutableStateFlow<AuthUiState> $this$update$iv = this._uiState;
        do {
            Object prevValue$iv = $this$update$iv.getValue();
            AuthUiState it = (AuthUiState)prevValue$iv;
            boolean bl = it.getLoginNetworkNotice();
            AuthNavEvent.LoginSuccess loginSuccess = it.getLoginNetworkNotice() ? null : AuthNavEvent.LoginSuccess.INSTANCE;
            AuthUiState nextValue$iv = AuthUiState.copy$default$165b62d1(it, false, null, null, loginSuccess, bl, null, null, null, null, 0, false, 1958);
        } while (!$this$update$iv.compareAndSet((Object)var2_2, (Object)var3_3));
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private final Object checkPremiumAfterLogin(Continuation<? super Unit> $completion) {
        if (!($completion /* !! */  instanceof checkPremiumAfterLogin.1)) ** GOTO lbl-1000
        var3_2 = $completion /* !! */ ;
        if ((var3_2.label & -2147483648) != 0) {
            var3_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion /* !! */ ){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                private /* synthetic */ AuthViewModel this$0;
                int label;
                {
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    super((Continuation)var2_2);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    this.result = var1_1;
                    this.label |= Integer.MIN_VALUE;
                    return AuthViewModel.access$checkPremiumAfterLogin(this.this$0, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.label = 1;
                v0 /* !! */  = this.authRepository.getPremiumSession-IoAF18A((Continuation<? super Result<PremiumSessionStatus>>)$continuation);
                if (v0 /* !! */  == var4_4) {
                    return var4_4;
                }
                ** GOTO lbl20
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 /* !! */  = $completion /* !! */  = ((Result)$result).unbox-impl();
lbl20:
                // 2 sources

                if (!Result.isSuccess-impl((Object)v0 /* !! */ )) ** GOTO lbl42
                status = (PremiumSessionStatus)$completion /* !! */ ;
                if (!status.getActiveElsewhere() || status.getActiveHere()) ** GOTO lbl27
                $this$update$iv /* !! */  = this._uiState;
                while (!$this$update$iv /* !! */ .compareAndSet(prevValue$iv = $this$update$iv /* !! */ .getValue(), (Object)(nextValue$iv = AuthUiState.copy$default$165b62d1(var5_5 = (AuthUiState)prevValue$iv, false, null, null, null, true, (PremiumSessionStatus)status, null, null, null, 0, false, 1935)))) {
                }
                ** GOTO lbl42
lbl27:
                // 1 sources

                if (status.getActiveHere()) {
                    $this$update$iv /* !! */ .L$0 = $completion /* !! */ ;
                    $this$update$iv /* !! */ .L$1 = SpillingKt.nullOutSpilledVariable((Object)status);
                    $this$update$iv /* !! */ .label = 2;
                    if (this.authRepository.renewPremiumEntitlement-IoAF18A((Continuation<? super Result<String>>)$this$update$iv /* !! */ ) == var4_4) {
                        return var4_4;
                    }
                }
                ** GOTO lbl41
            }
            case 2: {
                (PremiumSessionStatus)$this$update$iv /* !! */ .L$1;
                $completion /* !! */  = $this$update$iv /* !! */ .L$0;
                ResultKt.throwOnFailure((Object)status);
                ((Result)status).unbox-impl();
lbl41:
                // 2 sources

                this.finishLogin();
lbl42:
                // 3 sources

                v1 = Result.exceptionOrNull-impl($completion /* !! */ );
                if (v1 != null) {
                    status = v1;
                    error = v1;
                    $this$update$iv = this._uiState;
                    do {
                        prevValue$iv = $this$update$iv.getValue();
                        $this$update$iv /* !! */  = (AuthUiState)prevValue$iv;
                        nextValue$iv = AuthUiState.copy$default$165b62d1((AuthUiState)$this$update$iv /* !! */ , false, null, null, null, true, null, ApiErrorPolicyKt.toUserFacingMessage(error, "No se pudo consultar el otro dispositivo"), null, null, 0, false, 1935);
                    } while (!$this$update$iv.compareAndSet(prevValue$iv, (Object)var3_2));
                }
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * WARNING - void declaration
     */
    public final void continueWithoutPremiumTransfer() {
        if (((AuthUiState)this._uiState.getValue()).getPremiumLoginPrompt() && !((AuthUiState)this._uiState.getValue()).isLoading()) {
            AuthUiState authUiState;
            void var2_2;
            MutableStateFlow<AuthUiState> $this$update$iv = this._uiState;
            do {
                Object prevValue$iv = $this$update$iv.getValue();
                authUiState = (AuthUiState)prevValue$iv;
                AuthUiState nextValue$iv = AuthUiState.copy$default$165b62d1(authUiState, false, null, null, null, false, null, null, null, null, 0, false, 1023);
            } while (!$this$update$iv.compareAndSet((Object)var2_2, (Object)authUiState));
            this.finishLogin();
        }
    }

    public final void retryPremiumLoginCheck() {
        if (((AuthUiState)this._uiState.getValue()).isLoading() || !((AuthUiState)this._uiState.getValue()).getPremiumLoginPrompt()) {
            return;
        }
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, null){
            private int label;
            private /* synthetic */ AuthViewModel this$0;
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
                var4_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        $this$update$iv = AuthViewModel.access$get_uiState$p(this.this$0);
                        while (!$this$update$iv.compareAndSet(prevValue$iv = $this$update$iv.getValue(), (Object)(nextValue$iv = AuthUiState.copy$default$165b62d1(var3_4 = (AuthUiState)prevValue$iv, true, null, null, null, false, null, null, null, null, 0, false, 2046)))) {
                        }
                        this.label = 1;
                        if (AuthViewModel.access$checkPremiumAfterLogin(this.this$0, (Continuation)this) == var4_2) {
                            return var4_2;
                        }
                        ** GOTO lbl14
                    }
                    case 1: {
                        ResultKt.throwOnFailure((Object)$this$update$iv);
lbl14:
                        // 2 sources

                        $this$update$iv = AuthViewModel.access$get_uiState$p(this.this$0);
                        do {
                            prevValue$iv = $this$update$iv.getValue();
                            nextValue$iv = (AuthUiState)prevValue$iv;
                            nextValue$iv = AuthUiState.copy$default$165b62d1(nextValue$iv, false, null, null, null, false, null, null, null, null, 0, false, 2046);
                        } while (!$this$update$iv.compareAndSet((Object)var2_3, (Object)var3_4));
                        return Unit.INSTANCE;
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
            private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                void var2_2;
                void var1_1;
                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (int)3, null);
    }

    public final void transferPremiumAfterLogin() {
        block4: {
            block3: {
                if (((AuthUiState)this._uiState.getValue()).isLoading() || !((AuthUiState)this._uiState.getValue()).getPremiumLoginPrompt()) break block3;
                PremiumSessionStatus premiumSessionStatus = ((AuthUiState)this._uiState.getValue()).getPremiumLoginStatus();
                if (premiumSessionStatus != null ? premiumSessionStatus.getActiveElsewhere() : false) break block4;
            }
            return;
        }
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, null){
            private int label;
            private /* synthetic */ AuthViewModel this$0;
            {
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                super(2, (Continuation)var2_2);
            }

            /*
             * Unable to fully structure code
             * Could not resolve type clashes
             */
            public final Object invokeSuspend(Object $result) {
                var2_2 /* !! */  = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        $this$update$iv /* !! */  = AuthViewModel.access$get_uiState$p(this.this$0);
                        while (!$this$update$iv /* !! */ .compareAndSet(prevValue$iv = $this$update$iv /* !! */ .getValue(), (Object)(nextValue$iv = AuthUiState.copy$default$165b62d1(var4_4 = (AuthUiState)prevValue$iv, true, null, null, null, false, null, null, null, null, 0, false, 1982)))) {
                        }
                        this.label = 1;
                        v0 = AuthViewModel.access$getAuthRepository$p(this.this$0).activatePremiumSession-IoAF18A((Continuation<? super Result<PremiumSessionStatus>>)((Continuation)this));
                        if (v0 == var2_2 /* !! */ ) {
                            return var2_2 /* !! */ ;
                        }
                        ** GOTO lbl16
                    }
                    case 1: {
                        ResultKt.throwOnFailure((Object)$this$update$iv /* !! */ );
                        v0 = ((Result)$this$update$iv /* !! */ ).unbox-impl();
lbl16:
                        // 2 sources

                        $this$update$iv /* !! */  = v0;
                        var2_2 /* !! */  = this.this$0;
                        if (Result.isSuccess-impl((Object)$this$update$iv /* !! */ )) {
                            (PremiumSessionStatus)$this$update$iv /* !! */ ;
                            AuthViewModel.access$finishLogin((AuthViewModel)var2_2 /* !! */ );
                        }
                        var2_2 /* !! */  = this.this$0;
                        v1 = Result.exceptionOrNull-impl((Object)$this$update$iv /* !! */ );
                        if (v1 != null) {
                            prevValue$iv = v1;
                            error = v1;
                            $this$update$iv /* !! */  = AuthViewModel.access$get_uiState$p((AuthViewModel)var2_2 /* !! */ );
                            do {
                                prevValue$iv = $this$update$iv /* !! */ .getValue();
                                prevValue$iv = (AuthUiState)prevValue$iv;
                                nextValue$iv = AuthUiState.copy$default$165b62d1((AuthUiState)prevValue$iv, false, null, null, null, false, null, ApiErrorPolicyKt.toUserFacingMessage(error, "No se pudo trasladar Premium"), null, null, 0, false, 1982);
                            } while (!$this$update$iv /* !! */ .compareAndSet(var2_2 /* !! */ , (Object)var3_3));
                        }
                        return Unit.INSTANCE;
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
            private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                void var2_2;
                void var1_1;
                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (int)3, null);
    }

    /*
     * WARNING - void declaration
     */
    public final void quickLogin(String email) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)email, (String)"email");
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, (String)var1_1, null){
            private int label;
            private /* synthetic */ AuthViewModel this$0;
            private /* synthetic */ String $email;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                this.$email = var2_2;
                super(2, (Continuation)var3_3);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object $result) {
                var2_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        this.label = 1;
                        v0 = AuthViewModel.access$getSavedAccountsManager$p(this.this$0).getCredentials(this.$email, (Continuation<? super Pair<String, String>>)((Continuation)this));
                        if (v0 == var2_2) {
                            return var2_2;
                        }
                        ** GOTO lbl13
                    }
                    case 1: {
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
lbl13:
                        // 2 sources

                        if ((credentials = (Pair)v0) != null) {
                            this.this$0.login((String)credentials.getFirst(), (String)credentials.getSecond());
                        } else {
                            $this$update$iv = AuthViewModel.access$get_uiState$p(this.this$0);
                            do {
                                prevValue$iv = $this$update$iv.getValue();
                                var3_3 = (AuthUiState)prevValue$iv;
                                nextValue$iv = AuthUiState.copy$default$165b62d1(var3_3, false, "Cuenta no encontrada", null, null, false, null, null, null, null, 0, false, 2045);
                            } while (!$this$update$iv.compareAndSet(var2_2, (Object)var3_3));
                        }
                        return Unit.INSTANCE;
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
            private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                void var2_2;
                void var1_1;
                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (int)3, null);
    }

    /*
     * WARNING - void declaration
     */
    public final void removeSavedAccount(String email) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)email, (String)"email");
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, (String)var1_1, null){
            private int label;
            private /* synthetic */ AuthViewModel this$0;
            private /* synthetic */ String $email;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                this.$email = var2_2;
                super(2, (Continuation)var3_3);
            }

            /*
             * WARNING - void declaration
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object $result) {
                Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        this.label = 1;
                        if (AuthViewModel.access$getSavedAccountsManager$p(this.this$0).removeAccount(this.$email, (Continuation<? super Unit>)((Continuation)this)) != object) return Unit.INSTANCE;
                        return object;
                    }
                    case 1: {
                        void var1_1;
                        ResultKt.throwOnFailure((Object)var1_1);
                        return Unit.INSTANCE;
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
            private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                void var2_2;
                void var1_1;
                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (int)3, null);
    }

    /*
     * WARNING - void declaration
     */
    public final void register(String name, String email, String password) {
        void var1_1;
        void var3_3;
        void var2_2;
        AuthUiState nextValue$iv;
        Object prevValue$iv;
        MutableStateFlow<AuthUiState> $this$update$iv;
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)email, (String)"email");
        Intrinsics.checkNotNullParameter((Object)password, (String)"password");
        if (StringsKt.isBlank((CharSequence)name) || StringsKt.isBlank((CharSequence)email) || StringsKt.isBlank((CharSequence)((CharSequence)password))) {
            $this$update$iv = this._uiState;
            while (!$this$update$iv.compareAndSet(prevValue$iv = $this$update$iv.getValue(), (Object)(nextValue$iv = AuthUiState.copy$default$165b62d1((AuthUiState)(password = (AuthUiState)prevValue$iv), false, "Completa todos los campos", null, null, false, null, null, null, null, 0, false, 2045)))) {
            }
            return;
        }
        if (!AuthFormValidation.isValidPassword((String)((Object)nextValue$iv))) {
            $this$update$iv = this._uiState;
            do {
                prevValue$iv = $this$update$iv.getValue();
                nextValue$iv = (AuthUiState)prevValue$iv;
            } while (!$this$update$iv.compareAndSet(prevValue$iv, (Object)(nextValue$iv = AuthUiState.copy$default$165b62d1(nextValue$iv, false, "La contrase\u00f1a debe tener al menos 7 caracteres", null, null, false, null, null, null, null, 0, false, 2045))));
            return;
        }
        if (!AuthFormValidation.isValidEmail((String)prevValue$iv)) {
            $this$update$iv = this._uiState;
            do {
                prevValue$iv = $this$update$iv.getValue();
                nextValue$iv = (AuthUiState)prevValue$iv;
                nextValue$iv = AuthUiState.copy$default$165b62d1(nextValue$iv, false, "Ingresa un correo v\u00e1lido", null, null, false, null, null, null, null, 0, false, 2045);
            } while (!$this$update$iv.compareAndSet((Object)var2_2, (Object)var3_3));
            return;
        }
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, (String)var1_1, (String)var2_2, (String)var3_3, null){
            private Object L$0;
            private AuthViewModel L$1$5f790d9c;
            private User L$2$5f790d9c;
            private int label;
            private /* synthetic */ AuthViewModel this$0;
            private /* synthetic */ String $name;
            private /* synthetic */ String $email;
            private /* synthetic */ String $password;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                this.$name = var2_2;
                this.$email = var3_3;
                this.$password = $password;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             * Could not resolve type clashes
             */
            public final Object invokeSuspend(Object $result) {
                var5_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        $this$update$iv /* !! */  = AuthViewModel.access$get_uiState$p(this.this$0);
                        while (!$this$update$iv /* !! */ .compareAndSet(prevValue$iv = $this$update$iv /* !! */ .getValue(), (Object)(nextValue$iv = AuthUiState.copy$default$165b62d1((AuthUiState)($result = (AuthUiState)prevValue$iv), true, null, null, null, false, null, null, null, null, 0, false, 2044)))) {
                        }
                        this.label = 1;
                        v0 = AuthViewModel.access$getRegisterUseCase$p(this.this$0).invoke-BWLJW6A(StringsKt.trim((CharSequence)this.$name).toString(), StringsKt.trim((CharSequence)this.$email).toString(), this.$password, (Continuation<? super Result<User>>)((Continuation)this));
                        if (v0 == var5_2) {
                            return var5_2;
                        }
                        ** GOTO lbl16
                    }
                    case 1: {
                        ResultKt.throwOnFailure((Object)nextValue$iv);
                        v0 = ((Result)nextValue$iv).unbox-impl();
lbl16:
                        // 2 sources

                        $this$update$iv /* !! */  = v0;
                        var3_5 = this.this$0;
                        if (!Result.isSuccess-impl((Object)$this$update$iv /* !! */ )) ** GOTO lbl39
                        user = (User)$this$update$iv /* !! */ ;
                        this.L$0 = $this$update$iv /* !! */ ;
                        this.L$1$5f790d9c = var3_5;
                        this.L$2$5f790d9c = user;
                        this.label = 2;
                        v1 = AuthViewModel.access$getAuthRepository$p(var3_5).getToken$72b156b5((ContinuationImpl)this);
                        if (v1 == var5_2) {
                            return var5_2;
                        }
                        ** GOTO lbl34
                    }
                    case 2: {
                        user = this.L$2$5f790d9c;
                        var3_5 = this.L$1$5f790d9c;
                        $this$update$iv /* !! */  = this.L$0;
                        ResultKt.throwOnFailure((Object)nextValue$iv);
                        v1 = nextValue$iv;
lbl34:
                        // 2 sources

                        if ((token = (String)v1) != null) {
                            AuthViewModel.access$getSessionManager$p(var3_5).onLoginSuccess(user, token);
                        }
                        $this$update$iv = AuthViewModel.access$get_uiState$p(var3_5);
                        while (!$this$update$iv.compareAndSet(prevValue$iv = $this$update$iv.getValue(), nextValue$iv = AuthUiState.copy$default$165b62d1((AuthUiState)(var5_2 = (AuthUiState)prevValue$iv), false, null, null, AuthNavEvent.RegisterSuccess.INSTANCE, false, null, null, null, null, 0, false, 2039))) {
                        }
lbl39:
                        // 2 sources

                        $this$update$iv = this.this$0;
                        v2 = Result.exceptionOrNull-impl((Object)$this$update$iv /* !! */ );
                        if (v2 != null) {
                            prevValue$iv = v2;
                            e = v2;
                            $this$update$iv = AuthViewModel.access$get_uiState$p($this$update$iv);
                            do {
                                prevValue$iv = $this$update$iv.getValue();
                                nextValue$iv = (AuthUiState)prevValue$iv;
                            } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv = AuthUiState.copy$default$165b62d1(nextValue$iv, false, ApiErrorPolicyKt.toUserFacingMessage((Throwable)e, "No se pudo crear la cuenta"), null, null, false, null, null, null, null, 0, false, 2045)));
                        }
                        $this$update$iv /* !! */  = AuthViewModel.access$get_uiState$p(this.this$0);
                        do {
                            prevValue$iv = $this$update$iv /* !! */ .getValue();
                            e = (AuthUiState)prevValue$iv;
                            nextValue$iv = AuthUiState.copy$default$165b62d1((AuthUiState)e, false, null, null, null, false, null, null, null, null, 0, false, 2046);
                        } while (!$this$update$iv /* !! */ .compareAndSet(prevValue$iv, (Object)var1_1));
                        return Unit.INSTANCE;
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
            private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                void var2_2;
                void var1_1;
                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (int)3, null);
    }

    /*
     * WARNING - void declaration
     */
    public final void requestPasswordCode(String email) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)email, (String)"email");
        if (StringsKt.isBlank((CharSequence)email)) {
            AuthUiState authUiState;
            void var2_2;
            MutableStateFlow<AuthUiState> $this$update$iv = this._uiState;
            do {
                Object prevValue$iv = $this$update$iv.getValue();
                authUiState = (AuthUiState)prevValue$iv;
                AuthUiState nextValue$iv = AuthUiState.copy$default$165b62d1(authUiState, false, "Ingresa tu email", null, null, false, null, null, null, null, 0, false, 2045);
            } while (!$this$update$iv.compareAndSet((Object)var2_2, (Object)authUiState));
            return;
        }
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, (String)var1_1, null){
            private int label;
            private /* synthetic */ AuthViewModel this$0;
            private /* synthetic */ String $email;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                this.$email = var2_2;
                super(2, (Continuation)var3_3);
            }

            /*
             * Unable to fully structure code
             * Could not resolve type clashes
             */
            public final Object invokeSuspend(Object $result) {
                var2_2 /* !! */  = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        $this$update$iv /* !! */  = AuthViewModel.access$get_uiState$p(this.this$0);
                        while (!$this$update$iv /* !! */ .compareAndSet(prevValue$iv = $this$update$iv /* !! */ .getValue(), (Object)(nextValue$iv = AuthUiState.copy$default$165b62d1(var4_4 = (AuthUiState)prevValue$iv, true, null, null, null, false, null, null, null, null, 0, false, 2044)))) {
                        }
                        this.label = 1;
                        v0 = AuthViewModel.access$getRequestPasswordCodeUseCase$p(this.this$0).invoke-gIAlu-s(StringsKt.trim((CharSequence)this.$email).toString(), (Continuation<? super Result<Unit>>)((Continuation)this));
                        if (v0 == var2_2 /* !! */ ) {
                            return var2_2 /* !! */ ;
                        }
                        ** GOTO lbl16
                    }
                    case 1: {
                        ResultKt.throwOnFailure((Object)$this$update$iv /* !! */ );
                        v0 = ((Result)$this$update$iv /* !! */ ).unbox-impl();
lbl16:
                        // 2 sources

                        $this$update$iv /* !! */  = v0;
                        var2_2 /* !! */  = this.this$0;
                        if (Result.isSuccess-impl((Object)$this$update$iv /* !! */ )) {
                            (Unit)$this$update$iv /* !! */ ;
                            $this$update$iv /* !! */  = AuthViewModel.access$get_uiState$p((AuthViewModel)var2_2 /* !! */ );
                            while (!$this$update$iv /* !! */ .compareAndSet(prevValue$iv = $this$update$iv /* !! */ .getValue(), nextValue$iv = AuthUiState.copy$default$165b62d1(var5_5 = (AuthUiState)prevValue$iv, false, null, RecoveryStep.CODE, null, false, null, null, null, null, 0, false, 2043))) {
                            }
                        }
                        $this$update$iv /* !! */  = this.this$0;
                        v1 = Result.exceptionOrNull-impl((Object)$this$update$iv /* !! */ );
                        if (v1 != null) {
                            prevValue$iv = v1;
                            e = v1;
                            $this$update$iv /* !! */  = AuthViewModel.access$get_uiState$p($this$update$iv /* !! */ );
                            do {
                                prevValue$iv = $this$update$iv /* !! */ .getValue();
                                $this$update$iv /* !! */  = (AuthUiState)prevValue$iv;
                                nextValue$iv = AuthUiState.copy$default$165b62d1((AuthUiState)$this$update$iv /* !! */ , false, ApiErrorPolicyKt.toUserFacingMessage((Throwable)e, "No se pudo enviar el c\u00f3digo"), null, null, false, null, null, null, null, 0, false, 2045);
                            } while (!$this$update$iv /* !! */ .compareAndSet(prevValue$iv, var2_2 /* !! */ ));
                        }
                        $this$update$iv /* !! */  = AuthViewModel.access$get_uiState$p(this.this$0);
                        while (!$this$update$iv /* !! */ .compareAndSet((Object)var3_3, (Object)(nextValue$iv = AuthUiState.copy$default$165b62d1((AuthUiState)(e = (AuthUiState)(prevValue$iv = $this$update$iv /* !! */ .getValue())), false, null, null, null, false, null, null, null, null, 0, false, 2046)))) {
                        }
                        return Unit.INSTANCE;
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
            private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                void var2_2;
                void var1_1;
                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (int)3, null);
    }

    /*
     * WARNING - void declaration
     */
    public final void restorePassword(String email, String code, String newPassword) {
        void var1_1;
        void var3_3;
        void var2_2;
        AuthUiState nextValue$iv;
        Object prevValue$iv;
        MutableStateFlow<AuthUiState> $this$update$iv;
        Intrinsics.checkNotNullParameter((Object)email, (String)"email");
        Intrinsics.checkNotNullParameter((Object)code, (String)"code");
        Intrinsics.checkNotNullParameter((Object)newPassword, (String)"newPassword");
        if (StringsKt.isBlank((CharSequence)code) || StringsKt.isBlank((CharSequence)((CharSequence)newPassword))) {
            $this$update$iv = this._uiState;
            while (!$this$update$iv.compareAndSet(prevValue$iv = $this$update$iv.getValue(), (Object)(nextValue$iv = AuthUiState.copy$default$165b62d1((AuthUiState)(newPassword = (AuthUiState)prevValue$iv), false, "Completa todos los campos", null, null, false, null, null, null, null, 0, false, 2045)))) {
            }
            return;
        }
        if (!AuthFormValidation.isValidPassword((String)((Object)nextValue$iv))) {
            $this$update$iv = this._uiState;
            do {
                prevValue$iv = $this$update$iv.getValue();
                nextValue$iv = (AuthUiState)prevValue$iv;
                nextValue$iv = AuthUiState.copy$default$165b62d1(nextValue$iv, false, "La contrase\u00f1a debe tener al menos 7 caracteres", null, null, false, null, null, null, null, 0, false, 2045);
            } while (!$this$update$iv.compareAndSet((Object)var2_2, (Object)var3_3));
            return;
        }
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, (String)var1_1, (String)var2_2, (String)var3_3, null){
            private int label;
            private /* synthetic */ AuthViewModel this$0;
            private /* synthetic */ String $email;
            private /* synthetic */ String $code;
            private /* synthetic */ String $newPassword;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                this.$email = var2_2;
                this.$code = var3_3;
                this.$newPassword = $newPassword;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             * Could not resolve type clashes
             */
            public final Object invokeSuspend(Object $result) {
                var2_2 /* !! */  = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        $this$update$iv /* !! */  = AuthViewModel.access$get_uiState$p(this.this$0);
                        while (!$this$update$iv /* !! */ .compareAndSet(prevValue$iv = $this$update$iv /* !! */ .getValue(), (Object)(nextValue$iv = AuthUiState.copy$default$165b62d1(var4_4 = (AuthUiState)prevValue$iv, true, null, null, null, false, null, null, null, null, 0, false, 2044)))) {
                        }
                        this.label = 1;
                        v0 = AuthViewModel.access$getRestorePasswordUseCase$p(this.this$0).invoke-BWLJW6A(StringsKt.trim((CharSequence)this.$email).toString(), StringsKt.trim((CharSequence)this.$code).toString(), this.$newPassword, (Continuation<? super Result<Unit>>)((Continuation)this));
                        if (v0 == var2_2 /* !! */ ) {
                            return var2_2 /* !! */ ;
                        }
                        ** GOTO lbl16
                    }
                    case 1: {
                        ResultKt.throwOnFailure((Object)$this$update$iv /* !! */ );
                        v0 = ((Result)$this$update$iv /* !! */ ).unbox-impl();
lbl16:
                        // 2 sources

                        $this$update$iv /* !! */  = v0;
                        var2_2 /* !! */  = this.this$0;
                        if (Result.isSuccess-impl((Object)$this$update$iv /* !! */ )) {
                            (Unit)$this$update$iv /* !! */ ;
                            $this$update$iv /* !! */  = AuthViewModel.access$get_uiState$p((AuthViewModel)var2_2 /* !! */ );
                            while (!$this$update$iv /* !! */ .compareAndSet(prevValue$iv = $this$update$iv /* !! */ .getValue(), nextValue$iv = AuthUiState.copy$default$165b62d1(var5_5 = (AuthUiState)prevValue$iv, false, null, RecoveryStep.SUCCESS, null, false, null, null, null, null, 0, false, 2043))) {
                            }
                        }
                        $this$update$iv /* !! */  = this.this$0;
                        v1 = Result.exceptionOrNull-impl((Object)$this$update$iv /* !! */ );
                        if (v1 != null) {
                            prevValue$iv = v1;
                            e = v1;
                            $this$update$iv /* !! */  = AuthViewModel.access$get_uiState$p($this$update$iv /* !! */ );
                            do {
                                prevValue$iv = $this$update$iv /* !! */ .getValue();
                                $this$update$iv /* !! */  = (AuthUiState)prevValue$iv;
                                nextValue$iv = AuthUiState.copy$default$165b62d1((AuthUiState)$this$update$iv /* !! */ , false, ApiErrorPolicyKt.toUserFacingMessage((Throwable)e, "No se pudo restaurar la contrase\u00f1a"), null, null, false, null, null, null, null, 0, false, 2045);
                            } while (!$this$update$iv /* !! */ .compareAndSet(prevValue$iv, var2_2 /* !! */ ));
                        }
                        $this$update$iv /* !! */  = AuthViewModel.access$get_uiState$p(this.this$0);
                        while (!$this$update$iv /* !! */ .compareAndSet((Object)var3_3, (Object)(nextValue$iv = AuthUiState.copy$default$165b62d1((AuthUiState)(e = (AuthUiState)(prevValue$iv = $this$update$iv /* !! */ .getValue())), false, null, null, null, false, null, null, null, null, 0, false, 2046)))) {
                        }
                        return Unit.INSTANCE;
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
            private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                void var2_2;
                void var1_1;
                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (int)3, null);
    }

    /*
     * WARNING - void declaration
     */
    public final void clearError() {
        void var3_3;
        void var2_2;
        MutableStateFlow<AuthUiState> $this$update$iv = this._uiState;
        do {
            Object prevValue$iv;
            AuthUiState state2;
            AuthUiState nextValue$iv;
            AuthUiState authUiState = nextValue$iv = (state2 = (AuthUiState)(prevValue$iv = $this$update$iv.getValue())).getError() == null ? state2 : AuthUiState.copy$default$165b62d1(state2, false, null, null, null, false, null, null, null, null, 0, false, 2045);
        } while (!$this$update$iv.compareAndSet((Object)var2_2, (Object)var3_3));
    }

    /*
     * WARNING - void declaration
     */
    public final void consumeNavigation() {
        AuthUiState authUiState;
        void var2_2;
        MutableStateFlow<AuthUiState> $this$update$iv = this._uiState;
        do {
            Object prevValue$iv = $this$update$iv.getValue();
            authUiState = (AuthUiState)prevValue$iv;
            AuthUiState nextValue$iv = AuthUiState.copy$default$165b62d1(authUiState, false, null, null, null, false, null, null, null, null, 0, false, 2039);
        } while (!$this$update$iv.compareAndSet((Object)var2_2, (Object)authUiState));
    }

    /*
     * WARNING - void declaration
     */
    public final void resetRecovery() {
        void var3_3;
        void var2_2;
        MutableStateFlow<AuthUiState> $this$update$iv = this._uiState;
        do {
            Object prevValue$iv = $this$update$iv.getValue();
            AuthUiState it = (AuthUiState)prevValue$iv;
            RecoveryStep recoveryStep = RecoveryStep.EMAIL;
            AuthUiState nextValue$iv = AuthUiState.copy$default$165b62d1(it, false, null, recoveryStep, null, false, null, null, null, null, 0, false, 2041);
        } while (!$this$update$iv.compareAndSet((Object)var2_2, (Object)var3_3));
    }

    private static final Unit deviceJson$lambda$0(JsonBuilder $this$Json) {
        JsonBuilder jsonBuilder;
        Intrinsics.checkNotNullParameter((Object)$this$Json, (String)"$this$Json");
        jsonBuilder.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ MutableStateFlow access$get_uiState$p(AuthViewModel $this) {
        return $this._uiState;
    }

    public static final /* synthetic */ LoginUseCase access$getLoginUseCase$p(AuthViewModel $this) {
        return $this.loginUseCase;
    }

    public static final /* synthetic */ AuthRepository access$getAuthRepository$p(AuthViewModel $this) {
        return $this.authRepository;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$setPendingLoginCredentials$p(AuthViewModel $this, Pair pair) {
        void var1_1;
        $this.pendingLoginCredentials = var1_1;
    }

    public static final /* synthetic */ SessionManager access$getSessionManager$p(AuthViewModel $this) {
        return $this.sessionManager;
    }

    public static final /* synthetic */ SavedAccountsManager access$getSavedAccountsManager$p(AuthViewModel $this) {
        return $this.savedAccountsManager;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ Object access$checkPremiumAfterLogin(AuthViewModel $this, Continuation $completion) {
        void var1_1;
        return $this.checkPremiumAfterLogin((Continuation<? super Unit>)var1_1);
    }

    public static final /* synthetic */ void access$finishLogin(AuthViewModel $this) {
        $this.finishLogin();
    }

    public static final /* synthetic */ Json access$getDeviceJson$p(AuthViewModel $this) {
        return $this.deviceJson;
    }

    public static final /* synthetic */ RegisterUseCase access$getRegisterUseCase$p(AuthViewModel $this) {
        return $this.registerUseCase;
    }

    public static final /* synthetic */ RequestPasswordCodeUseCase access$getRequestPasswordCodeUseCase$p(AuthViewModel $this) {
        return $this.requestPasswordCodeUseCase;
    }

    public static final /* synthetic */ RestorePasswordUseCase access$getRestorePasswordUseCase$p(AuthViewModel $this) {
        return $this.restorePasswordUseCase;
    }

    static {
        new Companion(0);
        $stable = 8;
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0007\u00a8\u0006\n"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/auth/AuthViewModel$Companion;", "", "<init>", "()V", "isValidEmail", "", "email", "", "isValidPassword", "password", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        private Companion() {
        }

        private static boolean isValidEmail(String email) {
            String string2;
            Intrinsics.checkNotNullParameter((Object)email, (String)"email");
            return AuthFormValidation.isValidEmail(string2);
        }

        private static boolean isValidPassword(String password) {
            String string2;
            Intrinsics.checkNotNullParameter((Object)password, (String)"password");
            return AuthFormValidation.isValidPassword(string2);
        }

        public /* synthetic */ Companion(byte by) {
            this();
        }
    }
}

