/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.foundation.lazy.grid.LazyGridItemInfo
 *  androidx.compose.foundation.lazy.grid.LazyGridState
 *  androidx.compose.ui.unit.IntOffset
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.jvm.internal.SourceDebugExtension
 */
package com.darkdeveloper.kawaiianimes.ui.search;

import androidx.compose.foundation.lazy.grid.LazyGridItemInfo;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.ui.unit.IntOffset;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u001a\"\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0080@\u00a2\u0006\u0002\u0010\u0006\u00a8\u0006\u0007"}, d2={"revealHeader", "", "Landroidx/compose/foundation/lazy/grid/LazyGridState;", "index", "", "marginPx", "(Landroidx/compose/foundation/lazy/grid/LazyGridState;IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension(value={"SMAP\nSectionReveal.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SectionReveal.kt\ncom/darkdeveloper/kawaiianimes/ui/search/SectionRevealKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,12:1\n296#2,2:13\n*S KotlinDebug\n*F\n+ 1 SectionReveal.kt\ncom/darkdeveloper/kawaiianimes/ui/search/SectionRevealKt\n*L\n7#1:13,2\n*E\n"})
public final class SectionRevealKt {
    /*
     * WARNING - void declaration
     */
    public static final Object revealHeader(LazyGridState $this$revealHeader, int index, int marginPx, Continuation<? super Unit> $completion) {
        boolean bl;
        Object v0;
        block4: {
            if (index < 0) {
                return Unit.INSTANCE;
            }
            Iterable iterable = $this$revealHeader.getLayoutInfo().getVisibleItemsInfo();
            for (Object element$iv : iterable) {
                LazyGridItemInfo lazyGridItemInfo = (LazyGridItemInfo)element$iv;
                if (!(lazyGridItemInfo.getIndex() == index)) continue;
                v0 = element$iv;
                break block4;
            }
            v0 = null;
        }
        LazyGridItemInfo info = v0;
        int viewportTop = -$this$revealHeader.getLayoutInfo().getBeforeContentPadding();
        bl = info == null || IntOffset.getY-impl((long)info.getOffset-nOcc-ac()) - bl < viewportTop;
        if (bl) {
            void var3_3;
            void var1_1;
            LazyGridState lazyGridState;
            Object object = LazyGridState.animateScrollToItem$default((LazyGridState)lazyGridState, (int)var1_1, (int)0, (Continuation)var3_3, (int)2, null);
            if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return object;
            }
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }
}

