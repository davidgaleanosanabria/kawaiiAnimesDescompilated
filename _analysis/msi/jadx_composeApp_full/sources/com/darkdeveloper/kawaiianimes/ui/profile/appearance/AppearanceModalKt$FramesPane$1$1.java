package com.darkdeveloper.kawaiianimes.ui.profile.appearance;

import androidx.compose.foundation.lazy.grid.LazyGridItemInfo;
import androidx.compose.foundation.lazy.grid.LazyGridLayoutInfo;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.ui.unit.IntOffset;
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

/* JADX INFO: compiled from: AppearanceModal.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceModalKt$FramesPane$1$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "AppearanceModal.kt", l = {156}, nl = {157}, i = {0, 0, 0}, s = {"L$0", "L$1", "I$0"}, n = {"info", "shown", "hidden"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.profile.appearance.AppearanceModalKt$FramesPane$1$1", v = 2)
@SourceDebugExtension({"SMAP\nAppearanceModal.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppearanceModal.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceModalKt$FramesPane$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,236:1\n296#2,2:237\n60#3:239\n90#4:240\n*S KotlinDebug\n*F\n+ 1 AppearanceModal.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceModalKt$FramesPane$1$1\n*L\n154#1:237,2\n155#1:239\n155#1:240\n*E\n"})
final class AppearanceModalKt$FramesPane$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private Object L$0;
    private Object L$1;
    private int I$0;
    private int label;
    private /* synthetic */ AppearanceCursor $cursor;
    private /* synthetic */ LazyGridState $gridState;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AppearanceModalKt$FramesPane$1$1(AppearanceCursor $cursor, LazyGridState $gridState, Continuation<? super AppearanceModalKt$FramesPane$1$1> continuation) {
        super(2, continuation);
        this.$cursor = $cursor;
        this.$gridState = $gridState;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new AppearanceModalKt$FramesPane$1$1(this.$cursor, this.$gridState, continuation);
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
                if (this.$cursor.getZone() != AppearanceZone.Frames) {
                    return Unit.INSTANCE;
                }
                LazyGridLayoutInfo info = this.$gridState.getLayoutInfo();
                Iterable $this$firstOrNull$iv = info.getVisibleItemsInfo();
                AppearanceCursor appearanceCursor = this.$cursor;
                Iterator it = $this$firstOrNull$iv.iterator();
                while (true) {
                    if (it.hasNext()) {
                        Object element$iv = it.next();
                        if (((LazyGridItemInfo) element$iv).getIndex() == appearanceCursor.getCol()) {
                            obj = element$iv;
                        }
                    } else {
                        obj = null;
                    }
                }
                LazyGridItemInfo shown = (LazyGridItemInfo) obj;
                if (shown == null || IntOffset.getY-impl(shown.getOffset-nOcc-ac()) < 0 || IntOffset.getY-impl(shown.getOffset-nOcc-ac()) + ((int) shown.getSize-YbymL2g()) > info.getViewportEndOffset()) {
                    this.L$0 = SpillingKt.nullOutSpilledVariable(info);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(shown);
                    this.I$0 = 1;
                    this.label = 1;
                    if (LazyGridState.animateScrollToItem$default(this.$gridState, RangesKt.coerceAtLeast(this.$cursor.getCol() - 5, 0), 0, (Continuation) this, 2, (Object) null) == coroutine_suspended) {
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
