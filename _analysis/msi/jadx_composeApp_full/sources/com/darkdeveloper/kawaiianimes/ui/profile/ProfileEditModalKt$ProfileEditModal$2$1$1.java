package com.darkdeveloper.kawaiianimes.ui.profile;

import androidx.compose.runtime.MutableIntState;
import androidx.compose.ui.focus.FocusRequester;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ProfileEditModal.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/ProfileEditModalKt$ProfileEditModal$2$1$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "ProfileEditModal.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.profile.ProfileEditModalKt$ProfileEditModal$2$1$1", v = 2)
final class ProfileEditModalKt$ProfileEditModal$2$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int label;
    private /* synthetic */ MutableIntState $index$delegate;
    private /* synthetic */ List<FocusRequester> $fields;
    private /* synthetic */ FocusRequester $panelFocus;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ProfileEditModalKt$ProfileEditModal$2$1$1(MutableIntState $index$delegate, List<FocusRequester> list, FocusRequester $panelFocus, Continuation<? super ProfileEditModalKt$ProfileEditModal$2$1$1> continuation) {
        super(2, continuation);
        this.$index$delegate = $index$delegate;
        this.$fields = list;
        this.$panelFocus = $panelFocus;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new ProfileEditModalKt$ProfileEditModal$2$1$1(this.$index$delegate, this.$fields, this.$panelFocus, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        ResultKt.throwOnFailure($result);
        ProfileEditModalKt.ProfileEditModal$lambda$1$focusAt(this.$index$delegate, this.$fields, this.$panelFocus, 0);
        return Unit.INSTANCE;
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
