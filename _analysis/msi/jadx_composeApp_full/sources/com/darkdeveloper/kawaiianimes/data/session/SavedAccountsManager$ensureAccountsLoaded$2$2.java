package com.darkdeveloper.kawaiianimes.data.session;

import androidx.datastore.preferences.core.MutablePreferences;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: SavedAccountsManager.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/session/SavedAccountsManager$ensureAccountsLoaded$2$2.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "prefs", "Landroidx/datastore/preferences/core/MutablePreferences;"})
@DebugMetadata(f = "SavedAccountsManager.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.session.SavedAccountsManager$ensureAccountsLoaded$2$2", v = 2)
final class SavedAccountsManager$ensureAccountsLoaded$2$2 extends SuspendLambda implements Function2<MutablePreferences, Continuation<? super Unit>, Object> {
    private int label;
    private /* synthetic */ Object L$0;

    SavedAccountsManager$ensureAccountsLoaded$2$2(Continuation<? super SavedAccountsManager$ensureAccountsLoaded$2$2> continuation) {
        super(2, continuation);
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        Continuation<Unit> savedAccountsManager$ensureAccountsLoaded$2$2 = new SavedAccountsManager$ensureAccountsLoaded$2$2(continuation);
        savedAccountsManager$ensureAccountsLoaded$2$2.L$0 = value;
        return savedAccountsManager$ensureAccountsLoaded$2$2;
    }

    private Object invoke(MutablePreferences p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        MutablePreferences prefs = (MutablePreferences) this.L$0;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        ResultKt.throwOnFailure($result);
        prefs.remove(SavedAccountsManager.KEY_SAVED_ACCOUNTS);
        return Unit.INSTANCE;
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((MutablePreferences) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
