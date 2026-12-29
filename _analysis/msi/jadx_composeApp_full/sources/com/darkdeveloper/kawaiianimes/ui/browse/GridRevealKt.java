package com.darkdeveloper.kawaiianimes.ui.browse;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.foundation.gestures.ScrollExtensionsKt;
import androidx.compose.foundation.gestures.ScrollableState;
import androidx.compose.foundation.lazy.grid.LazyGridItemInfo;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.ui.unit.IntOffset;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: GridReveal.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/browse/GridRevealKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u001a*\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0080@¢\u0006\u0002\u0010\u0007¨\u0006\b"}, d2 = {"revealItem", "", "Landroidx/compose/foundation/lazy/grid/LazyGridState;", "index", "", "columns", "marginPx", "(Landroidx/compose/foundation/lazy/grid/LazyGridState;IIILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension({"SMAP\nGridReveal.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GridReveal.kt\ncom/darkdeveloper/kawaiianimes/ui/browse/GridRevealKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,31:1\n296#2,2:32\n60#3:34\n90#4:35\n*S KotlinDebug\n*F\n+ 1 GridReveal.kt\ncom/darkdeveloper/kawaiianimes/ui/browse/GridRevealKt\n*L\n15#1:32,2\n24#1:34\n24#1:35\n*E\n"})
public final class GridRevealKt {

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.browse.GridRevealKt$revealItem$1, reason: invalid class name */
    /* JADX INFO: compiled from: GridReveal.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/browse/GridRevealKt$revealItem$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "GridReveal.kt", l = {17, 29}, nl = {18, 30}, i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1}, s = {"L$0", "L$1", "I$0", "I$1", "I$2", "L$0", "L$1", "I$0", "I$1", "I$2", "I$3", "I$4", "F$0"}, n = {"$this$revealItem", "info", "index", "columns", "marginPx", "$this$revealItem", "info", "index", "columns", "marginPx", "viewportTop", "viewportBottom", "amount"}, m = "revealItem", c = "com.darkdeveloper.kawaiianimes.ui.browse.GridRevealKt", v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        int I$4;
        float F$0;
        /* synthetic */ Object result;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return GridRevealKt.revealItem(null, 0, 0, 0, (Continuation) this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0028  */
    /* JADX WARN: Type inference failed for: r2v3, types: [int, long] */
    public static final Object revealItem(LazyGridState $this$revealItem, int index, int columns, int marginPx, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        Object obj;
        if (continuation instanceof AnonymousClass1) {
            AnonymousClass1 anonymousClass2 = (AnonymousClass1) continuation;
            anonymousClass1 = anonymousClass2;
            if ((anonymousClass2.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object $result = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (anonymousClass1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                Iterator it = $this$revealItem.getLayoutInfo().getVisibleItemsInfo().iterator();
                while (true) {
                    if (it.hasNext()) {
                        Object element$iv = it.next();
                        if (((LazyGridItemInfo) element$iv).getIndex() == index) {
                            obj = element$iv;
                        }
                    } else {
                        obj = null;
                    }
                }
                LazyGridItemInfo info = (LazyGridItemInfo) obj;
                if (info == null) {
                    anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable($this$revealItem);
                    anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(info);
                    anonymousClass1.I$0 = index;
                    anonymousClass1.I$1 = columns;
                    anonymousClass1.I$2 = marginPx;
                    anonymousClass1.label = 1;
                    if (LazyGridState.animateScrollToItem$default($this$revealItem, RangesKt.coerceAtLeast(index - columns, 0), 0, anonymousClass1, 2, (Object) null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                }
                int viewportTop = -$this$revealItem.getLayoutInfo().getBeforeContentPadding();
                int viewportBottom = $this$revealItem.getLayoutInfo().getViewportEndOffset() - $this$revealItem.getLayoutInfo().getAfterContentPadding();
                GridReveal gridReveal = GridReveal.INSTANCE;
                int i = IntOffset.getY-impl(info.getOffset-nOcc-ac());
                IntOffset.getY-impl(info.getOffset-nOcc-ac());
                ?? r2 = info.getSize-YbymL2g();
                float amount = GridReveal.delta(i, r2 + ((int) r2), viewportTop, viewportBottom, marginPx);
                if (amount == 0.0f) {
                    return Unit.INSTANCE;
                }
                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable($this$revealItem);
                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(info);
                anonymousClass1.I$0 = index;
                anonymousClass1.I$1 = columns;
                anonymousClass1.I$2 = marginPx;
                anonymousClass1.I$3 = viewportTop;
                anonymousClass1.I$4 = viewportBottom;
                anonymousClass1.F$0 = amount;
                anonymousClass1.label = 2;
                if (ScrollExtensionsKt.animateScrollBy$default((ScrollableState) $this$revealItem, amount, (AnimationSpec) null, anonymousClass1, 2, (Object) null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 1:
                int i2 = anonymousClass1.I$2;
                int i3 = anonymousClass1.I$1;
                int i4 = anonymousClass1.I$0;
                ResultKt.throwOnFailure($result);
                return Unit.INSTANCE;
            case 2:
                float f = anonymousClass1.F$0;
                int i5 = anonymousClass1.I$4;
                int i6 = anonymousClass1.I$3;
                int i7 = anonymousClass1.I$2;
                int i8 = anonymousClass1.I$1;
                int i9 = anonymousClass1.I$0;
                ResultKt.throwOnFailure($result);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
