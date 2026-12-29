package com.darkdeveloper.kawaiianimes.ui.search;

import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: DesktopSearchScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/search/DesktopSearchScreenKt$DesktopSearchScreen$5$1$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "DesktopSearchScreen.kt", l = {164}, nl = {165}, i = {0}, s = {"I$0"}, n = {"index"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.search.DesktopSearchScreenKt$DesktopSearchScreen$5$1$1", v = 2)
final class DesktopSearchScreenKt$DesktopSearchScreen$5$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int I$0;
    private int label;
    private /* synthetic */ SearchContent $content;
    private /* synthetic */ SavedSearch $saved;
    private /* synthetic */ LazyGridState $gridState;
    private /* synthetic */ int $columns;
    private /* synthetic */ MutableState<Boolean> $restoring$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DesktopSearchScreenKt$DesktopSearchScreen$5$1$1(SearchContent $content, SavedSearch $saved, LazyGridState $gridState, int $columns, MutableState<Boolean> mutableState, Continuation<? super DesktopSearchScreenKt$DesktopSearchScreen$5$1$1> continuation) {
        super(2, continuation);
        this.$content = $content;
        this.$saved = $saved;
        this.$gridState = $gridState;
        this.$columns = $columns;
        this.$restoring$delegate = mutableState;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new DesktopSearchScreenKt$DesktopSearchScreen$5$1$1(this.$content, this.$saved, this.$gridState, this.$columns, this.$restoring$delegate, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                if (((Boolean) ((State) this.$restoring$delegate).getValue()).booleanValue()) {
                    if (!this.$content.getItems().isEmpty()) {
                        SearchContent searchContent = this.$content;
                        SavedSearch savedSearch = this.$saved;
                        int index = searchContent.indexOf(savedSearch != null ? savedSearch.getFocusKey() : null);
                        if (index >= 0) {
                            this.I$0 = index;
                            this.label = 1;
                            if (LazyGridState.scrollToItem$default(this.$gridState, RangesKt.coerceAtLeast(index - this.$columns, 0), 0, (Continuation) this, 2, (Object) null) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        this.$restoring$delegate.setValue(false);
                    }
                }
                return Unit.INSTANCE;
            case 1:
                int i = this.I$0;
                ResultKt.throwOnFailure($result);
                this.$restoring$delegate.setValue(false);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
