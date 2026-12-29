package com.darkdeveloper.kawaiianimes.ui.settings;

import androidx.compose.foundation.lazy.LazyListItemInfo;
import androidx.compose.foundation.lazy.LazyListLayoutInfo;
import androidx.compose.foundation.lazy.LazyListState;
import java.util.Iterator;
import java.util.Map;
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

/* JADX INFO: compiled from: DesktopSettingsScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/settings/DesktopSettingsScreenKt$DesktopSettingsScreen$3$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "DesktopSettingsScreen.kt", l = {108}, nl = {109}, i = {0, 0, 0, 0}, s = {"L$0", "L$1", "I$0", "I$1"}, n = {"info", "item", "target", "hidden"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.settings.DesktopSettingsScreenKt$DesktopSettingsScreen$3$1", v = 2)
@SourceDebugExtension({"SMAP\nDesktopSettingsScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopSettingsScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/settings/DesktopSettingsScreenKt$DesktopSettingsScreen$3$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,237:1\n296#2,2:238\n*S KotlinDebug\n*F\n+ 1 DesktopSettingsScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/settings/DesktopSettingsScreenKt$DesktopSettingsScreen$3$1\n*L\n106#1:238,2\n*E\n"})
final class DesktopSettingsScreenKt$DesktopSettingsScreen$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int I$0;
    private int I$1;
    private Object L$0;
    private Object L$1;
    private int label;
    private /* synthetic */ Map<String, Integer> $rowIndexes;
    private /* synthetic */ String $activeId;
    private /* synthetic */ LazyListState $listState;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DesktopSettingsScreenKt$DesktopSettingsScreen$3$1(Map<String, Integer> map, String $activeId, LazyListState $listState, Continuation<? super DesktopSettingsScreenKt$DesktopSettingsScreen$3$1> continuation) {
        super(2, continuation);
        this.$rowIndexes = map;
        this.$activeId = $activeId;
        this.$listState = $listState;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new DesktopSettingsScreenKt$DesktopSettingsScreen$3$1(this.$rowIndexes, this.$activeId, this.$listState, continuation);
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
                Integer num = this.$rowIndexes.get(this.$activeId);
                if (num == null) {
                    return Unit.INSTANCE;
                }
                int target = num.intValue();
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
                    if (LazyListState.animateScrollToItem$default(this.$listState, RangesKt.coerceAtLeast(target - 1, 0), 0, (Continuation) this, 2, (Object) null) == coroutine_suspended) {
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
