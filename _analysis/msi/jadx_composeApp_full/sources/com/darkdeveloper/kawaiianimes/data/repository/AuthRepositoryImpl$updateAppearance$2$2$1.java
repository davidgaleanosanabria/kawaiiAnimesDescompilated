package com.darkdeveloper.kawaiianimes.data.repository;

import androidx.datastore.preferences.core.MutablePreferences;
import com.darkdeveloper.kawaiianimes.domain.model.ProfileAppearance;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: AuthRepositoryImpl.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AuthRepositoryImpl$updateAppearance$2$2$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "prefs", "Landroidx/datastore/preferences/core/MutablePreferences;"})
@DebugMetadata(f = "AuthRepositoryImpl.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.repository.AuthRepositoryImpl$updateAppearance$2$2$1", v = 2)
final class AuthRepositoryImpl$updateAppearance$2$2$1 extends SuspendLambda implements Function2<MutablePreferences, Continuation<? super Unit>, Object> {
    private int label;
    private /* synthetic */ Object L$0;
    private /* synthetic */ AuthRepositoryImpl $this_runCatching;
    private /* synthetic */ int $localId;
    private /* synthetic */ ProfileAppearance $freeChoice;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AuthRepositoryImpl$updateAppearance$2$2$1(AuthRepositoryImpl $this_runCatching, int $localId, ProfileAppearance $freeChoice, Continuation<? super AuthRepositoryImpl$updateAppearance$2$2$1> continuation) {
        super(2, continuation);
        this.$this_runCatching = $this_runCatching;
        this.$localId = $localId;
        this.$freeChoice = $freeChoice;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        Continuation<Unit> authRepositoryImpl$updateAppearance$2$2$1 = new AuthRepositoryImpl$updateAppearance$2$2$1(this.$this_runCatching, this.$localId, this.$freeChoice, continuation);
        authRepositoryImpl$updateAppearance$2$2$1.L$0 = value;
        return authRepositoryImpl$updateAppearance$2$2$1;
    }

    private Object invoke(MutablePreferences p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        MutablePreferences prefs = (MutablePreferences) this.L$0;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        ResultKt.throwOnFailure($result);
        AuthRepositoryImpl authRepositoryImpl = this.$this_runCatching;
        prefs.set(AuthRepositoryImpl.localFrameKey(this.$localId), this.$freeChoice.getAvatarFrameId());
        AuthRepositoryImpl authRepositoryImpl2 = this.$this_runCatching;
        prefs.set(AuthRepositoryImpl.localNameColorKey(this.$localId), CollectionsKt.first(this.$freeChoice.getNameColors()));
        return Unit.INSTANCE;
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((MutablePreferences) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
