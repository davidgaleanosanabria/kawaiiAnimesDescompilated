package com.darkdeveloper.kawaiianimes.ui.downloads;

import androidx.compose.foundation.lazy.LazyListItemInfo;
import androidx.compose.foundation.lazy.LazyListLayoutInfo;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.runtime.MutableState;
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
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: DesktopDownloadsScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/downloads/DesktopDownloadsScreenKt$DesktopDownloadsScreen$4$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "DesktopDownloadsScreen.kt", l = {63}, nl = {64}, i = {0, 0, 0, 0}, s = {"L$0", "L$1", "I$0", "I$1"}, n = {"info", "item", "target", "hidden"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.downloads.DesktopDownloadsScreenKt$DesktopDownloadsScreen$4$1", v = 2)
@SourceDebugExtension({"SMAP\nDesktopDownloadsScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopDownloadsScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/downloads/DesktopDownloadsScreenKt$DesktopDownloadsScreen$4$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,242:1\n296#2,2:243\n*S KotlinDebug\n*F\n+ 1 DesktopDownloadsScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/downloads/DesktopDownloadsScreenKt$DesktopDownloadsScreen$4$1\n*L\n61#1:243,2\n*E\n"})
final class DesktopDownloadsScreenKt$DesktopDownloadsScreen$4$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int I$0;
    private int I$1;
    private Object L$0;
    private Object L$1;
    private int label;
    private /* synthetic */ int $safeIndex;
    private /* synthetic */ LazyListState $listState;
    private /* synthetic */ MutableState<DownloadsCursor> $cursor$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DesktopDownloadsScreenKt$DesktopDownloadsScreen$4$1(int $safeIndex, LazyListState $listState, MutableState<DownloadsCursor> mutableState, Continuation<? super DesktopDownloadsScreenKt$DesktopDownloadsScreen$4$1> continuation) {
        super(2, continuation);
        this.$safeIndex = $safeIndex;
        this.$listState = $listState;
        this.$cursor$delegate = mutableState;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new DesktopDownloadsScreenKt$DesktopDownloadsScreen$4$1(this.$safeIndex, this.$listState, this.$cursor$delegate, continuation);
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
                int target = DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$9(this.$cursor$delegate).getZone() == DownloadsZone.Filters ? 0 : this.$safeIndex + 2;
                LazyListLayoutInfo info = this.$listState.getLayoutInfo();
                Iterator it = info.getVisibleItemsInfo().iterator();
                while (true) {
                    if (it.hasNext()) {
                        Object element$iv = it.next();
                        if (((LazyListItemInfo) element$iv).getIndex() == target) {
                            obj = element$iv;
                        }
                    } else {
                        obj = null;
                    }
                }
                LazyListItemInfo item = (LazyListItemInfo) obj;
                if (item == null || item.getOffset() < 0 || item.getOffset() + item.getSize() > info.getViewportEndOffset()) {
                    this.L$0 = SpillingKt.nullOutSpilledVariable(info);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(item);
                    this.I$0 = target;
                    this.I$1 = 1;
                    this.label = 1;
                    if (this.$listState.animateScrollToItem(target, -24, (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                break;
            case 1:
                int i = this.I$1;
                int i2 = this.I$0;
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
