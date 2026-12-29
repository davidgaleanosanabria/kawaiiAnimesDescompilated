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
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: ProfileListViewModel.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/ProfileListViewModel.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u0016\u001a\u00020\u0017H\u0014J\b\u0010\u0018\u001a\u00020\u0017H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015Ê\u0001\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u0019"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileListViewModel;", "Landroidx/lifecycle/ViewModel;", "route", "Lcom/darkdeveloper/kawaiianimes/ui/navigation/ProfileListKey;", "userListsRepository", "Lcom/darkdeveloper/kawaiianimes/domain/repository/UserListsRepository;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/ui/navigation/ProfileListKey;Lcom/darkdeveloper/kawaiianimes/domain/repository/UserListsRepository;)V", "log", "Lco/touchlab/kermit/Logger;", "type", "Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileListType;", "getType", "()Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileListType;", "_items", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/ProfileAnimeItem;", "items", "Lkotlinx/coroutines/flow/StateFlow;", "getItems", "()Lkotlinx/coroutines/flow/StateFlow;", "onCleared", "", "loadList", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nProfileListViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProfileListViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/ProfileListViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Logger.kt\nco/touchlab/kermit/Logger\n+ 4 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n*L\n1#1,66:1\n296#2,2:67\n102#3,2:69\n104#3:80\n102#3,2:81\n104#3:92\n31#4,9:71\n31#4,9:83\n*S KotlinDebug\n*F\n+ 1 ProfileListViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/ProfileListViewModel\n*L\n34#1:67,2\n42#1:69,2\n42#1:80\n48#1:81,2\n48#1:92\n42#1:71,9\n48#1:83,9\n*E\n"})
public final class ProfileListViewModel extends ViewModel {
    private final ProfileListKey route;
    private final UserListsRepository userListsRepository;
    private final Logger log;
    private final ProfileListType type;
    private final MutableStateFlow<List<ProfileAnimeItem>> _items;
    private final StateFlow<List<ProfileAnimeItem>> items;

    @JvmField
    public static final int $stable = 8;

    /* JADX INFO: compiled from: ProfileListViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/ProfileListViewModel$WhenMappings.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ProfileListType.values().length];
            try {
                iArr[ProfileListType.FAVORITES.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ProfileListType.WATCHING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ProfileListType.COMPLETED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ProfileListType.WATCH_LATER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final ProfileListType getType() {
        return this.type;
    }

    public final StateFlow<List<ProfileAnimeItem>> getItems() {
        return this.items;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public ProfileListViewModel(ProfileListKey route, UserListsRepository userListsRepository) throws NoWhenBranchMatchedException {
        Object obj;
        Flow<List<ProfileAnimeItem>> flowObserveWatchLaterWithAnime;
        Intrinsics.checkNotNullParameter(route, "route");
        Intrinsics.checkNotNullParameter(userListsRepository, "userListsRepository");
        this.route = route;
        this.userListsRepository = userListsRepository;
        this.log = Logger.Companion.withTag("ProfileListVM");
        Iterable $this$firstOrNull$iv = ProfileListType.getEntries();
        Iterator it = $this$firstOrNull$iv.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            Object element$iv = it.next();
            if (Intrinsics.areEqual(((ProfileListType) element$iv).name(), this.route.getListType())) {
                obj = element$iv;
                break;
            }
        }
        ProfileListType profileListType = (ProfileListType) obj;
        this.type = profileListType == null ? ProfileListType.FAVORITES : profileListType;
        this._items = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
        this.items = FlowKt.asStateFlow(this._items);
        BaseLogger baseLogger = this.log;
        baseLogger.getTag();
        BaseLogger this_$iv$iv = baseLogger;
        if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Info) <= 0) {
            String str = "✅ CREATED — route=" + this.route + " (listType=" + this.route.getListType() + ", type=" + this.type + ")";
        }
        switch (WhenMappings.$EnumSwitchMapping$0[this.type.ordinal()]) {
            case 1:
                flowObserveWatchLaterWithAnime = this.userListsRepository.observeFavoritesWithAnime();
                break;
            case 2:
                flowObserveWatchLaterWithAnime = this.userListsRepository.observeWatchingWithAnime();
                break;
            case 3:
                flowObserveWatchLaterWithAnime = this.userListsRepository.observeViewsWithAnime();
                break;
            case 4:
                flowObserveWatchLaterWithAnime = this.userListsRepository.observeWatchLaterWithAnime();
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(flowObserveWatchLaterWithAnime, this, null), 3, (Object) null);
    }

    protected final void onCleared() {
        super.onCleared();
        BaseLogger baseLogger = this.log;
        baseLogger.getTag();
        BaseLogger this_$iv$iv = baseLogger;
        if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Info) <= 0) {
            String str = "❌ DESTROYED — route=" + this.route + " (listType=" + this.route.getListType() + ")";
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void loadList() throws NoWhenBranchMatchedException {
        Flow<List<ProfileAnimeItem>> flowObserveWatchLaterWithAnime;
        switch (WhenMappings.$EnumSwitchMapping$0[this.type.ordinal()]) {
            case 1:
                flowObserveWatchLaterWithAnime = this.userListsRepository.observeFavoritesWithAnime();
                break;
            case 2:
                flowObserveWatchLaterWithAnime = this.userListsRepository.observeWatchingWithAnime();
                break;
            case 3:
                flowObserveWatchLaterWithAnime = this.userListsRepository.observeViewsWithAnime();
                break;
            case 4:
                flowObserveWatchLaterWithAnime = this.userListsRepository.observeWatchLaterWithAnime();
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(flowObserveWatchLaterWithAnime, this, null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.profile.ProfileListViewModel$loadList$1, reason: invalid class name */
    /* JADX INFO: compiled from: ProfileListViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/ProfileListViewModel$loadList$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "ProfileListViewModel.kt", l = {60}, nl = {63}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.profile.ProfileListViewModel$loadList$1", v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ Flow<List<ProfileAnimeItem>> $flow;
        private /* synthetic */ ProfileListViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(Flow<? extends List<ProfileAnimeItem>> flow, ProfileListViewModel $receiver, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$flow = flow;
            this.this$0 = $receiver;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return new AnonymousClass1(this.$flow, this.this$0, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.profile.ProfileListViewModel$loadList$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: ProfileListViewModel.kt */
        /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/ProfileListViewModel$loadList$1$1.class */
        @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, d2 = {"<anonymous>", "", "list", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/ProfileAnimeItem;"})
        @DebugMetadata(f = "ProfileListViewModel.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.profile.ProfileListViewModel$loadList$1$1", v = 2)
        static final class C00541 extends SuspendLambda implements Function2<List<? extends ProfileAnimeItem>, Continuation<? super Unit>, Object> {
            private int label;
            private /* synthetic */ Object L$0;
            private /* synthetic */ ProfileListViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00541(ProfileListViewModel $receiver, Continuation<? super C00541> continuation) {
                super(2, continuation);
                this.this$0 = $receiver;
            }

            public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
                Continuation<Unit> c00541 = new C00541(this.this$0, continuation);
                c00541.L$0 = value;
                return c00541;
            }

            private Object invoke(List<ProfileAnimeItem> list, Continuation<? super Unit> continuation) {
                return create(list, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object $result) {
                List list = (List) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                ResultKt.throwOnFailure($result);
                this.this$0._items.setValue(list);
                return Unit.INSTANCE;
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                return create((List) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
            }
        }

        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (FlowKt.collectLatest(this.$flow, new C00541(this.this$0, null), (Continuation) this) == coroutine_suspended) {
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
}
