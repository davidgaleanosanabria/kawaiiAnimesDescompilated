package com.darkdeveloper.kawaiianimes.ui.components;

import androidx.compose.foundation.lazy.LazyListItemInfo;
import androidx.compose.foundation.lazy.LazyListState;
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
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: OptionPickerModal.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/components/OptionPickerModalKt$OptionPickerModal$1$1$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "OptionPickerModal.kt", l = {69}, nl = {70}, i = {0, 0, 0}, s = {"L$0", "L$1", "I$0"}, n = {"visible", "current", "inView"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.components.OptionPickerModalKt$OptionPickerModal$1$1$1", v = 2)
@SourceDebugExtension({"SMAP\nOptionPickerModal.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OptionPickerModal.kt\ncom/darkdeveloper/kawaiianimes/ui/components/OptionPickerModalKt$OptionPickerModal$1$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,134:1\n296#2,2:135\n*S KotlinDebug\n*F\n+ 1 OptionPickerModal.kt\ncom/darkdeveloper/kawaiianimes/ui/components/OptionPickerModalKt$OptionPickerModal$1$1$1\n*L\n67#1:135,2\n*E\n"})
final class OptionPickerModalKt$OptionPickerModal$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private Object L$0;
    private Object L$1;
    private int I$0;
    private int label;
    private /* synthetic */ LazyListState $listState;
    private /* synthetic */ OptionPickerContent $shown;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OptionPickerModalKt$OptionPickerModal$1$1$1(LazyListState $listState, OptionPickerContent $shown, Continuation<? super OptionPickerModalKt$OptionPickerModal$1$1$1> continuation) {
        super(2, continuation);
        this.$listState = $listState;
        this.$shown = $shown;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new OptionPickerModalKt$OptionPickerModal$1$1$1(this.$listState, this.$shown, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        Object obj;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                Iterable visible = this.$listState.getLayoutInfo().getVisibleItemsInfo();
                Iterable $this$firstOrNull$iv = visible;
                OptionPickerContent optionPickerContent = this.$shown;
                Iterator it = $this$firstOrNull$iv.iterator();
                while (true) {
                    if (it.hasNext()) {
                        Object element$iv = it.next();
                        if (((LazyListItemInfo) element$iv).getIndex() == optionPickerContent.getCursor()) {
                            obj = element$iv;
                        }
                    } else {
                        obj = null;
                    }
                }
                LazyListItemInfo current = (LazyListItemInfo) obj;
                if (!(current != null && current.getOffset() >= 0 && current.getOffset() + current.getSize() <= this.$listState.getLayoutInfo().getViewportEndOffset())) {
                    this.L$0 = SpillingKt.nullOutSpilledVariable(visible);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(current);
                    this.I$0 = 0;
                    this.label = 1;
                    if (LazyListState.animateScrollToItem$default(this.$listState, RangesKt.coerceAtLeast(this.$shown.getCursor() - 2, 0), 0, (Continuation) this, 2, (Object) null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                break;
            case 1:
                int i = this.I$0;
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
