package com.darkdeveloper.kawaiianimes.ui.search;

import androidx.compose.foundation.lazy.grid.LazyGridItemInfo;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.ui.unit.IntOffset;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SectionReveal.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/search/SectionRevealKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u001a\"\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0080@¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"revealHeader", "", "Landroidx/compose/foundation/lazy/grid/LazyGridState;", "index", "", "marginPx", "(Landroidx/compose/foundation/lazy/grid/LazyGridState;IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension({"SMAP\nSectionReveal.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SectionReveal.kt\ncom/darkdeveloper/kawaiianimes/ui/search/SectionRevealKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,12:1\n296#2,2:13\n*S KotlinDebug\n*F\n+ 1 SectionReveal.kt\ncom/darkdeveloper/kawaiianimes/ui/search/SectionRevealKt\n*L\n7#1:13,2\n*E\n"})
public final class SectionRevealKt {
    public static final Object revealHeader(LazyGridState $this$revealHeader, int index, int marginPx, Continuation<? super Unit> continuation) {
        Object obj;
        if (index < 0) {
            return Unit.INSTANCE;
        }
        Iterator it = $this$revealHeader.getLayoutInfo().getVisibleItemsInfo().iterator();
        while (true) {
            if (it.hasNext()) {
                Object element$iv = it.next();
                if (((LazyGridItemInfo) element$iv).getIndex() == index) {
                    obj = element$iv;
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        LazyGridItemInfo info = (LazyGridItemInfo) obj;
        int viewportTop = -$this$revealHeader.getLayoutInfo().getBeforeContentPadding();
        if (!(info == null || IntOffset.getY-impl(info.getOffset-nOcc-ac()) - marginPx < viewportTop)) {
            return Unit.INSTANCE;
        }
        Object objAnimateScrollToItem$default = LazyGridState.animateScrollToItem$default($this$revealHeader, index, 0, continuation, 2, (Object) null);
        return objAnimateScrollToItem$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAnimateScrollToItem$default : Unit.INSTANCE;
    }
}
