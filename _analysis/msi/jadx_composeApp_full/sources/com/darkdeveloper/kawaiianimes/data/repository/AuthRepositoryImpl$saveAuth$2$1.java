package com.darkdeveloper.kawaiianimes.data.repository;

import androidx.datastore.preferences.core.MutablePreferences;
import com.darkdeveloper.kawaiianimes.domain.model.ProfileAppearance;
import com.darkdeveloper.kawaiianimes.domain.model.User;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.serialization.json.Json;

/* JADX INFO: compiled from: AuthRepositoryImpl.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AuthRepositoryImpl$saveAuth$2$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "prefs", "Landroidx/datastore/preferences/core/MutablePreferences;"})
@DebugMetadata(f = "AuthRepositoryImpl.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.repository.AuthRepositoryImpl$saveAuth$2$1", v = 2)
final class AuthRepositoryImpl$saveAuth$2$1 extends SuspendLambda implements Function2<MutablePreferences, Continuation<? super Unit>, Object> {
    private int label;
    private /* synthetic */ Object L$0;
    private /* synthetic */ User $user;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AuthRepositoryImpl$saveAuth$2$1(User $user, Continuation<? super AuthRepositoryImpl$saveAuth$2$1> continuation) {
        super(2, continuation);
        this.$user = $user;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        Continuation<Unit> authRepositoryImpl$saveAuth$2$1 = new AuthRepositoryImpl$saveAuth$2$1(this.$user, continuation);
        authRepositoryImpl$saveAuth$2$1.L$0 = value;
        return authRepositoryImpl$saveAuth$2$1;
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
        prefs.set(AuthRepositoryImpl.KEY_USER_ID, String.valueOf(this.$user.getId()));
        prefs.set(AuthRepositoryImpl.KEY_USER_NAME, this.$user.getName());
        prefs.set(AuthRepositoryImpl.KEY_USER_EMAIL, this.$user.getEmail());
        if (this.$user.getAvatar() != null) {
            prefs.set(AuthRepositoryImpl.KEY_USER_AVATAR, this.$user.getAvatar());
        } else {
            prefs.remove(AuthRepositoryImpl.KEY_USER_AVATAR);
        }
        prefs.set(AuthRepositoryImpl.KEY_USER_PREMIUM, String.valueOf(this.$user.isPremium()));
        prefs.set(AuthRepositoryImpl.KEY_USER_POINTS, String.valueOf(this.$user.getPointKawaii()));
        if (this.$user.getLastAdAt() != null) {
            prefs.set(AuthRepositoryImpl.KEY_USER_LAST_AD_AT, this.$user.getLastAdAt());
        } else {
            prefs.remove(AuthRepositoryImpl.KEY_USER_LAST_AD_AT);
        }
        if (this.$user.isPremium() > 0) {
            prefs.set(AuthRepositoryImpl.KEY_USER_APPEARANCE, Json.Default.encodeToString(ProfileAppearance.INSTANCE.serializer(), this.$user.getAppearance().normalized()));
        } else {
            prefs.remove(AuthRepositoryImpl.KEY_USER_APPEARANCE);
        }
        return Unit.INSTANCE;
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((MutablePreferences) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
