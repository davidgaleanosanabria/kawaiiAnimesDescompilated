package com.darkdeveloper.kawaiianimes.ui.search;

import androidx.compose.foundation.lazy.grid.LazyGridItemInfo;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import androidx.compose.ui.unit.IntOffset;
import com.darkdeveloper.kawaiianimes.ui.browse.GridRevealKt;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: DesktopSearchScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/search/DesktopSearchScreenKt$DesktopSearchScreen$5$2$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "DesktopSearchScreen.kt", l = {172, 174}, nl = {174, 176}, i = {0, 1}, s = {"L$0", "L$0"}, n = {"section", "section"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.search.DesktopSearchScreenKt$DesktopSearchScreen$5$2$1", v = 2)
final class DesktopSearchScreenKt$DesktopSearchScreen$5$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private Object L$0;
    private int label;
    private /* synthetic */ SearchContent $content;
    private /* synthetic */ int $focusedIndex;
    private /* synthetic */ int $columns;
    private /* synthetic */ LazyGridState $gridState;
    private /* synthetic */ int $revealMargin;
    private /* synthetic */ MutableState<Boolean> $restoring$delegate;
    private /* synthetic */ MutableState<SearchZone> $zone$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DesktopSearchScreenKt$DesktopSearchScreen$5$2$1(SearchContent $content, int $focusedIndex, int $columns, LazyGridState $gridState, int $revealMargin, MutableState<Boolean> mutableState, MutableState<SearchZone> mutableState2, Continuation<? super DesktopSearchScreenKt$DesktopSearchScreen$5$2$1> continuation) {
        super(2, continuation);
        this.$content = $content;
        this.$focusedIndex = $focusedIndex;
        this.$columns = $columns;
        this.$gridState = $gridState;
        this.$revealMargin = $revealMargin;
        this.$restoring$delegate = mutableState;
        this.$zone$delegate = mutableState2;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new DesktopSearchScreenKt$DesktopSearchScreen$5$2$1(this.$content, this.$focusedIndex, this.$columns, this.$gridState, this.$revealMargin, this.$restoring$delegate, this.$zone$delegate, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0139  */
    /* JADX WARN: Code duplicated, block: B:47:0x017d  */
    public final Object invokeSuspend(Object $result) {
        SearchSection section;
        Object objAnimateScrollToItem$default;
        Object obj;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                if (!((Boolean) ((State) this.$restoring$delegate).getValue()).booleanValue() && DesktopSearchScreenKt.DesktopSearchScreen$lambda$2(this.$zone$delegate) == SearchZone.Results) {
                    if (!this.$content.getItems().isEmpty()) {
                        SearchSection searchSectionSectionAt = this.$content.sectionAt(this.$focusedIndex);
                        section = searchSectionSectionAt;
                        if (searchSectionSectionAt != null && this.$focusedIndex - section.getFrom() < this.$columns) {
                            LazyGridState lazyGridState = this.$gridState;
                            int iGridIndex = this.$content.gridIndex(section.getFrom()) - 1;
                            int i = this.$revealMargin;
                            Continuation continuation = (Continuation) this;
                            this.L$0 = SpillingKt.nullOutSpilledVariable(section);
                            this.label = 1;
                            if (iGridIndex >= 0) {
                                Iterator it = lazyGridState.getLayoutInfo().getVisibleItemsInfo().iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        Object next = it.next();
                                        if (((LazyGridItemInfo) next).getIndex() == iGridIndex) {
                                            obj = next;
                                        }
                                    } else {
                                        obj = null;
                                    }
                                }
                                LazyGridItemInfo lazyGridItemInfo = (LazyGridItemInfo) obj;
                                if (lazyGridItemInfo == null || IntOffset.getY-impl(lazyGridItemInfo.getOffset-nOcc-ac()) - i < (-lazyGridState.getLayoutInfo().getBeforeContentPadding())) {
                                    objAnimateScrollToItem$default = LazyGridState.animateScrollToItem$default(lazyGridState, iGridIndex, 0, continuation, 2, (Object) null);
                                    if (objAnimateScrollToItem$default != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                        objAnimateScrollToItem$default = Unit.INSTANCE;
                                    }
                                } else {
                                    objAnimateScrollToItem$default = Unit.INSTANCE;
                                }
                            } else {
                                objAnimateScrollToItem$default = Unit.INSTANCE;
                            }
                            if (objAnimateScrollToItem$default == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        this.L$0 = SpillingKt.nullOutSpilledVariable(section);
                        this.label = 2;
                        if (GridRevealKt.revealItem(this.$gridState, this.$content.gridIndex(this.$focusedIndex), this.$columns, this.$revealMargin, (Continuation) this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                }
                return Unit.INSTANCE;
            case 1:
                section = (SearchSection) this.L$0;
                ResultKt.throwOnFailure($result);
                this.L$0 = SpillingKt.nullOutSpilledVariable(section);
                this.label = 2;
                if (GridRevealKt.revealItem(this.$gridState, this.$content.gridIndex(this.$focusedIndex), this.$columns, this.$revealMargin, (Continuation) this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 2:
                ResultKt.throwOnFailure($result);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
