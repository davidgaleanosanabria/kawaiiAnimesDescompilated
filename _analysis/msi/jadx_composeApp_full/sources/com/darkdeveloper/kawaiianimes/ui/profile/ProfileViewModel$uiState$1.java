package com.darkdeveloper.kawaiianimes.ui.profile;

import com.darkdeveloper.kawaiianimes.data.session.SessionState;
import com.darkdeveloper.kawaiianimes.domain.model.ProfileAnimeItem;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.runtime.SwitchBootstraps;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function6;

/* JADX INFO: compiled from: ProfileViewModel.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/ProfileViewModel$uiState$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\n"}, d2 = {"<anonymous>", "Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileUiState;", "session", "Lcom/darkdeveloper/kawaiianimes/data/session/SessionState;", "favorites", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/ProfileAnimeItem;", "watching", "views", "watchLater"})
@DebugMetadata(f = "ProfileViewModel.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.profile.ProfileViewModel$uiState$1", v = 2)
final class ProfileViewModel$uiState$1 extends SuspendLambda implements Function6<SessionState, List<? extends ProfileAnimeItem>, List<? extends ProfileAnimeItem>, List<? extends ProfileAnimeItem>, List<? extends ProfileAnimeItem>, Continuation<? super ProfileUiState>, Object> {
    private int label;
    private /* synthetic */ SessionState L$0$5f790d9c;
    private /* synthetic */ Object L$1;
    private /* synthetic */ Object L$2;
    private /* synthetic */ Object L$3;
    private /* synthetic */ Object L$4;

    ProfileViewModel$uiState$1(Continuation<? super ProfileViewModel$uiState$1> continuation) {
        super(6, continuation);
    }

    private static Object invoke(SessionState p1, List<ProfileAnimeItem> list, List<ProfileAnimeItem> list2, List<ProfileAnimeItem> list3, List<ProfileAnimeItem> list4, Continuation<? super ProfileUiState> continuation) {
        ProfileViewModel$uiState$1 profileViewModel$uiState$1 = new ProfileViewModel$uiState$1(continuation);
        profileViewModel$uiState$1.L$0$5f790d9c = p1;
        profileViewModel$uiState$1.L$1 = list;
        profileViewModel$uiState$1.L$2 = list2;
        profileViewModel$uiState$1.L$3 = list3;
        profileViewModel$uiState$1.L$4 = list4;
        return profileViewModel$uiState$1.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final Object invokeSuspend(Object $result) throws NoWhenBranchMatchedException {
        SessionState session = this.L$0$5f790d9c;
        List favorites = (List) this.L$1;
        List watching = (List) this.L$2;
        List views = (List) this.L$3;
        List watchLater = (List) this.L$4;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        ResultKt.throwOnFailure($result);
        switch ((int) SwitchBootstraps.typeSwitch(MethodHandles.lookup(), "typeSwitch", MethodType.methodType(Integer.TYPE, Object.class, Integer.TYPE), SessionState.LoggedIn.class, SessionState.Loading.class, SessionState.LoggedOut.class).dynamicInvoker().invoke(session, 0) /* invoke-custom */) {
            case 0:
                return new ProfileUiState(((SessionState.LoggedIn) session).getUser(), true, false, favorites.size(), watching.size(), views.size(), watchLater.size(), favorites, watching, views, watchLater, false, null, 6148);
            case 1:
                return new ProfileUiState(null, false, true, 0, 0, 0, 0, null, null, null, null, false, null, 8187);
            case 2:
                return new ProfileUiState(null, false, false, 0, 0, 0, 0, null, null, null, null, false, null, 8189);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4, Object p5, Object p6) {
        ProfileViewModel$uiState$1 profileViewModel$uiState$1 = new ProfileViewModel$uiState$1((Continuation) p6);
        profileViewModel$uiState$1.L$0$5f790d9c = (SessionState) p1;
        profileViewModel$uiState$1.L$1 = (List) p2;
        profileViewModel$uiState$1.L$2 = (List) p3;
        profileViewModel$uiState$1.L$3 = (List) p4;
        profileViewModel$uiState$1.L$4 = (List) p5;
        return profileViewModel$uiState$1.invokeSuspend(Unit.INSTANCE);
    }
}
