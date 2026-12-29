package com.darkdeveloper.kawaiianimes.ui.auth;

import androidx.compose.runtime.MutableIntState;
import androidx.compose.ui.focus.FocusRequester;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DesktopEmailField.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/auth/DesktopEmailFieldKt$DesktopEmailField$3$2$1$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final /* synthetic */ class DesktopEmailFieldKt$DesktopEmailField$3$2$1$1 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    private /* synthetic */ List<String> $suggestions;
    private /* synthetic */ Function1<String, Unit> $onValueChange;
    private /* synthetic */ FocusRequester $focusRequester;
    private /* synthetic */ MutableIntState $picked$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    DesktopEmailFieldKt$DesktopEmailField$3$2$1$1(List<String> list, Function1<? super String, Unit> function1, FocusRequester $focusRequester, MutableIntState $picked$delegate) {
        super(1, Intrinsics.Kotlin.class, "accept", "DesktopEmailField$accept(Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/focus/FocusRequester;Landroidx/compose/runtime/MutableIntState;I)V", 0);
        this.$suggestions = list;
        this.$onValueChange = function1;
        this.$focusRequester = $focusRequester;
        this.$picked$delegate = $picked$delegate;
    }

    private void invoke(int p0) {
        DesktopEmailFieldKt.access$DesktopEmailField$accept(this.$suggestions, this.$onValueChange, this.$focusRequester, this.$picked$delegate, p0);
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
        DesktopEmailFieldKt.access$DesktopEmailField$accept(this.$suggestions, this.$onValueChange, this.$focusRequester, this.$picked$delegate, ((Number) p1).intValue());
        return Unit.INSTANCE;
    }
}
