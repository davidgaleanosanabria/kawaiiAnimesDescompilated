package com.darkdeveloper.kawaiianimes.ui.player.viewmodel;

import com.darkdeveloper.kawaiianimes.data.session.SessionState;
import com.darkdeveloper.kawaiianimes.domain.model.User;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: PlayerViewModel.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$canSpendPoints$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "session", "Lcom/darkdeveloper/kawaiianimes/data/session/SessionState;", "authorized"})
@DebugMetadata(f = "PlayerViewModel.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$canSpendPoints$1", v = 2)
final class PlayerViewModel$canSpendPoints$1 extends SuspendLambda implements Function3<SessionState, Boolean, Continuation<? super Boolean>, Object> {
    private int label;
    private /* synthetic */ SessionState L$0$5f790d9c;
    private /* synthetic */ boolean Z$0;

    PlayerViewModel$canSpendPoints$1(Continuation<? super PlayerViewModel$canSpendPoints$1> continuation) {
        super(3, continuation);
    }

    private static Object invoke(SessionState p1, boolean p2, Continuation<? super Boolean> continuation) {
        PlayerViewModel$canSpendPoints$1 playerViewModel$canSpendPoints$1 = new PlayerViewModel$canSpendPoints$1(continuation);
        playerViewModel$canSpendPoints$1.L$0$5f790d9c = p1;
        playerViewModel$canSpendPoints$1.Z$0 = p2;
        return playerViewModel$canSpendPoints$1.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0041  */
    /* JADX WARN: Code duplicated, block: B:18:0x004e  */
    public final Object invokeSuspend(Object $result) {
        boolean z;
        int iIsPremium;
        SessionState session = this.L$0$5f790d9c;
        boolean authorized = this.Z$0;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        ResultKt.throwOnFailure($result);
        if (session instanceof SessionState.Loading) {
            z = false;
        } else {
            SessionState.LoggedIn loggedIn = session instanceof SessionState.LoggedIn ? (SessionState.LoggedIn) session : null;
            if (loggedIn != null) {
                User user = loggedIn.getUser();
                if (user != null) {
                    iIsPremium = user.isPremium();
                } else {
                    iIsPremium = 0;
                }
            } else {
                iIsPremium = 0;
            }
            if (iIsPremium > 0 || authorized) {
                z = false;
            } else {
                z = true;
            }
        }
        return Boxing.boxBoolean(z);
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
        boolean zBooleanValue = ((Boolean) p2).booleanValue();
        PlayerViewModel$canSpendPoints$1 playerViewModel$canSpendPoints$1 = new PlayerViewModel$canSpendPoints$1((Continuation) p3);
        playerViewModel$canSpendPoints$1.L$0$5f790d9c = (SessionState) p1;
        playerViewModel$canSpendPoints$1.Z$0 = zBooleanValue;
        return playerViewModel$canSpendPoints$1.invokeSuspend(Unit.INSTANCE);
    }
}
