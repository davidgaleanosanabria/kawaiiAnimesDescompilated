/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.foundation.gestures.ScrollExtensionsKt
 *  androidx.compose.foundation.gestures.ScrollableState
 *  androidx.compose.foundation.lazy.grid.LazyGridItemInfo
 *  androidx.compose.foundation.lazy.grid.LazyGridState
 *  androidx.compose.ui.unit.IntOffset
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.coroutines.jvm.internal.SpillingKt
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 */
package com.darkdeveloper.kawaiianimes.ui.browse;

import androidx.compose.foundation.gestures.ScrollExtensionsKt;
import androidx.compose.foundation.gestures.ScrollableState;
import androidx.compose.foundation.lazy.grid.LazyGridItemInfo;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.ui.unit.IntOffset;
import com.darkdeveloper.kawaiianimes.ui.browse.GridReveal;
import com.darkdeveloper.kawaiianimes.ui.browse.GridRevealKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u001a*\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0080@\u00a2\u0006\u0002\u0010\u0007\u00a8\u0006\b"}, d2={"revealItem", "", "Landroidx/compose/foundation/lazy/grid/LazyGridState;", "index", "", "columns", "marginPx", "(Landroidx/compose/foundation/lazy/grid/LazyGridState;IIILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension(value={"SMAP\nGridReveal.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GridReveal.kt\ncom/darkdeveloper/kawaiianimes/ui/browse/GridRevealKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,31:1\n296#2,2:32\n60#3:34\n90#4:35\n*S KotlinDebug\n*F\n+ 1 GridReveal.kt\ncom/darkdeveloper/kawaiianimes/ui/browse/GridRevealKt\n*L\n15#1:32,2\n24#1:34\n24#1:35\n*E\n"})
public final class GridRevealKt {
    /*
     * Unable to fully structure code
     */
    public static final Object revealItem(LazyGridState $this$revealItem, int index, int columns, int marginPx, Continuation<? super Unit> $completion) {
        block10: {
            if (!($completion instanceof revealItem.1)) ** GOTO lbl-1000
            var8_5 = $completion;
            if ((var8_5.label & -2147483648) != 0) {
                var8_5.label -= -2147483648;
            } else lbl-1000:
            // 2 sources

            {
                $continuation = new ContinuationImpl($completion){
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
                    {
                        void var1_1;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Object invokeSuspend(Object $result) {
                        void var1_1;
                        this.result = var1_1;
                        this.label |= Integer.MIN_VALUE;
                        return GridRevealKt.revealItem(null, 0, 0, 0, (Continuation<? super Unit>)((Continuation)this));
                    }
                };
            }
            $result = $continuation.result;
            var13_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch ($continuation.label) {
                case 0: {
                    ResultKt.throwOnFailure((Object)$result);
                    var5_7 = $this$revealItem.getLayoutInfo().getVisibleItemsInfo();
                    for (T element$iv : var5_7) {
                        var10_13 = (LazyGridItemInfo)element$iv;
                        if (!(var10_13.getIndex() == index)) continue;
                        v0 = element$iv;
                        ** GOTO lbl19
                    }
                    v0 = null;
lbl19:
                    // 2 sources

                    info = v0;
                    if (info != null) break;
                    $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)$this$revealItem);
                    $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)info);
                    $continuation.I$0 = index;
                    $continuation.I$1 = columns;
                    $continuation.I$2 = marginPx;
                    $continuation.label = 1;
                    if (LazyGridState.animateScrollToItem$default((LazyGridState)$this$revealItem, (int)RangesKt.coerceAtLeast((int)(index - columns), (int)0), (int)0, (Continuation)$continuation, (int)2, null) == var13_6) {
                        return var13_6;
                    }
                    ** GOTO lbl42
                }
                case 1: {
                    $continuation.I$2;
                    $continuation.I$1;
                    $continuation.I$0;
                    (LazyGridItemInfo)$continuation.L$1;
                    (LazyGridState)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)info);
lbl42:
                    // 2 sources

                    return Unit.INSTANCE;
                }
            }
            viewportTop = -$this$revealItem.getLayoutInfo().getBeforeContentPadding();
            viewportBottom = $this$revealItem.getLayoutInfo().getViewportEndOffset() - $this$revealItem.getLayoutInfo().getAfterContentPadding();
            var11_15 = var9_12 = info.getSize-YbymL2g();
            amount = GridReveal.delta(IntOffset.getY-impl((long)info.getOffset-nOcc-ac()), IntOffset.getY-impl((long)info.getOffset-nOcc-ac()) + (int)var9_12, viewportTop, viewportBottom, marginPx);
            if (amount == 0.0f) break block10;
            $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var0);
            $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)info);
            $continuation.I$0 = var1_1;
            $continuation.I$1 = var2_2;
            $continuation.I$2 = var3_3;
            $continuation.I$3 = viewportTop;
            $continuation.I$4 = viewportBottom;
            $continuation.F$0 = amount;
            $continuation.label = 2;
            if (ScrollExtensionsKt.animateScrollBy$default((ScrollableState)((ScrollableState)$this$revealItem), (float)amount, null, (Continuation)$continuation, (int)2, null) == var13_6) {
                return var13_6;
            }
            ** GOTO lbl79
            {
                case 2: {
                    $continuation.F$0;
                    $continuation.I$4;
                    $continuation.I$3;
                    $continuation.I$2;
                    $continuation.I$1;
                    $continuation.I$0;
                    (LazyGridItemInfo)$continuation.L$1;
                    (LazyGridState)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)var4_4);
lbl79:
                    // 2 sources

                    return Unit.INSTANCE;
                }
            }
        }
        return Unit.INSTANCE;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

