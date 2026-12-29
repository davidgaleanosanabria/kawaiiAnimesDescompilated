package com.darkdeveloper.kawaiianimes.ui.profile;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import co.touchlab.kermit.BaseLogger;
import co.touchlab.kermit.Logger;
import co.touchlab.kermit.Severity;
import com.darkdeveloper.kawaiianimes.data.remote.api.ApiErrorPolicyKt;
import com.darkdeveloper.kawaiianimes.data.session.LogoutReason;
import com.darkdeveloper.kawaiianimes.data.session.SessionManager;
import com.darkdeveloper.kawaiianimes.domain.model.PremiumSessionStatus;
import com.darkdeveloper.kawaiianimes.domain.model.ProfileAppearance;
import com.darkdeveloper.kawaiianimes.domain.model.User;
import com.darkdeveloper.kawaiianimes.domain.repository.AuthRepository;
import com.darkdeveloper.kawaiianimes.domain.repository.UserListsRepository;
import com.darkdeveloper.kawaiianimes.domain.usecase.auth.UpdateProfileUseCase;
import com.darkdeveloper.kawaiianimes.utils.AvatarStorage;
import com.darkdeveloper.kawaiianimes.utils.ImageProcessor;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.encoding.Base64;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: ProfileViewModel.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/ProfileViewModel.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0006\u0010\u001d\u001a\u00020\u001eJ\u0006\u0010\u001f\u001a\u00020\u001eJ\u0006\u0010 \u001a\u00020\u001eJ\u000e\u0010!\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020#J\u0006\u0010$\u001a\u00020\u001eJ\u000e\u0010%\u001a\u00020\u001e2\u0006\u0010&\u001a\u00020'J\u0006\u0010(\u001a\u00020\u001eJ\b\u0010)\u001a\u00020\u001eH\u0014J6\u0010-\u001a\u00020\u001e2\n\b\u0002\u0010.\u001a\u0004\u0018\u00010'2\n\b\u0002\u0010/\u001a\u0004\u0018\u00010'2\n\b\u0002\u00100\u001a\u0004\u0018\u00010'2\n\b\u0002\u00101\u001a\u0004\u0018\u00010'J\u0006\u00102\u001a\u00020\u001eJ\u0006\u00103\u001a\u00020\u001eJ\u000e\u00104\u001a\u00020\u001e2\u0006\u00105\u001a\u000206J\u001e\u00107\u001a\u00020\u001e2\u0006\u00108\u001a\u0002092\u0006\u0010:\u001a\u000206H\u0082@¢\u0006\u0002\u0010;J\u0006\u0010<\u001a\u00020\u001eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014R\u0017\u0010*\u001a\b\u0012\u0004\u0012\u00020+0\u0012¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u0014Ê\u0001\f\b>\u0012\b\b?\u0012\u0004\b\u0003\u0010\u0000¨\u0006="}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileViewModel;", "Landroidx/lifecycle/ViewModel;", "sessionManager", "Lcom/darkdeveloper/kawaiianimes/data/session/SessionManager;", "userListsRepository", "Lcom/darkdeveloper/kawaiianimes/domain/repository/UserListsRepository;", "updateProfileUseCase", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/auth/UpdateProfileUseCase;", "authRepository", "Lcom/darkdeveloper/kawaiianimes/domain/repository/AuthRepository;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/data/session/SessionManager;Lcom/darkdeveloper/kawaiianimes/domain/repository/UserListsRepository;Lcom/darkdeveloper/kawaiianimes/domain/usecase/auth/UpdateProfileUseCase;Lcom/darkdeveloper/kawaiianimes/domain/repository/AuthRepository;)V", "log", "Lco/touchlab/kermit/Logger;", "_editState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/darkdeveloper/kawaiianimes/ui/profile/EditState;", "editState", "Lkotlinx/coroutines/flow/StateFlow;", "getEditState", "()Lkotlinx/coroutines/flow/StateFlow;", "_premiumSession", "Lcom/darkdeveloper/kawaiianimes/ui/profile/PremiumSessionUiState;", "premiumSession", "getPremiumSession", "_appearanceState", "Lcom/darkdeveloper/kawaiianimes/ui/profile/AppearanceEditState;", "appearanceState", "getAppearanceState", "openAppearance", "", "refreshProfileAppearance", "closeAppearance", "saveAppearance", "appearance", "Lcom/darkdeveloper/kawaiianimes/domain/model/ProfileAppearance;", "refreshPremiumSession", "revokePremiumDevice", "deviceId", "", "activatePremiumHere", "onCleared", "uiState", "Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileUiState;", "getUiState", "updateProfile", "name", "email", "currentPassword", "password", "startEditing", "cancelEditing", "updateAvatar", "imageBytes", "", "saveAvatarLocally", "user", "Lcom/darkdeveloper/kawaiianimes/domain/model/User;", "bytes", "(Lcom/darkdeveloper/kawaiianimes/domain/model/User;[BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "logout", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nProfileViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProfileViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/ProfileViewModel\n+ 2 Logger.kt\nco/touchlab/kermit/Logger\n+ 3 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n+ 4 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,303:1\n102#2,2:304\n104#2:315\n102#2,2:316\n104#2:327\n133#2,2:338\n135#2:349\n71#2,2:350\n73#2:361\n102#2,2:362\n104#2:373\n31#3,9:306\n31#3,9:318\n31#3,9:340\n31#3,9:352\n31#3,9:364\n230#4,5:328\n230#4,5:333\n*S KotlinDebug\n*F\n+ 1 ProfileViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/ProfileViewModel\n*L\n140#1:304,2\n140#1:315\n145#1:316,2\n145#1:327\n230#1:338,2\n230#1:349\n233#1:350,2\n233#1:361\n275#1:362,2\n275#1:373\n140#1:306,9\n145#1:318,9\n230#1:340,9\n233#1:352,9\n275#1:364,9\n211#1:328,5\n215#1:333,5\n*E\n"})
public final class ProfileViewModel extends ViewModel {
    private final SessionManager sessionManager;
    private final UserListsRepository userListsRepository;
    private final UpdateProfileUseCase updateProfileUseCase;
    private final AuthRepository authRepository;
    private final Logger log;
    private final MutableStateFlow<EditState> _editState;
    private final StateFlow<EditState> editState;
    private final MutableStateFlow<PremiumSessionUiState> _premiumSession;
    private final StateFlow<PremiumSessionUiState> premiumSession;
    private final MutableStateFlow<AppearanceEditState> _appearanceState;
    private final StateFlow<AppearanceEditState> appearanceState;
    private final StateFlow<ProfileUiState> uiState;

    @JvmField
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.profile.ProfileViewModel$saveAvatarLocally$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ProfileViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/ProfileViewModel$saveAvatarLocally$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "ProfileViewModel.kt", l = {274}, nl = {275}, i = {0, 0}, s = {"L$0", "L$1"}, n = {"user", "bytes"}, m = "saveAvatarLocally", c = "com.darkdeveloper.kawaiianimes.ui.profile.ProfileViewModel", v = 2)
    static final class C04521 extends ContinuationImpl {
        User L$0$5f790d9c;
        Object L$1;
        /* synthetic */ Object result;
        int label;

        C04521(Continuation<? super C04521> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return ProfileViewModel.this.saveAvatarLocally(null, null, (Continuation) this);
        }
    }

    public ProfileViewModel(SessionManager sessionManager, UserListsRepository userListsRepository, UpdateProfileUseCase updateProfileUseCase, AuthRepository authRepository) {
        Intrinsics.checkNotNullParameter(sessionManager, "sessionManager");
        Intrinsics.checkNotNullParameter(userListsRepository, "userListsRepository");
        Intrinsics.checkNotNullParameter(updateProfileUseCase, "updateProfileUseCase");
        Intrinsics.checkNotNullParameter(authRepository, "authRepository");
        this.sessionManager = sessionManager;
        this.userListsRepository = userListsRepository;
        this.updateProfileUseCase = updateProfileUseCase;
        this.authRepository = authRepository;
        this.log = Logger.Companion.withTag("ProfileVM");
        this._editState = StateFlowKt.MutableStateFlow(new EditState(false, false, false, null, 15));
        this.editState = FlowKt.asStateFlow(this._editState);
        this._premiumSession = StateFlowKt.MutableStateFlow(new PremiumSessionUiState(null, false, null, 7));
        this.premiumSession = FlowKt.asStateFlow(this._premiumSession);
        this._appearanceState = StateFlowKt.MutableStateFlow(new AppearanceEditState(false, false, null, 7));
        this.appearanceState = FlowKt.asStateFlow(this._appearanceState);
        BaseLogger baseLogger = this.log;
        baseLogger.getTag();
        BaseLogger this_$iv$iv = baseLogger;
        this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Info);
        this.uiState = FlowKt.stateIn(FlowKt.combine(this.sessionManager.getSessionState(), this.userListsRepository.observeFavoritesWithAnime(), this.userListsRepository.observeWatchingWithAnime(), this.userListsRepository.observeViewsWithAnime(), this.userListsRepository.observeWatchLaterWithAnime(), new ProfileViewModel$uiState$1(null)), ViewModelKt.getViewModelScope(this), SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 5000L, 0L, 2, (Object) null), new ProfileUiState(null, false, true, 0, 0, 0, 0, null, null, null, null, false, null, 8187));
    }

    public final StateFlow<EditState> getEditState() {
        return this.editState;
    }

    public final StateFlow<PremiumSessionUiState> getPremiumSession() {
        return this.premiumSession;
    }

    public final StateFlow<AppearanceEditState> getAppearanceState() {
        return this.appearanceState;
    }

    public final void openAppearance() {
        if (this.sessionManager.getCurrentUser() == null) {
            return;
        }
        this._appearanceState.setValue(new AppearanceEditState(true, false, null, 6));
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.profile.ProfileViewModel$refreshProfileAppearance$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ProfileViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/ProfileViewModel$refreshProfileAppearance$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "ProfileViewModel.kt", l = {83}, nl = {84}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.profile.ProfileViewModel$refreshProfileAppearance$1", v = 2)
    static final class C04491 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;

        C04491(Continuation<? super C04491> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return ProfileViewModel.this.new C04491(continuation);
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
                    if (ProfileViewModel.this.sessionManager.validateSession(true, (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ProfileViewModel.this.sessionManager.showPremiumDeviceDialog();
            return Unit.INSTANCE;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final void refreshProfileAppearance() {
        if (this.sessionManager.getCurrentUser() == null) {
            return;
        }
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new C04491(null), 3, (Object) null);
    }

    public final void closeAppearance() {
        if (!((AppearanceEditState) this._appearanceState.getValue()).getSaving()) {
            this._appearanceState.setValue(new AppearanceEditState(false, false, null, 7));
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.profile.ProfileViewModel$saveAppearance$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ProfileViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/ProfileViewModel$saveAppearance$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "ProfileViewModel.kt", l = {96}, nl = {97}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.profile.ProfileViewModel$saveAppearance$1", v = 2)
    @SourceDebugExtension({"SMAP\nProfileViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProfileViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/ProfileViewModel$saveAppearance$1\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,303:1\n230#2,5:304\n230#2,5:309\n*S KotlinDebug\n*F\n+ 1 ProfileViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/ProfileViewModel$saveAppearance$1\n*L\n95#1:304,5\n100#1:309,5\n*E\n"})
    static final class C04511 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ ProfileAppearance $appearance;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04511(ProfileAppearance $appearance, Continuation<? super C04511> continuation) {
            super(2, continuation);
            this.$appearance = $appearance;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return ProfileViewModel.this.new C04511(this.$appearance, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Object objMo238updateAppearancegIAlus;
            Object prevValue$iv;
            Object nextValue$iv;
            Object prevValue$iv2;
            Object nextValue$iv2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    MutableStateFlow $this$update$iv = ProfileViewModel.this._appearanceState;
                    do {
                        prevValue$iv2 = $this$update$iv.getValue();
                        nextValue$iv2 = AppearanceEditState.copy$default$c7a2e3a((AppearanceEditState) prevValue$iv2, false, true, null, 1);
                    } while (!$this$update$iv.compareAndSet(prevValue$iv2, nextValue$iv2));
                    this.label = 1;
                    objMo238updateAppearancegIAlus = ProfileViewModel.this.authRepository.mo238updateAppearancegIAlus(this.$appearance, (Continuation) this);
                    if (objMo238updateAppearancegIAlus == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    objMo238updateAppearancegIAlus = ((Result) $result).unbox-impl();
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj = objMo238updateAppearancegIAlus;
            ProfileViewModel profileViewModel = ProfileViewModel.this;
            if (Result.isSuccess-impl(obj)) {
                User user = (User) obj;
                profileViewModel.sessionManager.updateCurrentUser(user);
                profileViewModel._appearanceState.setValue(new AppearanceEditState(false, false, null, 7));
            }
            ProfileViewModel profileViewModel2 = ProfileViewModel.this;
            Throwable error = Result.exceptionOrNull-impl(obj);
            if (error != null) {
                MutableStateFlow $this$update$iv2 = profileViewModel2._appearanceState;
                do {
                    prevValue$iv = $this$update$iv2.getValue();
                    nextValue$iv = AppearanceEditState.copy$default$c7a2e3a((AppearanceEditState) prevValue$iv, false, false, ApiErrorPolicyKt.toUserFacingMessage(error, "No se pudo guardar la apariencia"), 1);
                } while (!$this$update$iv2.compareAndSet(prevValue$iv, nextValue$iv));
            }
            return Unit.INSTANCE;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final void saveAppearance(ProfileAppearance appearance) {
        Intrinsics.checkNotNullParameter(appearance, "appearance");
        if (((AppearanceEditState) this._appearanceState.getValue()).getSaving()) {
            return;
        }
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new C04511(appearance, null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.profile.ProfileViewModel$refreshPremiumSession$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ProfileViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/ProfileViewModel$refreshPremiumSession$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "ProfileViewModel.kt", l = {110}, nl = {111}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.profile.ProfileViewModel$refreshPremiumSession$1", v = 2)
    @SourceDebugExtension({"SMAP\nProfileViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProfileViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/ProfileViewModel$refreshPremiumSession$1\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,303:1\n230#2,5:304\n230#2,5:310\n1#3:309\n*S KotlinDebug\n*F\n+ 1 ProfileViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/ProfileViewModel$refreshPremiumSession$1\n*L\n109#1:304,5\n112#1:310,5\n*E\n"})
    static final class C04481 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;

        C04481(Continuation<? super C04481> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return ProfileViewModel.this.new C04481(continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Object objMo250getPremiumSessionIoAF18A;
            Object prevValue$iv;
            Object nextValue$iv;
            Object prevValue$iv2;
            Object nextValue$iv2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    MutableStateFlow $this$update$iv = ProfileViewModel.this._premiumSession;
                    do {
                        prevValue$iv2 = $this$update$iv.getValue();
                        nextValue$iv2 = PremiumSessionUiState.copy$default$f98b6b6((PremiumSessionUiState) prevValue$iv2, null, true, null, 1);
                    } while (!$this$update$iv.compareAndSet(prevValue$iv2, nextValue$iv2));
                    this.label = 1;
                    objMo250getPremiumSessionIoAF18A = ProfileViewModel.this.authRepository.mo250getPremiumSessionIoAF18A((Continuation) this);
                    if (objMo250getPremiumSessionIoAF18A == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    objMo250getPremiumSessionIoAF18A = ((Result) $result).unbox-impl();
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj = objMo250getPremiumSessionIoAF18A;
            ProfileViewModel profileViewModel = ProfileViewModel.this;
            if (Result.isSuccess-impl(obj)) {
                PremiumSessionStatus it = (PremiumSessionStatus) obj;
                profileViewModel._premiumSession.setValue(new PremiumSessionUiState(it, false, null, 6));
            }
            ProfileViewModel profileViewModel2 = ProfileViewModel.this;
            Throwable error = Result.exceptionOrNull-impl(obj);
            if (error != null) {
                MutableStateFlow $this$update$iv2 = profileViewModel2._premiumSession;
                do {
                    prevValue$iv = $this$update$iv2.getValue();
                    nextValue$iv = PremiumSessionUiState.copy$default$f98b6b6((PremiumSessionUiState) prevValue$iv, null, false, ApiErrorPolicyKt.toUserFacingMessage(error, "No se pudo consultar Premium"), 1);
                } while (!$this$update$iv2.compareAndSet(prevValue$iv, nextValue$iv));
            }
            return Unit.INSTANCE;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final void refreshPremiumSession() {
        if (((PremiumSessionUiState) this._premiumSession.getValue()).getLoading()) {
            return;
        }
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new C04481(null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.profile.ProfileViewModel$revokePremiumDevice$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ProfileViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/ProfileViewModel$revokePremiumDevice$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "ProfileViewModel.kt", l = {121}, nl = {122}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.profile.ProfileViewModel$revokePremiumDevice$1", v = 2)
    @SourceDebugExtension({"SMAP\nProfileViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProfileViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/ProfileViewModel$revokePremiumDevice$1\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,303:1\n230#2,5:304\n230#2,5:310\n1#3:309\n*S KotlinDebug\n*F\n+ 1 ProfileViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/ProfileViewModel$revokePremiumDevice$1\n*L\n120#1:304,5\n123#1:310,5\n*E\n"})
    static final class C04501 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ String $deviceId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04501(String $deviceId, Continuation<? super C04501> continuation) {
            super(2, continuation);
            this.$deviceId = $deviceId;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return ProfileViewModel.this.new C04501(this.$deviceId, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Object objMo249revokePremiumDevicegIAlus;
            Object prevValue$iv;
            Object nextValue$iv;
            Object prevValue$iv2;
            Object nextValue$iv2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    MutableStateFlow $this$update$iv = ProfileViewModel.this._premiumSession;
                    do {
                        prevValue$iv2 = $this$update$iv.getValue();
                        nextValue$iv2 = PremiumSessionUiState.copy$default$f98b6b6((PremiumSessionUiState) prevValue$iv2, null, true, null, 1);
                    } while (!$this$update$iv.compareAndSet(prevValue$iv2, nextValue$iv2));
                    this.label = 1;
                    objMo249revokePremiumDevicegIAlus = ProfileViewModel.this.authRepository.mo249revokePremiumDevicegIAlus(this.$deviceId, (Continuation) this);
                    if (objMo249revokePremiumDevicegIAlus == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    objMo249revokePremiumDevicegIAlus = ((Result) $result).unbox-impl();
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj = objMo249revokePremiumDevicegIAlus;
            ProfileViewModel profileViewModel = ProfileViewModel.this;
            if (Result.isSuccess-impl(obj)) {
                PremiumSessionStatus it = (PremiumSessionStatus) obj;
                profileViewModel._premiumSession.setValue(new PremiumSessionUiState(it, false, null, 6));
            }
            ProfileViewModel profileViewModel2 = ProfileViewModel.this;
            Throwable error = Result.exceptionOrNull-impl(obj);
            if (error != null) {
                MutableStateFlow $this$update$iv2 = profileViewModel2._premiumSession;
                do {
                    prevValue$iv = $this$update$iv2.getValue();
                    nextValue$iv = PremiumSessionUiState.copy$default$f98b6b6((PremiumSessionUiState) prevValue$iv, null, false, ApiErrorPolicyKt.toUserFacingMessage(error, "No se pudo cerrar esa sesión"), 1);
                } while (!$this$update$iv2.compareAndSet(prevValue$iv, nextValue$iv));
            }
            return Unit.INSTANCE;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final void revokePremiumDevice(String deviceId) {
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        if (((PremiumSessionUiState) this._premiumSession.getValue()).getLoading()) {
            return;
        }
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new C04501(deviceId, null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.profile.ProfileViewModel$activatePremiumHere$1, reason: invalid class name */
    /* JADX INFO: compiled from: ProfileViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/ProfileViewModel$activatePremiumHere$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "ProfileViewModel.kt", l = {132}, nl = {133}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.profile.ProfileViewModel$activatePremiumHere$1", v = 2)
    @SourceDebugExtension({"SMAP\nProfileViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProfileViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/ProfileViewModel$activatePremiumHere$1\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,303:1\n230#2,5:304\n230#2,5:310\n1#3:309\n*S KotlinDebug\n*F\n+ 1 ProfileViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/ProfileViewModel$activatePremiumHere$1\n*L\n131#1:304,5\n134#1:310,5\n*E\n"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return ProfileViewModel.this.new AnonymousClass1(continuation);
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
                    MutableStateFlow $this$update$iv = ProfileViewModel.this._premiumSession;
                    do {
                        prevValue$iv2 = $this$update$iv.getValue();
                        nextValue$iv2 = PremiumSessionUiState.copy$default$f98b6b6((PremiumSessionUiState) prevValue$iv2, null, true, null, 1);
                    } while (!$this$update$iv.compareAndSet(prevValue$iv2, nextValue$iv2));
                    this.label = 1;
                    objMo251activatePremiumSessionIoAF18A = ProfileViewModel.this.authRepository.mo251activatePremiumSessionIoAF18A((Continuation) this);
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
            ProfileViewModel profileViewModel = ProfileViewModel.this;
            if (Result.isSuccess-impl(obj)) {
                PremiumSessionStatus it = (PremiumSessionStatus) obj;
                profileViewModel._premiumSession.setValue(new PremiumSessionUiState(it, false, null, 6));
            }
            ProfileViewModel profileViewModel2 = ProfileViewModel.this;
            Throwable error = Result.exceptionOrNull-impl(obj);
            if (error != null) {
                MutableStateFlow $this$update$iv2 = profileViewModel2._premiumSession;
                do {
                    prevValue$iv = $this$update$iv2.getValue();
                    nextValue$iv = PremiumSessionUiState.copy$default$f98b6b6((PremiumSessionUiState) prevValue$iv, null, false, ApiErrorPolicyKt.toUserFacingMessage(error, "No se pudo activar Premium"), 1);
                } while (!$this$update$iv2.compareAndSet(prevValue$iv, nextValue$iv));
            }
            return Unit.INSTANCE;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final void activatePremiumHere() {
        if (((PremiumSessionUiState) this._premiumSession.getValue()).getLoading()) {
            return;
        }
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(null), 3, (Object) null);
    }

    protected final void onCleared() {
        super.onCleared();
        BaseLogger baseLogger = this.log;
        baseLogger.getTag();
        BaseLogger this_$iv$iv = baseLogger;
        this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Info);
    }

    public final StateFlow<ProfileUiState> getUiState() {
        return this.uiState;
    }

    private static /* synthetic */ void updateProfile$default$614b5098(ProfileViewModel profileViewModel, String str, String str2, String str3, String str4, int i) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        if ((i & 8) != 0) {
            str4 = null;
        }
        profileViewModel.updateProfile(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.profile.ProfileViewModel$updateProfile$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ProfileViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/ProfileViewModel$updateProfile$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "ProfileViewModel.kt", l = {190}, nl = {195}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.profile.ProfileViewModel$updateProfile$1", v = 2)
    @SourceDebugExtension({"SMAP\nProfileViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProfileViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/ProfileViewModel$updateProfile$1\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,303:1\n230#2,5:304\n230#2,5:309\n230#2,5:314\n*S KotlinDebug\n*F\n+ 1 ProfileViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/ProfileViewModel$updateProfile$1\n*L\n189#1:304,5\n197#1:309,5\n200#1:314,5\n*E\n"})
    static final class C04531 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ String $name;
        private /* synthetic */ String $email;
        private /* synthetic */ String $currentPassword;
        private /* synthetic */ String $password;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04531(String $name, String $email, String $currentPassword, String $password, Continuation<? super C04531> continuation) {
            super(2, continuation);
            this.$name = $name;
            this.$email = $email;
            this.$currentPassword = $currentPassword;
            this.$password = $password;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return ProfileViewModel.this.new C04531(this.$name, this.$email, this.$currentPassword, this.$password, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Object objM661invokehUnOzRk$default$c88947f;
            Object prevValue$iv;
            Object nextValue$iv;
            Object prevValue$iv2;
            Object nextValue$iv2;
            Object prevValue$iv3;
            Object nextValue$iv3;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    MutableStateFlow $this$update$iv = ProfileViewModel.this._editState;
                    do {
                        prevValue$iv3 = $this$update$iv.getValue();
                        nextValue$iv3 = EditState.copy$default$7ee5c004((EditState) prevValue$iv3, false, true, false, null, 5);
                    } while (!$this$update$iv.compareAndSet(prevValue$iv3, nextValue$iv3));
                    this.label = 1;
                    objM661invokehUnOzRk$default$c88947f = UpdateProfileUseCase.m661invokehUnOzRk$default$c88947f(ProfileViewModel.this.updateProfileUseCase, this.$name, this.$email, this.$currentPassword, this.$password, null, (Continuation) this, 16);
                    if (objM661invokehUnOzRk$default$c88947f == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    objM661invokehUnOzRk$default$c88947f = ((Result) $result).unbox-impl();
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj = objM661invokehUnOzRk$default$c88947f;
            ProfileViewModel profileViewModel = ProfileViewModel.this;
            if (Result.isSuccess-impl(obj)) {
                User user = (User) obj;
                profileViewModel.sessionManager.updateCurrentUser(user);
                MutableStateFlow $this$update$iv2 = profileViewModel._editState;
                do {
                    prevValue$iv2 = $this$update$iv2.getValue();
                    nextValue$iv2 = EditState.copy$default$7ee5c004((EditState) prevValue$iv2, false, false, false, null, 12);
                } while (!$this$update$iv2.compareAndSet(prevValue$iv2, nextValue$iv2));
            }
            ProfileViewModel profileViewModel2 = ProfileViewModel.this;
            Throwable e = Result.exceptionOrNull-impl(obj);
            if (e != null) {
                MutableStateFlow $this$update$iv3 = profileViewModel2._editState;
                do {
                    prevValue$iv = $this$update$iv3.getValue();
                    nextValue$iv = EditState.copy$default$7ee5c004((EditState) prevValue$iv, false, false, false, ApiErrorPolicyKt.toUserFacingMessage(e, "No se pudo actualizar el perfil"), 5);
                } while (!$this$update$iv3.compareAndSet(prevValue$iv, nextValue$iv));
            }
            return Unit.INSTANCE;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final void updateProfile(String name, String email, String currentPassword, String password) {
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new C04531(name, email, currentPassword, password, null), 3, (Object) null);
    }

    public final void startEditing() {
        Object prevValue$iv;
        Object nextValue$iv;
        MutableStateFlow<EditState> mutableStateFlow = this._editState;
        do {
            prevValue$iv = mutableStateFlow.getValue();
            nextValue$iv = EditState.copy$default$7ee5c004((EditState) prevValue$iv, true, false, false, null, 6);
        } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
    }

    public final void cancelEditing() {
        Object prevValue$iv;
        Object nextValue$iv;
        MutableStateFlow<EditState> mutableStateFlow = this._editState;
        do {
            prevValue$iv = mutableStateFlow.getValue();
            nextValue$iv = EditState.copy$default$7ee5c004((EditState) prevValue$iv, false, false, false, null, 6);
        } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
    }

    public final void updateAvatar(byte[] imageBytes) {
        Intrinsics.checkNotNullParameter(imageBytes, "imageBytes");
        User currentUser = this.sessionManager.getCurrentUser();
        if (currentUser == null) {
            BaseLogger baseLogger = this.log;
            baseLogger.getTag();
            BaseLogger this_$iv$iv = baseLogger;
            this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Warn);
            return;
        }
        BaseLogger baseLogger2 = this.log;
        baseLogger2.getTag();
        BaseLogger this_$iv$iv2 = baseLogger2;
        if (this_$iv$iv2.getConfig().getMinSeverity().compareTo(Severity.Debug) <= 0) {
            String str = "updateAvatar: received " + imageBytes.length + " bytes, userId=" + currentUser.getId() + ", premium=" + currentUser.isPremium();
        }
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass3(imageBytes, currentUser, null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.profile.ProfileViewModel$updateAvatar$3, reason: invalid class name */
    /* JADX INFO: compiled from: ProfileViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/ProfileViewModel$updateAvatar$3.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "ProfileViewModel.kt", l = {246, 254, 267}, nl = {247, 255, 268}, i = {0, 0, 1, 1, 1, 2}, s = {"L$0", "L$1", "L$0", "L$1", "L$4", "L$0"}, n = {"processedBytes", "base64", "processedBytes", "base64", "e", "processedBytes"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.profile.ProfileViewModel$updateAvatar$3", v = 2)
    @SourceDebugExtension({"SMAP\nProfileViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProfileViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/ProfileViewModel$updateAvatar$3\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n+ 3 Logger.kt\nco/touchlab/kermit/Logger\n+ 4 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n*L\n1#1,303:1\n230#2,5:304\n230#2,5:345\n230#2,5:362\n230#2,5:379\n71#3,2:309\n73#3:320\n71#3,2:321\n73#3:332\n102#3,2:333\n104#3:344\n133#3,2:350\n135#3:361\n71#3,2:367\n73#3:378\n31#4,9:311\n31#4,9:323\n31#4,9:335\n31#4,9:352\n31#4,9:369\n*S KotlinDebug\n*F\n+ 1 ProfileViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/ProfileViewModel$updateAvatar$3\n*L\n235#1:304,5\n250#1:345,5\n255#1:362,5\n268#1:379,5\n239#1:309,2\n239#1:320\n245#1:321,2\n245#1:332\n248#1:333,2\n248#1:344\n253#1:350,2\n253#1:361\n266#1:367,2\n266#1:378\n239#1:311,9\n245#1:323,9\n248#1:335,9\n253#1:352,9\n266#1:369,9\n*E\n"})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private Object L$0;
        private Object L$1;
        private Object L$2;
        private ProfileViewModel L$3$5f790d9c;
        private Object L$4;
        private int label;
        private /* synthetic */ byte[] $imageBytes;
        private /* synthetic */ User $currentUser;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(byte[] $imageBytes, User $currentUser, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$imageBytes = $imageBytes;
            this.$currentUser = $currentUser;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return ProfileViewModel.this.new AnonymousClass3(this.$imageBytes, this.$currentUser, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0158  */
        /* JADX WARN: Code duplicated, block: B:24:0x018b  */
        /* JADX WARN: Code duplicated, block: B:30:0x01df  */
        /* JADX WARN: Code duplicated, block: B:32:0x0243  */
        public final Object invokeSuspend(Object $result) {
            Throwable e;
            ProfileViewModel profileViewModel;
            Object obj;
            String base64;
            byte[] processedBytes;
            Object objM661invokehUnOzRk$default$c88947f;
            MutableStateFlow $this$update$iv;
            Object prevValue$iv;
            Object nextValue$iv;
            MutableStateFlow $this$update$iv2;
            Object prevValue$iv2;
            Object nextValue$iv2;
            ProfileViewModel profileViewModel2;
            User user;
            Throwable th;
            User user2;
            BaseLogger this_$iv$iv;
            MutableStateFlow $this$update$iv3;
            Object prevValue$iv3;
            Object nextValue$iv3;
            Object prevValue$iv4;
            Object nextValue$iv4;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    MutableStateFlow $this$update$iv4 = ProfileViewModel.this._editState;
                    do {
                        prevValue$iv4 = $this$update$iv4.getValue();
                        nextValue$iv4 = EditState.copy$default$7ee5c004((EditState) prevValue$iv4, false, false, true, null, 3);
                    } while (!$this$update$iv4.compareAndSet(prevValue$iv4, nextValue$iv4));
                    processedBytes = ImageProcessor.resizeAndCompress$default$e9c9bcb(ImageProcessor.INSTANCE, this.$imageBytes, 0, 0, 6);
                    BaseLogger baseLogger = ProfileViewModel.this.log;
                    byte[] bArr = this.$imageBytes;
                    baseLogger.getTag();
                    BaseLogger this_$iv$iv2 = baseLogger;
                    if (this_$iv$iv2.getConfig().getMinSeverity().compareTo(Severity.Debug) <= 0) {
                        String str = "resizeAndCompress: " + bArr.length + " → " + processedBytes.length + " bytes";
                    }
                    if (this.$currentUser.isPremium() <= 0) {
                        BaseLogger baseLogger2 = ProfileViewModel.this.log;
                        baseLogger2.getTag();
                        BaseLogger this_$iv$iv3 = baseLogger2;
                        this_$iv$iv3.getConfig().getMinSeverity().compareTo(Severity.Debug);
                        this.L$0 = SpillingKt.nullOutSpilledVariable(processedBytes);
                        this.label = 3;
                        if (ProfileViewModel.this.saveAvatarLocally(this.$currentUser, processedBytes, (Continuation) this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        $this$update$iv = ProfileViewModel.this._editState;
                        do {
                            prevValue$iv = $this$update$iv.getValue();
                            nextValue$iv = EditState.copy$default$7ee5c004((EditState) prevValue$iv, false, false, false, null, 11);
                        } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
                        return Unit.INSTANCE;
                    }
                    base64 = "data:image/webp;base64," + Base64.encode$default(Base64.Default, processedBytes, 0, 0, 6, (Object) null);
                    BaseLogger baseLogger3 = ProfileViewModel.this.log;
                    baseLogger3.getTag();
                    BaseLogger this_$iv$iv4 = baseLogger3;
                    if (this_$iv$iv4.getConfig().getMinSeverity().compareTo(Severity.Debug) <= 0) {
                        String str2 = "Premium upload: base64 length=" + base64.length();
                    }
                    this.L$0 = processedBytes;
                    this.L$1 = SpillingKt.nullOutSpilledVariable(base64);
                    this.label = 1;
                    objM661invokehUnOzRk$default$c88947f = UpdateProfileUseCase.m661invokehUnOzRk$default$c88947f(ProfileViewModel.this.updateProfileUseCase, null, null, null, null, base64, (Continuation) this, 15);
                    if (objM661invokehUnOzRk$default$c88947f == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj = objM661invokehUnOzRk$default$c88947f;
                    profileViewModel2 = ProfileViewModel.this;
                    if (Result.isSuccess-impl(obj)) {
                        user2 = (User) obj;
                        BaseLogger baseLogger4 = profileViewModel2.log;
                        baseLogger4.getTag();
                        this_$iv$iv = baseLogger4;
                        if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Info) <= 0) {
                            String str3 = "Premium upload SUCCESS: avatar=" + user2.getAvatar();
                        }
                        profileViewModel2.sessionManager.updateCurrentUser(user2);
                        $this$update$iv3 = profileViewModel2._editState;
                        do {
                            prevValue$iv3 = $this$update$iv3.getValue();
                            nextValue$iv3 = EditState.copy$default$7ee5c004((EditState) prevValue$iv3, false, false, false, null, 11);
                        } while (!$this$update$iv3.compareAndSet(prevValue$iv3, nextValue$iv3));
                    }
                    profileViewModel = ProfileViewModel.this;
                    user = this.$currentUser;
                    th = Result.exceptionOrNull-impl(obj);
                    if (th != null) {
                        e = th;
                        BaseLogger baseLogger5 = profileViewModel.log;
                        baseLogger5.getTag();
                        BaseLogger this_$iv$iv5 = baseLogger5;
                        this_$iv$iv5.getConfig().getMinSeverity().compareTo(Severity.Warn);
                        this.L$0 = SpillingKt.nullOutSpilledVariable(processedBytes);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(base64);
                        this.L$2 = obj;
                        this.L$3$5f790d9c = profileViewModel;
                        this.L$4 = e;
                        this.label = 2;
                        if (profileViewModel.saveAvatarLocally(user, processedBytes, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        $this$update$iv2 = profileViewModel._editState;
                        do {
                            prevValue$iv2 = $this$update$iv2.getValue();
                            nextValue$iv2 = EditState.copy$default$7ee5c004((EditState) prevValue$iv2, false, false, false, ApiErrorPolicyKt.toUserFacingMessage(e, "El avatar se guardó localmente, pero no pudo subirse"), 3);
                        } while (!$this$update$iv2.compareAndSet(prevValue$iv2, nextValue$iv2));
                    }
                    Result.box-impl(obj);
                    return Unit.INSTANCE;
                case 1:
                    base64 = (String) this.L$1;
                    processedBytes = (byte[]) this.L$0;
                    ResultKt.throwOnFailure($result);
                    objM661invokehUnOzRk$default$c88947f = ((Result) $result).unbox-impl();
                    obj = objM661invokehUnOzRk$default$c88947f;
                    profileViewModel2 = ProfileViewModel.this;
                    if (Result.isSuccess-impl(obj)) {
                        user2 = (User) obj;
                        BaseLogger baseLogger6 = profileViewModel2.log;
                        baseLogger6.getTag();
                        this_$iv$iv = baseLogger6;
                        if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Info) <= 0) {
                            String str4 = "Premium upload SUCCESS: avatar=" + user2.getAvatar();
                        }
                        profileViewModel2.sessionManager.updateCurrentUser(user2);
                        $this$update$iv3 = profileViewModel2._editState;
                        do {
                            prevValue$iv3 = $this$update$iv3.getValue();
                            nextValue$iv3 = EditState.copy$default$7ee5c004((EditState) prevValue$iv3, false, false, false, null, 11);
                        } while (!$this$update$iv3.compareAndSet(prevValue$iv3, nextValue$iv3));
                    }
                    profileViewModel = ProfileViewModel.this;
                    user = this.$currentUser;
                    th = Result.exceptionOrNull-impl(obj);
                    if (th != null) {
                        e = th;
                        BaseLogger baseLogger7 = profileViewModel.log;
                        baseLogger7.getTag();
                        BaseLogger this_$iv$iv6 = baseLogger7;
                        this_$iv$iv6.getConfig().getMinSeverity().compareTo(Severity.Warn);
                        this.L$0 = SpillingKt.nullOutSpilledVariable(processedBytes);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(base64);
                        this.L$2 = obj;
                        this.L$3$5f790d9c = profileViewModel;
                        this.L$4 = e;
                        this.label = 2;
                        if (profileViewModel.saveAvatarLocally(user, processedBytes, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        $this$update$iv2 = profileViewModel._editState;
                        do {
                            prevValue$iv2 = $this$update$iv2.getValue();
                            nextValue$iv2 = EditState.copy$default$7ee5c004((EditState) prevValue$iv2, false, false, false, ApiErrorPolicyKt.toUserFacingMessage(e, "El avatar se guardó localmente, pero no pudo subirse"), 3);
                        } while (!$this$update$iv2.compareAndSet(prevValue$iv2, nextValue$iv2));
                    }
                    Result.box-impl(obj);
                    return Unit.INSTANCE;
                case 2:
                    e = (Throwable) this.L$4;
                    profileViewModel = this.L$3$5f790d9c;
                    obj = this.L$2;
                    ResultKt.throwOnFailure($result);
                    $this$update$iv2 = profileViewModel._editState;
                    do {
                        prevValue$iv2 = $this$update$iv2.getValue();
                        nextValue$iv2 = EditState.copy$default$7ee5c004((EditState) prevValue$iv2, false, false, false, ApiErrorPolicyKt.toUserFacingMessage(e, "El avatar se guardó localmente, pero no pudo subirse"), 3);
                    } while (!$this$update$iv2.compareAndSet(prevValue$iv2, nextValue$iv2));
                    Result.box-impl(obj);
                    return Unit.INSTANCE;
                case 3:
                    ResultKt.throwOnFailure($result);
                    $this$update$iv = ProfileViewModel.this._editState;
                    do {
                        prevValue$iv = $this$update$iv.getValue();
                        nextValue$iv = EditState.copy$default$7ee5c004((EditState) prevValue$iv, false, false, false, null, 11);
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

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    public final Object saveAvatarLocally(User user, byte[] bytes, Continuation<? super Unit> continuation) {
        C04521 c04521;
        Object objSaveAvatar$502fdd4b$4b9c646e;
        if (continuation instanceof C04521) {
            C04521 c04522 = (C04521) continuation;
            c04521 = c04522;
            if ((c04522.label & Integer.MIN_VALUE) != 0) {
                c04521.label -= Integer.MIN_VALUE;
            } else {
                c04521 = new C04521(continuation);
            }
        } else {
            c04521 = new C04521(continuation);
        }
        Object $result = c04521.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c04521.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                AvatarStorage avatarStorage = AvatarStorage.INSTANCE;
                int id = user.getId();
                c04521.L$0$5f790d9c = user;
                c04521.L$1 = bytes;
                c04521.label = 1;
                objSaveAvatar$502fdd4b$4b9c646e = avatarStorage.saveAvatar$502fdd4b$4b9c646e(id, bytes);
                if (objSaveAvatar$502fdd4b$4b9c646e == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                bytes = (byte[]) c04521.L$1;
                user = c04521.L$0$5f790d9c;
                ResultKt.throwOnFailure($result);
                objSaveAvatar$502fdd4b$4b9c646e = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        String localPath = (String) objSaveAvatar$502fdd4b$4b9c646e;
        BaseLogger baseLogger = this.log;
        baseLogger.getTag();
        BaseLogger this_$iv$iv = baseLogger;
        if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Info) <= 0) {
            String str = "Saved locally: " + localPath + " (" + bytes.length + " bytes)";
        }
        User updatedUser = User.copy$default$5a04726d(user, 0, null, null, localPath, 0, 0, null, null, 247);
        this.sessionManager.updateCurrentUserLocally(updatedUser);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.profile.ProfileViewModel$logout$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ProfileViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/ProfileViewModel$logout$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "ProfileViewModel.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.profile.ProfileViewModel$logout$1", v = 2)
    static final class C04471 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;

        C04471(Continuation<? super C04471> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return ProfileViewModel.this.new C04471(continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            ResultKt.throwOnFailure($result);
            ProfileViewModel.this.sessionManager.forceLogout(LogoutReason.USER_INITIATED);
            return Unit.INSTANCE;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final void logout() {
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new C04471(null), 3, (Object) null);
    }
}
