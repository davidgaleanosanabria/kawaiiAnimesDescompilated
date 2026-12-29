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
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.flow.Flow
 *  kotlinx.coroutines.flow.FlowKt
 *  kotlinx.coroutines.flow.MutableStateFlow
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
import com.darkdeveloper.kawaiianimes.domain.model.ProfileAnimeItem;
import com.darkdeveloper.kawaiianimes.domain.repository.UserListsRepository;
import com.darkdeveloper.kawaiianimes.ui.navigation.ProfileListKey;
import com.darkdeveloper.kawaiianimes.ui.profile.ProfileListType;
import com.darkdeveloper.kawaiianimes.ui.profile.ProfileListViewModel;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u0016\u001a\u00020\u0017H\u0014J\b\u0010\u0018\u001a\u00020\u0017H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\n\u001a\u00020\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u0013\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015\u00ca\u0001\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006\u0019"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileListViewModel;", "Landroidx/lifecycle/ViewModel;", "route", "Lcom/darkdeveloper/kawaiianimes/ui/navigation/ProfileListKey;", "userListsRepository", "Lcom/darkdeveloper/kawaiianimes/domain/repository/UserListsRepository;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/ui/navigation/ProfileListKey;Lcom/darkdeveloper/kawaiianimes/domain/repository/UserListsRepository;)V", "log", "Lco/touchlab/kermit/Logger;", "type", "Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileListType;", "getType", "()Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileListType;", "_items", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/ProfileAnimeItem;", "items", "Lkotlinx/coroutines/flow/StateFlow;", "getItems", "()Lkotlinx/coroutines/flow/StateFlow;", "onCleared", "", "loadList", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
@SourceDebugExtension(value={"SMAP\nProfileListViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProfileListViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/ProfileListViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Logger.kt\nco/touchlab/kermit/Logger\n+ 4 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n*L\n1#1,66:1\n296#2,2:67\n102#3,2:69\n104#3:80\n102#3,2:81\n104#3:92\n31#4,9:71\n31#4,9:83\n*S KotlinDebug\n*F\n+ 1 ProfileListViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/ProfileListViewModel\n*L\n34#1:67,2\n42#1:69,2\n42#1:80\n48#1:81,2\n48#1:92\n42#1:71,9\n48#1:83,9\n*E\n"})
public final class ProfileListViewModel
extends ViewModel {
    private final ProfileListKey route;
    private final UserListsRepository userListsRepository;
    private final Logger log;
    private final ProfileListType type;
    private final MutableStateFlow<List<ProfileAnimeItem>> _items;
    private final StateFlow<List<ProfileAnimeItem>> items;
    @JvmField
    public static final int $stable = 8;

    public ProfileListViewModel(ProfileListKey route, UserListsRepository userListsRepository) {
        Flow<List<ProfileAnimeItem>> flow;
        ProfileListViewModel profileListViewModel;
        ProfileListType profileListType;
        Object v0;
        ProfileListType profileListType2;
        Object element$iv;
        block9: {
            Iterator $this$firstOrNull$iv;
            Intrinsics.checkNotNullParameter((Object)route, (String)"route");
            Intrinsics.checkNotNullParameter((Object)userListsRepository, (String)"userListsRepository");
            this.route = route;
            this.userListsRepository = userListsRepository;
            this.log = Logger.Companion.withTag("ProfileListVM");
            route = (Iterable)ProfileListType.getEntries();
            ProfileListViewModel profileListViewModel2 = this;
            $this$firstOrNull$iv = $this$firstOrNull$iv.iterator();
            while ($this$firstOrNull$iv.hasNext()) {
                element$iv = $this$firstOrNull$iv.next();
                profileListType2 = (ProfileListType)((Object)element$iv);
                if (!Intrinsics.areEqual((Object)profileListType2.name(), (Object)this.route.getListType())) continue;
                v0 = element$iv;
                break block9;
            }
            v0 = null;
        }
        if ((profileListType = (ProfileListType)v0) == null) {
            profileListType = ProfileListType.FAVORITES;
        }
        profileListViewModel2.type = profileListType;
        this._items = StateFlowKt.MutableStateFlow((Object)CollectionsKt.emptyList());
        this.items = FlowKt.asStateFlow(this._items);
        Logger $this$iv = this.log;
        $this$iv.getTag();
        element$iv = (BaseLogger)profileListViewModel;
        Severity severity$iv$iv = Severity.Info;
        if (flow.getConfig().getMinSeverity().compareTo((Enum)profileListType2) <= 0) {
            String cfr_ignored_0 = "\u2705 CREATED \u2014 route=" + this.route + " (listType=" + this.route.getListType() + ", type=" + this.type + ")";
        }
        profileListViewModel = this;
        flow = switch (WhenMappings.$EnumSwitchMapping$0[profileListViewModel.type.ordinal()]) {
            case 1 -> profileListViewModel.userListsRepository.observeFavoritesWithAnime();
            case 2 -> profileListViewModel.userListsRepository.observeWatchingWithAnime();
            case 3 -> profileListViewModel.userListsRepository.observeViewsWithAnime();
            case 4 -> profileListViewModel.userListsRepository.observeWatchLaterWithAnime();
            default -> throw new NoWhenBranchMatchedException();
        };
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)profileListViewModel), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(flow, profileListViewModel, null){
            private int label;
            private /* synthetic */ Flow<List<ProfileAnimeItem>> $flow;
            private /* synthetic */ ProfileListViewModel this$0;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.$flow = var1_1;
                this.this$0 = var2_2;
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
                        if (FlowKt.collectLatest(this.$flow, (Function2)((Function2)new Function2<List<? extends ProfileAnimeItem>, Continuation<? super Unit>, Object>(this.this$0, null){
                            private int label;
                            private /* synthetic */ Object L$0;
                            private /* synthetic */ ProfileListViewModel this$0;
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
                                List list = (List)this.L$0;
                                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                ResultKt.throwOnFailure((Object)var1_1);
                                ProfileListViewModel.access$get_items$p(this.this$0).setValue((Object)list);
                                return Unit.INSTANCE;
                            }

                            /*
                             * WARNING - void declaration
                             */
                            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                void var1_1;
                                loadList.1 var2_2;
                                var2_2 = new /* invalid duplicate definition of identical inner class */;
                                v0.L$0 = var1_1;
                                return (Continuation)var2_2;
                            }

                            /*
                             * WARNING - void declaration
                             */
                            private Object invoke(List<ProfileAnimeItem> p1, Continuation<? super Unit> p2) {
                                void var2_2;
                                void var1_1;
                                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                            }
                        }), (Continuation)((Continuation)this)) != object) return Unit.INSTANCE;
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

    public final ProfileListType getType() {
        return this.type;
    }

    public final StateFlow<List<ProfileAnimeItem>> getItems() {
        return this.items;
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
        if (var1_1.getConfig().getMinSeverity().compareTo((Enum)var2_2) <= 0) {
            String cfr_ignored_0 = "\u274c DESTROYED \u2014 route=" + this.route + " (listType=" + this.route.getListType() + ")";
        }
    }

    /*
     * WARNING - void declaration
     */
    private final void loadList() {
        void var1_1;
        Flow<List<ProfileAnimeItem>> flow = switch (WhenMappings.$EnumSwitchMapping$0[this.type.ordinal()]) {
            case 1 -> this.userListsRepository.observeFavoritesWithAnime();
            case 2 -> this.userListsRepository.observeWatchingWithAnime();
            case 3 -> this.userListsRepository.observeViewsWithAnime();
            case 4 -> this.userListsRepository.observeWatchLaterWithAnime();
            default -> throw new NoWhenBranchMatchedException();
        };
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new /* invalid duplicate definition of identical inner class */), (int)3, null);
    }

    public static final /* synthetic */ MutableStateFlow access$get_items$p(ProfileListViewModel $this) {
        return $this._items;
    }

    @Metadata(mv={2, 4, 0}, k=3, xi=1328)
    public static final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[ProfileListType.values().length];
            try {
                nArray[ProfileListType.FAVORITES.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[ProfileListType.WATCHING.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[ProfileListType.COMPLETED.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[ProfileListType.WATCH_LATER.ordinal()] = 4;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

