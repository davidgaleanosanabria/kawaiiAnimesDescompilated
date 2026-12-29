package com.darkdeveloper.kawaiianimes.ui.browse;

import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AnimeBrowser.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/browse/AnimeBrowserKt$AnimeBrowser$4$6$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final /* synthetic */ class AnimeBrowserKt$AnimeBrowser$4$6$1 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    private /* synthetic */ BrowseChoices $choices;
    private /* synthetic */ MutableState<BrowsePicker> $picker$delegate;
    private /* synthetic */ MutableState<AnimeFilters> $filters$delegate;
    private /* synthetic */ MutableIntState $focusedIndex$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AnimeBrowserKt$AnimeBrowser$4$6$1(BrowseChoices $choices, MutableState<BrowsePicker> mutableState, MutableState<AnimeFilters> mutableState2, MutableIntState $focusedIndex$delegate) {
        super(1, Intrinsics.Kotlin.class, "applyPick", "AnimeBrowser$lambda$26$applyPick(Lcom/darkdeveloper/kawaiianimes/ui/browse/BrowseChoices;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableIntState;I)V", 0);
        this.$choices = $choices;
        this.$picker$delegate = mutableState;
        this.$filters$delegate = mutableState2;
        this.$focusedIndex$delegate = $focusedIndex$delegate;
    }

    private void invoke(int p0) {
        AnimeBrowserKt.AnimeBrowser$lambda$26$applyPick(this.$choices, this.$picker$delegate, this.$filters$delegate, this.$focusedIndex$delegate, p0);
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
        AnimeBrowserKt.AnimeBrowser$lambda$26$applyPick(this.$choices, this.$picker$delegate, this.$filters$delegate, this.$focusedIndex$delegate, ((Number) p1).intValue());
        return Unit.INSTANCE;
    }
}
