package com.darkdeveloper.kawaiianimes.data.repository;

import androidx.datastore.preferences.core.MutablePreferences;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: AuthRepositoryImpl.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AuthRepositoryImpl$clearAuth$2$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "prefs", "Landroidx/datastore/preferences/core/MutablePreferences;"})
@DebugMetadata(f = "AuthRepositoryImpl.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.repository.AuthRepositoryImpl$clearAuth$2$1", v = 2)
final class AuthRepositoryImpl$clearAuth$2$1 extends SuspendLambda implements Function2<MutablePreferences, Continuation<? super Unit>, Object> {
    private int label;
    private /* synthetic */ Object L$0;

    AuthRepositoryImpl$clearAuth$2$1(Continuation<? super AuthRepositoryImpl$clearAuth$2$1> continuation) {
        super(2, continuation);
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        Continuation<Unit> authRepositoryImpl$clearAuth$2$1 = new AuthRepositoryImpl$clearAuth$2$1(continuation);
        authRepositoryImpl$clearAuth$2$1.L$0 = value;
        return authRepositoryImpl$clearAuth$2$1;
    }

    private Object invoke(MutablePreferences p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        MutablePreferences prefs = (MutablePreferences) this.L$0;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        ResultKt.throwOnFailure($result);
        prefs.remove(AuthRepositoryImpl.KEY_TOKEN);
        prefs.remove(AuthRepositoryImpl.KEY_USER_ID);
        prefs.remove(AuthRepositoryImpl.KEY_USER_NAME);
        prefs.remove(AuthRepositoryImpl.KEY_USER_EMAIL);
        prefs.remove(AuthRepositoryImpl.KEY_USER_AVATAR);
        prefs.remove(AuthRepositoryImpl.KEY_USER_PREMIUM);
        prefs.remove(AuthRepositoryImpl.KEY_USER_POINTS);
        prefs.remove(AuthRepositoryImpl.KEY_USER_LAST_AD_AT);
        prefs.remove(AuthRepositoryImpl.KEY_USER_APPEARANCE);
        prefs.remove(AuthRepositoryImpl.KEY_AD_TIMESTAMPS);
        prefs.remove(AuthRepositoryImpl.KEY_SERVER_COOLDOWN_UNTIL);
        return Unit.INSTANCE;
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((MutablePreferences) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
