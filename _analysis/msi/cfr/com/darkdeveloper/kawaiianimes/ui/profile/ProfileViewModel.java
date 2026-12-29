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
 *  kotlin.Metadata
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.coroutines.jvm.internal.SpillingKt
 *  kotlin.io.encoding.Base64
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function6
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.flow.Flow
 *  kotlinx.coroutines.flow.FlowKt
 *  kotlinx.coroutines.flow.MutableStateFlow
 *  kotlinx.coroutines.flow.SharingStarted
 *  kotlinx.coroutines.flow.SharingStarted$Companion
 *  kotlinx.coroutines.flow.StateFlow
 *  kotlinx.coroutines.flow.StateFlowKt
 */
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
import com.darkdeveloper.kawaiianimes.data.session.SessionState;
import com.darkdeveloper.kawaiianimes.domain.model.PremiumSessionStatus;
import com.darkdeveloper.kawaiianimes.domain.model.ProfileAnimeItem;
import com.darkdeveloper.kawaiianimes.domain.model.ProfileAppearance;
import com.darkdeveloper.kawaiianimes.domain.model.User;
import com.darkdeveloper.kawaiianimes.domain.repository.AuthRepository;
import com.darkdeveloper.kawaiianimes.domain.repository.UserListsRepository;
import com.darkdeveloper.kawaiianimes.domain.usecase.auth.UpdateProfileUseCase;
import com.darkdeveloper.kawaiianimes.ui.profile.AppearanceEditState;
import com.darkdeveloper.kawaiianimes.ui.profile.EditState;
import com.darkdeveloper.kawaiianimes.ui.profile.PremiumSessionUiState;
import com.darkdeveloper.kawaiianimes.ui.profile.ProfileUiState;
import com.darkdeveloper.kawaiianimes.ui.profile.ProfileViewModel;
import com.darkdeveloper.kawaiianimes.utils.AvatarStorage;
import com.darkdeveloper.kawaiianimes.utils.ImageProcessor;
import java.lang.runtime.SwitchBootstraps;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.io.encoding.Base64;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0004\b\n\u0010\u000bJ\u0006\u0010\u001d\u001a\u00020\u001eJ\u0006\u0010\u001f\u001a\u00020\u001eJ\u0006\u0010 \u001a\u00020\u001eJ\u000e\u0010!\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020#J\u0006\u0010$\u001a\u00020\u001eJ\u000e\u0010%\u001a\u00020\u001e2\u0006\u0010&\u001a\u00020'J\u0006\u0010(\u001a\u00020\u001eJ\b\u0010)\u001a\u00020\u001eH\u0014J6\u0010-\u001a\u00020\u001e2\n\b\u0002\u0010.\u001a\u0004\u0018\u00010'2\n\b\u0002\u0010/\u001a\u0004\u0018\u00010'2\n\b\u0002\u00100\u001a\u0004\u0018\u00010'2\n\b\u0002\u00101\u001a\u0004\u0018\u00010'J\u0006\u00102\u001a\u00020\u001eJ\u0006\u00103\u001a\u00020\u001eJ\u000e\u00104\u001a\u00020\u001e2\u0006\u00105\u001a\u000206J\u001e\u00107\u001a\u00020\u001e2\u0006\u00108\u001a\u0002092\u0006\u0010:\u001a\u000206H\u0082@\u00a2\u0006\u0002\u0010;J\u0006\u0010<\u001a\u00020\u001eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u0012\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0012\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0012\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014R\u0017\u0010*\u001a\b\u0012\u0004\u0012\u00020+0\u0012\u00a2\u0006\b\n\u0000\u001a\u0004\b,\u0010\u0014\u00ca\u0001\f\b>\u0012\b\b?\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006="}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileViewModel;", "Landroidx/lifecycle/ViewModel;", "sessionManager", "Lcom/darkdeveloper/kawaiianimes/data/session/SessionManager;", "userListsRepository", "Lcom/darkdeveloper/kawaiianimes/domain/repository/UserListsRepository;", "updateProfileUseCase", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/auth/UpdateProfileUseCase;", "authRepository", "Lcom/darkdeveloper/kawaiianimes/domain/repository/AuthRepository;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/data/session/SessionManager;Lcom/darkdeveloper/kawaiianimes/domain/repository/UserListsRepository;Lcom/darkdeveloper/kawaiianimes/domain/usecase/auth/UpdateProfileUseCase;Lcom/darkdeveloper/kawaiianimes/domain/repository/AuthRepository;)V", "log", "Lco/touchlab/kermit/Logger;", "_editState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/darkdeveloper/kawaiianimes/ui/profile/EditState;", "editState", "Lkotlinx/coroutines/flow/StateFlow;", "getEditState", "()Lkotlinx/coroutines/flow/StateFlow;", "_premiumSession", "Lcom/darkdeveloper/kawaiianimes/ui/profile/PremiumSessionUiState;", "premiumSession", "getPremiumSession", "_appearanceState", "Lcom/darkdeveloper/kawaiianimes/ui/profile/AppearanceEditState;", "appearanceState", "getAppearanceState", "openAppearance", "", "refreshProfileAppearance", "closeAppearance", "saveAppearance", "appearance", "Lcom/darkdeveloper/kawaiianimes/domain/model/ProfileAppearance;", "refreshPremiumSession", "revokePremiumDevice", "deviceId", "", "activatePremiumHere", "onCleared", "uiState", "Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileUiState;", "getUiState", "updateProfile", "name", "email", "currentPassword", "password", "startEditing", "cancelEditing", "updateAvatar", "imageBytes", "", "saveAvatarLocally", "user", "Lcom/darkdeveloper/kawaiianimes/domain/model/User;", "bytes", "(Lcom/darkdeveloper/kawaiianimes/domain/model/User;[BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "logout", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
@SourceDebugExtension(value={"SMAP\nProfileViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProfileViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/ProfileViewModel\n+ 2 Logger.kt\nco/touchlab/kermit/Logger\n+ 3 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n+ 4 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,303:1\n102#2,2:304\n104#2:315\n102#2,2:316\n104#2:327\n133#2,2:338\n135#2:349\n71#2,2:350\n73#2:361\n102#2,2:362\n104#2:373\n31#3,9:306\n31#3,9:318\n31#3,9:340\n31#3,9:352\n31#3,9:364\n230#4,5:328\n230#4,5:333\n*S KotlinDebug\n*F\n+ 1 ProfileViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/ProfileViewModel\n*L\n140#1:304,2\n140#1:315\n145#1:316,2\n145#1:327\n230#1:338,2\n230#1:349\n233#1:350,2\n233#1:361\n275#1:362,2\n275#1:373\n140#1:306,9\n145#1:318,9\n230#1:340,9\n233#1:352,9\n275#1:364,9\n211#1:328,5\n215#1:333,5\n*E\n"})
public final class ProfileViewModel
extends ViewModel {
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

    /*
     * WARNING - void declaration
     */
    public ProfileViewModel(SessionManager sessionManager, UserListsRepository userListsRepository, UpdateProfileUseCase updateProfileUseCase, AuthRepository authRepository) {
        void var2_2;
        void var1_1;
        void var3_3;
        Intrinsics.checkNotNullParameter((Object)sessionManager, (String)"sessionManager");
        Intrinsics.checkNotNullParameter((Object)userListsRepository, (String)"userListsRepository");
        Intrinsics.checkNotNullParameter((Object)updateProfileUseCase, (String)"updateProfileUseCase");
        Intrinsics.checkNotNullParameter((Object)authRepository, (String)"authRepository");
        this.sessionManager = sessionManager;
        this.userListsRepository = userListsRepository;
        this.updateProfileUseCase = var3_3;
        this.authRepository = authRepository;
        this.log = Logger.Companion.withTag("ProfileVM");
        this._editState = StateFlowKt.MutableStateFlow((Object)new EditState(false, false, false, null, 15));
        this.editState = FlowKt.asStateFlow(this._editState);
        this._premiumSession = StateFlowKt.MutableStateFlow((Object)new PremiumSessionUiState(null, false, null, 7));
        this.premiumSession = FlowKt.asStateFlow(this._premiumSession);
        this._appearanceState = StateFlowKt.MutableStateFlow((Object)new AppearanceEditState(false, false, null, 7));
        this.appearanceState = FlowKt.asStateFlow(this._appearanceState);
        Logger $this$iv = this.log;
        $this$iv.getTag();
        $this$iv = (BaseLogger)$this$iv;
        Severity severity$iv$iv = Severity.Info;
        var1_1.getConfig().getMinSeverity().compareTo((Enum)var2_2);
        this.uiState = FlowKt.stateIn((Flow)FlowKt.combine((Flow)((Flow)this.sessionManager.getSessionState()), this.userListsRepository.observeFavoritesWithAnime(), this.userListsRepository.observeWatchingWithAnime(), this.userListsRepository.observeViewsWithAnime(), this.userListsRepository.observeWatchLaterWithAnime(), (Function6)((Function6)new Function6<SessionState, List<? extends ProfileAnimeItem>, List<? extends ProfileAnimeItem>, List<? extends ProfileAnimeItem>, List<? extends ProfileAnimeItem>, Continuation<? super ProfileUiState>, Object>(null){
            private int label;
            private /* synthetic */ SessionState L$0$5f790d9c;
            private /* synthetic */ Object L$1;
            private /* synthetic */ Object L$2;
            private /* synthetic */ Object L$3;
            private /* synthetic */ Object L$4;
            {
                void var1_1;
            }

            /*
             * WARNING - void declaration
             */
            public final Object invokeSuspend(Object $result) {
                void session;
                void var1_1;
                SessionState sessionState = this.L$0$5f790d9c;
                List list = (List)this.L$1;
                List list2 = (List)this.L$2;
                List list3 = (List)this.L$3;
                List list4 = (List)this.L$4;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                ResultKt.throwOnFailure((Object)var1_1);
                switch (SwitchBootstraps.typeSwitch("typeSwitch", new Object[]{SessionState.LoggedIn.class, SessionState.Loading.class, SessionState.LoggedOut.class}, (Object)session, 0)) {
                    case 0: {
                        void watchLater;
                        void views;
                        void watching2;
                        void favorites;
                        return new ProfileUiState(((SessionState.LoggedIn)sessionState).getUser(), true, false, favorites.size(), watching2.size(), views.size(), watchLater.size(), list, (List)watching2, (List)views, (List)watchLater, false, null, 6148);
                    }
                    case 1: {
                        return new ProfileUiState(null, false, true, 0, 0, 0, 0, null, null, null, null, false, null, 8187);
                    }
                    case 2: {
                        return new ProfileUiState(null, false, false, 0, 0, 0, 0, null, null, null, null, false, null, 8189);
                    }
                }
                throw new NoWhenBranchMatchedException();
            }

            /*
             * WARNING - void declaration
             */
            private static Object invoke(SessionState p1, List<ProfileAnimeItem> p2, List<ProfileAnimeItem> p3, List<ProfileAnimeItem> p4, List<ProfileAnimeItem> p5, Continuation<? super ProfileUiState> p6) {
                void var3_3;
                void var2_2;
                void var1_1;
                SessionState sessionState;
                var var5_5 = new /* invalid duplicate definition of identical inner class */;
                new /* invalid duplicate definition of identical inner class */.L$0$5f790d9c = sessionState;
                var5_5.L$1 = var1_1;
                var5_5.L$2 = var2_2;
                var5_5.L$3 = var3_3;
                var5_5.L$4 = p5;
                return var5_5.invokeSuspend(Unit.INSTANCE);
            }
        })), (CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), (SharingStarted)SharingStarted.Companion.WhileSubscribed$default((SharingStarted.Companion)SharingStarted.Companion, (long)5000L, (long)0L, (int)2, null), (Object)new ProfileUiState(null, false, true, 0, 0, 0, 0, null, null, null, null, false, null, 8187));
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
        this._appearanceState.setValue((Object)new AppearanceEditState(true, false, null, 6));
    }

    public final void refreshProfileAppearance() {
        if (this.sessionManager.getCurrentUser() == null) {
            return;
        }
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, null){
            private int label;
            private /* synthetic */ ProfileViewModel this$0;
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
                var2_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        this.label = 1;
                        if (ProfileViewModel.access$getSessionManager$p(this.this$0).validateSession(true, (Continuation<? super Unit>)((Continuation)this)) == var2_2) {
                            return var2_2;
                        }
                        ** GOTO lbl11
                    }
                    case 1: {
                        ResultKt.throwOnFailure((Object)var1_1);
lbl11:
                        // 2 sources

                        ProfileViewModel.access$getSessionManager$p(this.this$0).showPremiumDeviceDialog();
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

    public final void closeAppearance() {
        if (!((AppearanceEditState)this._appearanceState.getValue()).getSaving()) {
            this._appearanceState.setValue((Object)new AppearanceEditState(false, false, null, 7));
        }
    }

    /*
     * WARNING - void declaration
     */
    public final void saveAppearance(ProfileAppearance appearance) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)appearance, (String)"appearance");
        if (((AppearanceEditState)this._appearanceState.getValue()).getSaving()) {
            return;
        }
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, (ProfileAppearance)var1_1, null){
            private int label;
            private /* synthetic */ ProfileViewModel this$0;
            private /* synthetic */ ProfileAppearance $appearance;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                this.$appearance = var2_2;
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
                        $this$update$iv /* !! */  = ProfileViewModel.access$get_appearanceState$p(this.this$0);
                        while (!$this$update$iv /* !! */ .compareAndSet(prevValue$iv = $this$update$iv /* !! */ .getValue(), (Object)(nextValue$iv = AppearanceEditState.copy$default$c7a2e3a(var4_4 = (AppearanceEditState)prevValue$iv, false, true, null, 1)))) {
                        }
                        this.label = 1;
                        v0 = ProfileViewModel.access$getAuthRepository$p(this.this$0).updateAppearance-gIAlu-s(this.$appearance, (Continuation<? super Result<User>>)((Continuation)this));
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
                            user = (User)$this$update$iv /* !! */ ;
                            ProfileViewModel.access$getSessionManager$p((ProfileViewModel)var2_2 /* !! */ ).updateCurrentUser((User)user);
                            ProfileViewModel.access$get_appearanceState$p((ProfileViewModel)var2_2 /* !! */ ).setValue((Object)new AppearanceEditState(false, false, null, 7));
                        }
                        var2_2 /* !! */  = this.this$0;
                        v1 = Result.exceptionOrNull-impl((Object)$this$update$iv /* !! */ );
                        if (v1 != null) {
                            user = v1;
                            error = v1;
                            $this$update$iv /* !! */  = ProfileViewModel.access$get_appearanceState$p((ProfileViewModel)var2_2 /* !! */ );
                            do {
                                prevValue$iv = $this$update$iv /* !! */ .getValue();
                                user = (AppearanceEditState)prevValue$iv;
                                nextValue$iv = AppearanceEditState.copy$default$c7a2e3a((AppearanceEditState)user, false, false, ApiErrorPolicyKt.toUserFacingMessage(error, "No se pudo guardar la apariencia"), 1);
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

    public final void refreshPremiumSession() {
        if (((PremiumSessionUiState)this._premiumSession.getValue()).getLoading()) {
            return;
        }
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, null){
            private int label;
            private /* synthetic */ ProfileViewModel this$0;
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
                        $this$update$iv /* !! */  = ProfileViewModel.access$get_premiumSession$p(this.this$0);
                        while (!$this$update$iv /* !! */ .compareAndSet(prevValue$iv = $this$update$iv /* !! */ .getValue(), (Object)(nextValue$iv = PremiumSessionUiState.copy$default$f98b6b6(var4_4 = (PremiumSessionUiState)prevValue$iv, null, true, null, 1)))) {
                        }
                        this.label = 1;
                        v0 = ProfileViewModel.access$getAuthRepository$p(this.this$0).getPremiumSession-IoAF18A((Continuation<? super Result<PremiumSessionStatus>>)((Continuation)this));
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
                            it = (PremiumSessionStatus)$this$update$iv /* !! */ ;
                            ProfileViewModel.access$get_premiumSession$p((ProfileViewModel)var2_2 /* !! */ ).setValue((Object)new PremiumSessionUiState((PremiumSessionStatus)it, false, null, 6));
                        }
                        var2_2 /* !! */  = this.this$0;
                        v1 = Result.exceptionOrNull-impl((Object)$this$update$iv /* !! */ );
                        if (v1 != null) {
                            it = v1;
                            error = v1;
                            $this$update$iv /* !! */  = ProfileViewModel.access$get_premiumSession$p((ProfileViewModel)var2_2 /* !! */ );
                            do {
                                prevValue$iv = $this$update$iv /* !! */ .getValue();
                                it = (PremiumSessionUiState)prevValue$iv;
                                nextValue$iv = PremiumSessionUiState.copy$default$f98b6b6((PremiumSessionUiState)it, null, false, ApiErrorPolicyKt.toUserFacingMessage(error, "No se pudo consultar Premium"), 1);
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
    public final void revokePremiumDevice(String deviceId) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)deviceId, (String)"deviceId");
        if (((PremiumSessionUiState)this._premiumSession.getValue()).getLoading()) {
            return;
        }
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, (String)var1_1, null){
            private int label;
            private /* synthetic */ ProfileViewModel this$0;
            private /* synthetic */ String $deviceId;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                this.$deviceId = var2_2;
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
                        $this$update$iv /* !! */  = ProfileViewModel.access$get_premiumSession$p(this.this$0);
                        while (!$this$update$iv /* !! */ .compareAndSet(prevValue$iv = $this$update$iv /* !! */ .getValue(), (Object)(nextValue$iv = PremiumSessionUiState.copy$default$f98b6b6(var4_4 = (PremiumSessionUiState)prevValue$iv, null, true, null, 1)))) {
                        }
                        this.label = 1;
                        v0 = ProfileViewModel.access$getAuthRepository$p(this.this$0).revokePremiumDevice-gIAlu-s(this.$deviceId, (Continuation<? super Result<PremiumSessionStatus>>)((Continuation)this));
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
                            it = (PremiumSessionStatus)$this$update$iv /* !! */ ;
                            ProfileViewModel.access$get_premiumSession$p((ProfileViewModel)var2_2 /* !! */ ).setValue((Object)new PremiumSessionUiState((PremiumSessionStatus)it, false, null, 6));
                        }
                        var2_2 /* !! */  = this.this$0;
                        v1 = Result.exceptionOrNull-impl((Object)$this$update$iv /* !! */ );
                        if (v1 != null) {
                            it = v1;
                            error = v1;
                            $this$update$iv /* !! */  = ProfileViewModel.access$get_premiumSession$p((ProfileViewModel)var2_2 /* !! */ );
                            do {
                                prevValue$iv = $this$update$iv /* !! */ .getValue();
                                it = (PremiumSessionUiState)prevValue$iv;
                                nextValue$iv = PremiumSessionUiState.copy$default$f98b6b6((PremiumSessionUiState)it, null, false, ApiErrorPolicyKt.toUserFacingMessage(error, "No se pudo cerrar esa sesi\u00f3n"), 1);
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

    public final void activatePremiumHere() {
        if (((PremiumSessionUiState)this._premiumSession.getValue()).getLoading()) {
            return;
        }
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, null){
            private int label;
            private /* synthetic */ ProfileViewModel this$0;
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
                        $this$update$iv /* !! */  = ProfileViewModel.access$get_premiumSession$p(this.this$0);
                        while (!$this$update$iv /* !! */ .compareAndSet(prevValue$iv = $this$update$iv /* !! */ .getValue(), (Object)(nextValue$iv = PremiumSessionUiState.copy$default$f98b6b6(var4_4 = (PremiumSessionUiState)prevValue$iv, null, true, null, 1)))) {
                        }
                        this.label = 1;
                        v0 = ProfileViewModel.access$getAuthRepository$p(this.this$0).activatePremiumSession-IoAF18A((Continuation<? super Result<PremiumSessionStatus>>)((Continuation)this));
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
                            it = (PremiumSessionStatus)$this$update$iv /* !! */ ;
                            ProfileViewModel.access$get_premiumSession$p((ProfileViewModel)var2_2 /* !! */ ).setValue((Object)new PremiumSessionUiState((PremiumSessionStatus)it, false, null, 6));
                        }
                        var2_2 /* !! */  = this.this$0;
                        v1 = Result.exceptionOrNull-impl((Object)$this$update$iv /* !! */ );
                        if (v1 != null) {
                            it = v1;
                            error = v1;
                            $this$update$iv /* !! */  = ProfileViewModel.access$get_premiumSession$p((ProfileViewModel)var2_2 /* !! */ );
                            do {
                                prevValue$iv = $this$update$iv /* !! */ .getValue();
                                it = (PremiumSessionUiState)prevValue$iv;
                                nextValue$iv = PremiumSessionUiState.copy$default$f98b6b6((PremiumSessionUiState)it, null, false, ApiErrorPolicyKt.toUserFacingMessage(error, "No se pudo activar Premium"), 1);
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
    protected final void onCleared() {
        void var2_2;
        void var1_1;
        super.onCleared();
        Logger $this$iv = this.log;
        $this$iv.getTag();
        $this$iv = (BaseLogger)$this$iv;
        Severity severity$iv$iv = Severity.Info;
        var1_1.getConfig().getMinSeverity().compareTo((Enum)var2_2);
    }

    public final StateFlow<ProfileUiState> getUiState() {
        return this.uiState;
    }

    /*
     * WARNING - void declaration
     */
    public final void updateProfile(String name, String email, String currentPassword, String password) {
        void var3_3;
        void var2_2;
        void var1_1;
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, (String)var1_1, (String)var2_2, (String)var3_3, password, null){
            private int label;
            private /* synthetic */ ProfileViewModel this$0;
            private /* synthetic */ String $name;
            private /* synthetic */ String $email;
            private /* synthetic */ String $currentPassword;
            private /* synthetic */ String $password;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                this.$name = var2_2;
                this.$email = var3_3;
                this.$currentPassword = $currentPassword;
                this.$password = $password;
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
                        $this$update$iv /* !! */  = ProfileViewModel.access$get_editState$p(this.this$0);
                        while (!$this$update$iv /* !! */ .compareAndSet(prevValue$iv = $this$update$iv /* !! */ .getValue(), (Object)(nextValue$iv = EditState.copy$default$7ee5c004(var4_4 = (EditState)prevValue$iv, false, true, false, null, 5)))) {
                        }
                        this.label = 1;
                        v0 = UpdateProfileUseCase.invoke-hUnOzRk$default$c88947f(ProfileViewModel.access$getUpdateProfileUseCase$p(this.this$0), this.$name, this.$email, this.$currentPassword, this.$password, null, (Continuation)this, 16);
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
                            user = (User)$this$update$iv /* !! */ ;
                            ProfileViewModel.access$getSessionManager$p((ProfileViewModel)var2_2 /* !! */ ).updateCurrentUser(user);
                            $this$update$iv /* !! */  = ProfileViewModel.access$get_editState$p((ProfileViewModel)var2_2 /* !! */ );
                            while (!$this$update$iv /* !! */ .compareAndSet(var3_3, nextValue$iv = EditState.copy$default$7ee5c004(var5_5 = (EditState)(prevValue$iv = $this$update$iv /* !! */ .getValue()), false, false, false, null, 12))) {
                            }
                        }
                        $this$update$iv /* !! */  = this.this$0;
                        v1 = Result.exceptionOrNull-impl((Object)$this$update$iv /* !! */ );
                        if (v1 != null) {
                            var3_3 = v1;
                            e = v1;
                            $this$update$iv /* !! */  = ProfileViewModel.access$get_editState$p($this$update$iv /* !! */ );
                            do {
                                prevValue$iv = $this$update$iv /* !! */ .getValue();
                                $this$update$iv /* !! */  = (EditState)prevValue$iv;
                                nextValue$iv = EditState.copy$default$7ee5c004((EditState)$this$update$iv /* !! */ , false, false, false, ApiErrorPolicyKt.toUserFacingMessage(e, "No se pudo actualizar el perfil"), 5);
                            } while (!$this$update$iv /* !! */ .compareAndSet(prevValue$iv, var2_2 /* !! */ ));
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

    private static /* synthetic */ void updateProfile$default$614b5098(ProfileViewModel profileViewModel, String string2, String string3, String string4, String string5, int n) {
        if ((n & 1) != 0) {
            string2 = null;
        }
        if ((n & 2) != 0) {
            string3 = null;
        }
        if ((n & 4) != 0) {
            string4 = null;
        }
        if ((n & 8) != 0) {
            string5 = null;
        }
        profileViewModel.updateProfile(string2, string3, string4, string5);
    }

    /*
     * WARNING - void declaration
     */
    public final void startEditing() {
        EditState editState;
        void var2_2;
        MutableStateFlow<EditState> $this$update$iv = this._editState;
        do {
            Object prevValue$iv = $this$update$iv.getValue();
            editState = (EditState)prevValue$iv;
            EditState nextValue$iv = EditState.copy$default$7ee5c004(editState, true, false, false, null, 6);
        } while (!$this$update$iv.compareAndSet((Object)var2_2, (Object)editState));
    }

    /*
     * WARNING - void declaration
     */
    public final void cancelEditing() {
        EditState editState;
        void var2_2;
        MutableStateFlow<EditState> $this$update$iv = this._editState;
        do {
            Object prevValue$iv = $this$update$iv.getValue();
            editState = (EditState)prevValue$iv;
            EditState nextValue$iv = EditState.copy$default$7ee5c004(editState, false, false, false, null, 6);
        } while (!$this$update$iv.compareAndSet((Object)var2_2, (Object)editState));
    }

    /*
     * WARNING - void declaration
     */
    public final void updateAvatar(byte[] imageBytes) {
        void var2_2;
        void var1_1;
        void var3_4;
        Intrinsics.checkNotNullParameter((Object)imageBytes, (String)"imageBytes");
        User currentUser = this.sessionManager.getCurrentUser();
        if (currentUser == null) {
            void this_$iv$iv;
            Logger $this$iv = this.log;
            $this$iv.getTag();
            $this$iv = (BaseLogger)$this$iv;
            Severity severity$iv$iv = Severity.Warn;
            this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv);
            return;
        }
        Logger $this$iv = this.log;
        $this$iv.getTag();
        $this$iv = (BaseLogger)$this$iv;
        Severity severity$iv$iv = Severity.Debug;
        if (var3_4.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
            String cfr_ignored_0 = "updateAvatar: received " + imageBytes.length + " bytes, userId=" + currentUser.getId() + ", premium=" + currentUser.isPremium();
        }
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, (byte[])var1_1, (User)var2_2, null){
            private Object L$0;
            private Object L$1;
            private Object L$2;
            private ProfileViewModel L$3$5f790d9c;
            private Object L$4;
            private int label;
            private /* synthetic */ ProfileViewModel this$0;
            private /* synthetic */ byte[] $imageBytes;
            private /* synthetic */ User $currentUser;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                this.$imageBytes = var2_2;
                this.$currentUser = var3_3;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             * Could not resolve type clashes
             */
            public final Object invokeSuspend(Object $result) {
                block17: {
                    var10_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    switch (this.label) {
                        case 0: {
                            ResultKt.throwOnFailure((Object)$result);
                            $this$update$iv = ProfileViewModel.access$get_editState$p(this.this$0);
                            while (!$this$update$iv.compareAndSet(prevValue$iv = $this$update$iv.getValue(), (Object)(nextValue$iv /* !! */  = EditState.copy$default$7ee5c004(var5_5 = (EditState)prevValue$iv, false, false, true, null, 3)))) {
                            }
                            processedBytes = ImageProcessor.resizeAndCompress$default$e9c9bcb(ImageProcessor.INSTANCE, this.$imageBytes, 0, 0, 6);
                            var3_6 = ProfileViewModel.access$getLog$p(this.this$0);
                            $result = this.$imageBytes;
                            $this$iv.getTag();
                            var7_7 = (BaseLogger)$this$iv;
                            severity$iv$iv = Severity.Debug;
                            if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                                "resizeAndCompress: " + ((Object)$result).length + " \u2192 " + processedBytes.length + " bytes";
                            }
                            if (this.$currentUser.isPremium() <= 0) break block17;
                            base64 = "data:image/webp;base64," + Base64.encode$default((Base64)((Base64)Base64.Default), (byte[])processedBytes, (int)0, (int)0, (int)6, null);
                            $this$iv = ProfileViewModel.access$getLog$p(this.this$0);
                            $this$iv.getTag();
                            this_$iv$iv = (BaseLogger)$this$iv;
                            severity$iv$iv = Severity.Debug;
                            if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                                "Premium upload: base64 length=" + base64.length();
                            }
                            this.L$0 = processedBytes;
                            this.L$1 = SpillingKt.nullOutSpilledVariable((Object)base64);
                            this.label = 1;
                            v0 = UpdateProfileUseCase.invoke-hUnOzRk$default$c88947f(ProfileViewModel.access$getUpdateProfileUseCase$p(this.this$0), null, null, null, null, (String)base64, (Continuation)this, 15);
                            if (v0 == var10_2) {
                                return var10_2;
                            }
                            ** GOTO lbl40
                        }
                        case 1: {
                            base64 = (String)this.L$1;
                            processedBytes = (byte[])this.L$0;
                            ResultKt.throwOnFailure((Object)$result);
                            v0 = ((Result)$result).unbox-impl();
lbl40:
                            // 2 sources

                            var4_4 = v0;
                            nextValue$iv /* !! */  = this.this$0;
                            if (Result.isSuccess-impl((Object)var4_4)) {
                                user = (User)var4_4;
                                $this$iv = ProfileViewModel.access$getLog$p(nextValue$iv /* !! */ );
                                $this$iv.getTag();
                                var8_8 = (BaseLogger)$this$iv;
                                severity$iv$iv = Severity.Info;
                                if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                                    "Premium upload SUCCESS: avatar=" + user.getAvatar();
                                }
                                ProfileViewModel.access$getSessionManager$p(nextValue$iv /* !! */ ).updateCurrentUser((User)user);
                                $this$update$iv = ProfileViewModel.access$get_editState$p(nextValue$iv /* !! */ );
                                while (!$this$update$iv.compareAndSet(prevValue$iv = $this$update$iv.getValue(), nextValue$iv = EditState.copy$default$7ee5c004((EditState)(user = (EditState)prevValue$iv), false, false, false, null, 11))) {
                                }
                            }
                            nextValue$iv /* !! */  = this.this$0;
                            nextValue$iv = this.$currentUser;
                            v1 = Result.exceptionOrNull-impl((Object)var4_4);
                            if (v1 == null) break;
                            prevValue$iv = v1;
                            e = v1;
                            $this$iv = ProfileViewModel.access$getLog$p(nextValue$iv /* !! */ );
                            $this$iv.getTag();
                            $this$iv = (BaseLogger)$this$iv;
                            severity$iv$iv = Severity.Warn;
                            this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv);
                            this.L$0 = SpillingKt.nullOutSpilledVariable((Object)processedBytes);
                            this.L$1 = SpillingKt.nullOutSpilledVariable((Object)base64);
                            this.L$2 = var4_4;
                            this.L$3$5f790d9c = nextValue$iv /* !! */ ;
                            this.L$4 = e;
                            this.label = 2;
                            if (ProfileViewModel.access$saveAvatarLocally(nextValue$iv /* !! */ , (User)nextValue$iv, processedBytes, (Continuation)this) == var10_2) {
                                return var10_2;
                            }
                            ** GOTO lbl87
                        }
                        case 2: {
                            e = (Throwable)this.L$4;
                            nextValue$iv /* !! */  = this.L$3$5f790d9c;
                            var4_4 = this.L$2;
                            (String)this.L$1;
                            (byte[])this.L$0;
                            ResultKt.throwOnFailure((Object)nextValue$iv);
lbl87:
                            // 2 sources

                            $this$update$iv = ProfileViewModel.access$get_editState$p(nextValue$iv /* !! */ );
                            while (!$this$update$iv.compareAndSet(prevValue$iv = $this$update$iv.getValue(), (Object)(nextValue$iv = EditState.copy$default$7ee5c004(severity$iv$iv = (EditState)prevValue$iv, false, false, false, ApiErrorPolicyKt.toUserFacingMessage(e, "El avatar se guard\u00f3 localmente, pero no pudo subirse"), 3)))) {
                            }
                            break;
                        }
                    }
                    Result.box-impl((Object)var4_4);
                    ** GOTO lbl117
                }
                $this$iv = ProfileViewModel.access$getLog$p(this.this$0);
                $this$iv.getTag();
                $this$update$iv = (BaseLogger)$this$iv;
                severity$iv$iv = Severity.Debug;
                this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv);
                this.L$0 = SpillingKt.nullOutSpilledVariable((Object)var2_3);
                this.label = 3;
                if (ProfileViewModel.access$saveAvatarLocally(this.this$0, this.$currentUser, processedBytes, (Continuation)this) == var10_2) {
                    return var10_2;
                }
                ** GOTO lbl111
                {
                    case 3: {
                        (byte[])this.L$0;
                        ResultKt.throwOnFailure((Object)nextValue$iv);
lbl111:
                        // 2 sources

                        $this$update$iv = ProfileViewModel.access$get_editState$p(this.this$0);
                        do {
                            prevValue$iv = $this$update$iv.getValue();
                            nextValue$iv = (EditState)prevValue$iv;
                            nextValue$iv = EditState.copy$default$7ee5c004((EditState)nextValue$iv, false, false, false, null, 11);
                        } while (!$this$update$iv.compareAndSet(prevValue$iv, (Object)var1_1));
lbl117:
                        // 2 sources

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
     * Unable to fully structure code
     */
    private final Object saveAvatarLocally(User user, byte[] bytes, Continuation<? super Unit> $completion) {
        if (!($completion instanceof saveAvatarLocally.1)) ** GOTO lbl-1000
        var4_4 = $completion;
        if ((var4_4.label & -2147483648) != 0) {
            var4_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                User L$0$5f790d9c;
                Object L$1;
                /* synthetic */ Object result;
                private /* synthetic */ ProfileViewModel this$0;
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
                    return ProfileViewModel.access$saveAvatarLocally(this.this$0, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var5_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0$5f790d9c = user;
                $continuation.L$1 = bytes;
                $continuation.label = 1;
                v0 = AvatarStorage.INSTANCE.saveAvatar$502fdd4b$4b9c646e(user.getId(), bytes);
                if (v0 == var5_5) {
                    return var5_5;
                }
                ** GOTO lbl24
            }
            case 1: {
                bytes = (byte[])$continuation.L$1;
                user = $continuation.L$0$5f790d9c;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                localPath = (String)v0;
                $this$iv = this.log;
                $this$iv.getTag();
                $this$iv = (BaseLogger)$this$iv;
                severity$iv$iv = Severity.Info;
                if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                    "Saved locally: " + localPath + " (" + ((void)var2_2).length + " bytes)";
                }
                updatedUser = User.copy$default$5a04726d((User)var1_1, 0, null, null, (String)var3_3, 0, 0, null, null, 247);
                this.sessionManager.updateCurrentUserLocally(updatedUser);
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final void logout() {
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, null){
            private int label;
            private /* synthetic */ ProfileViewModel this$0;
            {
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                super(2, (Continuation)var2_2);
            }

            /*
             * WARNING - void declaration
             */
            public final Object invokeSuspend(Object $result) {
                void var1_1;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                ResultKt.throwOnFailure((Object)var1_1);
                ProfileViewModel.access$getSessionManager$p(this.this$0).forceLogout(LogoutReason.USER_INITIATED);
                return Unit.INSTANCE;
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

    public static final /* synthetic */ SessionManager access$getSessionManager$p(ProfileViewModel $this) {
        return $this.sessionManager;
    }

    public static final /* synthetic */ MutableStateFlow access$get_appearanceState$p(ProfileViewModel $this) {
        return $this._appearanceState;
    }

    public static final /* synthetic */ AuthRepository access$getAuthRepository$p(ProfileViewModel $this) {
        return $this.authRepository;
    }

    public static final /* synthetic */ MutableStateFlow access$get_premiumSession$p(ProfileViewModel $this) {
        return $this._premiumSession;
    }

    public static final /* synthetic */ MutableStateFlow access$get_editState$p(ProfileViewModel $this) {
        return $this._editState;
    }

    public static final /* synthetic */ UpdateProfileUseCase access$getUpdateProfileUseCase$p(ProfileViewModel $this) {
        return $this.updateProfileUseCase;
    }

    public static final /* synthetic */ Logger access$getLog$p(ProfileViewModel $this) {
        return $this.log;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ Object access$saveAvatarLocally(ProfileViewModel $this, User user, byte[] bytes, Continuation $completion) {
        void var3_3;
        void var2_2;
        void var1_1;
        return $this.saveAvatarLocally((User)var1_1, (byte[])var2_2, (Continuation<? super Unit>)var3_3);
    }
}

